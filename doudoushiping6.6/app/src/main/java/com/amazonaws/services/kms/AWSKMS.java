package com.amazonaws.services.kms;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.regions.Region;
import com.amazonaws.services.kms.model.CancelKeyDeletionRequest;
import com.amazonaws.services.kms.model.CancelKeyDeletionResult;
import com.amazonaws.services.kms.model.ConnectCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.ConnectCustomKeyStoreResult;
import com.amazonaws.services.kms.model.CreateAliasRequest;
import com.amazonaws.services.kms.model.CreateCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.CreateCustomKeyStoreResult;
import com.amazonaws.services.kms.model.CreateGrantRequest;
import com.amazonaws.services.kms.model.CreateGrantResult;
import com.amazonaws.services.kms.model.CreateKeyRequest;
import com.amazonaws.services.kms.model.CreateKeyResult;
import com.amazonaws.services.kms.model.DecryptRequest;
import com.amazonaws.services.kms.model.DecryptResult;
import com.amazonaws.services.kms.model.DeleteAliasRequest;
import com.amazonaws.services.kms.model.DeleteCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.DeleteCustomKeyStoreResult;
import com.amazonaws.services.kms.model.DeleteImportedKeyMaterialRequest;
import com.amazonaws.services.kms.model.DescribeCustomKeyStoresRequest;
import com.amazonaws.services.kms.model.DescribeCustomKeyStoresResult;
import com.amazonaws.services.kms.model.DescribeKeyRequest;
import com.amazonaws.services.kms.model.DescribeKeyResult;
import com.amazonaws.services.kms.model.DisableKeyRequest;
import com.amazonaws.services.kms.model.DisableKeyRotationRequest;
import com.amazonaws.services.kms.model.DisconnectCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.DisconnectCustomKeyStoreResult;
import com.amazonaws.services.kms.model.EnableKeyRequest;
import com.amazonaws.services.kms.model.EnableKeyRotationRequest;
import com.amazonaws.services.kms.model.EncryptRequest;
import com.amazonaws.services.kms.model.EncryptResult;
import com.amazonaws.services.kms.model.GenerateDataKeyPairRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyPairResult;
import com.amazonaws.services.kms.model.GenerateDataKeyPairWithoutPlaintextRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyPairWithoutPlaintextResult;
import com.amazonaws.services.kms.model.GenerateDataKeyRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyResult;
import com.amazonaws.services.kms.model.GenerateDataKeyWithoutPlaintextRequest;
import com.amazonaws.services.kms.model.GenerateDataKeyWithoutPlaintextResult;
import com.amazonaws.services.kms.model.GenerateRandomRequest;
import com.amazonaws.services.kms.model.GenerateRandomResult;
import com.amazonaws.services.kms.model.GetKeyPolicyRequest;
import com.amazonaws.services.kms.model.GetKeyPolicyResult;
import com.amazonaws.services.kms.model.GetKeyRotationStatusRequest;
import com.amazonaws.services.kms.model.GetKeyRotationStatusResult;
import com.amazonaws.services.kms.model.GetParametersForImportRequest;
import com.amazonaws.services.kms.model.GetParametersForImportResult;
import com.amazonaws.services.kms.model.GetPublicKeyRequest;
import com.amazonaws.services.kms.model.GetPublicKeyResult;
import com.amazonaws.services.kms.model.ImportKeyMaterialRequest;
import com.amazonaws.services.kms.model.ImportKeyMaterialResult;
import com.amazonaws.services.kms.model.ListAliasesRequest;
import com.amazonaws.services.kms.model.ListAliasesResult;
import com.amazonaws.services.kms.model.ListGrantsRequest;
import com.amazonaws.services.kms.model.ListGrantsResult;
import com.amazonaws.services.kms.model.ListKeyPoliciesRequest;
import com.amazonaws.services.kms.model.ListKeyPoliciesResult;
import com.amazonaws.services.kms.model.ListKeysRequest;
import com.amazonaws.services.kms.model.ListKeysResult;
import com.amazonaws.services.kms.model.ListResourceTagsRequest;
import com.amazonaws.services.kms.model.ListResourceTagsResult;
import com.amazonaws.services.kms.model.ListRetirableGrantsRequest;
import com.amazonaws.services.kms.model.ListRetirableGrantsResult;
import com.amazonaws.services.kms.model.PutKeyPolicyRequest;
import com.amazonaws.services.kms.model.ReEncryptRequest;
import com.amazonaws.services.kms.model.ReEncryptResult;
import com.amazonaws.services.kms.model.RetireGrantRequest;
import com.amazonaws.services.kms.model.RevokeGrantRequest;
import com.amazonaws.services.kms.model.ScheduleKeyDeletionRequest;
import com.amazonaws.services.kms.model.ScheduleKeyDeletionResult;
import com.amazonaws.services.kms.model.SignRequest;
import com.amazonaws.services.kms.model.SignResult;
import com.amazonaws.services.kms.model.TagResourceRequest;
import com.amazonaws.services.kms.model.UntagResourceRequest;
import com.amazonaws.services.kms.model.UpdateAliasRequest;
import com.amazonaws.services.kms.model.UpdateCustomKeyStoreRequest;
import com.amazonaws.services.kms.model.UpdateCustomKeyStoreResult;
import com.amazonaws.services.kms.model.UpdateKeyDescriptionRequest;
import com.amazonaws.services.kms.model.VerifyRequest;
import com.amazonaws.services.kms.model.VerifyResult;

