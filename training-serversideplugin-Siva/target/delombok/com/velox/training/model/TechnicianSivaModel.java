package com.velox.training.model;

import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;

/**
 * Automatically generated class for: Technician Siva
 */
@ExemplarDataTypeModel(dataTypeName = "TechnicianSiva")
public class TechnicianSivaModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "TechnicianSiva";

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
	 * <b>Data Field Name</b>: Designation<br/>
	 * <br/>
	 * <b>Display Name</b>: Designation<br/>
	 * <br/>
	 * <b>Description</b>: Contains Various Designation
	 */
	public static final String DESIGNATION = "Designation";

	/**
	 * <b>Data Field Name</b>: RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String RECORD_ID = "RecordId";

	/**
	 * <b>Data Field Name</b>: TechnicianName<br/>
	 * <br/>
	 * <b>Display Name</b>: Technician Name<br/>
	 * <br/>
	 * <b>Description</b>: Name of the user in the system
	 */
	public static final String TECHNICIAN_NAME = "TechnicianName";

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

	protected TechnicianSivaModel(RecordModel backingModel) {
		super(backingModel);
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
	 * Retrieves the value stored on the {@link #DESIGNATION} field via
	 * {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Designation<br/>
	 * <br/>
	 * <b>Display Name</b>: Designation<br/>
	 * <br/>
	 * <b>Description</b>: Contains Various Designation
	 * 
	 * @return the value stored on the "Designation" field
	 */
	public String getDesignation() {
		return getField(DESIGNATION);
	}

	/**
	 * Sets the value stored on the {@link #DESIGNATION} field via
	 * {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Designation<br/>
	 * <br/>
	 * <b>Display Name</b>: Designation<br/>
	 * <br/>
	 * <b>Description</b>: Contains Various Designation
	 * 
	 * @param value The value to set on the "Designation" field
	 */
	public void setDesignation(String value) {
		setField(DESIGNATION, value);
	}

	/**
	 * Retrieves the value stored on the {@link #TECHNICIAN_NAME} field via
	 * {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TechnicianName<br/>
	 * <br/>
	 * <b>Display Name</b>: Technician Name<br/>
	 * <br/>
	 * <b>Description</b>: Name of the user in the system
	 * 
	 * @return the value stored on the "TechnicianName" field
	 */
	public String getTechnicianName() {
		return getField(TECHNICIAN_NAME);
	}

	/**
	 * Sets the value stored on the {@link #TECHNICIAN_NAME} field via
	 * {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TechnicianName<br/>
	 * <br/>
	 * <b>Display Name</b>: Technician Name<br/>
	 * <br/>
	 * <b>Description</b>: Name of the user in the system
	 * 
	 * @param value The value to set on the "TechnicianName" field
	 */
	public void setTechnicianName(String value) {
		setField(TECHNICIAN_NAME, value);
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