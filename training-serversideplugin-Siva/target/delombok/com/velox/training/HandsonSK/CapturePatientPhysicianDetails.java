package com.velox.training.HandsonSK;

import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.velox.api.datarecord.DataRecord;
import com.velox.api.datatype.TemporaryDataType;
import com.velox.api.datatype.fielddefinition.VeloxFieldDefinition;
import com.velox.api.eln.experimententry.ExperimentEntry;
import com.velox.api.eln.notebookexperiment.NotebookExperiment;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.invocation.NotebookExperimentEntryToolbarPlugin;
import com.velox.api.plugin.invocation.context.NotebookExperimentEntryToolbarContext;
import com.velox.api.plugin.invocation.context.OnNotebookExperimentEntryToolbarContext;
import com.velox.api.report.CustomReport;
import com.velox.api.report.CustomReportManager;
import com.velox.api.report.ReportField;
import com.velox.api.report.ReportTerm;
import com.velox.api.user.User;
import com.velox.sapio.commons.exemplar.recordmodel.util.RecordModelUtil;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Child;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Parent;
import com.velox.sapio.commons.recordmodels.gmp.SampleModel;
import com.velox.sapioutils.shared.managers.StorageUtilManager;
import com.velox.training.constants.TrainingConstants;
import com.velox.training.model.Patient_SivaModel;
import com.velox.training.model.Physician_Details_SModel;
import com.velox.sapio.commons.exemplar.definition.form.FormBuilder;
import com.velox.api.util.ServerException;
import com.velox.plugin.storage.utilities.StorageUtils;
import com.velox.sapioutils.shared.utilities.ListUtils;

/**
 * Plugin to capture and link Patient and Physician details to validated samples
 * using a table entry dialog.
 * 
 * This plugin displays a toolbar button in the Validated Samples table. When
 * triggered, it prompts the user
 * to enter Patient and Physician details for each validated sample using a
 * table entry dialog. For each sample,
 * it attempts to find existing Physician and Patient records matching the
 * entered details using a custom report.
 * If a match is found, it links the existing record; otherwise, it creates a
 * new record and links it.
 * 
 * The plugin ensures that all user input is processed and linked efficiently,
 * and provides user feedback
 * on completion or cancellation.
 * 
 * @author Siva Balan SK
 */