/* loaded from: classes2.dex */
public interface AWSKMS {
    /* renamed from: a */
    CancelKeyDeletionResult mo63802a(CancelKeyDeletionRequest cancelKeyDeletionRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ConnectCustomKeyStoreResult mo63801a(ConnectCustomKeyStoreRequest connectCustomKeyStoreRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateCustomKeyStoreResult mo63799a(CreateCustomKeyStoreRequest createCustomKeyStoreRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateGrantResult mo63798a(CreateGrantRequest createGrantRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateKeyResult mo63804a() throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    CreateKeyResult mo63797a(CreateKeyRequest createKeyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DecryptResult mo63796a(DecryptRequest decryptRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DeleteCustomKeyStoreResult mo63794a(DeleteCustomKeyStoreRequest deleteCustomKeyStoreRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeCustomKeyStoresResult mo63792a(DescribeCustomKeyStoresRequest describeCustomKeyStoresRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DescribeKeyResult mo63791a(DescribeKeyRequest describeKeyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    DisconnectCustomKeyStoreResult mo63788a(DisconnectCustomKeyStoreRequest disconnectCustomKeyStoreRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    EncryptResult mo63785a(EncryptRequest encryptRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GenerateDataKeyPairResult mo63784a(GenerateDataKeyPairRequest generateDataKeyPairRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GenerateDataKeyPairWithoutPlaintextResult mo63783a(GenerateDataKeyPairWithoutPlaintextRequest generateDataKeyPairWithoutPlaintextRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GenerateDataKeyResult mo63782a(GenerateDataKeyRequest generateDataKeyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GenerateDataKeyWithoutPlaintextResult mo63781a(GenerateDataKeyWithoutPlaintextRequest generateDataKeyWithoutPlaintextRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GenerateRandomResult mo63780a(GenerateRandomRequest generateRandomRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetKeyPolicyResult mo63779a(GetKeyPolicyRequest getKeyPolicyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetKeyRotationStatusResult mo63778a(GetKeyRotationStatusRequest getKeyRotationStatusRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetParametersForImportResult mo63777a(GetParametersForImportRequest getParametersForImportRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    GetPublicKeyResult mo63776a(GetPublicKeyRequest getPublicKeyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ImportKeyMaterialResult mo63775a(ImportKeyMaterialRequest importKeyMaterialRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListAliasesResult mo63774a(ListAliasesRequest listAliasesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListGrantsResult mo63773a(ListGrantsRequest listGrantsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListKeyPoliciesResult mo63772a(ListKeyPoliciesRequest listKeyPoliciesRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListKeysResult mo63771a(ListKeysRequest listKeysRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListResourceTagsResult mo63770a(ListResourceTagsRequest listResourceTagsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ListRetirableGrantsResult mo63769a(ListRetirableGrantsRequest listRetirableGrantsRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ReEncryptResult mo63767a(ReEncryptRequest reEncryptRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    ScheduleKeyDeletionResult mo63764a(ScheduleKeyDeletionRequest scheduleKeyDeletionRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    SignResult mo63763a(SignRequest signRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    UpdateCustomKeyStoreResult mo63759a(UpdateCustomKeyStoreRequest updateCustomKeyStoreRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    VerifyResult mo63757a(VerifyRequest verifyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void m63807a(Region region) throws IllegalArgumentException;

    /* renamed from: a */
    void mo63800a(CreateAliasRequest createAliasRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63795a(DeleteAliasRequest deleteAliasRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63793a(DeleteImportedKeyMaterialRequest deleteImportedKeyMaterialRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63790a(DisableKeyRequest disableKeyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63789a(DisableKeyRotationRequest disableKeyRotationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63787a(EnableKeyRequest enableKeyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63786a(EnableKeyRotationRequest enableKeyRotationRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63768a(PutKeyPolicyRequest putKeyPolicyRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63766a(RetireGrantRequest retireGrantRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63765a(RevokeGrantRequest revokeGrantRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63762a(TagResourceRequest tagResourceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63761a(UntagResourceRequest untagResourceRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63760a(UpdateAliasRequest updateAliasRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void mo63758a(UpdateKeyDescriptionRequest updateKeyDescriptionRequest) throws AmazonClientException, AmazonServiceException;

    /* renamed from: a */
    void m63806a(String str) throws IllegalArgumentException;

    /* renamed from: b_ */
    ListKeysResult mo63755b_() throws AmazonClientException, AmazonServiceException;

    /* renamed from: c_ */
    ResponseMetadata mo63753c_(AmazonWebServiceRequest amazonWebServiceRequest);

    /* renamed from: c_ */
    ListAliasesResult mo63754c_() throws AmazonClientException, AmazonServiceException;

    /* renamed from: d_ */
    void mo63752d_() throws AmazonClientException, AmazonServiceException;

    /* renamed from: e */
    void m63805e();

    /* renamed from: e_ */
    GenerateRandomResult mo63751e_() throws AmazonClientException, AmazonServiceException;
}
