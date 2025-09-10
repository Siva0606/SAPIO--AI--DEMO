package com.velox.training.Demo;

import com.velox.api.plugin.PluginResult;
import com.velox.api.util.PopupType;
import com.velox.api.plugin.invocation.ActionDataFieldPlugin;
import com.velox.api.plugin.invocation.context.ActionDataFieldContext;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Parent;
import com.velox.training.model.C_ServiceDetails_DemoModel;

import com.velox.training.model.C_Equipment_DemoModel;

/**
 * Action button plugin for handling service actions.
 * 
 * Checks if equipment is linked, service has started, and service is not
 * already completed.
 * Prompts the user for confirmation before completing the service.
 * Updates service completion date and status.
 * 
 * @author Siva Balan SK
 */
public class Actionbutton extends ExemplarVeloxServerPlugin<ActionDataFieldContext> implements ActionDataFieldPlugin {

    /**
     * Retrieves the ServiceDetailsSivaModel from the record from the plugin
     * context.
     * 
     * @param context ActionDataFieldContext containing the selected data record.
     * @return ServiceDetailsSivaModel instance for the selected record.
     * @throws Exception if the record cannot be retrieved.
     */
    private C_ServiceDetails_DemoModel getServiceDetails(ActionDataFieldContext context) throws Exception {
        logInfo("Fetching Service Details from the Context");
        return instMan.addExistingRecordOfType(context.getDataRecord(), C_ServiceDetails_DemoModel.class);
    }

    /**
     * Main Plugin Logic gets executed when the action button is triggered.
     * 
     * Steps:
     * 1. Retrieves the selected service details and its parent equipment.
     * 2. Checks for missing equipment, service not started, or already completed
     * service.
     * 3. Prompts the user for confirmation to complete the service.
     * 4. If confirmed, sets the completion date and status, activates the
     * equipment, and commits changes.
     * 5. Displays appropriate popups and logs each major action.
     *
     * @param context The ActionDataFieldContext for the action button event.
     * @return PluginResult indicating success or failure.
     * @throws Throwable if any error occurs during execution.
     */

    @Override
    protected PluginResult run(ActionDataFieldContext context) throws Throwable {
        logInfo("Running Action Button Plugin");

        // Retrieve the selected ServiceDetails
        C_ServiceDetails_DemoModel serviceDetails = getServiceDetails(context);
        logInfo("Retrieved Service Details: " + serviceDetails.getDataRecordName());

        // Load Parent Equipment
        relationshipMan.loadParents(serviceDetails, C_Equipment_DemoModel.class);
        C_Equipment_DemoModel equipment = serviceDetails.get(Parent.ofType(C_Equipment_DemoModel.class));
        logInfo("Retrieved Equipment: " + (equipment != null ? equipment.getDataRecordName() : "None"));

        // Prompt Error if equipment is not linked
        if (equipment == null) {
            clientCallback.displayPopup("No Equipment is linked",
                    serviceDetails.getDataRecordName() + " does not have any equipment linked", PopupType.Error);
            logInfo("No Equipment is linked for Service Details. Exiting");
            return new PluginResult(false);
        }

        // Prompt Error if service has not started
        if (serviceDetails.getC_ServiceStartedDate() == null) {
            clientCallback.displayPopup("Service has not started",
                    serviceDetails.getDataRecordName() + " has not started yet", PopupType.Error);
            logInfo("Service has not started for Service Details. Exiting");
            return new PluginResult(false);
        }

        // Prompt Error if service is already completed
        if (serviceDetails.getC_ServiceCompletedDate() != null
                || Boolean.TRUE.equals(serviceDetails.getC_IsServiceCompleted())) { // change to the predefined method
            clientCallback.displayPopup("Service is already completed",
                    serviceDetails.getDataRecordName() + " has already been completed", PopupType.Error);
            logInfo("Service is already completed for Service Details. Exiting");
            return new PluginResult(false);
        }

        // Ask for Confirmation to start the service
        boolean confirm = clientCallback.showOkCancelDialog(
                "Complete the Service?",
                "Do you want to complete the service for " + serviceDetails.getDataRecordName() + "?");
        logInfo("User confirmation: " + confirm);

        if (!confirm) {
            logInfo("User cancelled the Service Action. Exiting");
            return new PluginResult(false);
        }

        // Complete the Service

        long now = System.currentTimeMillis();
        serviceDetails.setC_ServiceCompletedDate(now);
        serviceDetails.setC_IsServiceCompleted(true);
        equipment.setC_IsActive(true);

        clientCallback.displayPopup("Service Completed",
                "The Service for " + serviceDetails.getDataRecordName() + " has been completed successfully.",
                PopupType.Success);
        logInfo("Service marked as completed and equipment set as active.");

        // store and commit the changes
        transMan.storeChanges();
        dataRecordManager.storeAndCommit("Changes Committed to the DB", null, user);

        return new PluginResult(true);
    }

}
