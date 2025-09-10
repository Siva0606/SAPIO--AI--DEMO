// package com.velox.training.HandsonSK;

// import com.velox.api.plugin.invocation.NotebookExperimentEntryValidationPlugin;
// import com.velox.api.plugin.invocation.context.NotebookExperimentEntryValidationContext;
// import com.velox.sapioutils.server.ServerManagerContext;
// import com.velox.sapioutils.shared.managers.ManagerContext;
// import com.velox.training.constants.TrainingConstants;
// import com.velox.training.model.StorageUnitModel;

// import javassist.tools.reflect.Sample;

// import java.rmi.RemoteException;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Map;
// import com.velox.api.datarecord.DataRecord;
// import com.velox.api.datarecord.DataRecordManager;
// import com.velox.api.eln.experimententry.ExperimentEntry;
// import com.velox.api.eln.notebookexperiment.NotebookExperiment;
// import com.velox.api.plugin.PluginResult;
// import com.velox.api.report.CustomReport;
// import com.velox.api.report.CustomReportManager;
// import com.velox.api.report.ReportField;
// import com.velox.api.report.ReportTerm;
// import com.velox.api.user.User;
// import com.velox.api.util.PopupType;
// import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
// import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
// import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModelInstanceManager;
// import com.velox.sapio.commons.exemplar.recordmodel.transaction.RecordModelTransactionManager;
// import com.velox.sapio.commons.recordmodels.gmp.SampleModel;
// import com.velox.plugin.storage.utilities.StorageUtils;

// /**
//  * StorageAllocation plugin for assigning validated samples to available storage
//  * boxes.
//  *
//  * This plugin is triggered during experiment entry validation. It retrieves
//  * validated samples,
//  * finds available storage boxes, and assigns each sample to a storage location
//  * within a box.
//  * If no boxes are available or no samples are found, it displays an error to
//  * the user.
//  * On successful assignment, it commits the changes and notifies the user.
//  * 
//  * @author Siva Balan SK
//  * 
//  */
// public class StorageAllocation extends ExemplarVeloxServerPlugin<NotebookExperimentEntryValidationContext>
// 		implements NotebookExperimentEntryValidationPlugin {

// 	private NotebookExperiment notebookExperiment;
// 	private ExperimentEntry experimentEntry;
// 	private User user;

// 	/**
// 	 * Main method executed when the plugin is triggered.
// 	 *
// 	 * Steps:
// 	 * 1. Checks for required entry options.
// 	 * 2. Retrieves validated samples for the experiment entry.
// 	 * 3. Converts sample maps to DataRecord and SampleModel objects.
// 	 * 4. Finds available storage boxes using a custom report.
// 	 * 5. Attempts to assign each sample to a storage location in the available
// 	 * boxes.
// 	 * 6. Commits changes and notifies the user on success, or displays an error if
// 	 * assignment fails.
// 	 *
// 	 * @param context The validation context for the experiment entry.
// 	 * @return PluginResult indicating success or failure of the storage allocation.
// 	 * @throws Throwable if any error occurs during execution.
// 	 */

// 	@Override
// 	protected boolean shouldRun(NotebookExperimentEntryValidationContext context) throws Throwable {
// 		try {
// 			Map<String, String> entryOptions = notebookExperiment.getEntryOptions(experimentEntry, user);
// 			return entryOptions.containsKey(TrainingConstants.ENTRY_OPTION_TWO);
// 		} catch (RemoteException e) {
// 			e.printStackTrace();
// 			return false;
// 		}
// 	}

// 	@Override
// 	protected PluginResult run(NotebookExperimentEntryValidationContext context) throws Throwable {

// 		// Initialize manager and utility objects for storage and record operations
// 		ManagerContext managerContext = ServerManagerContext.from(exemplarContext);
// 		DataRecordManager dataRecordManager = managerContext.getDataRecordManager();
// 		StorageUtils storageUtils = new StorageUtils(managerContext);
// 		RecordModelInstanceManager instman = getInstance(RecordModelInstanceManager.class);
// 		RecordModelTransactionManager transMan = getInstance(RecordModelTransactionManager.class);

// 		// Retrieve entry options and check for required entry option

// 		// STEP:1 -> Get the Validated Samples
// 		List<Map<String, Object>> validatedSamples = context.getNotebookExperiment()
// 				.getDataForExperimentEntry(context.getExperimentEntry(), context.getUser());
// 		// Enhanced Method
// 		// List<DataRecord> validatedSamples =
// 		// notebookExperiment.getDataRecordsForExperimentEntry(experimentEntry,user);
// 		// List<Map<String,Object>> validatedSamples = context.getNotebookExperiment()
// 		// .getDataForExperimentEntry(experimentEntry,user);
// 		if (validatedSamples == null || validatedSamples.isEmpty()) {
// 			context.getClientCallback().displayError("No Validated samples found");
// 			return new PluginResult(false);
// 		}