public class CapturePatientPhysicianDetails extends ExemplarVeloxServerPlugin<NotebookExperimentEntryToolbarContext>
                implements NotebookExperimentEntryToolbarPlugin {

        private NotebookExperiment notebookExperiment;
        private ExperimentEntry experimentEntry;
        private User user;

        /**
         * Returns the text for the first line of the toolbar button.
         * 
         * @return "Capture"
         */
        @Override
        public String getLine1Text() {
                return "Capture";
        }

        /**
         * Returns the text for the second line of the toolbar button
         * 
         * @return "Patient & Physician"
         */
        @Override
        public String getLine2Text() {
                return "Patient & Physician";
        }

        /**
         * Returns the icon for the toolbar button
         * 
         * @return byte array representing the icon image
         */
        @Override
        public byte[] getIcon() {
                return getIcon("hospital-svgrepo-com.png");
        }

        /**
         * Determines whether the toolbar button should be shown for the current
         * experiment entry.
         * The button is shown only if the experiment entry options contain the key
         * "Validated_Sample_Entries".
         * 
         * @param context The context for the toolbar plugin.
         * @return true if the button should be visible, false otherwise.
         * @throws Throwable if any error occurs during evaluation.
         */
        @Override
        public boolean onExperimentEntryToolbar(OnNotebookExperimentEntryToolbarContext context) throws Throwable {
                return notebookExperiment.getEntryOptions(experimentEntry, user)
                                .containsKey(TrainingConstants.ENTRY_OPTION_TWO);
                // return
                // context.getNotebookExperiment().getEntryOptions(context.getExperimentEntry(),
                // context.getUser())
                // .containsKey("Validated_Sample_Entries");
        }

        /**
         * Main logic for capturing and linking Patient and Physician details to
         * validated samples.
         * - Prompts the user for details using a table entry dialog.
         * - For each sample, looks up existing Physician and Patient records using a
         * custom report.
         * - Links existing records if found, otherwise creates and links new records.
         * - Commits all changes and provides user feedback.
         *
         * @param context The toolbar context provided by Sapio.
         * @return PluginResult indicating success or failure.
         * @throws Throwable if any error occurs during execution.
         */
        @Override
        protected PluginResult run(NotebookExperimentEntryToolbarContext context) throws Throwable {
                // Get the report manager instance
                CustomReportManager reportMngr = getInstance(CustomReportManager.class);

                // Retrieve validated sample DataRecords from the experiment entry
                List<DataRecord> validatedSamples = notebookExperiment
                                .getDataRecordsForExperimentEntry(experimentEntry, user);

                // If no samples are found, show an error and exit
                if (ListUtils.isBlank(validatedSamples)) {
                        clientCallback.displayError("No validated samples found in this entry.");
                        return new PluginResult(false);
                }

                // Convert DataRecords to SampleModel objects for easier handling
                List<SampleModel> samples = instMan.addExistingRecordsOfType(validatedSamples, SampleModel.class);

                // Preload all child records for performance (Physician and Patient)
                relationshipMan.loadChildren(samples, Physician_Details_SModel.class);
                relationshipMan.loadChildren(samples, Patient_SivaModel.class);

                // Prepare default values for the table dialog, pre-filling with existing child
                // data if present
                List<Map<String, Object>> defaultValueList = new ArrayList<>();
                for (SampleModel record : samples) {
                        Map<String, Object> row = new HashMap<>();
                        row.put(TrainingConstants.SAMPLEID, record.getSampleId());
                        row.put(TrainingConstants.SAMPLENAME, record.getOtherSampleId());

                        // Pre-fill Patient details if already linked
                        Patient_SivaModel patientRecorModel = record.get(Child.ofType(Patient_SivaModel.class));
                        if (patientRecorModel != null) {
                                row.put(TrainingConstants.PATIENT_NAME, patientRecorModel.getName());
                                row.put(TrainingConstants.PATIENT_AGE, patientRecorModel.getAge());
                                row.put(TrainingConstants.PATIENT_GENDER, patientRecorModel.getGender());
                        }

                        // Pre-fill Physician details if already linked
                        Physician_Details_SModel physicianRecordModel = record
                                        .get(Child.ofType(Physician_Details_SModel.class));
                        if (physicianRecordModel != null) {
                                row.put(TrainingConstants.PHYSICIAN_NAME, physicianRecordModel.getName());
                                row.put(TrainingConstants.EMPLOYEE_ID, physicianRecordModel.getEmployeeID());
                        }

                        defaultValueList.add(row);
                }

                displayInfo(defaultValueList.toString());

                // Show the table entry dialog to the user, pre-filled with existing data
                List<Map<String, Object>> tableDialogValues = clientCallback.showTableEntryDialog(
                                "Enter Patient and Physician Details",
                                "Please Enter the details for each sample below:",
                                getTemporaryDataType(),
                                defaultValueList);

                // If the user cancels or provides no input, show an error and exit
                if (ListUtils.isBlank(tableDialogValues)) {
                        clientCallback.displayError("User cancelled input. No details linked.");
                        return new PluginResult(false);
                }

                // Build a cache of all existing physicians to avoid duplicate records
                Map<String, Physician_Details_SModel> physicianCache = new HashMap<>();

                // Iterate over each sample and user input row to process and link records
                for (int i = 0; i < samples.size(); i++) {
                        SampleModel record = samples.get(i);
                        Map<String, Object> row = tableDialogValues.get(i);

                        // Physician Lookup
                        String physicianKey = row.get(TrainingConstants.PHYSICIAN_NAME).toString().trim() + "|"
                                        + row.get(TrainingConstants.EMPLOYEE_ID).toString().trim();
                        Physician_Details_SModel physician;

                        if (physicianCache.containsKey(physicianKey)) {
                                physician = physicianCache.get(physicianKey);
                        } else {
                                CustomReport physicianReport = getInstance(CustomReportManager.class)
                                                .addAllDataFields(Physician_Details_SModel.DATA_TYPE_NAME,
                                                                new CustomReport());

                                physicianReport.addTerm(
                                                ReportField.builder()
                                                                .dataTypeName(Physician_Details_SModel.DATA_TYPE_NAME)
                                                                .dataFieldName(Physician_Details_SModel.NAME)
                                                                .build(),
                                                ReportTerm.EQUAL_TO_OPERATOR,
                                                row.get(TrainingConstants.PHYSICIAN_NAME).toString());

                                physicianReport.addTerm(
                                                ReportField.builder()
                                                                .dataTypeName(Physician_Details_SModel.DATA_TYPE_NAME)
                                                                .dataFieldName(Physician_Details_SModel.EMPLOYEE_ID)
                                                                .build(),
                                                ReportTerm.EQUAL_TO_OPERATOR,
                                                row.get(TrainingConstants.EMPLOYEE_ID).toString());

                                List<Physician_Details_SModel> matchedPhysicians = instMan.addExistingRecordsOfType(
                                                reportMngr.runCustomReportForRecords(physicianReport,
                                                                context.getUser()),
                                                Physician_Details_SModel.class);

                                if (!matchedPhysicians.isEmpty()) {
                                        physician = matchedPhysicians.get(0);
                                } else {
                                        physician = instMan.addNewRecord(Physician_Details_SModel.class);
                                        physician.setField(Physician_Details_SModel.NAME,
                                                        row.get(TrainingConstants.PHYSICIAN_NAME));
                                        physician.setField(Physician_Details_SModel.EMPLOYEE_ID,
                                                        row.get(TrainingConstants.EMPLOYEE_ID));
                                        // RecordModelUtil.setValue(null, Physician_Details_SModel.NAME,
                                        // row.get(TrainingConstants.PHYSICIAN_NAME));
                                        // RecordModelUtil.setValue(null, Physician_Details_SModel.EMPLOYEE_ID,
                                        // row.get(TrainingConstants.EMPLOYEE_ID));
                                }

                                physicianCache.put(physicianKey, physician);
                        }

                        physician.add(Parent.ref(record));

                        // Patient Lookup
                        CustomReport patientReport = reportMngr.addAllDataFields(Patient_SivaModel.DATA_TYPE_NAME,
                                        new CustomReport());
                        patientReport.addTerm(
                                        ReportField.builder()
                                                        .dataTypeName(Patient_SivaModel.DATA_TYPE_NAME)
                                                        .dataFieldName(Patient_SivaModel.NAME)
                                                        .build(),
                                        ReportTerm.EQUAL_TO_OPERATOR,
                                        row.get(TrainingConstants.PATIENT_NAME).toString());

                        patientReport.addTerm(
                                        ReportField.builder()
                                                        .dataTypeName(Patient_SivaModel.DATA_TYPE_NAME)
                                                        .dataFieldName(Patient_SivaModel.AGE)
                                                        .build(),
                                        ReportTerm.EQUAL_TO_OPERATOR,
                                        row.get(TrainingConstants.PATIENT_AGE).toString());

                        patientReport.addTerm(
                                        ReportField.builder()
                                                        .dataTypeName(Patient_SivaModel.DATA_TYPE_NAME)
                                                        .dataFieldName(Patient_SivaModel.GENDER)
                                                        .build(),
                                        ReportTerm.EQUAL_TO_OPERATOR,
                                        row.get(TrainingConstants.PATIENT_GENDER).toString());

                        List<Patient_SivaModel> matchedPatients = instMan.addExistingRecordsOfType(
                                        reportMngr.runCustomReportForRecords(patientReport, context.getUser()),
                                        Patient_SivaModel.class);

                        Patient_SivaModel patient;
                        if (!matchedPatients.isEmpty()) {
                                patient = matchedPatients.get(0);
                        } else {
                                patient = instMan.addNewRecord(Patient_SivaModel.class);
                                patient.setField(Patient_SivaModel.NAME,
                                                row.get(TrainingConstants.PATIENT_NAME).toString());
                                patient.setField(Patient_SivaModel.AGE,
                                                Integer.parseInt(row.get(TrainingConstants.PATIENT_AGE).toString()));
                                patient.setField(Patient_SivaModel.GENDER,
                                                row.get(TrainingConstants.PATIENT_GENDER).toString());
                                // RecordModelUtil.setValue(null, Patient_SivaModel.NAME,
                                // row.get(TrainingConstants.PATIENT_NAME));
                                // RecordModelUtil.setValue(null, Patient_SivaModel.AGE,
                                // row.get(TrainingConstants.PATIENT_AGE));
                                // RecordModelUtil.setValue(null, Patient_SivaModel.GENDER,
                                // row.get(TrainingConstants.PATIENT_GENDER));
                        }

                        patient.add(Parent.ref(record));
                }
                // Store and commit all changes to the database
                transMan.storeChanges();
                dataRecordManager.storeAndCommit("Linked Patient and Physician to validated samples", null, user);

                // Displaying success
                clientCallback.displayInfo("Patient and Physician details successfully linked to validated samples.");
                return new PluginResult(true);
        }

        /**
         * Builds a temporary data type definition for the table entry dialog.
         * The data type includes fields for Sample ID, Sample Name, Physician Name,
         * Physician Employee ID,
         * Patient Name, Patient Age, and Patient Gender.
         *
         * @return TemporaryDataType for the dialog.
         * @throws RemoteException if a remote error occurs.
         * @throws ServerException if a server error occurs.
         */
        private TemporaryDataType getTemporaryDataType() throws RemoteException, ServerException {
                FormBuilder formBuilder = new FormBuilder();
                formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
                                .dataFieldName("Sample ID").displayName("Sample ID").editable(false).visible(true)
                                .build());
                formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
                                .dataFieldName("Sample Name").displayName("Sample Name").editable(false).visible(true)
                                .build());
                formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
                                .dataFieldName("Physician_Name").displayName("Physician Name").editable(true)
                                .required(true).visible(true).build());
                formBuilder.addField(VeloxFieldDefinition.integerFieldBuilder()
                                .dataFieldName("EmployeeID").displayName("EmployeeID").editable(true).required(true)
                                .visible(true).build());
                formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
                                .dataFieldName("Name").displayName("Name").editable(true).required(true).visible(true)
                                .build());
                formBuilder.addField(VeloxFieldDefinition.integerFieldBuilder()
                                .dataFieldName("Age").displayName("Age").editable(true).required(true).visible(true)
                                .build());
                formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
                                .dataFieldName("Gender").displayName("Gender (M/F/O)").editable(true).required(true)
                                .visible(true).build());

                return formBuilder.completeForm("Capture Patient & Physician Details").getTemporaryDataType();

        }
}
