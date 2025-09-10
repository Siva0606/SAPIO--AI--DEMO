package com.velox.training.HandsonSK;

import java.util.List;

import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;

import com.ctc.wstx.util.StringUtil;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.invocation.TableToolbarPlugin;
import com.velox.api.plugin.invocation.context.OnTableToolbarContext;
import com.velox.api.plugin.invocation.context.TableToolbarContext;
import com.velox.api.util.PopupType;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Parent;
import com.velox.training.model.EquipmentSivaNewModel;
import com.velox.training.model.ServiceDetailsSivaModel;

/**
 * ServiceToolbar is a table toolbar plugin for the Service Details Siva table.
 * When the user selects one or more Service Details and clicks the toolbar
 * button,
 * this plugin will:
 * - Check if any selected service has already started and warn the user if so.
 * - For each not-started service, set the started date, copy the vendor name
 * from the linked equipment,
 * and set the equipment to inactive.
 * - Show popups for started services and missing equipment.
 * - Store and commit all changes.
 * 
 * @author Siva Balan SK
 */

public class ServiceToolbar extends ExemplarVeloxServerPlugin<TableToolbarContext> implements TableToolbarPlugin {

    @Override
    public String getLine1Text() {
        return "Start";
    }

    @Override
    public String getLine2Text() {
        return "Service Siva";
    }

    @Override
    public byte[] getIcon() {
        return null;
    }

    /**
     * Determines whether this plugin should be shown on the current table.
     * 
     * @param context The context of the table toolbar.
     * @return true if the table is ServiceDetailsSivaModel, false otherwise.
     */
    @Override
    public boolean onTableToolbar(OnTableToolbarContext context) {
        return ServiceDetailsSivaModel.DATA_TYPE_NAME.equals(context.getDataTypeName());
    }

    /**
     * Handles the "Start Service" action.
     * - Displays selected and in-progress services.
     * - Validates that all selected services have not started.
     * - Loads parent equipment for not-started services.
     * - Processes each service: sets started date, vendor name, and equipment
     * inactive.
     * - Shows popups for started and missing equipment.
     * - Stores and commits changes.
     * - Handles exceptions and shows error popups.
     *
     * @param context The context of the table toolbar, providing selected records
     *                and user/session info.
     * @return PluginResult indicating success or failure.
     */
    @Override
    public PluginResult run(TableToolbarContext context) throws Exception {
        try {
            clientCallback.displayInfo("Start Service Plugin Triggered");

            // Get selected ServiceDetailsSivaModel records as a List
            List<ServiceDetailsSivaModel> selectedServices = instMan
                    .addExistingRecordsOfType(context.getDataRecordList(), ServiceDetailsSivaModel.class);

            // Check if all selected records are null
            if (selectedServices.stream().allMatch(s -> s == null)) {
                clientCallback.displayPopup("Invalid Selection", "All selected records are invalid (null).",
                        PopupType.Error);
                return new PluginResult(false);
            }
            // Display selected service names
            clientCallback.displayInfo("Selected Services: " + buildNames(selectedServices));

            // Filter not-started services
            List<ServiceDetailsSivaModel> notStartedServices = filterNotStartedServices(selectedServices);
            clientCallback.displayInfo("Services in Progress: " + buildNames(notStartedServices));

            // Check if no records are selected
            if (selectedServices == null || selectedServices.isEmpty()) {
                clientCallback.displayPopup("No Selection", "Please select at least one service record.",
                        PopupType.Warning);
                return new PluginResult(false);
            }

            // Validation: If any selected service has already started, show error and exit
            if (notStartedServices.size() != selectedServices.size()) {
                List<String> invalidRecords = new ArrayList<>();
                for (ServiceDetailsSivaModel s : selectedServices) {
                    if (s == null) {
                        invalidRecords.add("(null service)");
                    } else if (s.getServiceStartedDate() != null) {
                        invalidRecords.add(s.getDataRecordName());
                    }
                }
                String invalidNames = String.join(", ", invalidRecords);
                clientCallback.displayPopup(
                        "Invalid Selection",
                        "These selected services have already started: " + invalidNames
                                + ". Please select only services that have not started.",
                        PopupType.Error);
                return new PluginResult(false);
            }

            // Load parent EquipmentSivaNewModel for each not-started service
            relationshipMan.loadParents(notStartedServices, EquipmentSivaNewModel.class);

            // Process services: set started date, vendor, equipment inactive, and collect
            // results
            ServiceProcessingResult result = processServices(notStartedServices);

            // Show popup for started services
            if (!result.started.isEmpty()) {
                clientCallback.displayPopup("Service Started",
                        "Service started for: " + buildNames(result.started), PopupType.Success);
            }

            // Show popup for missing equipment
            if (!result.missing.isEmpty()) {
                clientCallback.displayPopup("Missing Equipment",
                        "No equipment linked for: " + buildNames(result.missing), PopupType.Warning);
            }

            // Store and commit changes
            transMan.storeChanges();
            recMan.storeAndCommit("Commited to DB");

            displayInfo("Start Service Plugin Completed Successfully");
            return new PluginResult(true);

        } catch (Exception e) {
            displayError("Error in Start Service plugin: " + e.getMessage(), e);
            clientCallback.displayPopup("Error", "An unexpected error occurred: " + e.getMessage(), PopupType.Error);
            return new PluginResult(false);
        }
    }

