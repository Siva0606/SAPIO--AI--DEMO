package com.velox.training.model;

import com.velox.sapio.commons.exemplar.recordmodel.annotation.ExemplarDataTypeModel;
import com.velox.sapio.commons.exemplar.recordmodel.record.AbstractRecordModelWrapper;
import com.velox.sapio.commons.exemplar.recordmodel.record.RecordModel;
import com.velox.util.time.DateRange;
/**
 * Automatically generated class for: Request
 */
@ExemplarDataTypeModel(dataTypeName="Request")
public class RequestModel extends AbstractRecordModelWrapper {

	/**
	 * The name of the Data Type this class represents
	 */
	public static final String DATA_TYPE_NAME = "Request";

	/**
	 * <b>Data Field Name</b>: AccessionerUsername<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioner Username<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ACCESSIONER_USERNAME = "AccessionerUsername";

	/**
	 * <b>Data Field Name</b>: AccessioningDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioning Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ACCESSIONING_DATE = "AccessioningDate";

	/**
	 * <b>Data Field Name</b>: AddSamplesMethod<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Creation or Selection Method<br/>
	 * <br/>
	 * <b>Description</b>: For this request this field will indicate how samples are to be added to it.  Samples can be loaded from a spreadsheet, pulled from the Exemplar BioBank or Manually added.
	 */
	public static final String ADD_SAMPLES_METHOD = "AddSamplesMethod";

	/**
	 * <b>Data Field Name</b>: ArePoolsIncluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Are Pools Included?<br/>
	 * <br/>
	 * <b>Description</b>: Are there Libraries you are adding to this request actually library pools?
	 */
	public static final String ARE_POOLS_INCLUDED = "ArePoolsIncluded";

	/**
	 * <b>Data Field Name</b>: AreSamplesLibraries<br/>
	 * <br/>
	 * <b>Display Name</b>: Are Samples Libraries?<br/>
	 * <br/>
	 * <b>Description</b>: Are samples that are to be added to this request Libraries?
	 */
	public static final String ARE_SAMPLES_LIBRARIES = "AreSamplesLibraries";

	/**
	 * <b>Data Field Name</b>: Comments<br/>
	 * <br/>
	 * <b>Display Name</b>: Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String COMMENTS = "Comments";

	/**
	 * <b>Data Field Name</b>: CompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when all the samples in this Request completed processing.
	 */
	public static final String COMPLETED_DATE = "CompletedDate";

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
	 * <b>Data Field Name</b>: DataVerificationCompleted<br/>
	 * <br/>
	 * <b>Display Name</b>: Data Verification Completed?<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DATA_VERIFICATION_COMPLETED = "DataVerificationCompleted";

	/**
	 * <b>Data Field Name</b>: DataVerificationFollowUp<br/>
	 * <br/>
	 * <b>Display Name</b>: Force Data Verification Follow Up<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String DATA_VERIFICATION_FOLLOW_UP = "DataVerificationFollowUp";

	/**
	 * <b>Data Field Name</b>: DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String DATE_CREATED = "DateCreated";

	/**
	 * <b>Data Field Name</b>: DiagnosisDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Diagnosis Date<br/>
	 * <br/>
	 * <b>Description</b>: Diagnosis Date
	 */
	public static final String DIAGNOSIS_DATE = "DiagnosisDate";

	/**
	 * <b>Data Field Name</b>: DisableRequetFields<br/>
	 * <br/>
	 * <b>Display Name</b>: Disable Request Fields<br/>
	 * <br/>
	 * <b>Description</b>: Boolean value that disables request fields which should be marked as read-only when the request is submitted
	 */
	public static final String DISABLE_REQUET_FIELDS = "DisableRequetFields";

	/**
	 * <b>Data Field Name</b>: ExemplarRequestStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioning Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the test order as determined by paperwork verification.
	 */
	public static final String EXEMPLAR_REQUEST_STATUS = "ExemplarRequestStatus";

	/**
	 * <b>Data Field Name</b>: FollowUp<br/>
	 * <br/>
	 * <b>Display Name</b>: Force Follow Up<br/>
	 * <br/>
	 * <b>Description</b>: Missing information is present in the file and a follow up review is required.
	 */
	public static final String FOLLOW_UP = "FollowUp";

	/**
	 * <b>Data Field Name</b>: InProcessDate<br/>
	 * <br/>
	 * <b>Display Name</b>: In Process Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when the first sample from this Request entered into a process tracking workflow.
	 */
	public static final String IN_PROCESS_DATE = "InProcessDate";

	/**
	 * <b>Data Field Name</b>: IsModifiedAfterAccession<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Modified After Accession?<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String IS_MODIFIED_AFTER_ACCESSION = "IsModifiedAfterAccession";

	/**
	 * <b>Data Field Name</b>: IsProcessingAccession<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Processing Accession<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String IS_PROCESSING_ACCESSION = "IsProcessingAccession";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.ClinicalHistory<br/>
	 * <br/>
	 * <b>Display Name</b>: Clinical History<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MDX_FORM_EXAMPLE_CLINICAL_HISTORY = "MDxFormExample.ClinicalHistory";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.CollectionDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Collection Date Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MDX_FORM_EXAMPLE_COLLECTION_DATE_TIME = "MDxFormExample.CollectionDateTime";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 */
	public static final String MDX_FORM_EXAMPLE_CREATED_BY = "MDxFormExample.CreatedBy";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 */
	public static final String MDX_FORM_EXAMPLE_DATA_RECORD_NAME = "MDxFormExample.DataRecordName";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 */
	public static final String MDX_FORM_EXAMPLE_DATE_CREATED = "MDxFormExample.DateCreated";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.Diagnosis<br/>
	 * <br/>
	 * <b>Display Name</b>: Diagnosis<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MDX_FORM_EXAMPLE_DIAGNOSIS = "MDxFormExample.Diagnosis";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.DoctorSignature<br/>
	 * <br/>
	 * <b>Display Name</b>: Doctor Signature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MDX_FORM_EXAMPLE_DOCTOR_SIGNATURE = "MDxFormExample.DoctorSignature";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.Medications<br/>
	 * <br/>
	 * <b>Display Name</b>: Medications<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MDX_FORM_EXAMPLE_MEDICATIONS = "MDxFormExample.Medications";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String MDX_FORM_EXAMPLE_RECORD_ID = "MDxFormExample.RecordId";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.SignatureDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MDX_FORM_EXAMPLE_SIGNATURE_DATE = "MDxFormExample.SignatureDate";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 */
	public static final String MDX_FORM_EXAMPLE_VELOX_LAST_MODIFIED_BY = "MDxFormExample.VeloxLastModifiedBy";

	/**
	 * <b>Data Field Name</b>: MDxFormExample.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 */
	public static final String MDX_FORM_EXAMPLE_VELOX_LAST_MODIFIED_DATE = "MDxFormExample.VeloxLastModifiedDate";

