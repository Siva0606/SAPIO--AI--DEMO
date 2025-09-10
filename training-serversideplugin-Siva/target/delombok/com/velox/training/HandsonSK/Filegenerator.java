package com.velox.training.HandsonSK;

import java.util.List;
import com.velox.api.datarecord.DataRecord;
import com.velox.api.eln.experimententry.ExperimentEntry;
import com.velox.api.eln.notebookexperiment.NotebookExperiment;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.invocation.NotebookExperimentEntryToolbarPlugin;
import com.velox.api.plugin.invocation.context.NotebookExperimentEntryToolbarContext;
import com.velox.api.plugin.invocation.context.OnNotebookExperimentEntryToolbarContext;
import com.velox.api.user.User;
import com.velox.api.util.PopupType;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.sapioutils.shared.utilities.ListUtils;
import com.velox.training.constants.TrainingConstants;

/**
 * Filegenerator plugin for generating a CSV instrument input file from sample
 * records.
 *
 * This plugin adds a toolbar button to the experiment entry. When triggered, it
 * collects
 * sample records for the current experiment entry and generates a CSV file with
 * the headers:
 * Sample Name, Sample ID, Plate ID, RowPosition, ColumnPosition. The file is
 * then offered
 * to the user for download.
 * 
 * @author Siva Balan SK
 *
 */
public class Filegenerator extends ExemplarVeloxServerPlugin<NotebookExperimentEntryToolbarContext>
        implements NotebookExperimentEntryToolbarPlugin {

    /**
     * Returns the first line of text for the toolbar button.
     * 
     * @return "Generate File"
     */
    @Override
    public String getLine1Text() {
        return "Generate File";
    }

    /**
     * Returns the second line of text for the toolbar button.
     * 
     * @return "Siva"
     */
    @Override
    public String getLine2Text() {
        return "Siva";
    }

    /**
     * Returns the icon for the toolbar button.
     * 
     * @return Byte array representing the icon image.
     */
    @Override
    public byte[] getIcon() {
        return getIcon("printer-svgrepo-com.png");
    }

    /**
     * Determines whether the toolbar button should be shown for the current
     * experiment entry.
     * Sets the class-level notebookExperiment and experimentEntry variables for
     * later use.
     * 
     * @param context The context for the toolbar plugin.
     * @return true if the button should be visible, false otherwise.
     * @throws Throwable if any error occurs during evaluation.
     */
    @Override
    public boolean onExperimentEntryToolbar(OnNotebookExperimentEntryToolbarContext context) throws Throwable {
        return context.getNotebookExperiment().getEntryOptions(context.getExperimentEntry(), context.getUser())
                .containsKey(TrainingConstants.ENTRY_OPTION_THREE);
    }

    /**
     * Main logic for generating and offering the instrument input CSV file.
     * - Retrieves sample records for the experiment entry.
     * - Builds a CSV string with the required headers and sample values.
     * - Offers the file to the user for download.
     * - Displays a success or error message.
     *
     * @param context The toolbar context provided by Sapio.
     * @return PluginResult indicating success or failure.
     * @throws Throwable if any error occurs during execution.
     */
    @Override
    protected PluginResult run(NotebookExperimentEntryToolbarContext context) throws Throwable {

        // Get the current user from the context
        User user = context.getUser();

        NotebookExperiment notebookExperiment = context.getNotebookExperiment();
        ExperimentEntry experimentEntry = context.getExperimentEntry();

        // Retrieve sample records for the current experiment entry
        List<DataRecord> sampleRecords = notebookExperiment
                .getDataRecordsForExperimentEntry(experimentEntry, user);

        // Log the number of sample records retrieved
        // if (sampleRecords == null || sampleRecords.isEmpty()) {
        if (ListUtils.isBlank(sampleRecords)) {
            clientCallback.displayError("No sample records found for the entry.");
            logInfo("No sample records found for the entry.");
            return new PluginResult();
        }
        // Log the total number of sample records retrieved
        logInfo("Total sample records retrieved: " + sampleRecords.size());
        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append("Sample Name,Sample ID,Plate ID(Storage Location Barcode),RowPosition,ColumnPosition\n");

        for (DataRecord sampleRecord : sampleRecords) {

            // Get QC Status value
            String qcStatus = sampleRecord.getStringVal("QCSTATUS", user);
            logInfo("Record ID: " + sampleRecord.getRecordId() + " | QC Status: " + qcStatus);

            // Only include samples with QC Status "In progress"
            if (qcStatus == null || !qcStatus.equalsIgnoreCase("QC IN PROGRESS")) {
                logInfo("Skipping record with ID: " + sampleRecord.getRecordId() + " due to QC Status: " + qcStatus);
                continue;
            }

            // Extract required fields from the sample record
            // Using getStringVal to retrieve values from the sample record
            String sampleName = sampleRecord.getStringVal("OtherSampleId", user);
            String sampleId = sampleRecord.getStringVal("SampleId", user);
            String plateId = sampleRecord.getStringVal("StorageLocationBarcode", user);
            String rowPosition = sampleRecord.getStringVal("RowPosition", user);
            String columnPosition = sampleRecord.getStringVal("ColPosition", user);

            // Log the sample details
            logInfo(String.format("SampleName: %s | SampleId: %s | PlateId: %s | Row: %s | Column: %s",
                    sampleName, sampleId, plateId, rowPosition, columnPosition));

            csvBuilder.append(
                    String.format("%s,%s,%s,%s,%s%n", sampleName, sampleId, plateId, rowPosition, columnPosition));
        }

        // Convert to bytes
        byte[] csvBytes = csvBuilder.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);

        // Prompt user to download the file
        clientCallback.writeBytes(csvBytes, "Instrument_Input.csv");
        clientCallback.displayPopup("Instrument input file generated successfully.", null, PopupType.Success);
        return new PluginResult(true);
    }

}
