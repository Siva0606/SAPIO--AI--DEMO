// package com.velox.training.HandsonSK;

// import java.rmi.RemoteException;
// import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;

// import com.velox.api.datarecord.DataRecord;
// import com.velox.api.datatype.TemporaryDataType;
// import com.velox.api.datatype.fielddefinition.VeloxFieldDefinition;
// import com.velox.api.plugin.PluginResult;
// import com.velox.api.plugin.invocation.NotebookExperimentEntryToolbarPlugin;
// import com.velox.api.plugin.invocation.context.NotebookExperimentEntryToolbarContext;
// import com.velox.api.plugin.invocation.context.OnNotebookExperimentEntryToolbarContext;
// import com.velox.api.report.CustomReport;
// import com.velox.api.report.CustomReportManager;
// import com.velox.api.report.ReportField;
// import com.velox.api.report.ReportTerm;
// import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
// import com.velox.sapio.commons.exemplar.recordmodel.relationship.Child;
// import com.velox.sapio.commons.exemplar.recordmodel.relationship.Parent;
// import com.velox.sapio.commons.exemplar.recordmodel.relationship.Parents;
// import com.velox.sapio.commons.recordmodels.gmp.SampleModel;
// import com.velox.training.model.Patient_SivaModel;
// import com.velox.training.model.Physician_Details_SModel;
// import com.velox.sapio.commons.exemplar.definition.form.FormBuilder;
// import com.velox.api.util.ServerException;

// /**
//  * Plugin to capture and link Patient and Physician details to validated samples
//  * using a table entry dialog.
//  * 
//  * This plugin displays a toolbar button in the Validated Samples table. When
//  * triggered, it prompts the user
//  * to enter Patient and Physician details for each validated sample using a
//  * table entry dialog. For each sample,
//  * it attempts to find existing Physician and Patient records matching the
//  * entered details using a custom report.
//  * If a match is found, it links the existing record; otherwise, it creates a
//  * new record and links it.
//  * 
//  * The plugin ensures that all user input is processed and linked efficiently,
//  * and provides user feedback
//  * on completion or cancellation.
//  */
// public class CapturePatientPhysicianDetails extends ExemplarVeloxServerPlugin<NotebookExperimentEntryToolbarContext>
//                 implements NotebookExperimentEntryToolbarPlugin {

//         /**
//          * Returns the first line of text for the toolbar button.
//          * 
//          * @return "Capture"
//          */
//         @Override
//         public String getLine1Text() {
//                 return "Capture";
//         }

//         /**
//          * Returns the second line of text for the toolbar button.
//          * 
//          * @return "Patient & Physician"
//          */
//         @Override
//         public String getLine2Text() {
//                 return "Patient & Physician";
//         }

//         /**
//          * Returns the icon for the toolbar button.
//          * 
//          * @return Byte array representing the icon image.
//          */
//         @Override
//         public byte[] getIcon() {
//                 return getIcon("hospital-svgrepo-com.png");
//         }

//         /**
//          * Main logic for capturing and linking Patient and Physician details to
//          * validated samples.
//          * - Prompts the user for details using a table entry dialog.
//          * - For each sample, looks up existing Physician and Patient records using a
//          * custom report.
//          * - Links existing records if found, otherwise creates and links new records.
//          * - Commits all changes and provides user feedback.
//          *
//          * @param context The toolbar context provided by Sapio.
//          * @return PluginResult indicating success or failure.
//          * @throws Throwable if any error occurs during execution.
//          */
//         @Override
//         public boolean onExperimentEntryToolbar(OnNotebookExperimentEntryToolbarContext context) throws Throwable {
//                 // Show this plugin only in the Validated Samples table
//                 return context.getNotebookExperiment().getEntryOptions(context.getExperimentEntry(), context.getUser())
//                                 .containsKey("Validated_Sample_Entries");
//         }

//         @Override
//         protected PluginResult run(NotebookExperimentEntryToolbarContext context) throws Throwable {
//                 CustomReportManager reportMngr = getInstance(CustomReportManager.class);
//                 List<DataRecord> validatedSamples = context.getNotebookExperiment()
//                                 .getDataRecordsForExperimentEntry(context.getExperimentEntry(), context.getUser());

