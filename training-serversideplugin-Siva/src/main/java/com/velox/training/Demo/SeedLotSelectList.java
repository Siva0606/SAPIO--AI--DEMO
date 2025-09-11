package com.velox.training.Demo;

import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.invocation.SelectionListPlugin;
import com.velox.api.plugin.invocation.context.SelectionListContext;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.sapio.commons.exemplar.recordmodel.relationship.Children;
import com.velox.sapio.commons.exemplar.recordmodel.util.RecordModelUtil;
import com.velox.sapioutils.shared.utilities.collections.CollectionUtils;
import com.velox.training.model.C_CellCultureBatchModel;
import com.velox.training.model.C_CellLineModelModel;
import com.velox.training.model.C_SeedLotModel;


/**
 * SeedLotSelectionlist is a SelectionListPlugin that retrieves seed Lot Ids of selected Cell culture Batch record
 * 
 * @author Siva Balan SK
 **/

public class SeedLotSelectList extends ExemplarVeloxServerPlugin<SelectionListContext> implements SelectionListPlugin {

	/**
     * Main plugin execution method.
     * Retrieves Seed Lot IDs from the selected Cell Culture Batch record.
     *
     * @param context The selection list context containing the selected record.
     * @return PluginResult containing a list of Seed Lot IDs.
     * @throws Throwable if any error occurs during processing.
     */

    @Override
    protected PluginResult run(SelectionListContext context) throws Throwable {
        C_CellCultureBatchModel cellBatch = getCellBatch(context);
        logInfo("Retrieved cell Batch: " + cellBatch.getDataRecordName());
        
        List<C_CellLineModelModel> cellLines = getCellLines(cellBatch);
        logInfo("Retrieved cell Lines: "+ cellLines);

        List<C_SeedLotModel> seedLots = getSeedLots(cellLines);
        logInfo("Retrieved seed Lots:"+ seedLots);
        
        List<Object> seedLotIds = getSeedLotID(seedLots);
        

        return new PluginResult(true, seedLotIds);
    }

    /**
     * 
     * Converts the selected DataRecord into a typed Cell Culture Batch model.
     * @param context
     * @return
     * @throws Exception
     */
    private C_CellCultureBatchModel getCellBatch(SelectionListContext context) throws Exception {
        return instMan.addExistingRecordOfType(context.getDataRecord(), C_CellCultureBatchModel.class);
    }

   /**
    * Retrieves child Cell Line records from the given Cell Culture Batch.
    * @param cellBatch
    * @return
    * @throws Exception
    */
    private List<C_CellLineModelModel> getCellLines(C_CellCultureBatchModel cellBatch) throws Exception {
    	relationshipMan.loadChildren(cellBatch, C_CellLineModelModel.class);
		List<C_CellLineModelModel> cellLines = CollectionUtils.flattenCollectionRemoveDuplicates(RecordModelUtil.getFromAll(Arrays.asList(cellBatch),Children.ofType(C_CellLineModelModel.class)));

        


		if (cellLines.isEmpty()) {
            logWarning("No cell lines are found for the cell batch record: " + cellBatch.getDataRecordName());
            return Collections.emptyList();
        }
        return cellLines;
    }

    /**
     * Retrieves child Seed Lot records from the given list of Cell Line models.
     * 
     * @param cellLines
     * @return
     * @throws Exception
     */
    private List<C_SeedLotModel> getSeedLots(List<C_CellLineModelModel> cellLines) throws Exception {
        relationshipMan.loadChildren(cellLines, C_SeedLotModel.class);
        List<C_SeedLotModel> seedList = CollectionUtils.flattenCollectionRemoveDuplicates(
                RecordModelUtil.getFromAll(cellLines, Children.ofType(C_SeedLotModel.class)));
        if (seedList == null || seedList.isEmpty()) {
            return Collections.emptyList();
        }        return seedList;
    }

   /**
    * Extracts Seed Lot IDs from the given list of Seed Lot models.
    * @param seedLots
    * @return
    */
    private List<Object> getSeedLotID(List<C_SeedLotModel> seedLots) {
        if (seedLots == null || seedLots.isEmpty()) {
            return Collections.emptyList();
        }
        return seedLots.stream()
                .map(C_SeedLotModel::getC_SeedLotId)
                .collect(Collectors.toList());
    }
    
}
