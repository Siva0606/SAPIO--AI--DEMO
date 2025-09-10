package com.velox.training.HandsonSK;

import java.util.List;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.invocation.SelectionListPlugin;
import com.velox.api.plugin.invocation.context.SelectionListContext;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Children;
import com.velox.sapio.commons.exemplar.recordmodel.util.RecordModelUtil;
import com.velox.sapioutils.shared.utilities.collections.CollectionUtils;
import com.velox.training.model.LabSivaModel;
import com.velox.training.model.MaintenanceSivaModel;
import com.velox.training.model.TechnicianSivaModel;

/**
 * Selectionlist is a SelectionListPlugin that retrieves technician names
 * related to the ancestor labs of a selected maintenance record.
 * 
 * @author Siva Balan SK
 **/

public class Selectionlist extends ExemplarVeloxServerPlugin<SelectionListContext> implements SelectionListPlugin {

    /**
     * Main entry point for the plugin.
     * Retrieves the maintenance detail from the context, finds its ancestor labs,
     * gets technicians related to those labs, and extracts their names.
     *
     * @param context The selection list context containing the selected data
     *                record.
     * @return PluginResult indicating success or failure.
     * @throws Throwable if any error occurs during processing.
     */

    @Override
    protected PluginResult run(SelectionListContext context) throws Throwable {
        logInfo("Running Selection List Plugin");
        MaintenanceSivaModel maintenanceDetail = getmaintenanceDetail(context);
        logInfo("Retrieved Maintenance Detail: " + maintenanceDetail.getDataRecordName());
        Collection<RecordModel> ancestorlabs = getAncestorLabs(maintenanceDetail);
        logInfo("Retrieved Ancestor Labs: ");

        List<TechnicianSivaModel> technicians = getTechnicians(ancestorlabs);
        List<Object> techresult = extractTechnicianNames(technicians);
        return new PluginResult(true, techresult);
    }

    /**
     * Retrieves the MaintenanceSivaModel record from the context.
     *
     * @param context The selection list context.
     * @return The MaintenanceSivaModel instance corresponding to the selected
     *         record.
     * @throws Exception if the record cannot be retrieved.
     */
    private MaintenanceSivaModel getmaintenanceDetail(SelectionListContext context) throws Exception {
        return instMan.addExistingRecordOfType(context.getDataRecord(), MaintenanceSivaModel.class);
    }

    /**
     * Retrieves the ancestor labs of the given maintenance record.
     *
     * @param maintenanceDetail The maintenance record for which to find ancestor
     *                          labs.
     * @return A list of LabSivaModel instances representing the ancestor labs.
     * @throws Exception if an error occurs while retrieving ancestor labs.
     */
    private Collection<RecordModel> getAncestorLabs(MaintenanceSivaModel maintenanceDetail) throws Exception {
        ancestorMan.loadAncestors(Collections.singletonList(maintenanceDetail), LabSivaModel.class);
        // ancestorMan.loadAncestors(Arrays.asList(maintenanceDetail), LabSivaModel.class);
        Collection<RecordModel> ancestors = ancestorMan.getKnownAncestors(maintenanceDetail, LabSivaModel.DATA_TYPE_NAME);

        // Handle Null Case for lab.
        if (ancestors == null || ancestors.isEmpty()) {
            logWarning("No ancestor labs found for Maintenance Record: " + maintenanceDetail.getDataRecordName());
            return Collections.emptyList();
        }
        return ancestors;
    }

    /**
     * Loads and returns all TechnicianSivaModel children for the given labs.
     * Uses utility methods to flatten and remove duplicates from the collection.
     * Uses removeNullvalues method to remove the null values that are present in the collection after flattening.
     *
     * @param labs List of LabSivaModel records whose technicians are to be found.
     * @return List of TechnicianSivaModel records.
     * @throws Exception if children cannot be loaded or retrieved.
     */
    private List<TechnicianSivaModel> getTechnicians(Collection<RecordModel> labs) throws Exception {
        relationshipMan.loadChildren(labs, TechnicianSivaModel.class);
        List<TechnicianSivaModel> flatList = CollectionUtils.flattenCollectionRemoveDuplicates(
                RecordModelUtil.getFromAll(labs, Children.ofType(TechnicianSivaModel.class)));
        CollectionUtils.removeNullValues(flatList);
        return flatList;
    }

    /**
     * Extracts technician names from the list of TechnicianSivaModel records.
     * If the list is empty or null, shows a warning popup to the user.
     *
     * @param technicians List of TechnicianSivaModel records.
     * @return List of technician names as strings, or an empty list if none found.
     * @throws Exception if an error occurs during extraction.
     */

    private List<Object> extractTechnicianNames(List<TechnicianSivaModel> technicians) {
        if (technicians == null || technicians.isEmpty()) {
            return Collections.emptyList();
        }
        return technicians.stream()
                .map(TechnicianSivaModel::getTechnicianName)
                .collect(Collectors.toList());
    }
    
}