//                 if (validatedSamples == null || validatedSamples.isEmpty()) {
//                         clientCallback.displayError("No validated samples found in this entry.");
//                         return new PluginResult(false);
//                 }

//                 List<SampleModel> samples = instMan.addExistingRecordsOfType(validatedSamples, SampleModel.class);

//                 // Preload all parent for performance
//                 relationshipMan.loadChildren(samples, Physician_Details_SModel.class);
//                 // ancestorMan.loadAncestors(samples, Physician_Details_SModel.class);
//                 relationshipMan.loadChildren(samples, Patient_SivaModel.class);

//                 // Prepare Default Values for each sample
//                 List<Map<String, Object>> defaultValueList = new ArrayList<>();
//                 for (SampleModel record : samples) {
//                         Map<String, Object> row = new HashMap<>();
//                         row.put("Sample ID", record.getSampleId());
//                         row.put("Sample Name", record.getOtherSampleId());

//                         Patient_SivaModel patientRecorModel = record.get(Child.ofType(Patient_SivaModel.class));
//                         if (patientRecorModel != null) {
//                                 row.put("Name", patientRecorModel.getName());
//                                 row.put("Age", patientRecorModel.getAge());
//                                 row.put("Gender", patientRecorModel.getGender());

//                         }
//                         Physician_Details_SModel physicianRecordModel = record
//                                         .get(Child.ofType(Physician_Details_SModel.class));
//                         if (physicianRecordModel != null) {
//                                 row.put("Physician_Name", physicianRecordModel.getName());
//                                 row.put("EmployeeID", physicianRecordModel.getEmployeeID());
//                         }
//                         defaultValueList.add(row);
//                 }
//                 displayInfo(defaultValueList.toString());
//                 // Show Table Entry DialogBox
//                 List<Map<String, Object>> tableDialogValues = clientCallback.showTableEntryDialog(
//                                 "Enter Patient and Physician Details",
//                                 "Please Enter the details for each sample below:",
//                                 getTemporaryDataType(),
//                                 defaultValueList);

//                 if (tableDialogValues == null || tableDialogValues.isEmpty()) {
//                         clientCallback.displayError("User cancelled input. No details linked.");
//                         return new PluginResult(false);
//                 }

//                 Map<String, Physician_Details_SModel> physicianMap = new HashMap<>();
//                 for (int i = 0; i < samples.size(); i++) {
//                         SampleModel record = samples.get(i);
//                         Map<String, Object> row = tableDialogValues.get(i);

//                         // Physician Data Lookup using Custom Report Manager
//                         CustomReport physicianReport = getInstance(CustomReportManager.class)
//                                         .addAllDataFields(Physician_Details_SModel.DATA_TYPE_NAME, new CustomReport());

//                         physicianReport.addTerm(
//                                         ReportField.builder()
//                                                         .dataTypeName(Physician_Details_SModel.DATA_TYPE_NAME)
//                                                         .dataFieldName(Physician_Details_SModel.NAME)
//                                                         .build(),
//                                         ReportTerm.EQUAL_TO_OPERATOR,
//                                         row.get("Physician_Name").toString());
//                         physicianReport.addTerm(
//                                         ReportField.builder()
//                                                         .dataTypeName(Physician_Details_SModel.DATA_TYPE_NAME)
//                                                         .dataFieldName(Physician_Details_SModel.EMPLOYEE_ID)
//                                                         .build(),
//                                         ReportTerm.EQUAL_TO_OPERATOR,
//                                         row.get("EmployeeID").toString());

//                         List<Physician_Details_SModel> matchedPhysicians = instMan.addExistingRecordsOfType(
//                                         reportMngr.runCustomReportForRecords(physicianReport, context.getUser()),
//                                         Physician_Details_SModel.class);

//                         Physician_Details_SModel physician;
//                         if (!matchedPhysicians.isEmpty()) {
//                                 physician = matchedPhysicians.get(0);
//                                 physician.add(Parent.ref((record)));
//                         } else {
//                                 physician = instMan.addNewRecord(Physician_Details_SModel.class);
//                                 physician.setField(Physician_Details_SModel.NAME, row.get("Physician_Name"));
//                                 physician.setField(Physician_Details_SModel.EMPLOYEE_ID, row.get("EmployeeID"));
//                                 physician.add(Parent.ref((record)));
//                         }