// 		// STEP:2 -> Convert to Record Model
// 		List<DataRecord> sampleDataRecords = new ArrayList<>();
// 		for (Map<String, Object> sample : validatedSamples) {
// 			Object datarecord = sample.get("DataRecord");
// 			if (datarecord instanceof DataRecord) {
// 				sampleDataRecords.add((DataRecord) datarecord);
// 			}
// 		}
// 		List<SampleModel> sampleModels = instman.addExistingRecordsOfType(sampleDataRecords, SampleModel.class);

// 		// STEP:3 -> Find Available Storage boxes using Custom Report
// 		CustomReport storageReport = new CustomReport();
// 		storageReport.addTerm(
// 				ReportField.builder()
// 						.dataTypeName(StorageUnitModel.DATA_TYPE_NAME)
// 						.dataFieldName(StorageUnitModel.STORAGE_UNIT_TYPE)
// 						.build(),
// 				ReportTerm.EQUAL_TO_OPERATOR,
// 				"Box");

// 		storageReport.addTerm(
// 				ReportField.builder()
// 						.dataTypeName(StorageUnitModel.DATA_TYPE_NAME)
// 						.dataFieldName(StorageUnitModel.CREATED_BY)
// 						.build(),
// 				ReportTerm.EQUAL_TO_OPERATOR, TrainingConstants.CREATED_BY);

// 		// Add all data fields to the report and run it to get storage boxes

// 		CustomReportManager reportManager = exemplarContext.getDataMgmtServer()
// 				.getCustomReportManager(context.getUser());
// 		storageReport = reportManager.addAllDataFields(StorageUnitModel.DATA_TYPE_NAME, storageReport);
// 		List<DataRecord> storageBoxes = reportManager
// 				.runCustomReportForRecords(storageReport, context.getUser());

// 		// storageReport =
// 		// managerContext.getDataMgmtServer().getCustomReportManager(context.getUser())
// 		// .addAllDataFields(StorageUnitModel.STORAGE_UNIT_TYPE, storageReport);
// 		// List<DataRecord> storageBoxes =
// 		// managerContext.getDataMgmtServer().getCustomReportManager(context.getUser())
// 		// .runCustomReportForRecords(storageReport, context.getUser());

// 		// If no storage boxes are found, show an error and exit
// 		if (storageBoxes == null || storageBoxes.isEmpty()) {
// 			context.getClientCallback().displayError("No available storage boxes found");
// 			return new PluginResult(false);
// 		}

// 		List<RecordModel> boxModels = new ArrayList<>();
// 		for (DataRecord storageBox : storageBoxes) {
// 			RecordModel boxModel = instman.addExistingRecordOfType(storageBox, RecordModel.class);
// 			boxModels.add(boxModel);
// 		}

// 		// STEP:4 -> Assign Samples to the available boxes
// 		for (int i = 0; i < boxModels.size(); i++) {
// 			RecordModel boxModel = boxModels.get(i);
// 			DataRecord storageBox = storageBoxes.get(i);

// 			String boxId = (String) storageBox.getValue(StorageUnitModel.STORAGE_UNIT_ID, context.getUser());
// 			int[][] boxMap = storageUtils.initStorageUnitMap(boxModel, dataRecordManager, null, context.getUser());
// 			boolean assigned = false;

// 			for (SampleModel sample : sampleModels) {
// 				DataRecord sampleRecord = sample.getDataRecord();

// 				// Assigning the Storage Location
// 				boxMap = StorageUtils.assignStorageLocation(boxId, storageBox, boxMap, dataRecordManager, null,
// 						context.getUser());
// 				assigned = true;
// 			}

// 			// If any sample was assigned, commit the changes and notify the user
// 			if (assigned) {
// 				transMan.storeChanges();
// 				dataRecordManager.storeAndCommit("Stored Validated Samples in the Storage Location", null,
// 						context.getUser());
// 				// clientCallback.displayPopup("Samples Stored Successfully", boxId,
// 				// PopupType.Success);
// 				context.getClientCallback().displayInfo("Samples stored successfully");
// 				return new PluginResult(true);
// 			}
// 		}

// 		// If no storage box with available space was found, show an error
// 		context.getClientCallback().displayError("No storage box with available space found.");
// 		return new PluginResult(false);
// 	}
// }