	/**
	 * <b>Data Field Name</b>: MedventID<br/>
	 * <br/>
	 * <b>Display Name</b>: Medvent ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MEDVENT_ID = "MedventID";

	/**
	 * <b>Data Field Name</b>: ModificationCreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MODIFICATION_CREATED_BY = "ModificationCreatedBy";

	/**
	 * <b>Data Field Name</b>: ModificationCreatedDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Created Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MODIFICATION_CREATED_DATE_TIME = "ModificationCreatedDateTime";

	/**
	 * <b>Data Field Name</b>: ModificationEntryBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MODIFICATION_ENTRY_BY = "ModificationEntryBy";

	/**
	 * <b>Data Field Name</b>: ModificationEntryDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MODIFICATION_ENTRY_DATE_TIME = "ModificationEntryDateTime";

	/**
	 * <b>Data Field Name</b>: ModificationLastBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MODIFICATION_LAST_BY = "ModificationLastBy";

	/**
	 * <b>Data Field Name</b>: ModificationLastDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MODIFICATION_LAST_DATE_TIME = "ModificationLastDateTime";

	/**
	 * <b>Data Field Name</b>: ModificationVerifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Verification By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MODIFICATION_VERIFIED_BY = "ModificationVerifiedBy";

	/**
	 * <b>Data Field Name</b>: ModificationVerifiedDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Verified Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String MODIFICATION_VERIFIED_DATE_TIME = "ModificationVerifiedDateTime";

	/**
	 * <b>Data Field Name</b>: NumOfDocPages<br/>
	 * <br/>
	 * <b>Display Name</b>: Number of Pages of Paper Documents Received<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String NUM_OF_DOC_PAGES = "NumOfDocPages";

	/**
	 * <b>Data Field Name</b>: NumberOfSamples<br/>
	 * <br/>
	 * <b>Display Name</b>: Number Of Samples<br/>
	 * <br/>
	 * <b>Description</b>: The number of samples that are to be created or are expected to be a part of this Request.  Only relevant when manual method is selected.
	 */
	public static final String NUMBER_OF_SAMPLES = "NumberOfSamples";

	/**
	 * <b>Data Field Name</b>: OrganizationName<br/>
	 * <br/>
	 * <b>Display Name</b>: Organization Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String ORGANIZATION_NAME = "OrganizationName";

	/**
	 * <b>Data Field Name</b>: OrganizationRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Organization Record ID<br/>
	 * <br/>
	 * <b>Description</b>: Record ID of related Organization
	 */
	public static final String ORGANIZATION_RECORD_ID = "OrganizationRecordId";

	/**
	 * <b>Data Field Name</b>: PartiallyReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Partially Received Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when the first sample was received for this Request.
	 */
	public static final String PARTIALLY_RECEIVED_DATE = "PartiallyReceivedDate";

	/**
	 * <b>Data Field Name</b>: PhysicianSignature<br/>
	 * <br/>
	 * <b>Display Name</b>: Physician Signature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String PHYSICIAN_SIGNATURE = "PhysicianSignature";

	/**
	 * <b>Data Field Name</b>: PrimaryPhysicanName<br/>
	 * <br/>
	 * <b>Display Name</b>: Primary Physician Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String PRIMARY_PHYSICAN_NAME = "PrimaryPhysicanName";

	/**
	 * <b>Data Field Name</b>: PrimaryPhysicianRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Primary Physician Record ID<br/>
	 * <br/>
	 * <b>Description</b>: Record ID of related Primary Physician
	 */
	public static final String PRIMARY_PHYSICIAN_RECORD_ID = "PrimaryPhysicianRecordId";

	/**
	 * <b>Data Field Name</b>: ReadyForReporting<br/>
	 * <br/>
	 * <b>Display Name</b>: Ready For Reporting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String READY_FOR_REPORTING = "ReadyForReporting";

	/**
	 * <b>Data Field Name</b>: ReceivedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Received By<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String RECEIVED_BY = "ReceivedBy";

	/**
	 * <b>Data Field Name</b>: ReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Received Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when all the samples in the Request have been received.
	 */
	public static final String RECEIVED_DATE = "ReceivedDate";

	/**
	 * <b>Data Field Name</b>: RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 */
	public static final String RECORD_ID = "RecordId";

	/**
	 * <b>Data Field Name</b>: RequestApproved<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Approved<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String REQUEST_APPROVED = "RequestApproved";

	/**
	 * <b>Data Field Name</b>: RequestDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that the Request was requested.
	 */
	public static final String REQUEST_DATE = "RequestDate";

	/**
	 * <b>Data Field Name</b>: RequestId<br/>
	 * <br/>
	 * <b>Display Name</b>: Request ID<br/>
	 * <br/>
	 * <b>Description</b>: The primary identifier for this Request. Typically used as the prefix for the Sample IDs of the samples created under this Request.
	 */
	public static final String REQUEST_ID = "RequestId";

	/**
	 * <b>Data Field Name</b>: RequestName<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Name<br/>
	 * <br/>
	 * <b>Description</b>: The descriptive name of the Request. This can be modified to be meaningful per organization.
	 */
	public static final String REQUEST_NAME = "RequestName";

	/**
	 * <b>Data Field Name</b>: RequesterEmail<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Email<br/>
	 * <br/>
	 * <b>Description</b>: The email of the initializing user.
	 */
	public static final String REQUESTER_EMAIL = "RequesterEmail";

	/**
	 * <b>Data Field Name</b>: RequesterName<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Name<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who initiated the Request.
	 */
	public static final String REQUESTER_NAME = "RequesterName";

	/**
	 * <b>Data Field Name</b>: RequesterOrganization<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Organization<br/>
	 * <br/>
	 * <b>Description</b>: The organization the initializing user is from.
	 */
	public static final String REQUESTER_ORGANIZATION = "RequesterOrganization";

	/**
	 * <b>Data Field Name</b>: RequesterPhoneNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Phone Number<br/>
	 * <br/>
	 * <b>Description</b>: The phone number of the initializing user.
	 */
	public static final String REQUESTER_PHONE_NUMBER = "RequesterPhoneNumber";

	/**
	 * <b>Data Field Name</b>: RequireVerification<br/>
	 * <br/>
	 * <b>Display Name</b>: Require Verification for Processing<br/>
	 * <br/>
	 * <b>Description</b>: Does the associated Samples require verification of this Test Order in order to be processed?
	 */
	public static final String REQUIRE_VERIFICATION = "RequireVerification";

	/**
	 * <b>Data Field Name</b>: SecondaryRequestStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Test Order Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the test order as determined by its overall state.
	 */
	public static final String SECONDARY_REQUEST_STATUS = "SecondaryRequestStatus";

	/**
	 * <b>Data Field Name</b>: ShipmentReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Shipment Received Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SHIPMENT_RECEIVED_DATE = "ShipmentReceivedDate";

	/**
	 * <b>Data Field Name</b>: ShipmentTrackingNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Tracking Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SHIPMENT_TRACKING_NUMBER = "ShipmentTrackingNumber";

	/**
	 * <b>Data Field Name</b>: ShippingOption<br/>
	 * <br/>
	 * <b>Display Name</b>: Shipping Option<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SHIPPING_OPTION = "ShippingOption";

	/**
	 * <b>Data Field Name</b>: SignatureDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 */
	public static final String SIGNATURE_DATE = "SignatureDate";

