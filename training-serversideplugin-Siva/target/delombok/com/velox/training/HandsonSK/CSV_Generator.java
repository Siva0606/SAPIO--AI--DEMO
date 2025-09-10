// This is a sepatae code to get thr erecord id from entry options and then get
// the plate id and then generate the CSV file

// package com.velox.training.HandsonSK;

// import java.rmi.RemoteException;
// import java.util.*;
// import com.velox.api.datarecord.DataRecord;
// import com.velox.api.eln.experimententry.ExperimentEntry;
// import com.velox.api.eln.notebookexperiment.NotebookExperiment;
// import com.velox.api.plugin.PluginResult;
// import com.velox.api.plugin.invocation.NotebookExperimentEntryToolbarPlugin;
// import
// com.velox.api.plugin.invocation.context.NotebookExperimentEntryToolbarContext;
// import
// com.velox.api.plugin.invocation.context.OnNotebookExperimentEntryToolbarContext;
// import com.velox.api.user.User;
// import com.velox.api.util.ServerException;
// import
// com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
// import com.velox.training.constants.TrainingConstants;
// import com.velox.training.model.SampleModel;

// public class CSV_Generator extends
// ExemplarVeloxServerPlugin<NotebookExperimentEntryToolbarContext>
// implements NotebookExperimentEntryToolbarPlugin {

// private NotebookExperiment notebookExperiment;
// private ExperimentEntry experimentEntry;

// @Override
// public String getLine1Text() {
// return "Generate File";
// }

// @Override
// public String getLine2Text() {
// return "Siva";
// }

// @Override
// public byte[] getIcon() {
// return getIcon("printer-svgrepo-com.png");
// }

// @Override
// public boolean
// onExperimentEntryToolbar(OnNotebookExperimentEntryToolbarContext context)
// throws Throwable {
// this.notebookExperiment = context.getNotebookExperiment();
// this.experimentEntry = context.getExperimentEntry();

// return notebookExperiment.getEntryOptions(experimentEntry, context.getUser())
// .containsKey(TrainingConstants.ENTRY_OPTION_THREE);
// }

// @Override
// protected PluginResult run(NotebookExperimentEntryToolbarContext context)
// throws Throwable {
// User user = context.getUser();

// // Step 1: Print Plate IDs from entry options
// getPlateIdsUsingFieldMap(context, user);

// // Step 2: Get the plate entry using the defined entry option
// ExperimentEntry plateEntry = getPlateEntry(context, user);
// if (plateEntry == null) {
// context.getClientCallback().displayError("No plate entry found with the
// specified entry option.");
// return new PluginResult();
// }

// // Step 3: Get sample records from the plate entry
// List<DataRecord> sampleRecords =
// notebookExperiment.getDataRecordsForExperimentEntry(plateEntry, user);
// if (sampleRecords == null || sampleRecords.isEmpty()) {
// context.getClientCallback().displayError("No sample records found for the
// plate entry.");
// return new PluginResult();
// }

// // Step 4: Build CSV
// StringBuilder csvBuilder = new StringBuilder();
// csvBuilder.append("Sample Name,Sample ID,Plate
// ID,RowPosition,ColumnPosition\n");

// for (DataRecord sampleRecord : sampleRecords) {
// String qcStatus = sampleRecord.getStringVal("QC Status", user);
// if (!"QC IN PROGRESS".equalsIgnoreCase(qcStatus)) {
// continue;
// }

// String sampleName = sampleRecord.getStringVal(TrainingConstants.SAMPLENAME,
// user);
// String sampleId = sampleRecord.getStringVal(TrainingConstants.SAMPLEID,
// user);
// String plateId = sampleRecord.getStringVal(SampleModel.PLATE_ID, user);
// String rowPosition = sampleRecord.getStringVal(SampleModel.ROW_POSITION,
// user);
// String columnPosition = sampleRecord.getStringVal(SampleModel.COL_POSITION,
// user);

// csvBuilder.append(
// String.format("%s,%s,%s,%s,%s%n", sampleName, sampleId, plateId, rowPosition,
// columnPosition));
// }

// byte[] csvBytes =
// csvBuilder.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
// context.getClientCallback().writeBytes(csvBytes, "Instrument_Input.csv");
// context.getClientCallback().displayInfo("Instrument input file generated
// successfully.");
// return new PluginResult(true);
// }

// /**
// * Finds the plate entry using a specific entry option key.
// */
// private ExperimentEntry getPlateEntry(NotebookExperimentEntryToolbarContext
// context, User user) throws Throwable {
// List<ExperimentEntry> entries =
// context.getNotebookExperiment().getExperimentEntryList(user);
// for (ExperimentEntry entry : entries) {
// Map<String, String> entryOptions =
// context.getNotebookExperiment().getEntryOptions(entry, user);
// if (entryOptions.containsKey(TrainingConstants.PLATE_ENTRY_OPTION)) {
// return entry;
// }
// }
// return null;
// }

// /**
// * Extracts record IDs from entry options and prints their corresponding Plate
// * IDs.
// *
// * @throws Throwable
// */
// private void getPlateIdsUsingFieldMap(NotebookExperimentEntryToolbarContext
// context, User user)
// throws Throwable {
// List<Map<String, Object>> recordIdMaps = new ArrayList<>();

// List<ExperimentEntry> entries =
// context.getNotebookExperiment().getExperimentEntryList(user);
// for (ExperimentEntry entry : entries) {
// Map<String, String> entryOptions =
// context.getNotebookExperiment().getEntryOptions(entry, user);

// for (Map.Entry<String, String> option : entryOptions.entrySet()) {
// String key = option.getKey();
// String value = option.getValue();

// if (key.toLowerCase().contains("recordid") || value.matches("\\d+")) {
// try {
// long recordId = Long.parseLong(value.trim());
// Map<String, Object> map = new HashMap<>();
// map.put("RecordId", recordId);
// recordIdMaps.add(map);
// } catch (NumberFormatException e) {
// logInfo("Invalid record ID format: " + value);
// }
// }
// }
// }

// List<DataRecord> records = getSelectedRecordsFromFieldMaps(recordIdMaps,
// user);
// for (DataRecord record : records) {
// String plateId = record.getStringVal(SampleModel.PLATE_ID, user);
// logInfo("Record ID: " + record.getRecordId() + " → Plate ID: " + plateId);
// }
// }

// /**
// * Uses DataRecordManager to fetch DataRecords by RecordId from a list of
// maps.
// */
// protected List<DataRecord> getSelectedRecordsFromFieldMaps(List<Map<String,
// Object>> selectedFieldMapList,
// User user)
// throws Throwable {
// List<Object> recordIds = new ArrayList<>();
// for (Map<String, Object> map : selectedFieldMapList) {
// if (map.containsKey("RecordId")) {
// recordIds.add(map.get("RecordId"));
// }
// }
// return dataRecordManager.queryDataRecords("PlateID", "RecordId", recordIds,
// user);
// }
// }