    /**
     * Builds a comma-separated string of names from a list of
     * ServiceDetailsSivaModel or String.
     * Used for displaying service names in popups and info messages.
     *
     * @param items List of ServiceDetailsSivaModel or String.
     * @return Comma-separated string of names.
     */
    private String buildNames(List<?> items) {
        List<String> names = new ArrayList<>();
        for (Object item : items) {
            if (item instanceof ServiceDetailsSivaModel) {
                names.add(((ServiceDetailsSivaModel) item).getDataRecordName());
            } else if (item instanceof String) {
                names.add((String) item);
            }
        }
        return StringUtils.join(names, "Services: ");
    }

    /**
     * Filters the given list of services to only those that have not started.
     * Uses a for-loop for clarity and compatibility.
     *
     * @param services List of ServiceDetailsSivaModel to filter.
     * @return List of services where getServiceStartedDate() == null.
     */
    private List<ServiceDetailsSivaModel> filterNotStartedServices(List<ServiceDetailsSivaModel> services) {
        List<ServiceDetailsSivaModel> notStarted = new ArrayList<>();
        int i = 0;
        while (i < services.size()) {
            ServiceDetailsSivaModel service = services.get(i);
            if (service != null && service.getServiceStartedDate() == null) {
                notStarted.add(service);
            }
            i++;
        }
        return notStarted;
    }

    /**
     * Processes each not-started service:
     * - Sets the started date to now.
     * - Copies the vendor name from the linked equipment.
     * - Sets the equipment to inactive.
     * - Tracks names of started services and those missing equipment.
     *
     * @param services List of not-started ServiceDetailsSivaModel.
     * @return ServiceProcessingResult containing lists of started and missing
     *         service names.
     */
    private ServiceProcessingResult processServices(List<ServiceDetailsSivaModel> services) {
        List<String> started = new ArrayList<>();
        List<String> missing = new ArrayList<>();
        int i = 0;

        while (i < services.size()) {
            ServiceDetailsSivaModel service = services.get(i);
            if (service == null) {
                missing.add("(Selected Service is Null)");

            } else {
                EquipmentSivaNewModel equipment = service.get(Parent.ofType(EquipmentSivaNewModel.class));
                if (equipment != null) {
                    service.setServiceStartedDate(System.currentTimeMillis());
                    service.setVendorName(equipment.getVendorName());
                    equipment.setIsactive(false);
                    started.add(service.getDataRecordName());
                } else {
                    missing.add(service.getDataRecordName());
                }
            }
            i++;
        }
        return new ServiceProcessingResult(started, missing);
    }

    /**
     * Simple data holder for the results of processing services.
     * Contains lists of started service names and missing equipment service names.
     */
    private static class ServiceProcessingResult {
        List<String> started;
        List<String> missing;

        ServiceProcessingResult(List<String> started, List<String> missing) {
            this.started = started;
            this.missing = missing;
        }
    }
}
