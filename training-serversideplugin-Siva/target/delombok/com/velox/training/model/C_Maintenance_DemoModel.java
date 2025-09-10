package com.velox.training.model;
import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;
/**
 * Automatically generated class for: Maintenance_ Demo
 */
@ExemplarDataTypeModel(dataTypeName="C_Maintenance_Demo")
public class C_Maintenance_DemoModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "C_Maintenance_Demo";

	/**
	 * <b>Data Field Name</b>: C_Assignedto<br/>
	 * <br/>
	 * <b>Display Name</b>: Assignedto<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___ASSIGNEDTO = "C_Assignedto";

	/**
	 * <b>Data Field Name</b>: C_MaintenanceCompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___MAINTENANCE_COMPLETED_DATE = "C_MaintenanceCompletedDate";

	/**
	 * <b>Data Field Name</b>: C_MaintenanceStartedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Started Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___MAINTENANCE_STARTED_DATE = "C_MaintenanceStartedDate";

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

	protected C_Maintenance_DemoModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___ASSIGNEDTO} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_Assignedto<br/>
	 * <br/>
	 * <b>Display Name</b>: Assignedto<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_Assignedto" field
	 */
	public String getC_Assignedto() {
		return getField(C___ASSIGNEDTO);
	}
	
	/**
	 * Sets the value stored on the {@link #C___ASSIGNEDTO} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_Assignedto<br/>
	 * <br/>
	 * <b>Display Name</b>: Assignedto<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_Assignedto" field
	 */
	public void setC_Assignedto(String value) {
		setField(C___ASSIGNEDTO, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___MAINTENANCE_COMPLETED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_MaintenanceCompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_MaintenanceCompletedDate" field
	 */
	public Long getC_MaintenanceCompletedDate() {
		return getField(C___MAINTENANCE_COMPLETED_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #C___MAINTENANCE_COMPLETED_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_MaintenanceCompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_MaintenanceCompletedDate" field
	 */
	public void setC_MaintenanceCompletedDate(Long value) {
		setField(C___MAINTENANCE_COMPLETED_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___MAINTENANCE_STARTED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_MaintenanceStartedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Started Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_MaintenanceStartedDate" field
	 */
	public Long getC_MaintenanceStartedDate() {
		return getField(C___MAINTENANCE_STARTED_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #C___MAINTENANCE_STARTED_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_MaintenanceStartedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Maintenance Started Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_MaintenanceStartedDate" field
	 */
	public void setC_MaintenanceStartedDate(Long value) {
		setField(C___MAINTENANCE_STARTED_DATE, value);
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