//                         // Patient Data Lookup using Custom Report Manager
//                         CustomReport patientReport = reportMngr.addAllDataFields(Patient_SivaModel.DATA_TYPE_NAME,
//                                         new CustomReport());
//                         patientReport.addTerm(
//                                         ReportField.builder()
//                                                         .dataTypeName(Patient_SivaModel.DATA_TYPE_NAME)
//                                                         .dataFieldName(Patient_SivaModel.NAME)
//                                                         .build(),
//                                         ReportTerm.EQUAL_TO_OPERATOR,
//                                         row.get("Name").toString());

//                         patientReport.addTerm(
//                                         ReportField.builder()
//                                                         .dataTypeName(Patient_SivaModel.DATA_TYPE_NAME)
//                                                         .dataFieldName(Patient_SivaModel.AGE)
//                                                         .build(),
//                                         ReportTerm.EQUAL_TO_OPERATOR,
//                                         row.get("Age").toString());

//                         patientReport.addTerm(
//                                         ReportField.builder()
//                                                         .dataTypeName(Patient_SivaModel.DATA_TYPE_NAME)
//                                                         .dataFieldName(Patient_SivaModel.GENDER)
//                                                         .build(),
//                                         ReportTerm.EQUAL_TO_OPERATOR,
//                                         row.get("Gender").toString());

//                         List<Patient_SivaModel> matchedPatients = instMan.addExistingRecordsOfType(
//                                         reportMngr.runCustomReportForRecords(patientReport, context.getUser()),
//                                         Patient_SivaModel.class);

//                         Patient_SivaModel patient;
//                         if (!matchedPatients.isEmpty()) {
//                                 patient = matchedPatients.get(0);
//                                 patient.add(Parent.ref((record)));
//                         } else {
//                                 patient = instMan.addNewRecord(Patient_SivaModel.class);
//                                 patient.setField(getLine1Text(), tableDialogValues);
//                                 patient.setField(Patient_SivaModel.NAME, row.get("Name").toString());
//                                 patient.setField(Patient_SivaModel.AGE, Integer.parseInt(row.get("Age").toString()));
//                                 patient.setField(Patient_SivaModel.GENDER, row.get("Gender").toString());
//                                 patient.add(Parent.ref((record)));
//                         }
//                 }

//                 transMan.storeChanges();
//                 dataRecordManager.storeAndCommit("Linked Patient and Physician to validated samples", null, user);

//                 clientCallback.displayInfo("Patient and Physician details successfully linked to validated samples.");
//                 return new PluginResult(true);
//         }

//         private TemporaryDataType getTemporaryDataType() throws RemoteException, ServerException {
//                 FormBuilder formBuilder = new FormBuilder();
//                 formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
//                                 .dataFieldName("Sample ID").displayName("Sample ID").editable(false).visible(true)
//                                 .build());
//                 formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
//                                 .dataFieldName("Sample Name").displayName("Sample Name").editable(false).visible(true)
//                                 .build());
//                 formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
//                                 .dataFieldName("Physician_Name").displayName("Physician Name").editable(true)
//                                 .required(true).visible(true).build());
//                 formBuilder.addField(VeloxFieldDefinition.integerFieldBuilder()
//                                 .dataFieldName("EmployeeID").displayName("EmployeeID")
//                                 .editable(true).required(true).visible(true).build());
//                 formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
//                                 .dataFieldName("Name").displayName("Name").editable(true).required(true)
//                                 .visible(true).build());
//                 formBuilder.addField(VeloxFieldDefinition.integerFieldBuilder()
//                                 .dataFieldName("Age").displayName("Age").editable(true).required(true)
//                                 .visible(true).build());
//                 formBuilder.addField(VeloxFieldDefinition.stringFieldBuilder()
//                                 .dataFieldName("Gender").displayName("Gender (M/F/O)").editable(true)
//                                 .required(true).visible(true).build());

//                 return formBuilder.completeForm("Capture Patient & Physician Details").getTemporaryDataType();
//         }
// }