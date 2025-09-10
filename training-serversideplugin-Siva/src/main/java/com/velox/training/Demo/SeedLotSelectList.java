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
     * 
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
     * @param context
     * @return
     * @throws Exception
     */
    private C_CellCultureBatchModel getCellBatch(SelectionListContext context) throws Exception {
        return instMan.addExistingRecordOfType(context.getDataRecord(), C_CellCultureBatchModel.class);
    }

   /**
    * 
    * @param cellBatch
    * @return
    * @throws Exception
    */
    private List<C_CellLineModelModel> getCellLines(C_CellCultureBatchModel cellBatch) throws Exception {
    	relationshipMan.loadChildren(cellBatch, C_CellLineModelModel.DATA_TYPE_NAME);
		List<C_CellLineModelModel> cellLines = CollectionUtils.flattenCollectionRemoveDuplicates(RecordModelUtil.getFromAll(Arrays.asList(cellBatch),Children.ofType(C_CellLineModelModel.class)));

        

        if (cellLines == null || cellLines.isEmpty()) {
            logWarning("No ancestor labs found for Maintenance Record: " + cellBatch.getDataRecordName());
            return Collections.emptyList();
        }
        return cellLines;
    }

    /**
     * 
     * @param cellLines
     * @return
     * @throws Exception
     */
    private List<C_SeedLotModel> getSeedLots(List<C_CellLineModelModel> cellLines) throws Exception {
        relationshipMan.loadChildren(cellLines, C_SeedLotModel.class);
        List<C_SeedLotModel> seedList = CollectionUtils.flattenCollectionRemoveDuplicates(
                RecordModelUtil.getFromAll(cellLines, Children.ofType(C_SeedLotModel.class)));
        CollectionUtils.removeNullValues(seedList);
        return seedList;
    }

   /**
    * 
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
