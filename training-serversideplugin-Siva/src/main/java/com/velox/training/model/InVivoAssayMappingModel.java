package com.velox.training.model;

import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;
/**
 * Automatically generated class for: In Vivo Assay Mapping
 */
@ExemplarDataTypeModel(dataTypeName="InVivoAssayMapping")
public class InVivoAssayMappingModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "InVivoAssayMapping";

	/**
	 * <b>Data Field Name</b>: AnimalUsage<br/>
	 * <br/>
	 * <b>Display Name</b>: Animal Usage<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ANIMAL_USAGE = "AnimalUsage";

	/**
	 * <b>Data Field Name</b>: Anticoagulant<br/>
	 * <br/>
	 * <b>Display Name</b>: Anticoagulant<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ANTICOAGULANT = "Anticoagulant";

	/**
	 * <b>Data Field Name</b>: AssayType<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ASSAY_TYPE = "AssayType";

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
	 * <b>Data Field Name</b>: Department<br/>
	 * <br/>
	 * <b>Display Name</b>: Department<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DEPARTMENT = "Department";

	/**
	 * <b>Data Field Name</b>: DosingMethod<br/>
	 * <br/>
	 * <b>Display Name</b>: Dosing Method<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DOSING_METHOD = "DosingMethod";

	/**
	 * <b>Data Field Name</b>: DosingType<br/>
	 * <br/>
	 * <b>Display Name</b>: Dosing Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DOSING_TYPE = "DosingType";

	/**
	 * <b>Data Field Name</b>: FeedingStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Feeding Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String FEEDING_STATUS = "FeedingStatus";

	/**
	 * <b>Data Field Name</b>: Gender<br/>
	 * <br/>
	 * <b>Display Name</b>: Gender<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String GENDER = "Gender";

	/**
	 * <b>Data Field Name</b>: IACUCProtocol<br/>
	 * <br/>
	 * <b>Display Name</b>: IACUC Protocol<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String IACUCPROTOCOL = "IACUCProtocol";

	/**
	 * <b>Data Field Name</b>: InfusionSite<br/>
	 * <br/>
	 * <b>Display Name</b>: Infusion Site<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String INFUSION_SITE = "InfusionSite";

	/**
	 * <b>Data Field Name</b>: Matrix<br/>
	 * <br/>
	 * <b>Display Name</b>: Matrix<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MATRIX = "Matrix";

	/**
	 * <b>Data Field Name</b>: PACTProtocol<br/>
	 * <br/>
	 * <b>Display Name</b>: PACT Protocol<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String PACTPROTOCOL = "PACTProtocol";

	/**
	 * <b>Data Field Name</b>: RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String RECORD_ID = "RecordId";

	/**
	 * <b>Data Field Name</b>: Route<br/>
	 * <br/>
	 * <b>Display Name</b>: Route<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ROUTE = "Route";

	/**
	 * <b>Data Field Name</b>: SamplingSite<br/>
	 * <br/>
	 * <b>Display Name</b>: Sampling Site<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SAMPLING_SITE = "SamplingSite";

	/**
	 * <b>Data Field Name</b>: Species<br/>
	 * <br/>
	 * <b>Display Name</b>: Species<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SPECIES = "Species";

	/**
	 * <b>Data Field Name</b>: Strain<br/>
	 * <br/>
	 * <b>Display Name</b>: Strain<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String STRAIN = "Strain";

	/**
	 * <b>Data Field Name</b>: Tier<br/>
	 * <br/>
	 * <b>Display Name</b>: Tier<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String TIER = "Tier";

	/**
	 * <b>Data Field Name</b>: TimePoints<br/>
	 * <br/>
	 * <b>Display Name</b>: Time Points<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String TIME_POINTS = "TimePoints";

	/**
	 * <b>Data Field Name</b>: Vehicle<br/>
	 * <br/>
	 * <b>Display Name</b>: Vehicle<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String VEHICLE = "Vehicle";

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

	protected InVivoAssayMappingModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ANIMAL_USAGE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AnimalUsage<br/>
	 * <br/>
	 * <b>Display Name</b>: Animal Usage<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AnimalUsage" field
	 */
	public String getAnimalUsage() {
		return getField(ANIMAL_USAGE);
	}
	
	/**
	 * Sets the value stored on the {@link #ANIMAL_USAGE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AnimalUsage<br/>
	 * <br/>
	 * <b>Display Name</b>: Animal Usage<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AnimalUsage" field
	 */
	public void setAnimalUsage(String value) {
		setField(ANIMAL_USAGE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ANTICOAGULANT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Anticoagulant<br/>
	 * <br/>
	 * <b>Display Name</b>: Anticoagulant<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Anticoagulant" field
	 */
	public String getAnticoagulant() {
		return getField(ANTICOAGULANT);
	}
	
	/**
	 * Sets the value stored on the {@link #ANTICOAGULANT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Anticoagulant<br/>
	 * <br/>
	 * <b>Display Name</b>: Anticoagulant<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Anticoagulant" field
	 */
	public void setAnticoagulant(String value) {
		setField(ANTICOAGULANT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ASSAY_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AssayType<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AssayType" field
	 */
	public String getAssayType() {
		return getField(ASSAY_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #ASSAY_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AssayType<br/>
	 * <br/>
	 * <b>Display Name</b>: Assay Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AssayType" field
	 */
	public void setAssayType(String value) {
		setField(ASSAY_TYPE, value);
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
	 * Retrieves the value stored on the {@link #DEPARTMENT} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Department<br/>
	 * <br/>
	 * <b>Display Name</b>: Department<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Department" field
	 */
	public String getDepartment() {
		return getField(DEPARTMENT);
	}
	
	/**
	 * Sets the value stored on the {@link #DEPARTMENT} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Department<br/>
	 * <br/>
	 * <b>Display Name</b>: Department<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Department" field
	 */
	public void setDepartment(String value) {
		setField(DEPARTMENT, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DOSING_METHOD} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DosingMethod<br/>
	 * <br/>
	 * <b>Display Name</b>: Dosing Method<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DosingMethod" field
	 */
	public String getDosingMethod() {
		return getField(DOSING_METHOD);
	}
	
	/**
	 * Sets the value stored on the {@link #DOSING_METHOD} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DosingMethod<br/>
	 * <br/>
	 * <b>Display Name</b>: Dosing Method<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DosingMethod" field
	 */
	public void setDosingMethod(String value) {
		setField(DOSING_METHOD, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DOSING_TYPE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DosingType<br/>
	 * <br/>
	 * <b>Display Name</b>: Dosing Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DosingType" field
	 */
	public String getDosingType() {
		return getField(DOSING_TYPE);
	}
	
	/**
	 * Sets the value stored on the {@link #DOSING_TYPE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DosingType<br/>
	 * <br/>
	 * <b>Display Name</b>: Dosing Type<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DosingType" field
	 */
	public void setDosingType(String value) {
		setField(DOSING_TYPE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FEEDING_STATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FeedingStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Feeding Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "FeedingStatus" field
	 */
	public String getFeedingStatus() {
		return getField(FEEDING_STATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #FEEDING_STATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FeedingStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Feeding Status<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "FeedingStatus" field
	 */
	public void setFeedingStatus(String value) {
		setField(FEEDING_STATUS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #GENDER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Gender<br/>
	 * <br/>
	 * <b>Display Name</b>: Gender<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Gender" field
	 */
	public String getGender() {
		return getField(GENDER);
	}
	
	/**
	 * Sets the value stored on the {@link #GENDER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Gender<br/>
	 * <br/>
	 * <b>Display Name</b>: Gender<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Gender" field
	 */
	public void setGender(String value) {
		setField(GENDER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #IACUCPROTOCOL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: IACUCProtocol<br/>
	 * <br/>
	 * <b>Display Name</b>: IACUC Protocol<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "IACUCProtocol" field
	 */
	public String getIACUCProtocol() {
		return getField(IACUCPROTOCOL);
	}
	
	/**
	 * Sets the value stored on the {@link #IACUCPROTOCOL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: IACUCProtocol<br/>
	 * <br/>
	 * <b>Display Name</b>: IACUC Protocol<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "IACUCProtocol" field
	 */
	public void setIACUCProtocol(String value) {
		setField(IACUCPROTOCOL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #INFUSION_SITE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: InfusionSite<br/>
	 * <br/>
	 * <b>Display Name</b>: Infusion Site<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "InfusionSite" field
	 */
	public String getInfusionSite() {
		return getField(INFUSION_SITE);
	}
	
	/**
	 * Sets the value stored on the {@link #INFUSION_SITE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: InfusionSite<br/>
	 * <br/>
	 * <b>Display Name</b>: Infusion Site<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "InfusionSite" field
	 */
	public void setInfusionSite(String value) {
		setField(INFUSION_SITE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MATRIX} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Matrix<br/>
	 * <br/>
	 * <b>Display Name</b>: Matrix<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Matrix" field
	 */
	public String getMatrix() {
		return getField(MATRIX);
	}
	
	/**
	 * Sets the value stored on the {@link #MATRIX} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Matrix<br/>
	 * <br/>
	 * <b>Display Name</b>: Matrix<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Matrix" field
	 */
	public void setMatrix(String value) {
		setField(MATRIX, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PACTPROTOCOL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PACTProtocol<br/>
	 * <br/>
	 * <b>Display Name</b>: PACT Protocol<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "PACTProtocol" field
	 */
	public String getPACTProtocol() {
		return getField(PACTPROTOCOL);
	}
	
	/**
	 * Sets the value stored on the {@link #PACTPROTOCOL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PACTProtocol<br/>
	 * <br/>
	 * <b>Display Name</b>: PACT Protocol<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "PACTProtocol" field
	 */
	public void setPACTProtocol(String value) {
		setField(PACTPROTOCOL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ROUTE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Route<br/>
	 * <br/>
	 * <b>Display Name</b>: Route<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Route" field
	 */
	public String getRoute() {
		return getField(ROUTE);
	}
	
	/**
	 * Sets the value stored on the {@link #ROUTE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Route<br/>
	 * <br/>
	 * <b>Display Name</b>: Route<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Route" field
	 */
	public void setRoute(String value) {
		setField(ROUTE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SAMPLING_SITE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SamplingSite<br/>
	 * <br/>
	 * <b>Display Name</b>: Sampling Site<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SamplingSite" field
	 */
	public String getSamplingSite() {
		return getField(SAMPLING_SITE);
	}
	
	/**
	 * Sets the value stored on the {@link #SAMPLING_SITE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SamplingSite<br/>
	 * <br/>
	 * <b>Display Name</b>: Sampling Site<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SamplingSite" field
	 */
	public void setSamplingSite(String value) {
		setField(SAMPLING_SITE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SPECIES} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Species<br/>
	 * <br/>
	 * <b>Display Name</b>: Species<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Species" field
	 */
	public String getSpecies() {
		return getField(SPECIES);
	}
	
	/**
	 * Sets the value stored on the {@link #SPECIES} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Species<br/>
	 * <br/>
	 * <b>Display Name</b>: Species<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Species" field
	 */
	public void setSpecies(String value) {
		setField(SPECIES, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #STRAIN} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Strain<br/>
	 * <br/>
	 * <b>Display Name</b>: Strain<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Strain" field
	 */
	public String getStrain() {
		return getField(STRAIN);
	}
	
	/**
	 * Sets the value stored on the {@link #STRAIN} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Strain<br/>
	 * <br/>
	 * <b>Display Name</b>: Strain<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Strain" field
	 */
	public void setStrain(String value) {
		setField(STRAIN, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TIER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Tier<br/>
	 * <br/>
	 * <b>Display Name</b>: Tier<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Tier" field
	 */
	public String getTier() {
		return getField(TIER);
	}
	
	/**
	 * Sets the value stored on the {@link #TIER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Tier<br/>
	 * <br/>
	 * <b>Display Name</b>: Tier<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Tier" field
	 */
	public void setTier(String value) {
		setField(TIER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TIME_POINTS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TimePoints<br/>
	 * <br/>
	 * <b>Display Name</b>: Time Points<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "TimePoints" field
	 */
	public String getTimePoints() {
		return getField(TIME_POINTS);
	}
	
	/**
	 * Sets the value stored on the {@link #TIME_POINTS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TimePoints<br/>
	 * <br/>
	 * <b>Display Name</b>: Time Points<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "TimePoints" field
	 */
	public void setTimePoints(String value) {
		setField(TIME_POINTS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #VEHICLE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Vehicle<br/>
	 * <br/>
	 * <b>Display Name</b>: Vehicle<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Vehicle" field
	 */
	public String getVehicle() {
		return getField(VEHICLE);
	}
	
	/**
	 * Sets the value stored on the {@link #VEHICLE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Vehicle<br/>
	 * <br/>
	 * <b>Display Name</b>: Vehicle<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Vehicle" field
	 */
	public void setVehicle(String value) {
		setField(VEHICLE, value);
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