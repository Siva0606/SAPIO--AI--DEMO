package com.velox.training.model;

import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;
/**
 * Automatically generated class for: Seed Lot
 */
@ExemplarDataTypeModel(dataTypeName="C_SeedLot")
public class C_SeedLotModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "C_SeedLot";

	/**
	 * <b>Data Field Name</b>: C_ExpiryDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Expiry Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___EXPIRY_DATE = "C_ExpiryDate";

	/**
	 * <b>Data Field Name</b>: C_QualifiedStages<br/>
	 * <br/>
	 * <b>Display Name</b>: Qualified Stages<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___QUALIFIED_STAGES = "C_QualifiedStages";

	/**
	 * <b>Data Field Name</b>: C_SeedLotId<br/>
	 * <br/>
	 * <b>Display Name</b>: Seed Lot ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SEED_LOT_ID = "C_SeedLotId";

	/**
	 * <b>Data Field Name</b>: C_SeedLotNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Seed Lot Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___SEED_LOT_NUMBER = "C_SeedLotNumber";

	/**
	 * <b>Data Field Name</b>: C_Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String C___STATUS = "C_Status";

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

	protected C_SeedLotModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___EXPIRY_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ExpiryDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Expiry Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_ExpiryDate" field
	 */
	public Long getC_ExpiryDate() {
		return getField(C___EXPIRY_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #C___EXPIRY_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_ExpiryDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Expiry Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_ExpiryDate" field
	 */
	public void setC_ExpiryDate(Long value) {
		setField(C___EXPIRY_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___QUALIFIED_STAGES} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_QualifiedStages<br/>
	 * <br/>
	 * <b>Display Name</b>: Qualified Stages<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_QualifiedStages" field
	 */
	public String getC_QualifiedStages() {
		return getField(C___QUALIFIED_STAGES);
	}
	
	/**
	 * Sets the value stored on the {@link #C___QUALIFIED_STAGES} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_QualifiedStages<br/>
	 * <br/>
	 * <b>Display Name</b>: Qualified Stages<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_QualifiedStages" field
	 */
	public void setC_QualifiedStages(String value) {
		setField(C___QUALIFIED_STAGES, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SEED_LOT_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SeedLotId<br/>
	 * <br/>
	 * <b>Display Name</b>: Seed Lot ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SeedLotId" field
	 */
	public String getC_SeedLotId() {
		return getField(C___SEED_LOT_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SEED_LOT_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SeedLotId<br/>
	 * <br/>
	 * <b>Display Name</b>: Seed Lot ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SeedLotId" field
	 */
	public void setC_SeedLotId(String value) {
		setField(C___SEED_LOT_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___SEED_LOT_NUMBER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SeedLotNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Seed Lot Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_SeedLotNumber" field
	 */
	public String getC_SeedLotNumber() {
		return getField(C___SEED_LOT_NUMBER);
	}
	
	/**
	 * Sets the value stored on the {@link #C___SEED_LOT_NUMBER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_SeedLotNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Seed Lot Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_SeedLotNumber" field
	 */
	public void setC_SeedLotNumber(String value) {
		setField(C___SEED_LOT_NUMBER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #C___STATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "C_Status" field
	 */
	public String getC_Status() {
		return getField(C___STATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #C___STATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: C_Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "C_Status" field
	 */
	public void setC_Status(String value) {
		setField(C___STATUS, value);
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