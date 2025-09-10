package com.velox.training.model;

import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;

/**
 * Automatically generated class for: Service Details_ Demo
 */
@ExemplarDataTypeModel(dataTypeName = "C_ServiceDetails_Demo")
public class C_ServiceDetails_DemoModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "C_ServiceDetails_Demo";

	/**
	 * <b>Data Field Name</b>: C_IsServiceCompleted<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Service Completed<br/>
	 * <br/>
	 * <b>Description</b>: Boolean Field for Status of the Service Completion
	 */
	public static final String C___IS_SERVICE_COMPLETED = "C_IsServiceCompleted";

	/**
	 * <b>Data Field Name</b>: C_ServiceCompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: Service Completion Date
	 */
	public static final String C___SERVICE_COMPLETED_DATE = "C_ServiceCompletedDate";

	/**
	 * <b>Data Field Name</b>: C_ServiceRequestedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Requested Date<br/>
	 * <br/>
	 * <b>Description</b>: Date of Service Requisition
	 */
	public static final String C___SERVICE_REQUESTED_DATE = "C_ServiceRequestedDate";

	/**
	 * <b>Data Field Name</b>: C_ServiceStartedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Started Date<br/>
	 * <br/>
	 * <b>Description</b>: Data Type for Service Start Date
	 */
	public static final String C___SERVICE_STARTED_DATE = "C_ServiceStartedDate";

	/**
	 * <b>Data Field Name</b>: C_VendorName<br/>
	 * <br/>
	 * <b>Display Name</b>: Vendor Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___VENDOR_NAME = "C_VendorName";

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
	 * <b>Description</b>: The date that this Data Record was created in or added to
	 * the system.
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
	 * <b>Description</b>: The date that this Data Record was last modified in the
	 * system.
	 */
	public static final String VELOX_LAST_MODIFIED_DATE = "VeloxLastModifiedDate";

	protected C_ServiceDetails_DemoModel(RecordModel backingModel) {
		super(backingModel);
	}

	/**
	 * Retrieves the value stored on the {@link #C___IS_SERVICE_COMPLETED} field via
	 * {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_IsServiceCompleted<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Service Completed<br/>
	 * <br/>
	 * <b>Description</b>: Boolean Field for Status of the Service Completion
	 * 
	 * @return the value stored on the "C_IsServiceCompleted" field
	 */
	public Boolean getC_IsServiceCompleted() {
		return getField(C___IS_SERVICE_COMPLETED);
	}

	/**
	 * Sets the value stored on the {@link #C___IS_SERVICE_COMPLETED} field via
	 * {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_IsServiceCompleted<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Service Completed<br/>
	 * <br/>
	 * <b>Description</b>: Boolean Field for Status of the Service Completion
	 * 
	 * @param value The value to set on the "C_IsServiceCompleted" field
	 */
	public void setC_IsServiceCompleted(Boolean value) {
		setField(C___IS_SERVICE_COMPLETED, value);
	}

	/**
	 * Retrieves the value stored on the {@link #C___SERVICE_COMPLETED_DATE} field
	 * via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ServiceCompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: Service Completion Date
	 * 
	 * @return the value stored on the "C_ServiceCompletedDate" field
	 */
	public Long getC_ServiceCompletedDate() {
		return getField(C___SERVICE_COMPLETED_DATE);
	}

	/**
	 * Sets the value stored on the {@link #C___SERVICE_COMPLETED_DATE} field via
	 * {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ServiceCompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: Service Completion Date
	 * 
	 * @param value The value to set on the "C_ServiceCompletedDate" field
	 */
	public void setC_ServiceCompletedDate(Long value) {
		setField(C___SERVICE_COMPLETED_DATE, value);
	}

	/**
	 * Retrieves the value stored on the {@link #C___SERVICE_REQUESTED_DATE} field
	 * via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ServiceRequestedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Requested Date<br/>
	 * <br/>
	 * <b>Description</b>: Date of Service Requisition
	 * 
	 * @return the value stored on the "C_ServiceRequestedDate" field
	 */
	public Long getC_ServiceRequestedDate() {
		return getField(C___SERVICE_REQUESTED_DATE);
	}

	/**
	 * Sets the value stored on the {@link #C___SERVICE_REQUESTED_DATE} field via
	 * {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ServiceRequestedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Requested Date<br/>
	 * <br/>
	 * <b>Description</b>: Date of Service Requisition
	 * 
	 * @param value The value to set on the "C_ServiceRequestedDate" field
	 */
	public void setC_ServiceRequestedDate(Long value) {
		setField(C___SERVICE_REQUESTED_DATE, value);
	}

	/**
	 * Retrieves the value stored on the {@link #C___SERVICE_STARTED_DATE} field via
	 * {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ServiceStartedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Started Date<br/>
	 * <br/>
	 * <b>Description</b>: Data Type for Service Start Date
	 * 
	 * @return the value stored on the "C_ServiceStartedDate" field
	 */
	public Long getC_ServiceStartedDate() {
		return getField(C___SERVICE_STARTED_DATE);
	}

	/**
	 * Sets the value stored on the {@link #C___SERVICE_STARTED_DATE} field via
	 * {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ServiceStartedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Service Started Date<br/>
	 * <br/>
	 * <b>Description</b>: Data Type for Service Start Date
	 * 
	 * @param value The value to set on the "C_ServiceStartedDate" field
	 */
	public void setC_ServiceStartedDate(Long value) {
		setField(C___SERVICE_STARTED_DATE, value);
	}

	/**
	 * Retrieves the value stored on the {@link #C___VENDOR_NAME} field via
	 * {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_VendorName<br/>
	 * <br/>
	 * <b>Display Name</b>: Vendor Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_VendorName" field
	 */
	public String getC_VendorName() {
		return getField(C___VENDOR_NAME);
	}

	/**
	 * Sets the value stored on the {@link #C___VENDOR_NAME} field via
	 * {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_VendorName<br/>
	 * <br/>
	 * <b>Display Name</b>: Vendor Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_VendorName" field
	 */
	public void setC_VendorName(String value) {
		setField(C___VENDOR_NAME, value);
	}

	/**
	 * Retrieves the value stored on the {@link #CREATED_BY} field via
	 * {@link #getField(String)}<br/>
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
	 * Retrieves the value stored on the {@link #DATA_RECORD_NAME} field via
	 * {@link #getField(String)}<br/>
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
	 * Retrieves the value stored on the {@link #DATE_CREATED} field via
	 * {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to
	 * the system.
	 * 
	 * @return the value stored on the "DateCreated" field
	 */
	public Long getDateCreated() {
		return getField(DATE_CREATED);
	}

	/**
	 * Retrieves the value stored on the {@link #VELOX_LAST_MODIFIED_BY} field via
	 * {@link #getField(String)}<br/>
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
	 * Retrieves the value stored on the {@link #VELOX_LAST_MODIFIED_DATE} field via
	 * {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the
	 * system.
	 * 
	 * @return the value stored on the "VeloxLastModifiedDate" field
	 */
	public Long getVeloxLastModifiedDate() {
		return getField(VELOX_LAST_MODIFIED_DATE);
	}
}