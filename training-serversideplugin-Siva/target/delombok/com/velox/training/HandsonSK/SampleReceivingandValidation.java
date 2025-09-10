package com.velox.training.HandsonSK;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import com.velox.api.datarecord.DataRecord;
import com.velox.api.eln.experimententry.ExperimentEntry;
import com.velox.api.eln.experimententry.ExperimentTableEntry;
import com.velox.api.plugin.PluginResult;
import com.velox.api.util.PopupType;
import com.velox.api.plugin.invocation.NotebookExperimentEntryToolbarPlugin;
import com.velox.api.plugin.invocation.context.NotebookExperimentEntryToolbarContext;
import com.velox.api.plugin.invocation.context.OnNotebookExperimentEntryToolbarContext;
import com.velox.api.user.User;
import com.velox.sapioutils.shared.utilities.StringUtil;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.api.eln.notebookexperiment.NotebookExperiment;
import com.velox.training.model.SampleModel;
import com.velox.training.constants.TrainingConstants;
import com.velox.training.HandsonSK.Enums.SampleStatus;
import com.velox.training.model.RequestModel;
import com.velox.training.model.Patient_SivaModel;
import com.velox.training.model.Physician_Details_SModel;

/**
 * SampleReceivingandValidation is a Sapio Exemplar plugin that provides a
 * toolbar button
 * for validating samples in an experiment entry. It checks each sample for
 * temperature,
 * collection time, and volume, and marks them as "Received" or "Under Review"
 * accordingly.
 * Validated samples are then moved to a separate table/entry for further
 * processing.
 * Invalid samples trigger a warning popup with reasons for review.
 * 
 * @author Siva Balan SK
 */

