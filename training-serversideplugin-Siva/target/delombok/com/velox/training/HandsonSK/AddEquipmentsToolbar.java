package com.velox.training.HandsonSK;

import java.util.List;

import com.velox.api.datarecord.DataRecord;
import com.velox.api.datatype.fielddefinition.VeloxFieldDefinition;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.directive.DataRecordTableDirective;
import com.velox.api.plugin.invocation.ActionMenuPlugin;
import com.velox.api.plugin.invocation.context.ActionMenuContext;
import com.velox.api.util.PopupType;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.ExemplarVeloxServerPlugin;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.sapio.commons.exemplar.recordmodel.util.RecordModelUtil;
import com.velox.training.model.EquipmentSivaNewModel;
import com.velox.api.clientcallback.InputDialogCriteria;
import com.velox.api.util.InputDialogResult;

import com.velox.sapioutils.shared.utilities.StringUtil;

/**
 * AddEquipmentsToolbar is an ActionMenuPlugin that allows users to add multiple
 * EquipmentSivaNewModel records at once from the UI.
 * When triggered, it prompts the user for the number of equipment records to
 * create,
 * validates the input, creates the records, and displays them in a table.
 *
 * Features:
 * - User-friendly input dialog for record count.
 * - Input validation and error handling.
 * - Efficient record creation and display.
 * 
 * @author Siva Balan SK
 */
public class AddEquipmentsToolbar extends ExemplarVeloxServerPlugin<ActionMenuContext> implements ActionMenuPlugin {

    private static final String DATA_TYPE_NAME = EquipmentSivaNewModel.DATA_TYPE_NAME;

    /**
     * Returns the first line of text for the action menu button.
     * 
     * @return "Add"
     */
    @Override
    public String getLine1Text() {
        return "Add";
    }

    /**
     * Returns the second line of text for the action menu button.
     * 
     * @return "Equipment Siva"
     */
    @Override
    public String getLine2Text() {
        return "Equipment Siva";
    }

    @Override
    public List<String> getSectionNamePath() {
        return java.util.Arrays.asList("SivaSK Section");
    }

    /**
     * Main logic for the plugin. Prompts the user for the number of equipment
     * records to create,
     * validates the input, creates the records, and displays them in a table.
     * 
     * @param context The ActionMenuContext containing session and selection info.
     * @return PluginResult indicating success or failure, and a table directive if
     *         successful.
     * @throws Throwable if any error occurs during execution.
     */
    @Override
    public PluginResult run(ActionMenuContext context) throws Throwable {

        // Prompt the user for the number of Equipment records to create using
        // InputDialogCriteria
        InputDialogCriteria equipmentCountInputDialogCriteria = InputDialogCriteria.builder()
                .message("Enter Number of equipments to add")
                .title("User Input Dialog")
                .widthPercentage(30.0f)
                .fieldDefinition(VeloxFieldDefinition.integerFieldBuilder().minValue(1).defaultValue(1).build())
                .build();

        InputDialogResult equipmentCountInputDialogResult = clientCallback
                .showInputDialog(equipmentCountInputDialogCriteria);

        // If the user cancels the dialog (input is null), log and exit
        if (equipmentCountInputDialogResult == null) {
            clientCallback.displayPopup("No Action", "User cancelled input dialog", PopupType.Warning);
            return new PluginResult(false);
        }
        String input = equipmentCountInputDialogResult.getValue().toString();

        // Try to parse the input as an integer
        int number;
        try {
            number = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            clientCallback.displayPopup("Invalid input", "Please enter a valid number.", PopupType.Error);
            return new PluginResult(false);
        }

        // If the number is less than or equal to zero, show a warning and exit
        if (number <= 0) {
            clientCallback.displayPopup("Invalid input", "Number must be greater than Zero.", PopupType.Warning);
            return new PluginResult(false);
        }

        // Create New records using the model
        List<RecordModel> models = instMan.addNewRecords(DATA_TYPE_NAME, number);

        // Store Changes in memory only(Not Commiting to the DB)
        transMan.storeChanges();

        // Convert to Data Record list and show is as a table in UI
        List<DataRecord> dataRecords = RecordModelUtil.getDataRecordList(models);
        return new PluginResult(true, new DataRecordTableDirective(dataRecords));

    }

    /**
     * Returns the icon for the action menu button.
     * 
     * @return Byte array representing the icon image.
     */
    @Override
    public byte[] getIcon() {
        return getIcon("tools-svgrepo-com.png");
    }
}
