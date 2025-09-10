package com.velox.training.HandsonSK;

import java.util.List;

import com.velox.api.datarecord.DataRecord;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.invocation.ActionMenuPlugin;
import com.velox.api.plugin.invocation.context.ActionMenuContext;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.training.model.SampleModel;
import com.velox.training.model.RequestModel;
import com.velox.complexdataloader.main.ComplexDataLoader;
import com.velox.sapioutils.server.ServerManagerContext;
import com.velox.sapioutils.shared.utilities.DataRecordMapPair;

/**
 * File Upload Action Menu
 * FileuploadActionMenu is an Action Menu plugin for uploading sample and
 * request data files.
 * It leverages Sapio's ComplexDataLoader to handle file selection and parsing,
 * then auto-populates
 * certain fields (like ReceivedBy and ReceivedDate) for Sample records. The
 * plugin is accessible
 * from the "SivaSK Section" menu in the UI.
 * 
 * @author Siva Balan SK
 */
public class FileuploadActionMenu extends ExemplarVeloxServerPlugin<ActionMenuContext> implements ActionMenuPlugin {

    private static final String REQUEST_DATA_TYPE_NAME = RequestModel.DATA_TYPE_NAME;
    private static final String SAMPLE_DATA_TYPE_NAME = SampleModel.DATA_TYPE_NAME;

    /**
     * Returns the first line of text for the action menu button.
     * 
     * @return "Sample Upload"
     */
    @Override
    public String getLine1Text() {
        return "Sample Upload";
    }

    /**
     * Returns the second line of text for the action menu button.
     * 
     * @return "Siva"
     */
    @Override
    public String getLine2Text() {
        return "Siva";
    }

    /**
     * Specifies the section path in the action menu where this plugin will appear.
     * 
     * @return A list containing the section name.
     */
    @Override
    public List<String> getSectionNamePath() {
        return java.util.Arrays.asList("SivaSK Section");
    }

    /**
     * Returns the icon for the action menu button.
     * 
     * @return A byte array representing the icon image.
     */
    @Override
    public byte[] getIcon() {
        return getIcon("uploadfile2-f-svgrepo-com.png");
    }

    /**
     * Main logic for the file upload action menu.
     * Invokes Sapio's ComplexDataLoader to prompt the user for a file, loads the
     * data,
     * and auto-populates fields for Sample records. Commits all changes to the
     * database.
     *
     * @param context The ActionMenuContext provided by Sapio.
     * @return PluginResult indicating success or failure.
     * @throws Throwable if any error occurs during execution.
     */
    @Override
    protected PluginResult run(ActionMenuContext context) throws Throwable {
        logInfo("Running File Upload Action Menu");

        // Using Sapio's ComplexDataLoader to handle file dialog, alerts, and display
        ComplexDataLoader loader = new ComplexDataLoader(ServerManagerContext.from(exemplarContext));
        List<DataRecordMapPair> result = loader.run("ComplexDataLoader_SivaSK");

        // Using loadedDataRecords to get the list of DataRecords
        List<DataRecord> loadedDataRecords = DataRecordMapPair.getDataRecordList(result);

        // Set auto-populated fields for each record
        String currentUser = context.getUser().getFullName();

        // List to collect all RequestModel objects created from the uploaded file
        List<RequestModel> requestModels = new java.util.ArrayList<>();

        for (DataRecord record : loadedDataRecords) {
            String typeName = record.getDataTypeName();
            if (SampleModel.DATA_TYPE_NAME.equals(typeName)) {
                SampleModel sample = instMan.addExistingRecordOfType(record, SampleModel.class);
                sample.setReceivedBy(currentUser);
                sample.setReceivedDate(System.currentTimeMillis());
                // sample.setCollectionDate(System.currentTimeMillis());
                // sample.setProcessId(context.getProcessId());
            } else if (RequestModel.DATA_TYPE_NAME.equals(typeName)) {
                RequestModel request = instMan.addExistingRecordOfType(record, RequestModel.class);
                requestModels.add(request);
            }
        }
        // Storing the Changes
        transMan.storeChanges();
        dataRecordManager.storeAndCommit("Samples from the file have been loaded successfully.", null,
                context.getUser());

        logInfo("Loaded " + loadedDataRecords.size() + " data records.");

        return new PluginResult(true);
    }
}