public class SampleReceivingandValidation extends ExemplarVeloxServerPlugin<NotebookExperimentEntryToolbarContext>
        implements NotebookExperimentEntryToolbarPlugin {

    private NotebookExperiment notebookExperiment;
    private ExperimentEntry experimentEntry;
    

    /**
     * Returns the first line of text for the toolbar button.
     * 
     * @return "Validate"
     */
    @Override
    public String getLine1Text() {
        return "Validate";
    }

    /**
     * Returns the second line of text for the toolbar button.
     * 
     * @return "Sample"
     */
    @Override
    public String getLine2Text() {
        return "Sample";
    }

    /**
     * Returns the icon for the toolbar button.
     * 
     * @return Byte array representing the icon image.
     */
    @Override
    public byte[] getIcon() {
        return getIcon("verified-check-svgrepo-com.png");
    }

    /**
     * Controls the visibility of the toolbar button.
     * The button is shown only if the experiment entry options contain the key
     * "Sample Validation Button".
     * 
     * @param context The context for the toolbar plugin.
     * @return true if the button should be visible, false otherwise.
     */
    @Override
    public boolean onExperimentEntryToolbar(OnNotebookExperimentEntryToolbarContext context) throws Throwable {
        // return true;

        this.notebookExperiment = context.getNotebookExperiment();
        this.experimentEntry = context.getExperimentEntry();
        

        return notebookExperiment.getEntryOptions(experimentEntry, user).containsKey(TrainingConstants.ENTRY_OPTION_ONE);
        // return
        // context.getNotebookExperiment().getEntryOptions(context.getExperimentEntry(),
        // context.getUser())
        // .containsKey("Sample Validation Button");
    }

    /**
     * Main logic for validating samples and moving validated samples to another
     * table.
     * - Checks each sample for temperature, collection time, and volume.
     * - Marks valid samples as "Received" and collects them for transfer.
     * - Marks invalid samples as "Under Review" and displays a warning popup with
     * reasons.
     * - Moves all validated samples to the "Validated_Sample_Entries" table/entry.
     * - Commits all changes to the database.
     *
     * @param context The toolbar context provided by Sapio.
     * @return PluginResult indicating success or failure.
     * @throws Throwable if any error occurs during execution.
     */
    @Override
    protected PluginResult run(NotebookExperimentEntryToolbarContext context) throws Throwable {
        // Retrieve all DataRecords for the current experiment entry
        logInfo("Running Sample Receiving and Validation Plugin");
        List<DataRecord> experimentEntryRecords = notebookExperiment
                .getDataRecordsForExperimentEntry(experimentEntry, user);

        // List<DataRecord> experimentEntryRecords = context.getNotebookExperiment()
        // .getDataRecordsForExperimentEntry(context.getExperimentEntry(),
        // context.getUser());

        // Convert DataRecords to SampleModel objects
        List<SampleModel> samples = instMan.addExistingRecordsOfType(experimentEntryRecords, SampleModel.class);

        // Add this check for empty samples and show error popup if none are present
        if (samples == null || samples.isEmpty()) {
            clientCallback.displayPopup(
                    "No Samples Found",
                    "No samples are present in this experiment entry. Please add samples before running validation.",
                    PopupType.Error);
            return new PluginResult(false);
        }

        // Lists to collect validated and invalid samples
        List<SampleModel> validatedSamples = new ArrayList<>();
        List<SampleModel> invalidSamples = new ArrayList<>();

        // Validate each sample
        for (SampleModel sample : samples) {

            // Extract relevant fields with null checks and Conditions that needs to be
            // fullfilled
            Integer temperature = sample.getVialTemperature() != null ? sample.getVialTemperature().intValue() : null;
            Double volume = sample.getVolume() != null ? sample.getVolume().doubleValue() : null;
            Long collectionTime = sample.getCollectionDate() != null ? sample.getCollectionDate().longValue() : null;
            Long receivedTime = sample.getReceivedDate();

            // double temperature = sample.getVialTemperature();
            // double volume = sample.getVolume();
            // long collectionTime = sample.getCollectionDate();
            // long receivedTime = sample.getReceivedDate();

            // Validation logic
            boolean isTempValid = temperature != null && temperature > TrainingConstants.MIN_VALID_TEMPERATURE;
            boolean isTimeValid = collectionTime != null && (receivedTime - collectionTime) < TrainingConstants.MAX_TIME_DIFFERENCE_MS;
            boolean isVolumeValid = volume != null && volume > TrainingConstants.MIN_VALID_VOLUME;

            if (isTempValid && isTimeValid && isVolumeValid) {
                // Mark sample as received and add to validated list
                sample.setReceivedBy(context.getUser().getFullName());
                sample.setReceivedDate(receivedTime);
                sample.setStatusSample(SampleStatus.RECEIVED.getStatus());
                validatedSamples.add(sample);
                logInfo("Sample is valid and marked as Received");

            } else {
                // Mark sample as under review and add to invalid list
                logError("SampleModel is invalid, Moving to Review");
                sample.setStatusSample(SampleStatus.UNDER_REVIEW.getStatus());
                invalidSamples.add(sample);

                // Collect reasons for invalidation
                java.util.List<String> reasons = new java.util.ArrayList<>();
                if (!isTempValid) {
                    if (temperature != null && temperature == TrainingConstants.MIN_VALID_TEMPERATURE) {
                        reasons.add("Temperature is exactly 8°C");
                    } else {
                        reasons.add("Temperature is less than 8°C");
                    }
                }
                if (!isTimeValid) {
                    reasons.add("Collection Time has Elapsed >=30 hours limit has been exceeded");
                }
                if (!isVolumeValid) {
                    reasons.add("Volume is less than or equal to 0");
                }

                // Show warning popup for invalid sample
                clientCallback.displayPopup(
                        "Sample Review",
                        "Sample moved to review for the following reasons:\n" +
                                StringUtil.getListWithBullets(reasons),
                        PopupType.Warning);

                logError("SampleModel is invalid, Moving to Review: " + String.join(", ", reasons));

            }
        }
        // Retrieve all experiment entries for the current user
        List<ExperimentEntry> entries = context.getNotebookExperiment()
                .getExperimentEntryList(context.getUser());
        if (entries == null || entries.isEmpty()) {
            clientCallback.displayError("There are no experiment entries available for validation.");
            return new PluginResult(false);
        }

        // Find the entry with the key "Validated_Sample_Entries"
        ExperimentEntry validatedSamplesEntry = entries.stream().filter(entry -> {
            try {
                return notebookExperiment.getEntryOptions(entry, user).containsKey(TrainingConstants.ENTRY_OPTION_TWO);
                // return context.getNotebookExperiment().getEntryOptions(entry,
                // context.getUser())
                // .containsKey("Validated_Sample_Entries");

            } catch (Exception e) {
                logError("Error checking entry options: " + e.getMessage());
                return false;
            }
        }).findFirst().orElse(null);

        if (validatedSamplesEntry == null) {
            clientCallback.displayError("No Validated Samples entry found in the experiment");
            return new PluginResult(false);
        }

        // Get the ExperimentTableEntry for the validated samples table
        ExperimentTableEntry validatedSamplesTableEntry = (ExperimentTableEntry) validatedSamplesEntry;

        // Convert validated SampleModels to DataRecords
        List<DataRecord> validatedDataRecords = validatedSamples.stream()
                .map(SampleModel::getDataRecord)
                .collect(Collectors.toList());

        // Add validated samples to the validated samples table/entry

        // context.getNotebookExperiment().addRecordsToTableEntry(
        // validatedSamplesTableEntry, validatedDataRecords, context.getUser());

        notebookExperiment.addRecordsToTableEntry(validatedSamplesTableEntry, validatedDataRecords, user);

        // Commit all changes to the database
        transMan.storeChanges();
        dataRecordManager.storeAndCommit("Committing Changes", null, user);

        return new PluginResult(true);
    }
}
