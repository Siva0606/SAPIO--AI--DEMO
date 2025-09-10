package com.velox.training.model;

import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;
/**
 * Automatically generated class for: Maintenance Siva
 */
@ExemplarDataTypeModel(dataTypeName="MaintenanceSiva")
public class MaintenanceSivaModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "MaintenanceSiva";

	/**
	 * <b>Data Field Name</b>: AssignedTo<br/>
	 * <br/>
	 * <b>Display Name</b>: Assigned To<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ASSIGNED_TO = "AssignedTo";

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
	 * <b>Data Field Name</b>: DateEquipment<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Started<br/>
	 * <br/>
	 * <b>Description</b>: Date
	 */
	public static final String DATE_EQUIPMENT = "DateEquipment";

	/**
	 * <b>Data Field Name</b>: MaintenanceCompletedat<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Completed at<br/>
	 * <br/>
	 * <b>Description</b>: Date of Maintenance Completion
	 */
	public static final String MAINTENANCE_COMPLETEDAT = "MaintenanceCompletedat";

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

	protected MaintenanceSivaModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ASSIGNED_TO} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AssignedTo<br/>
	 * <br/>
	 * <b>Display Name</b>: Assigned To<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AssignedTo" field
	 */
	public String getAssignedTo() {
		return getField(ASSIGNED_TO);
	}
	
	/**
	 * Sets the value stored on the {@link #ASSIGNED_TO} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AssignedTo<br/>
	 * <br/>
	 * <b>Display Name</b>: Assigned To<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AssignedTo" field
	 */
	public void setAssignedTo(String value) {
		setField(ASSIGNED_TO, value);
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
	 * Retrieves the value stored on the {@link #DATE_EQUIPMENT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DateEquipment<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Started<br/>
	 * <br/>
	 * <b>Description</b>: Date
	 * 
	 * @return the value stored on the "DateEquipment" field
	 */
	public Long getDateEquipment() {
		return getField(DATE_EQUIPMENT);
	}
	
	/**
	 * Sets the value stored on the {@link #DATE_EQUIPMENT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DateEquipment<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Started<br/>
	 * <br/>
	 * <b>Description</b>: Date
	 * 
	 * @param value The value to set on the "DateEquipment" field
	 */
	public void setDateEquipment(Long value) {
		setField(DATE_EQUIPMENT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MAINTENANCE_COMPLETEDAT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MaintenanceCompletedat<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Completed at<br/>
	 * <br/>
	 * <b>Description</b>: Date of Maintenance Completion
	 * 
	 * @return the value stored on the "MaintenanceCompletedat" field
	 */
	public Long getMaintenanceCompletedat() {
		return getField(MAINTENANCE_COMPLETEDAT);
	}
	
	/**
	 * Sets the value stored on the {@link #MAINTENANCE_COMPLETEDAT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MaintenanceCompletedat<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Completed at<br/>
	 * <br/>
	 * <b>Description</b>: Date of Maintenance Completion
	 * 
	 * @param value The value to set on the "MaintenanceCompletedat" field
	 */
	public void setMaintenanceCompletedat(Long value) {
		setField(MAINTENANCE_COMPLETEDAT, value);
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