package com.velox.training.Demo;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.velox.api.clientcallback.ReadFileDialogCriteria;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.invocation.ActionMenuPlugin;
import com.velox.api.plugin.invocation.context.ActionMenuContext;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.sapio.commons.utils.excel.ExcelSpreadsheetUtil;
import com.velox.sapioutils.shared.utilities.StringUtil;
import com.velox.training.model.InVivoAssayMappingModel;


public class UploadInvivoAssayMapping extends ExemplarVeloxServerPlugin<ActionMenuContext> implements ActionMenuPlugin {


 @Override
 public String getLine1Text() {
  return "Upload";
 }


 @Override
 public String getLine2Text() {
  return "Invivo Assay Mapping";
 }


 @Override
 public byte[] getIcon() {
  return getIcon("uploadfile2-f-svgrepo-com.png");
 }


 /**
  * Main method that runs when the plugin is triggered.
  * It opens a file dialog, reads the Excel file, maps the data to model objects, and stores them.
  *
  * @param context ActionMenuContext provided by the Velox platform
  * @return PluginResult indicating success or failure
  * @throws Throwable if any unexpected error occurs
  */

 @Override
 protected PluginResult run(ActionMenuContext arg0) throws Throwable {
  ReadFileDialogCriteria readFileDialogCriteria = ReadFileDialogCriteria.builder().title("Upload Invivo Assay Mapping").showCameraButton(true).showImageEditor(true).build();
  String filePath = clientCallback.showFileDialog(readFileDialogCriteria);

  if (StringUtils.isBlank(filePath)) {
	  displayInfo("No file is selected ");
            return new PluginResult(false);
        }

  List<Map<String, Object>> fieldValueMap= ExcelSpreadsheetUtil.readXlsxBytes(clientCallback.readBytes(filePath));

  if (fieldValueMap == null || fieldValueMap.isEmpty()) {
	displayInfo("Uploaded file is empty or unreadable.");
            return new PluginResult(false);
        }

  List<InVivoAssayMappingModel> invivoAssayMappingRecords = instMan.addNewRecords(InVivoAssayMappingModel.class, fieldValueMap.size());
  int validCount = 0;
  for(int i=0;i<invivoAssayMappingRecords.size();i++) {
   Map<String, Object> map = fieldValueMap.get(i);
   try {
   InVivoAssayMappingModel mappingRecord = invivoAssayMappingRecords.get(i);
   mappingRecord.setDepartment(StringUtil.toString(map.get("Department")));
   mappingRecord.setAssayType(StringUtil.toString(map.get("Assay Type")));
   mappingRecord.setTier(StringUtil.toString(map.get("Tier")));
   mappingRecord.setSpecies(StringUtil.toString(map.get("Species")));
   mappingRecord.setMatrix(StringUtil.toString(map.get("Matrix")));
   mappingRecord.setDosingMethod(StringUtil.toString(map.get("Study Design")));
   mappingRecord.setAnimalUsage(StringUtil.toString(map.get("Animal Usage")));
   mappingRecord.setStrain(StringUtil.toString(map.get("Strain")));
   mappingRecord.setGender(StringUtil.toString(map.get("Gender")));
   mappingRecord.setRoute(StringUtil.toString(map.get("Route")));
   mappingRecord.setDosingType(StringUtil.toString(map.get("Dose Type")));
   mappingRecord.setTimePoints(StringUtil.toString(map.get("Timepoints")));
   mappingRecord.setFeedingStatus(StringUtil.toString(map.get("Feeding Status")));
   mappingRecord.setVehicle(StringUtil.toString(map.get("Vehicle")));
   mappingRecord.setSamplingSite(StringUtil.toString(map.get("Sampling Site")));
   mappingRecord.setInfusionSite(StringUtil.toString(map.get("Infusion Site")));
   mappingRecord.setAnticoagulant(StringUtil.toString(map.get("Anticoagulant")));
   mappingRecord.setPACTProtocol(StringUtil.toString(map.get("PACT Protocol")));
   mappingRecord.setIACUCProtocol(StringUtil.toString(map.get("IACUC Protocol")));
   validCount++;
  }catch(Exception e){

      displayInfo("Skipping row " + (i + 1) + " due to error: " + e.getMessage());
  }
  }
  transMan.storeChanges();
  dataRecordManager.storeAndCommit(validCount + " Invivo Assay Mapping Records Created", null, user);
  return new PluginResult(true);
 }



}