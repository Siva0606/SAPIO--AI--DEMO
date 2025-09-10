package com.velox.training.model;

import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;
/**
 * Automatically generated class for: Equipment_ Demo
 */
@ExemplarDataTypeModel(dataTypeName="C_Equipment_Demo")
public class C_Equipment_DemoModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "C_Equipment_Demo";

	/**
	 * <b>Data Field Name</b>: C_Barcode<br/>
	 * <br/>
	 * <b>Display Name</b>: Barcode<br/>
	 * <br/>
	 * <b>Description</b>: Barcode of the Equipement
	 */
	public static final String C___BARCODE = "C_Barcode";

	/**
	 * <b>Data Field Name</b>: C_EquipmentName<br/>
	 * <br/>
	 * <b>Display Name</b>: Equipment Name<br/>
	 * <br/>
	 * <b>Description</b>: Name of the Equipment
	 */
	public static final String C___EQUIPMENT_NAME = "C_EquipmentName";

	/**
	 * <b>Data Field Name</b>: C_IsActive<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Active<br/>
	 * <br/>
	 * <b>Description</b>: Boolean Datatype stating the activity status
	 */
	public static final String C___IS_ACTIVE = "C_IsActive";

	/**
	 * <b>Data Field Name</b>: CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String CREATED_BY = "CreatedBy";

	/**
	 * <b>Data Field Name</b>: DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String DATA_RECORD_NAME = "DataRecordName";

	/**
	 * <b>Data Field Name</b>: DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String DATE_CREATED = "DateCreated";

	/**
	 * <b>Data Field Name</b>: RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String RECORD_ID = "RecordId";

	/**
	 * <b>Data Field Name</b>: VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String VELOX_LAST_MODIFIED_BY = "VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String VELOX_LAST_MODIFIED_DATE = "VeloxLastModifiedDate";

	protected C_Equipment_DemoModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___BARCODE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_Barcode<br/>
	 * <br/>
	 * <b>Display Name</b>: Barcode<br/>
	 * <br/>
	 * <b>Description</b>: Barcode of the Equipement
	 * 
	 * @return the value stored on the "C_Barcode" field
	 */
	public String getC_Barcode() {
		return getField(C___BARCODE);
	}
	
	/**
	 * Sets the value stored on the {@link #C___BARCODE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_Barcode<br/>
	 * <br/>
	 * <b>Display Name</b>: Barcode<br/>
	 * <br/>
	 * <b>Description</b>: Barcode of the Equipement
	 * 
	 * @param value The value to set on the "C_Barcode" field
	 */
	public void setC_Barcode(String value) {
		setField(C___BARCODE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___EQUIPMENT_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_EquipmentName<br/>
	 * <br/>
	 * <b>Display Name</b>: Equipment Name<br/>
	 * <br/>
	 * <b>Description</b>: Name of the Equipment
	 * 
	 * @return the value stored on the "C_EquipmentName" field
	 */
	public String getC_EquipmentName() {
		return getField(C___EQUIPMENT_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #C___EQUIPMENT_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_EquipmentName<br/>
	 * <br/>
	 * <b>Display Name</b>: Equipment Name<br/>
	 * <br/>
	 * <b>Description</b>: Name of the Equipment
	 * 
	 * @param value The value to set on the "C_EquipmentName" field
	 */
	public void setC_EquipmentName(String value) {
		setField(C___EQUIPMENT_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___IS_ACTIVE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_IsActive<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Active<br/>
	 * <br/>
	 * <b>Description</b>: Boolean Datatype stating the activity status
	 * 
	 * @return the value stored on the "C_IsActive" field
	 */
	public Boolean getC_IsActive() {
		return getField(C___IS_ACTIVE);
	}
	
	/**
	 * Sets the value stored on the {@link #C___IS_ACTIVE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_IsActive<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Active<br/>
	 * <br/>
	 * <b>Description</b>: Boolean Datatype stating the activity status
	 * 
	 * @param value The value to set on the "C_IsActive" field
	 */
	public void setC_IsActive(Boolean value) {
		setField(C___IS_ACTIVE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "CreatedBy" field
	 */
	public String getCreatedBy() {
		return getField(CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "DataRecordName" field
	 */
	public String getDataRecordName() {
		return getField(DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "DateCreated" field
	 */
	public Long getDateCreated() {
		return getField(DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "VeloxLastModifiedBy" field
	 */
	public String getVeloxLastModifiedBy() {
		return getField(VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "VeloxLastModifiedDate" field
	 */
	public Long getVeloxLastModifiedDate() {
		return getField(VELOX_LAST_MODIFIED_DATE);
	}
}