	/**
	 * <b>Data Field Name</b>: Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the Request as determined by the aggregate of the statuses of all the samples in this Request.
	 */
	public static final String STATUS = "Status";

	/**
	 * <b>Data Field Name</b>: TATFromInProcessing<br/>
	 * <br/>
	 * <b>Display Name</b>: TAT From Processing<br/>
	 * <br/>
	 * <b>Description</b>: The total Turn Around Time from In Process to Completed.
	 */
	public static final String TATFROM_IN_PROCESSING = "TATFromInProcessing";

	/**
	 * <b>Data Field Name</b>: TATFromReceiving<br/>
	 * <br/>
	 * <b>Display Name</b>: TAT from Receiving<br/>
	 * <br/>
	 * <b>Description</b>: The total Turn Around Time from Receiving to Completed.
	 */
	public static final String TATFROM_RECEIVING = "TATFromReceiving";

	/**
	 * <b>Data Field Name</b>: TestForm<br/>
	 * <br/>
	 * <b>Display Name</b>: Test Order Form<br/>
	 * <br/>
	 * <b>Description</b>: Test Order Form
	 */
	public static final String TEST_FORM = "TestForm";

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

	protected RequestModel(RecordModel backingModel) {
		super(backingModel);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ACCESSIONER_USERNAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AccessionerUsername<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioner Username<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AccessionerUsername" field
	 */
	public String getAccessionerUsername() {
		return getField(ACCESSIONER_USERNAME);
	}
	
	/**
	 * Sets the value stored on the {@link #ACCESSIONER_USERNAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AccessionerUsername<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioner Username<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AccessionerUsername" field
	 */
	public void setAccessionerUsername(String value) {
		setField(ACCESSIONER_USERNAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ACCESSIONING_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AccessioningDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioning Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "AccessioningDate" field
	 */
	public Long getAccessioningDate() {
		return getField(ACCESSIONING_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #ACCESSIONING_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AccessioningDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioning Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "AccessioningDate" field
	 */
	public void setAccessioningDate(Long value) {
		setField(ACCESSIONING_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ADD_SAMPLES_METHOD} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AddSamplesMethod<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Creation or Selection Method<br/>
	 * <br/>
	 * <b>Description</b>: For this request this field will indicate how samples are to be added to it.  Samples can be loaded from a spreadsheet, pulled from the Exemplar BioBank or Manually added.
	 * 
	 * @return the value stored on the "AddSamplesMethod" field
	 */
	public String getAddSamplesMethod() {
		return getField(ADD_SAMPLES_METHOD);
	}
	
	/**
	 * Sets the value stored on the {@link #ADD_SAMPLES_METHOD} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AddSamplesMethod<br/>
	 * <br/>
	 * <b>Display Name</b>: Sample Creation or Selection Method<br/>
	 * <br/>
	 * <b>Description</b>: For this request this field will indicate how samples are to be added to it.  Samples can be loaded from a spreadsheet, pulled from the Exemplar BioBank or Manually added.
	 * 
	 * @param value The value to set on the "AddSamplesMethod" field
	 */
	public void setAddSamplesMethod(String value) {
		setField(ADD_SAMPLES_METHOD, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ARE_POOLS_INCLUDED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ArePoolsIncluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Are Pools Included?<br/>
	 * <br/>
	 * <b>Description</b>: Are there Libraries you are adding to this request actually library pools?
	 * 
	 * @return the value stored on the "ArePoolsIncluded" field
	 */
	public Boolean getArePoolsIncluded() {
		return getField(ARE_POOLS_INCLUDED);
	}
	
	/**
	 * Sets the value stored on the {@link #ARE_POOLS_INCLUDED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ArePoolsIncluded<br/>
	 * <br/>
	 * <b>Display Name</b>: Are Pools Included?<br/>
	 * <br/>
	 * <b>Description</b>: Are there Libraries you are adding to this request actually library pools?
	 * 
	 * @param value The value to set on the "ArePoolsIncluded" field
	 */
	public void setArePoolsIncluded(Boolean value) {
		setField(ARE_POOLS_INCLUDED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ARE_SAMPLES_LIBRARIES} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AreSamplesLibraries<br/>
	 * <br/>
	 * <b>Display Name</b>: Are Samples Libraries?<br/>
	 * <br/>
	 * <b>Description</b>: Are samples that are to be added to this request Libraries?
	 * 
	 * @return the value stored on the "AreSamplesLibraries" field
	 */
	public Boolean getAreSamplesLibraries() {
		return getField(ARE_SAMPLES_LIBRARIES);
	}
	
	/**
	 * Sets the value stored on the {@link #ARE_SAMPLES_LIBRARIES} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: AreSamplesLibraries<br/>
	 * <br/>
	 * <b>Display Name</b>: Are Samples Libraries?<br/>
	 * <br/>
	 * <b>Description</b>: Are samples that are to be added to this request Libraries?
	 * 
	 * @param value The value to set on the "AreSamplesLibraries" field
	 */
	public void setAreSamplesLibraries(Boolean value) {
		setField(ARE_SAMPLES_LIBRARIES, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #COMMENTS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Comments<br/>
	 * <br/>
	 * <b>Display Name</b>: Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "Comments" field
	 */
	public String getComments() {
		return getField(COMMENTS);
	}
	
	/**
	 * Sets the value stored on the {@link #COMMENTS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Comments<br/>
	 * <br/>
	 * <b>Display Name</b>: Comments<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "Comments" field
	 */
	public void setComments(String value) {
		setField(COMMENTS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #COMPLETED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when all the samples in this Request completed processing.
	 * 
	 * @return the value stored on the "CompletedDate" field
	 */
	public Long getCompletedDate() {
		return getField(COMPLETED_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #COMPLETED_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: CompletedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Completed Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when all the samples in this Request completed processing.
	 * 
	 * @param value The value to set on the "CompletedDate" field
	 */
	public void setCompletedDate(Long value) {
		setField(COMPLETED_DATE, value);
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
	 * Retrieves the value stored on the {@link #DATA_VERIFICATION_COMPLETED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DataVerificationCompleted<br/>
	 * <br/>
	 * <b>Display Name</b>: Data Verification Completed?<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DataVerificationCompleted" field
	 */
	public Boolean getDataVerificationCompleted() {
		return getField(DATA_VERIFICATION_COMPLETED);
	}
	
	/**
	 * Sets the value stored on the {@link #DATA_VERIFICATION_COMPLETED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DataVerificationCompleted<br/>
	 * <br/>
	 * <b>Display Name</b>: Data Verification Completed?<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DataVerificationCompleted" field
	 */
	public void setDataVerificationCompleted(Boolean value) {
		setField(DATA_VERIFICATION_COMPLETED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DATA_VERIFICATION_FOLLOW_UP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DataVerificationFollowUp<br/>
	 * <br/>
	 * <b>Display Name</b>: Force Data Verification Follow Up<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "DataVerificationFollowUp" field
	 */
	public Boolean getDataVerificationFollowUp() {
		return getField(DATA_VERIFICATION_FOLLOW_UP);
	}
	
	/**
	 * Sets the value stored on the {@link #DATA_VERIFICATION_FOLLOW_UP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DataVerificationFollowUp<br/>
	 * <br/>
	 * <b>Display Name</b>: Force Data Verification Follow Up<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "DataVerificationFollowUp" field
	 */
	public void setDataVerificationFollowUp(Boolean value) {
		setField(DATA_VERIFICATION_FOLLOW_UP, value);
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
	 * Retrieves the value stored on the {@link #DIAGNOSIS_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DiagnosisDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Diagnosis Date<br/>
	 * <br/>
	 * <b>Description</b>: Diagnosis Date
	 * 
	 * @return the value stored on the "DiagnosisDate" field
	 */
	public Long getDiagnosisDate() {
		return getField(DIAGNOSIS_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #DIAGNOSIS_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DiagnosisDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Diagnosis Date<br/>
	 * <br/>
	 * <b>Description</b>: Diagnosis Date
	 * 
	 * @param value The value to set on the "DiagnosisDate" field
	 */
	public void setDiagnosisDate(Long value) {
		setField(DIAGNOSIS_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #DISABLE_REQUET_FIELDS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DisableRequetFields<br/>
	 * <br/>
	 * <b>Display Name</b>: Disable Request Fields<br/>
	 * <br/>
	 * <b>Description</b>: Boolean value that disables request fields which should be marked as read-only when the request is submitted
	 * 
	 * @return the value stored on the "DisableRequetFields" field
	 */
	public Boolean getDisableRequetFields() {
		return getField(DISABLE_REQUET_FIELDS);
	}
	
	/**
	 * Sets the value stored on the {@link #DISABLE_REQUET_FIELDS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: DisableRequetFields<br/>
	 * <br/>
	 * <b>Display Name</b>: Disable Request Fields<br/>
	 * <br/>
	 * <b>Description</b>: Boolean value that disables request fields which should be marked as read-only when the request is submitted
	 * 
	 * @param value The value to set on the "DisableRequetFields" field
	 */
	public void setDisableRequetFields(Boolean value) {
		setField(DISABLE_REQUET_FIELDS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #EXEMPLAR_REQUEST_STATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ExemplarRequestStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioning Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the test order as determined by paperwork verification.
	 * 
	 * @return the value stored on the "ExemplarRequestStatus" field
	 */
	public String getExemplarRequestStatus() {
		return getField(EXEMPLAR_REQUEST_STATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #EXEMPLAR_REQUEST_STATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ExemplarRequestStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Accessioning Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the test order as determined by paperwork verification.
	 * 
	 * @param value The value to set on the "ExemplarRequestStatus" field
	 */
	public void setExemplarRequestStatus(String value) {
		setField(EXEMPLAR_REQUEST_STATUS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #FOLLOW_UP} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FollowUp<br/>
	 * <br/>
	 * <b>Display Name</b>: Force Follow Up<br/>
	 * <br/>
	 * <b>Description</b>: Missing information is present in the file and a follow up review is required.
	 * 
	 * @return the value stored on the "FollowUp" field
	 */
	public Boolean getFollowUp() {
		return getField(FOLLOW_UP);
	}
	
	/**
	 * Sets the value stored on the {@link #FOLLOW_UP} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: FollowUp<br/>
	 * <br/>
	 * <b>Display Name</b>: Force Follow Up<br/>
	 * <br/>
	 * <b>Description</b>: Missing information is present in the file and a follow up review is required.
	 * 
	 * @param value The value to set on the "FollowUp" field
	 */
	public void setFollowUp(Boolean value) {
		setField(FOLLOW_UP, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #IN_PROCESS_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: InProcessDate<br/>
	 * <br/>
	 * <b>Display Name</b>: In Process Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when the first sample from this Request entered into a process tracking workflow.
	 * 
	 * @return the value stored on the "InProcessDate" field
	 */
	public Long getInProcessDate() {
		return getField(IN_PROCESS_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #IN_PROCESS_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: InProcessDate<br/>
	 * <br/>
	 * <b>Display Name</b>: In Process Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when the first sample from this Request entered into a process tracking workflow.
	 * 
	 * @param value The value to set on the "InProcessDate" field
	 */
	public void setInProcessDate(Long value) {
		setField(IN_PROCESS_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #IS_MODIFIED_AFTER_ACCESSION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: IsModifiedAfterAccession<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Modified After Accession?<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "IsModifiedAfterAccession" field
	 */
	public Boolean getIsModifiedAfterAccession() {
		return getField(IS_MODIFIED_AFTER_ACCESSION);
	}
	
	/**
	 * Sets the value stored on the {@link #IS_MODIFIED_AFTER_ACCESSION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: IsModifiedAfterAccession<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Modified After Accession?<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "IsModifiedAfterAccession" field
	 */
	public void setIsModifiedAfterAccession(Boolean value) {
		setField(IS_MODIFIED_AFTER_ACCESSION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #IS_PROCESSING_ACCESSION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: IsProcessingAccession<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Processing Accession<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "IsProcessingAccession" field
	 */
	public Boolean getIsProcessingAccession() {
		return getField(IS_PROCESSING_ACCESSION);
	}
	
	/**
	 * Sets the value stored on the {@link #IS_PROCESSING_ACCESSION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: IsProcessingAccession<br/>
	 * <br/>
	 * <b>Display Name</b>: Is Processing Accession<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "IsProcessingAccession" field
	 */
	public void setIsProcessingAccession(Boolean value) {
		setField(IS_PROCESSING_ACCESSION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_CLINICAL_HISTORY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.ClinicalHistory<br/>
	 * <br/>
	 * <b>Display Name</b>: Clinical History<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MDxFormExample.ClinicalHistory" field
	 */
	public String getMDxFormExampleClinicalHistory() {
		return getField(MDX_FORM_EXAMPLE_CLINICAL_HISTORY);
	}
	
	/**
	 * Sets the value stored on the {@link #MDX_FORM_EXAMPLE_CLINICAL_HISTORY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.ClinicalHistory<br/>
	 * <br/>
	 * <b>Display Name</b>: Clinical History<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MDxFormExample.ClinicalHistory" field
	 */
	public void setMDxFormExampleClinicalHistory(String value) {
		setField(MDX_FORM_EXAMPLE_CLINICAL_HISTORY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_COLLECTION_DATE_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.CollectionDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Collection Date Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MDxFormExample.CollectionDateTime" field
	 */
	public Long getMDxFormExampleCollectionDateTime() {
		return getField(MDX_FORM_EXAMPLE_COLLECTION_DATE_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #MDX_FORM_EXAMPLE_COLLECTION_DATE_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.CollectionDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Collection Date Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MDxFormExample.CollectionDateTime" field
	 */
	public void setMDxFormExampleCollectionDateTime(Long value) {
		setField(MDX_FORM_EXAMPLE_COLLECTION_DATE_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.CreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who created this record
	 * 
	 * @return the value stored on the "MDxFormExample.CreatedBy" field
	 */
	public String getMDxFormExampleCreatedBy() {
		return getField(MDX_FORM_EXAMPLE_CREATED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_DATA_RECORD_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.DataRecordName<br/>
	 * <br/>
	 * <b>Display Name</b>: ID<br/>
	 * <br/>
	 * <b>Description</b>: The textual identifier or name for this data record.
	 * 
	 * @return the value stored on the "MDxFormExample.DataRecordName" field
	 */
	public String getMDxFormExampleDataRecordName() {
		return getField(MDX_FORM_EXAMPLE_DATA_RECORD_NAME);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_DATE_CREATED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.DateCreated<br/>
	 * <br/>
	 * <b>Display Name</b>: Date Created<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was created in or added to the system.
	 * 
	 * @return the value stored on the "MDxFormExample.DateCreated" field
	 */
	public Long getMDxFormExampleDateCreated() {
		return getField(MDX_FORM_EXAMPLE_DATE_CREATED);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_DIAGNOSIS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.Diagnosis<br/>
	 * <br/>
	 * <b>Display Name</b>: Diagnosis<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MDxFormExample.Diagnosis" field
	 */
	public String getMDxFormExampleDiagnosis() {
		return getField(MDX_FORM_EXAMPLE_DIAGNOSIS);
	}
	
	/**
	 * Sets the value stored on the {@link #MDX_FORM_EXAMPLE_DIAGNOSIS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.Diagnosis<br/>
	 * <br/>
	 * <b>Display Name</b>: Diagnosis<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MDxFormExample.Diagnosis" field
	 */
	public void setMDxFormExampleDiagnosis(String value) {
		setField(MDX_FORM_EXAMPLE_DIAGNOSIS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_DOCTOR_SIGNATURE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.DoctorSignature<br/>
	 * <br/>
	 * <b>Display Name</b>: Doctor Signature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MDxFormExample.DoctorSignature" field
	 */
	public Boolean getMDxFormExampleDoctorSignature() {
		return getField(MDX_FORM_EXAMPLE_DOCTOR_SIGNATURE);
	}
	
	/**
	 * Sets the value stored on the {@link #MDX_FORM_EXAMPLE_DOCTOR_SIGNATURE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.DoctorSignature<br/>
	 * <br/>
	 * <b>Display Name</b>: Doctor Signature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MDxFormExample.DoctorSignature" field
	 */
	public void setMDxFormExampleDoctorSignature(Boolean value) {
		setField(MDX_FORM_EXAMPLE_DOCTOR_SIGNATURE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_MEDICATIONS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.Medications<br/>
	 * <br/>
	 * <b>Display Name</b>: Medications<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MDxFormExample.Medications" field
	 */
	public String getMDxFormExampleMedications() {
		return getField(MDX_FORM_EXAMPLE_MEDICATIONS);
	}
	
	/**
	 * Sets the value stored on the {@link #MDX_FORM_EXAMPLE_MEDICATIONS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.Medications<br/>
	 * <br/>
	 * <b>Display Name</b>: Medications<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MDxFormExample.Medications" field
	 */
	public void setMDxFormExampleMedications(String value) {
		setField(MDX_FORM_EXAMPLE_MEDICATIONS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.RecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Record ID<br/>
	 * <br/>
	 * <b>Description</b>: The system-wide unique ID of this data record
	 * 
	 * @return the value stored on the "MDxFormExample.RecordId" field
	 */
	public Long getMDxFormExampleRecordId() {
		return getField(MDX_FORM_EXAMPLE_RECORD_ID);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_SIGNATURE_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.SignatureDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MDxFormExample.SignatureDate" field
	 */
	public Long getMDxFormExampleSignatureDate() {
		return getField(MDX_FORM_EXAMPLE_SIGNATURE_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #MDX_FORM_EXAMPLE_SIGNATURE_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.SignatureDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MDxFormExample.SignatureDate" field
	 */
	public void setMDxFormExampleSignatureDate(Long value) {
		setField(MDX_FORM_EXAMPLE_SIGNATURE_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_VELOX_LAST_MODIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.VeloxLastModifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who last modified this record
	 * 
	 * @return the value stored on the "MDxFormExample.VeloxLastModifiedBy" field
	 */
	public String getMDxFormExampleVeloxLastModifiedBy() {
		return getField(MDX_FORM_EXAMPLE_VELOX_LAST_MODIFIED_BY);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MDX_FORM_EXAMPLE_VELOX_LAST_MODIFIED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MDxFormExample.VeloxLastModifiedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that this Data Record was last modified in the system.
	 * 
	 * @return the value stored on the "MDxFormExample.VeloxLastModifiedDate" field
	 */
	public Long getMDxFormExampleVeloxLastModifiedDate() {
		return getField(MDX_FORM_EXAMPLE_VELOX_LAST_MODIFIED_DATE);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MEDVENT_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MedventID<br/>
	 * <br/>
	 * <b>Display Name</b>: Medvent ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "MedventID" field
	 */
	public String getMedventID() {
		return getField(MEDVENT_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #MEDVENT_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: MedventID<br/>
	 * <br/>
	 * <b>Display Name</b>: Medvent ID<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "MedventID" field
	 */
	public void setMedventID(String value) {
		setField(MEDVENT_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MODIFICATION_CREATED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationCreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ModificationCreatedBy" field
	 */
	public String getModificationCreatedBy() {
		return getField(MODIFICATION_CREATED_BY);
	}
	
	/**
	 * Sets the value stored on the {@link #MODIFICATION_CREATED_BY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationCreatedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Created By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ModificationCreatedBy" field
	 */
	public void setModificationCreatedBy(String value) {
		setField(MODIFICATION_CREATED_BY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MODIFICATION_CREATED_DATE_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationCreatedDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Created Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ModificationCreatedDateTime" field
	 */
	public Long getModificationCreatedDateTime() {
		return getField(MODIFICATION_CREATED_DATE_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #MODIFICATION_CREATED_DATE_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationCreatedDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Created Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ModificationCreatedDateTime" field
	 */
	public void setModificationCreatedDateTime(Long value) {
		setField(MODIFICATION_CREATED_DATE_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MODIFICATION_ENTRY_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationEntryBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ModificationEntryBy" field
	 */
	public String getModificationEntryBy() {
		return getField(MODIFICATION_ENTRY_BY);
	}
	
	/**
	 * Sets the value stored on the {@link #MODIFICATION_ENTRY_BY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationEntryBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ModificationEntryBy" field
	 */
	public void setModificationEntryBy(String value) {
		setField(MODIFICATION_ENTRY_BY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MODIFICATION_ENTRY_DATE_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationEntryDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ModificationEntryDateTime" field
	 */
	public Long getModificationEntryDateTime() {
		return getField(MODIFICATION_ENTRY_DATE_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #MODIFICATION_ENTRY_DATE_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationEntryDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Entry Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ModificationEntryDateTime" field
	 */
	public void setModificationEntryDateTime(Long value) {
		setField(MODIFICATION_ENTRY_DATE_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MODIFICATION_LAST_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationLastBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ModificationLastBy" field
	 */
	public String getModificationLastBy() {
		return getField(MODIFICATION_LAST_BY);
	}
	
	/**
	 * Sets the value stored on the {@link #MODIFICATION_LAST_BY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationLastBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Modified By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ModificationLastBy" field
	 */
	public void setModificationLastBy(String value) {
		setField(MODIFICATION_LAST_BY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MODIFICATION_LAST_DATE_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationLastDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ModificationLastDateTime" field
	 */
	public Long getModificationLastDateTime() {
		return getField(MODIFICATION_LAST_DATE_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #MODIFICATION_LAST_DATE_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationLastDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Last Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ModificationLastDateTime" field
	 */
	public void setModificationLastDateTime(Long value) {
		setField(MODIFICATION_LAST_DATE_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MODIFICATION_VERIFIED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationVerifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Verification By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ModificationVerifiedBy" field
	 */
	public String getModificationVerifiedBy() {
		return getField(MODIFICATION_VERIFIED_BY);
	}
	
	/**
	 * Sets the value stored on the {@link #MODIFICATION_VERIFIED_BY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationVerifiedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Verification By User<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ModificationVerifiedBy" field
	 */
	public void setModificationVerifiedBy(String value) {
		setField(MODIFICATION_VERIFIED_BY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #MODIFICATION_VERIFIED_DATE_TIME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationVerifiedDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Verified Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ModificationVerifiedDateTime" field
	 */
	public Long getModificationVerifiedDateTime() {
		return getField(MODIFICATION_VERIFIED_DATE_TIME);
	}
	
	/**
	 * Sets the value stored on the {@link #MODIFICATION_VERIFIED_DATE_TIME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ModificationVerifiedDateTime<br/>
	 * <br/>
	 * <b>Display Name</b>: Verified Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ModificationVerifiedDateTime" field
	 */
	public void setModificationVerifiedDateTime(Long value) {
		setField(MODIFICATION_VERIFIED_DATE_TIME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NUM_OF_DOC_PAGES} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NumOfDocPages<br/>
	 * <br/>
	 * <b>Display Name</b>: Number of Pages of Paper Documents Received<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "NumOfDocPages" field
	 */
	public Long getNumOfDocPages() {
		return getField(NUM_OF_DOC_PAGES);
	}
	
	/**
	 * Sets the value stored on the {@link #NUM_OF_DOC_PAGES} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NumOfDocPages<br/>
	 * <br/>
	 * <b>Display Name</b>: Number of Pages of Paper Documents Received<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "NumOfDocPages" field
	 */
	public void setNumOfDocPages(Long value) {
		setField(NUM_OF_DOC_PAGES, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #NUMBER_OF_SAMPLES} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NumberOfSamples<br/>
	 * <br/>
	 * <b>Display Name</b>: Number Of Samples<br/>
	 * <br/>
	 * <b>Description</b>: The number of samples that are to be created or are expected to be a part of this Request.  Only relevant when manual method is selected.
	 * 
	 * @return the value stored on the "NumberOfSamples" field
	 */
	public Long getNumberOfSamples() {
		return getField(NUMBER_OF_SAMPLES);
	}
	
	/**
	 * Sets the value stored on the {@link #NUMBER_OF_SAMPLES} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: NumberOfSamples<br/>
	 * <br/>
	 * <b>Display Name</b>: Number Of Samples<br/>
	 * <br/>
	 * <b>Description</b>: The number of samples that are to be created or are expected to be a part of this Request.  Only relevant when manual method is selected.
	 * 
	 * @param value The value to set on the "NumberOfSamples" field
	 */
	public void setNumberOfSamples(Long value) {
		setField(NUMBER_OF_SAMPLES, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ORGANIZATION_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OrganizationName<br/>
	 * <br/>
	 * <b>Display Name</b>: Organization Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "OrganizationName" field
	 */
	public String getOrganizationName() {
		return getField(ORGANIZATION_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #ORGANIZATION_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OrganizationName<br/>
	 * <br/>
	 * <b>Display Name</b>: Organization Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "OrganizationName" field
	 */
	public void setOrganizationName(String value) {
		setField(ORGANIZATION_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #ORGANIZATION_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OrganizationRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Organization Record ID<br/>
	 * <br/>
	 * <b>Description</b>: Record ID of related Organization
	 * 
	 * @return the value stored on the "OrganizationRecordId" field
	 */
	public Long getOrganizationRecordId() {
		return getField(ORGANIZATION_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #ORGANIZATION_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: OrganizationRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Organization Record ID<br/>
	 * <br/>
	 * <b>Description</b>: Record ID of related Organization
	 * 
	 * @param value The value to set on the "OrganizationRecordId" field
	 */
	public void setOrganizationRecordId(Long value) {
		setField(ORGANIZATION_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PARTIALLY_RECEIVED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PartiallyReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Partially Received Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when the first sample was received for this Request.
	 * 
	 * @return the value stored on the "PartiallyReceivedDate" field
	 */
	public Long getPartiallyReceivedDate() {
		return getField(PARTIALLY_RECEIVED_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #PARTIALLY_RECEIVED_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PartiallyReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Partially Received Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when the first sample was received for this Request.
	 * 
	 * @param value The value to set on the "PartiallyReceivedDate" field
	 */
	public void setPartiallyReceivedDate(Long value) {
		setField(PARTIALLY_RECEIVED_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PHYSICIAN_SIGNATURE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PhysicianSignature<br/>
	 * <br/>
	 * <b>Display Name</b>: Physician Signature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "PhysicianSignature" field
	 */
	public Boolean getPhysicianSignature() {
		return getField(PHYSICIAN_SIGNATURE);
	}
	
	/**
	 * Sets the value stored on the {@link #PHYSICIAN_SIGNATURE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PhysicianSignature<br/>
	 * <br/>
	 * <b>Display Name</b>: Physician Signature<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "PhysicianSignature" field
	 */
	public void setPhysicianSignature(Boolean value) {
		setField(PHYSICIAN_SIGNATURE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PRIMARY_PHYSICAN_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PrimaryPhysicanName<br/>
	 * <br/>
	 * <b>Display Name</b>: Primary Physician Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "PrimaryPhysicanName" field
	 */
	public String getPrimaryPhysicanName() {
		return getField(PRIMARY_PHYSICAN_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #PRIMARY_PHYSICAN_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PrimaryPhysicanName<br/>
	 * <br/>
	 * <b>Display Name</b>: Primary Physician Name<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "PrimaryPhysicanName" field
	 */
	public void setPrimaryPhysicanName(String value) {
		setField(PRIMARY_PHYSICAN_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #PRIMARY_PHYSICIAN_RECORD_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PrimaryPhysicianRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Primary Physician Record ID<br/>
	 * <br/>
	 * <b>Description</b>: Record ID of related Primary Physician
	 * 
	 * @return the value stored on the "PrimaryPhysicianRecordId" field
	 */
	public Long getPrimaryPhysicianRecordId() {
		return getField(PRIMARY_PHYSICIAN_RECORD_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #PRIMARY_PHYSICIAN_RECORD_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: PrimaryPhysicianRecordId<br/>
	 * <br/>
	 * <b>Display Name</b>: Primary Physician Record ID<br/>
	 * <br/>
	 * <b>Description</b>: Record ID of related Primary Physician
	 * 
	 * @param value The value to set on the "PrimaryPhysicianRecordId" field
	 */
	public void setPrimaryPhysicianRecordId(Long value) {
		setField(PRIMARY_PHYSICIAN_RECORD_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #READY_FOR_REPORTING} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ReadyForReporting<br/>
	 * <br/>
	 * <b>Display Name</b>: Ready For Reporting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ReadyForReporting" field
	 */
	public Boolean getReadyForReporting() {
		return getField(READY_FOR_REPORTING);
	}
	
	/**
	 * Sets the value stored on the {@link #READY_FOR_REPORTING} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ReadyForReporting<br/>
	 * <br/>
	 * <b>Display Name</b>: Ready For Reporting<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ReadyForReporting" field
	 */
	public void setReadyForReporting(Boolean value) {
		setField(READY_FOR_REPORTING, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #RECEIVED_BY} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ReceivedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Received By<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ReceivedBy" field
	 */
	public String getReceivedBy() {
		return getField(RECEIVED_BY);
	}
	
	/**
	 * Sets the value stored on the {@link #RECEIVED_BY} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ReceivedBy<br/>
	 * <br/>
	 * <b>Display Name</b>: Received By<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ReceivedBy" field
	 */
	public void setReceivedBy(String value) {
		setField(RECEIVED_BY, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #RECEIVED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Received Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when all the samples in the Request have been received.
	 * 
	 * @return the value stored on the "ReceivedDate" field
	 */
	public Long getReceivedDate() {
		return getField(RECEIVED_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #RECEIVED_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Received Date<br/>
	 * <br/>
	 * <b>Description</b>: The date when all the samples in the Request have been received.
	 * 
	 * @param value The value to set on the "ReceivedDate" field
	 */
	public void setReceivedDate(Long value) {
		setField(RECEIVED_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUEST_APPROVED} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequestApproved<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Approved<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "RequestApproved" field
	 */
	public Boolean getRequestApproved() {
		return getField(REQUEST_APPROVED);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUEST_APPROVED} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequestApproved<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Approved<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "RequestApproved" field
	 */
	public void setRequestApproved(Boolean value) {
		setField(REQUEST_APPROVED, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUEST_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequestDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that the Request was requested.
	 * 
	 * @return the value stored on the "RequestDate" field
	 */
	public Long getRequestDate() {
		return getField(REQUEST_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUEST_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequestDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Date<br/>
	 * <br/>
	 * <b>Description</b>: The date that the Request was requested.
	 * 
	 * @param value The value to set on the "RequestDate" field
	 */
	public void setRequestDate(Long value) {
		setField(REQUEST_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUEST_ID} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequestId<br/>
	 * <br/>
	 * <b>Display Name</b>: Request ID<br/>
	 * <br/>
	 * <b>Description</b>: The primary identifier for this Request. Typically used as the prefix for the Sample IDs of the samples created under this Request.
	 * 
	 * @return the value stored on the "RequestId" field
	 */
	public String getRequestId() {
		return getField(REQUEST_ID);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUEST_ID} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequestId<br/>
	 * <br/>
	 * <b>Display Name</b>: Request ID<br/>
	 * <br/>
	 * <b>Description</b>: The primary identifier for this Request. Typically used as the prefix for the Sample IDs of the samples created under this Request.
	 * 
	 * @param value The value to set on the "RequestId" field
	 */
	public void setRequestId(String value) {
		setField(REQUEST_ID, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUEST_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequestName<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Name<br/>
	 * <br/>
	 * <b>Description</b>: The descriptive name of the Request. This can be modified to be meaningful per organization.
	 * 
	 * @return the value stored on the "RequestName" field
	 */
	public String getRequestName() {
		return getField(REQUEST_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUEST_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequestName<br/>
	 * <br/>
	 * <b>Display Name</b>: Request Name<br/>
	 * <br/>
	 * <b>Description</b>: The descriptive name of the Request. This can be modified to be meaningful per organization.
	 * 
	 * @param value The value to set on the "RequestName" field
	 */
	public void setRequestName(String value) {
		setField(REQUEST_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUESTER_EMAIL} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequesterEmail<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Email<br/>
	 * <br/>
	 * <b>Description</b>: The email of the initializing user.
	 * 
	 * @return the value stored on the "RequesterEmail" field
	 */
	public String getRequesterEmail() {
		return getField(REQUESTER_EMAIL);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUESTER_EMAIL} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequesterEmail<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Email<br/>
	 * <br/>
	 * <b>Description</b>: The email of the initializing user.
	 * 
	 * @param value The value to set on the "RequesterEmail" field
	 */
	public void setRequesterEmail(String value) {
		setField(REQUESTER_EMAIL, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUESTER_NAME} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequesterName<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Name<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who initiated the Request.
	 * 
	 * @return the value stored on the "RequesterName" field
	 */
	public String getRequesterName() {
		return getField(REQUESTER_NAME);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUESTER_NAME} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequesterName<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Name<br/>
	 * <br/>
	 * <b>Description</b>: The name of the user who initiated the Request.
	 * 
	 * @param value The value to set on the "RequesterName" field
	 */
	public void setRequesterName(String value) {
		setField(REQUESTER_NAME, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUESTER_ORGANIZATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequesterOrganization<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Organization<br/>
	 * <br/>
	 * <b>Description</b>: The organization the initializing user is from.
	 * 
	 * @return the value stored on the "RequesterOrganization" field
	 */
	public String getRequesterOrganization() {
		return getField(REQUESTER_ORGANIZATION);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUESTER_ORGANIZATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequesterOrganization<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Organization<br/>
	 * <br/>
	 * <b>Description</b>: The organization the initializing user is from.
	 * 
	 * @param value The value to set on the "RequesterOrganization" field
	 */
	public void setRequesterOrganization(String value) {
		setField(REQUESTER_ORGANIZATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUESTER_PHONE_NUMBER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequesterPhoneNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Phone Number<br/>
	 * <br/>
	 * <b>Description</b>: The phone number of the initializing user.
	 * 
	 * @return the value stored on the "RequesterPhoneNumber" field
	 */
	public String getRequesterPhoneNumber() {
		return getField(REQUESTER_PHONE_NUMBER);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUESTER_PHONE_NUMBER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequesterPhoneNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Requester Phone Number<br/>
	 * <br/>
	 * <b>Description</b>: The phone number of the initializing user.
	 * 
	 * @param value The value to set on the "RequesterPhoneNumber" field
	 */
	public void setRequesterPhoneNumber(String value) {
		setField(REQUESTER_PHONE_NUMBER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #REQUIRE_VERIFICATION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequireVerification<br/>
	 * <br/>
	 * <b>Display Name</b>: Require Verification for Processing<br/>
	 * <br/>
	 * <b>Description</b>: Does the associated Samples require verification of this Test Order in order to be processed?
	 * 
	 * @return the value stored on the "RequireVerification" field
	 */
	public Boolean getRequireVerification() {
		return getField(REQUIRE_VERIFICATION);
	}
	
	/**
	 * Sets the value stored on the {@link #REQUIRE_VERIFICATION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: RequireVerification<br/>
	 * <br/>
	 * <b>Display Name</b>: Require Verification for Processing<br/>
	 * <br/>
	 * <b>Description</b>: Does the associated Samples require verification of this Test Order in order to be processed?
	 * 
	 * @param value The value to set on the "RequireVerification" field
	 */
	public void setRequireVerification(Boolean value) {
		setField(REQUIRE_VERIFICATION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SECONDARY_REQUEST_STATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SecondaryRequestStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Test Order Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the test order as determined by its overall state.
	 * 
	 * @return the value stored on the "SecondaryRequestStatus" field
	 */
	public String getSecondaryRequestStatus() {
		return getField(SECONDARY_REQUEST_STATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #SECONDARY_REQUEST_STATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SecondaryRequestStatus<br/>
	 * <br/>
	 * <b>Display Name</b>: Test Order Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the test order as determined by its overall state.
	 * 
	 * @param value The value to set on the "SecondaryRequestStatus" field
	 */
	public void setSecondaryRequestStatus(String value) {
		setField(SECONDARY_REQUEST_STATUS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SHIPMENT_RECEIVED_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ShipmentReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Shipment Received Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ShipmentReceivedDate" field
	 */
	public Long getShipmentReceivedDate() {
		return getField(SHIPMENT_RECEIVED_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #SHIPMENT_RECEIVED_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ShipmentReceivedDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Shipment Received Date/Time<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ShipmentReceivedDate" field
	 */
	public void setShipmentReceivedDate(Long value) {
		setField(SHIPMENT_RECEIVED_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SHIPMENT_TRACKING_NUMBER} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ShipmentTrackingNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Tracking Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ShipmentTrackingNumber" field
	 */
	public String getShipmentTrackingNumber() {
		return getField(SHIPMENT_TRACKING_NUMBER);
	}
	
	/**
	 * Sets the value stored on the {@link #SHIPMENT_TRACKING_NUMBER} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ShipmentTrackingNumber<br/>
	 * <br/>
	 * <b>Display Name</b>: Tracking Number<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ShipmentTrackingNumber" field
	 */
	public void setShipmentTrackingNumber(String value) {
		setField(SHIPMENT_TRACKING_NUMBER, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SHIPPING_OPTION} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ShippingOption<br/>
	 * <br/>
	 * <b>Display Name</b>: Shipping Option<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "ShippingOption" field
	 */
	public String getShippingOption() {
		return getField(SHIPPING_OPTION);
	}
	
	/**
	 * Sets the value stored on the {@link #SHIPPING_OPTION} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: ShippingOption<br/>
	 * <br/>
	 * <b>Display Name</b>: Shipping Option<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "ShippingOption" field
	 */
	public void setShippingOption(String value) {
		setField(SHIPPING_OPTION, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #SIGNATURE_DATE} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SignatureDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @return the value stored on the "SignatureDate" field
	 */
	public Long getSignatureDate() {
		return getField(SIGNATURE_DATE);
	}
	
	/**
	 * Sets the value stored on the {@link #SIGNATURE_DATE} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: SignatureDate<br/>
	 * <br/>
	 * <b>Display Name</b>: Signature Date<br/>
	 * <br/>
	 * <b>Description</b>: No Description
	 * 
	 * @param value The value to set on the "SignatureDate" field
	 */
	public void setSignatureDate(Long value) {
		setField(SIGNATURE_DATE, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #STATUS} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the Request as determined by the aggregate of the statuses of all the samples in this Request.
	 * 
	 * @return the value stored on the "Status" field
	 */
	public String getStatus() {
		return getField(STATUS);
	}
	
	/**
	 * Sets the value stored on the {@link #STATUS} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: Status<br/>
	 * <br/>
	 * <b>Display Name</b>: Status<br/>
	 * <br/>
	 * <b>Description</b>: The current status of the Request as determined by the aggregate of the statuses of all the samples in this Request.
	 * 
	 * @param value The value to set on the "Status" field
	 */
	public void setStatus(String value) {
		setField(STATUS, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TATFROM_IN_PROCESSING} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TATFromInProcessing<br/>
	 * <br/>
	 * <b>Display Name</b>: TAT From Processing<br/>
	 * <br/>
	 * <b>Description</b>: The total Turn Around Time from In Process to Completed.
	 * 
	 * @return the value stored on the "TATFromInProcessing" field
	 */
	public String getTATFromInProcessing() {
		return getField(TATFROM_IN_PROCESSING);
	}
	
	/**
	 * Sets the value stored on the {@link #TATFROM_IN_PROCESSING} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TATFromInProcessing<br/>
	 * <br/>
	 * <b>Display Name</b>: TAT From Processing<br/>
	 * <br/>
	 * <b>Description</b>: The total Turn Around Time from In Process to Completed.
	 * 
	 * @param value The value to set on the "TATFromInProcessing" field
	 */
	public void setTATFromInProcessing(String value) {
		setField(TATFROM_IN_PROCESSING, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TATFROM_RECEIVING} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TATFromReceiving<br/>
	 * <br/>
	 * <b>Display Name</b>: TAT from Receiving<br/>
	 * <br/>
	 * <b>Description</b>: The total Turn Around Time from Receiving to Completed.
	 * 
	 * @return the value stored on the "TATFromReceiving" field
	 */
	public String getTATFromReceiving() {
		return getField(TATFROM_RECEIVING);
	}
	
	/**
	 * Sets the value stored on the {@link #TATFROM_RECEIVING} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TATFromReceiving<br/>
	 * <br/>
	 * <b>Display Name</b>: TAT from Receiving<br/>
	 * <br/>
	 * <b>Description</b>: The total Turn Around Time from Receiving to Completed.
	 * 
	 * @param value The value to set on the "TATFromReceiving" field
	 */
	public void setTATFromReceiving(String value) {
		setField(TATFROM_RECEIVING, value);
	}
	
	/**
	 * Retrieves the value stored on the {@link #TEST_FORM} field via {@link #getField(String)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TestForm<br/>
	 * <br/>
	 * <b>Display Name</b>: Test Order Form<br/>
	 * <br/>
	 * <b>Description</b>: Test Order Form
	 * 
	 * @return the value stored on the "TestForm" field
	 */
	public String getTestForm() {
		return getField(TEST_FORM);
	}
	
	/**
	 * Sets the value stored on the {@link #TEST_FORM} field via {@link #setField(String, Object)}<br/>
	 * <br/>
	 * <b>Data Field Name</b>: TestForm<br/>
	 * <br/>
	 * <b>Display Name</b>: Test Order Form<br/>
	 * <br/>
	 * <b>Description</b>: Test Order Form
	 * 
	 * @param value The value to set on the "TestForm" field
	 */
	public void setTestForm(String value) {
		setField(TEST_FORM, value);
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