package com.amazonaws.services.kms;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.handlers.HandlerChainFactory;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.http.JsonErrorResponseHandler;
import com.amazonaws.http.JsonResponseHandler;
import com.amazonaws.http.UrlHttpClient;
import com.amazonaws.internal.StaticCredentialsProvider;
import com.amazonaws.metrics.RequestMetricCollector;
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
import com.amazonaws.services.kms.model.transform.AlreadyExistsExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.CancelKeyDeletionRequestMarshaller;
import com.amazonaws.services.kms.model.transform.CancelKeyDeletionResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.CloudHsmClusterInUseExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.CloudHsmClusterInvalidConfigurationExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.CloudHsmClusterNotActiveExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.CloudHsmClusterNotFoundExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.CloudHsmClusterNotRelatedExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.ConnectCustomKeyStoreRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ConnectCustomKeyStoreResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.CreateAliasRequestMarshaller;
import com.amazonaws.services.kms.model.transform.CreateCustomKeyStoreRequestMarshaller;
import com.amazonaws.services.kms.model.transform.CreateCustomKeyStoreResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.CreateGrantRequestMarshaller;
import com.amazonaws.services.kms.model.transform.CreateGrantResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.CreateKeyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.CreateKeyResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.CustomKeyStoreHasCMKsExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.CustomKeyStoreInvalidStateExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.CustomKeyStoreNameInUseExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.CustomKeyStoreNotFoundExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.DecryptRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DecryptResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.DeleteAliasRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DeleteCustomKeyStoreRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DeleteCustomKeyStoreResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.DeleteImportedKeyMaterialRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DependencyTimeoutExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.DescribeCustomKeyStoresRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DescribeCustomKeyStoresResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.DescribeKeyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DescribeKeyResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.DisableKeyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DisableKeyRotationRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DisabledExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.DisconnectCustomKeyStoreRequestMarshaller;
import com.amazonaws.services.kms.model.transform.DisconnectCustomKeyStoreResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.EnableKeyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.EnableKeyRotationRequestMarshaller;
import com.amazonaws.services.kms.model.transform.EncryptRequestMarshaller;
import com.amazonaws.services.kms.model.transform.EncryptResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.ExpiredImportTokenExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyPairRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyPairResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyPairWithoutPlaintextRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyPairWithoutPlaintextResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyWithoutPlaintextRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GenerateRandomRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GenerateRandomResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GetKeyPolicyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GetKeyPolicyResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GetKeyRotationStatusRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GetKeyRotationStatusResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GetParametersForImportRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GetParametersForImportResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.GetPublicKeyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.GetPublicKeyResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.ImportKeyMaterialRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ImportKeyMaterialResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.IncorrectKeyExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.IncorrectKeyMaterialExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.IncorrectTrustAnchorExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.InvalidAliasNameExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.InvalidArnExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.InvalidCiphertextExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.InvalidGrantIdExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.InvalidGrantTokenExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.InvalidImportTokenExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.InvalidKeyUsageExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.InvalidMarkerExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.KMSInternalExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.KMSInvalidSignatureExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.KMSInvalidStateExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.KeyUnavailableExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.LimitExceededExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.ListAliasesRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ListAliasesResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.ListGrantsRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ListGrantsResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.ListKeyPoliciesRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ListKeyPoliciesResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.ListKeysRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ListKeysResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.ListResourceTagsRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ListResourceTagsResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.ListRetirableGrantsRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ListRetirableGrantsResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.MalformedPolicyDocumentExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.NotFoundExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.PutKeyPolicyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ReEncryptRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ReEncryptResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.RetireGrantRequestMarshaller;
import com.amazonaws.services.kms.model.transform.RevokeGrantRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ScheduleKeyDeletionRequestMarshaller;
import com.amazonaws.services.kms.model.transform.ScheduleKeyDeletionResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.SignRequestMarshaller;
import com.amazonaws.services.kms.model.transform.SignResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.TagExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.TagResourceRequestMarshaller;
import com.amazonaws.services.kms.model.transform.UnsupportedOperationExceptionUnmarshaller;
import com.amazonaws.services.kms.model.transform.UntagResourceRequestMarshaller;
import com.amazonaws.services.kms.model.transform.UpdateAliasRequestMarshaller;
import com.amazonaws.services.kms.model.transform.UpdateCustomKeyStoreRequestMarshaller;
import com.amazonaws.services.kms.model.transform.UpdateCustomKeyStoreResultJsonUnmarshaller;
import com.amazonaws.services.kms.model.transform.UpdateKeyDescriptionRequestMarshaller;
import com.amazonaws.services.kms.model.transform.VerifyRequestMarshaller;
import com.amazonaws.services.kms.model.transform.VerifyResultJsonUnmarshaller;
import com.amazonaws.transform.JsonErrorUnmarshaller;
import com.amazonaws.util.AWSRequestMetrics;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AWSKMSClient extends AmazonWebServiceClient implements AWSKMS {

    /* renamed from: h */
    protected List<JsonErrorUnmarshaller> f8125h;

    /* renamed from: i */
    private AWSCredentialsProvider f8126i;

    /* renamed from: b */
    private static ClientConfiguration m63756b(ClientConfiguration clientConfiguration) {
        return clientConfiguration;
    }

    @Deprecated
    public AWSKMSClient() {
        this(new DefaultAWSCredentialsProviderChain(), new ClientConfiguration());
    }

    @Deprecated
    public AWSKMSClient(ClientConfiguration clientConfiguration) {
        this(new DefaultAWSCredentialsProviderChain(), clientConfiguration);
    }

    public AWSKMSClient(AWSCredentials aWSCredentials) {
        this(aWSCredentials, new ClientConfiguration());
    }

    public AWSKMSClient(AWSCredentials aWSCredentials, ClientConfiguration clientConfiguration) {
        this(new StaticCredentialsProvider(aWSCredentials), clientConfiguration);
    }

    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider) {
        this(aWSCredentialsProvider, new ClientConfiguration());
    }

    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration) {
        this(aWSCredentialsProvider, clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        super(m63756b(clientConfiguration), requestMetricCollector);
        this.f8126i = aWSCredentialsProvider;
        m63750o();
    }

    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(m63756b(clientConfiguration), httpClient);
        this.f8126i = aWSCredentialsProvider;
        m63750o();
    }

    /* renamed from: o */
    private void m63750o() {
        this.f8125h = new ArrayList();
        this.f8125h.add(new AlreadyExistsExceptionUnmarshaller());
        this.f8125h.add(new CloudHsmClusterInUseExceptionUnmarshaller());
        this.f8125h.add(new CloudHsmClusterInvalidConfigurationExceptionUnmarshaller());
        this.f8125h.add(new CloudHsmClusterNotActiveExceptionUnmarshaller());
        this.f8125h.add(new CloudHsmClusterNotFoundExceptionUnmarshaller());
        this.f8125h.add(new CloudHsmClusterNotRelatedExceptionUnmarshaller());
        this.f8125h.add(new CustomKeyStoreHasCMKsExceptionUnmarshaller());
        this.f8125h.add(new CustomKeyStoreInvalidStateExceptionUnmarshaller());
        this.f8125h.add(new CustomKeyStoreNameInUseExceptionUnmarshaller());
        this.f8125h.add(new CustomKeyStoreNotFoundExceptionUnmarshaller());
        this.f8125h.add(new DependencyTimeoutExceptionUnmarshaller());
        this.f8125h.add(new DisabledExceptionUnmarshaller());
        this.f8125h.add(new ExpiredImportTokenExceptionUnmarshaller());
        this.f8125h.add(new IncorrectKeyExceptionUnmarshaller());
        this.f8125h.add(new IncorrectKeyMaterialExceptionUnmarshaller());
        this.f8125h.add(new IncorrectTrustAnchorExceptionUnmarshaller());
        this.f8125h.add(new InvalidAliasNameExceptionUnmarshaller());
        this.f8125h.add(new InvalidArnExceptionUnmarshaller());
        this.f8125h.add(new InvalidCiphertextExceptionUnmarshaller());
        this.f8125h.add(new InvalidGrantIdExceptionUnmarshaller());
        this.f8125h.add(new InvalidGrantTokenExceptionUnmarshaller());
        this.f8125h.add(new InvalidImportTokenExceptionUnmarshaller());
        this.f8125h.add(new InvalidKeyUsageExceptionUnmarshaller());
        this.f8125h.add(new InvalidMarkerExceptionUnmarshaller());
        this.f8125h.add(new KMSInternalExceptionUnmarshaller());
        this.f8125h.add(new KMSInvalidSignatureExceptionUnmarshaller());
        this.f8125h.add(new KMSInvalidStateExceptionUnmarshaller());
        this.f8125h.add(new KeyUnavailableExceptionUnmarshaller());
        this.f8125h.add(new LimitExceededExceptionUnmarshaller());
        this.f8125h.add(new MalformedPolicyDocumentExceptionUnmarshaller());
        this.f8125h.add(new NotFoundExceptionUnmarshaller());
        this.f8125h.add(new TagExceptionUnmarshaller());
        this.f8125h.add(new UnsupportedOperationExceptionUnmarshaller());
        this.f8125h.add(new JsonErrorUnmarshaller());
        mo63509a("kms.us-east-1.amazonaws.com");
        this.f5876g = "kms";
        HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
        this.f5874e.addAll(handlerChainFactory.m66017a("/com/amazonaws/services/kms/request.handlers"));
        this.f5874e.addAll(handlerChainFactory.m66015b("/com/amazonaws/services/kms/request.handler2s"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.CancelKeyDeletionRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public CancelKeyDeletionResult mo63802a(CancelKeyDeletionRequest cancelKeyDeletionRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(cancelKeyDeletionRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<CancelKeyDeletionRequest> a2 = new CancelKeyDeletionRequestMarshaller().mo62079a((CancelKeyDeletionRequest) cancelKeyDeletionRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new CancelKeyDeletionResultJsonUnmarshaller()), a);
                        CancelKeyDeletionResult cancelKeyDeletionResult = (CancelKeyDeletionResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return cancelKeyDeletionResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, cancelKeyDeletionRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            cancelKeyDeletionRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, cancelKeyDeletionRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.ConnectCustomKeyStoreRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ConnectCustomKeyStoreResult mo63801a(ConnectCustomKeyStoreRequest connectCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(connectCustomKeyStoreRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ConnectCustomKeyStoreRequest> a2 = new ConnectCustomKeyStoreRequestMarshaller().mo62079a((ConnectCustomKeyStoreRequest) connectCustomKeyStoreRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ConnectCustomKeyStoreResultJsonUnmarshaller()), a);
                        ConnectCustomKeyStoreResult connectCustomKeyStoreResult = (ConnectCustomKeyStoreResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return connectCustomKeyStoreResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, connectCustomKeyStoreRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            connectCustomKeyStoreRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, connectCustomKeyStoreRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.CreateAliasRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63800a(CreateAliasRequest createAliasRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(createAliasRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<CreateAliasRequest> a2 = new CreateAliasRequestMarshaller().mo62079a((CreateAliasRequest) createAliasRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, createAliasRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            createAliasRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, createAliasRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.CreateCustomKeyStoreRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public CreateCustomKeyStoreResult mo63799a(CreateCustomKeyStoreRequest createCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(createCustomKeyStoreRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<CreateCustomKeyStoreRequest> a2 = new CreateCustomKeyStoreRequestMarshaller().mo62079a((CreateCustomKeyStoreRequest) createCustomKeyStoreRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new CreateCustomKeyStoreResultJsonUnmarshaller()), a);
                        CreateCustomKeyStoreResult createCustomKeyStoreResult = (CreateCustomKeyStoreResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return createCustomKeyStoreResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, createCustomKeyStoreRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            createCustomKeyStoreRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, createCustomKeyStoreRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.CreateGrantRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public CreateGrantResult mo63798a(CreateGrantRequest createGrantRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(createGrantRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<CreateGrantRequest> a2 = new CreateGrantRequestMarshaller().mo62079a((CreateGrantRequest) createGrantRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new CreateGrantResultJsonUnmarshaller()), a);
                        CreateGrantResult createGrantResult = (CreateGrantResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return createGrantResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, createGrantRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            createGrantRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, createGrantRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.CreateKeyRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public CreateKeyResult mo63797a(CreateKeyRequest createKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(createKeyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<CreateKeyRequest> a2 = new CreateKeyRequestMarshaller().mo62079a((CreateKeyRequest) createKeyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new CreateKeyResultJsonUnmarshaller()), a);
                        CreateKeyResult createKeyResult = (CreateKeyResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return createKeyResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, createKeyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            createKeyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, createKeyRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.DecryptRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public DecryptResult mo63796a(DecryptRequest decryptRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(decryptRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DecryptRequest> a2 = new DecryptRequestMarshaller().mo62079a((DecryptRequest) decryptRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new DecryptResultJsonUnmarshaller()), a);
                        DecryptResult decryptResult = (DecryptResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return decryptResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, decryptRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            decryptRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, decryptRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.DeleteAliasRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63795a(DeleteAliasRequest deleteAliasRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(deleteAliasRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DeleteAliasRequest> a2 = new DeleteAliasRequestMarshaller().mo62079a((DeleteAliasRequest) deleteAliasRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, deleteAliasRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            deleteAliasRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, deleteAliasRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.DeleteCustomKeyStoreRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public DeleteCustomKeyStoreResult mo63794a(DeleteCustomKeyStoreRequest deleteCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(deleteCustomKeyStoreRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DeleteCustomKeyStoreRequest> a2 = new DeleteCustomKeyStoreRequestMarshaller().mo62079a((DeleteCustomKeyStoreRequest) deleteCustomKeyStoreRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new DeleteCustomKeyStoreResultJsonUnmarshaller()), a);
                        DeleteCustomKeyStoreResult deleteCustomKeyStoreResult = (DeleteCustomKeyStoreResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return deleteCustomKeyStoreResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, deleteCustomKeyStoreRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            deleteCustomKeyStoreRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, deleteCustomKeyStoreRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.DeleteImportedKeyMaterialRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63793a(DeleteImportedKeyMaterialRequest deleteImportedKeyMaterialRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(deleteImportedKeyMaterialRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DeleteImportedKeyMaterialRequest> a2 = new DeleteImportedKeyMaterialRequestMarshaller().mo62079a((DeleteImportedKeyMaterialRequest) deleteImportedKeyMaterialRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, deleteImportedKeyMaterialRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            deleteImportedKeyMaterialRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, deleteImportedKeyMaterialRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.DescribeCustomKeyStoresRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public DescribeCustomKeyStoresResult mo63792a(DescribeCustomKeyStoresRequest describeCustomKeyStoresRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(describeCustomKeyStoresRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DescribeCustomKeyStoresRequest> a2 = new DescribeCustomKeyStoresRequestMarshaller().mo62079a((DescribeCustomKeyStoresRequest) describeCustomKeyStoresRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new DescribeCustomKeyStoresResultJsonUnmarshaller()), a);
                        DescribeCustomKeyStoresResult describeCustomKeyStoresResult = (DescribeCustomKeyStoresResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return describeCustomKeyStoresResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, describeCustomKeyStoresRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            describeCustomKeyStoresRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, describeCustomKeyStoresRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.DescribeKeyRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public DescribeKeyResult mo63791a(DescribeKeyRequest describeKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(describeKeyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DescribeKeyRequest> a2 = new DescribeKeyRequestMarshaller().mo62079a((DescribeKeyRequest) describeKeyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new DescribeKeyResultJsonUnmarshaller()), a);
                        DescribeKeyResult describeKeyResult = (DescribeKeyResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return describeKeyResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, describeKeyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            describeKeyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, describeKeyRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.DisableKeyRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63790a(DisableKeyRequest disableKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(disableKeyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DisableKeyRequest> a2 = new DisableKeyRequestMarshaller().mo62079a((DisableKeyRequest) disableKeyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, disableKeyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            disableKeyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, disableKeyRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.DisableKeyRotationRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63789a(DisableKeyRotationRequest disableKeyRotationRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(disableKeyRotationRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DisableKeyRotationRequest> a2 = new DisableKeyRotationRequestMarshaller().mo62079a((DisableKeyRotationRequest) disableKeyRotationRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, disableKeyRotationRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            disableKeyRotationRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, disableKeyRotationRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.DisconnectCustomKeyStoreRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public DisconnectCustomKeyStoreResult mo63788a(DisconnectCustomKeyStoreRequest disconnectCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(disconnectCustomKeyStoreRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DisconnectCustomKeyStoreRequest> a2 = new DisconnectCustomKeyStoreRequestMarshaller().mo62079a((DisconnectCustomKeyStoreRequest) disconnectCustomKeyStoreRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new DisconnectCustomKeyStoreResultJsonUnmarshaller()), a);
                        DisconnectCustomKeyStoreResult disconnectCustomKeyStoreResult = (DisconnectCustomKeyStoreResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return disconnectCustomKeyStoreResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, disconnectCustomKeyStoreRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            disconnectCustomKeyStoreRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, disconnectCustomKeyStoreRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.EnableKeyRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63787a(EnableKeyRequest enableKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(enableKeyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<EnableKeyRequest> a2 = new EnableKeyRequestMarshaller().mo62079a((EnableKeyRequest) enableKeyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, enableKeyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            enableKeyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, enableKeyRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.EnableKeyRotationRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63786a(EnableKeyRotationRequest enableKeyRotationRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(enableKeyRotationRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<EnableKeyRotationRequest> a2 = new EnableKeyRotationRequestMarshaller().mo62079a((EnableKeyRotationRequest) enableKeyRotationRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, enableKeyRotationRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            enableKeyRotationRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, enableKeyRotationRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.EncryptRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public EncryptResult mo63785a(EncryptRequest encryptRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(encryptRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<EncryptRequest> a2 = new EncryptRequestMarshaller().mo62079a((EncryptRequest) encryptRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new EncryptResultJsonUnmarshaller()), a);
                        EncryptResult encryptResult = (EncryptResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return encryptResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, encryptRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            encryptRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, encryptRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.GenerateDataKeyRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GenerateDataKeyResult mo63782a(GenerateDataKeyRequest generateDataKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(generateDataKeyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GenerateDataKeyRequest> a2 = new GenerateDataKeyRequestMarshaller().mo62079a((GenerateDataKeyRequest) generateDataKeyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GenerateDataKeyResultJsonUnmarshaller()), a);
                        GenerateDataKeyResult generateDataKeyResult = (GenerateDataKeyResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return generateDataKeyResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, generateDataKeyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            generateDataKeyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, generateDataKeyRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.GenerateDataKeyPairRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GenerateDataKeyPairResult mo63784a(GenerateDataKeyPairRequest generateDataKeyPairRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(generateDataKeyPairRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GenerateDataKeyPairRequest> a2 = new GenerateDataKeyPairRequestMarshaller().mo62079a((GenerateDataKeyPairRequest) generateDataKeyPairRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GenerateDataKeyPairResultJsonUnmarshaller()), a);
                        GenerateDataKeyPairResult generateDataKeyPairResult = (GenerateDataKeyPairResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return generateDataKeyPairResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, generateDataKeyPairRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            generateDataKeyPairRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, generateDataKeyPairRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.GenerateDataKeyPairWithoutPlaintextRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GenerateDataKeyPairWithoutPlaintextResult mo63783a(GenerateDataKeyPairWithoutPlaintextRequest generateDataKeyPairWithoutPlaintextRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(generateDataKeyPairWithoutPlaintextRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GenerateDataKeyPairWithoutPlaintextRequest> a2 = new GenerateDataKeyPairWithoutPlaintextRequestMarshaller().mo62079a((GenerateDataKeyPairWithoutPlaintextRequest) generateDataKeyPairWithoutPlaintextRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GenerateDataKeyPairWithoutPlaintextResultJsonUnmarshaller()), a);
                        GenerateDataKeyPairWithoutPlaintextResult generateDataKeyPairWithoutPlaintextResult = (GenerateDataKeyPairWithoutPlaintextResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return generateDataKeyPairWithoutPlaintextResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, generateDataKeyPairWithoutPlaintextRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            generateDataKeyPairWithoutPlaintextRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, generateDataKeyPairWithoutPlaintextRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.GenerateDataKeyWithoutPlaintextRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GenerateDataKeyWithoutPlaintextResult mo63781a(GenerateDataKeyWithoutPlaintextRequest generateDataKeyWithoutPlaintextRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(generateDataKeyWithoutPlaintextRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GenerateDataKeyWithoutPlaintextRequest> a2 = new GenerateDataKeyWithoutPlaintextRequestMarshaller().mo62079a((GenerateDataKeyWithoutPlaintextRequest) generateDataKeyWithoutPlaintextRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller()), a);
                        GenerateDataKeyWithoutPlaintextResult generateDataKeyWithoutPlaintextResult = (GenerateDataKeyWithoutPlaintextResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return generateDataKeyWithoutPlaintextResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, generateDataKeyWithoutPlaintextRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            generateDataKeyWithoutPlaintextRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, generateDataKeyWithoutPlaintextRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.GenerateRandomRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GenerateRandomResult mo63780a(GenerateRandomRequest generateRandomRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(generateRandomRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GenerateRandomRequest> a2 = new GenerateRandomRequestMarshaller().mo62079a((GenerateRandomRequest) generateRandomRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GenerateRandomResultJsonUnmarshaller()), a);
                        GenerateRandomResult generateRandomResult = (GenerateRandomResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return generateRandomResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, generateRandomRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            generateRandomRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, generateRandomRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.GetKeyPolicyRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GetKeyPolicyResult mo63779a(GetKeyPolicyRequest getKeyPolicyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getKeyPolicyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetKeyPolicyRequest> a2 = new GetKeyPolicyRequestMarshaller().mo62079a((GetKeyPolicyRequest) getKeyPolicyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GetKeyPolicyResultJsonUnmarshaller()), a);
                        GetKeyPolicyResult getKeyPolicyResult = (GetKeyPolicyResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getKeyPolicyResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, getKeyPolicyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getKeyPolicyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getKeyPolicyRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.GetKeyRotationStatusRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GetKeyRotationStatusResult mo63778a(GetKeyRotationStatusRequest getKeyRotationStatusRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getKeyRotationStatusRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetKeyRotationStatusRequest> a2 = new GetKeyRotationStatusRequestMarshaller().mo62079a((GetKeyRotationStatusRequest) getKeyRotationStatusRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GetKeyRotationStatusResultJsonUnmarshaller()), a);
                        GetKeyRotationStatusResult getKeyRotationStatusResult = (GetKeyRotationStatusResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getKeyRotationStatusResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, getKeyRotationStatusRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getKeyRotationStatusRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getKeyRotationStatusRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.GetParametersForImportRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GetParametersForImportResult mo63777a(GetParametersForImportRequest getParametersForImportRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getParametersForImportRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetParametersForImportRequest> a2 = new GetParametersForImportRequestMarshaller().mo62079a((GetParametersForImportRequest) getParametersForImportRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GetParametersForImportResultJsonUnmarshaller()), a);
                        GetParametersForImportResult getParametersForImportResult = (GetParametersForImportResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getParametersForImportResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, getParametersForImportRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getParametersForImportRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getParametersForImportRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.GetPublicKeyRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public GetPublicKeyResult mo63776a(GetPublicKeyRequest getPublicKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getPublicKeyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetPublicKeyRequest> a2 = new GetPublicKeyRequestMarshaller().mo62079a((GetPublicKeyRequest) getPublicKeyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new GetPublicKeyResultJsonUnmarshaller()), a);
                        GetPublicKeyResult getPublicKeyResult = (GetPublicKeyResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getPublicKeyResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, getPublicKeyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getPublicKeyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getPublicKeyRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.ImportKeyMaterialRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ImportKeyMaterialResult mo63775a(ImportKeyMaterialRequest importKeyMaterialRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(importKeyMaterialRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ImportKeyMaterialRequest> a2 = new ImportKeyMaterialRequestMarshaller().mo62079a((ImportKeyMaterialRequest) importKeyMaterialRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ImportKeyMaterialResultJsonUnmarshaller()), a);
                        ImportKeyMaterialResult importKeyMaterialResult = (ImportKeyMaterialResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return importKeyMaterialResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, importKeyMaterialRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            importKeyMaterialRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, importKeyMaterialRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.ListAliasesRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ListAliasesResult mo63774a(ListAliasesRequest listAliasesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listAliasesRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListAliasesRequest> a2 = new ListAliasesRequestMarshaller().mo62079a((ListAliasesRequest) listAliasesRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ListAliasesResultJsonUnmarshaller()), a);
                        ListAliasesResult listAliasesResult = (ListAliasesResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listAliasesResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, listAliasesRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listAliasesRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listAliasesRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.ListGrantsRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ListGrantsResult mo63773a(ListGrantsRequest listGrantsRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listGrantsRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListGrantsRequest> a2 = new ListGrantsRequestMarshaller().mo62079a((ListGrantsRequest) listGrantsRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ListGrantsResultJsonUnmarshaller()), a);
                        ListGrantsResult listGrantsResult = (ListGrantsResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listGrantsResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, listGrantsRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listGrantsRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listGrantsRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.ListKeyPoliciesRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ListKeyPoliciesResult mo63772a(ListKeyPoliciesRequest listKeyPoliciesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listKeyPoliciesRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListKeyPoliciesRequest> a2 = new ListKeyPoliciesRequestMarshaller().mo62079a((ListKeyPoliciesRequest) listKeyPoliciesRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ListKeyPoliciesResultJsonUnmarshaller()), a);
                        ListKeyPoliciesResult listKeyPoliciesResult = (ListKeyPoliciesResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listKeyPoliciesResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, listKeyPoliciesRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listKeyPoliciesRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listKeyPoliciesRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.ListKeysRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ListKeysResult mo63771a(ListKeysRequest listKeysRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listKeysRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListKeysRequest> a2 = new ListKeysRequestMarshaller().mo62079a((ListKeysRequest) listKeysRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ListKeysResultJsonUnmarshaller()), a);
                        ListKeysResult listKeysResult = (ListKeysResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listKeysResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, listKeysRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listKeysRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listKeysRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.ListResourceTagsRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ListResourceTagsResult mo63770a(ListResourceTagsRequest listResourceTagsRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listResourceTagsRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListResourceTagsRequest> a2 = new ListResourceTagsRequestMarshaller().mo62079a((ListResourceTagsRequest) listResourceTagsRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ListResourceTagsResultJsonUnmarshaller()), a);
                        ListResourceTagsResult listResourceTagsResult = (ListResourceTagsResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listResourceTagsResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, listResourceTagsRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listResourceTagsRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listResourceTagsRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.ListRetirableGrantsRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ListRetirableGrantsResult mo63769a(ListRetirableGrantsRequest listRetirableGrantsRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listRetirableGrantsRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListRetirableGrantsRequest> a2 = new ListRetirableGrantsRequestMarshaller().mo62079a((ListRetirableGrantsRequest) listRetirableGrantsRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ListRetirableGrantsResultJsonUnmarshaller()), a);
                        ListRetirableGrantsResult listRetirableGrantsResult = (ListRetirableGrantsResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listRetirableGrantsResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, listRetirableGrantsRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listRetirableGrantsRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listRetirableGrantsRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.PutKeyPolicyRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63768a(PutKeyPolicyRequest putKeyPolicyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(putKeyPolicyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<PutKeyPolicyRequest> a2 = new PutKeyPolicyRequestMarshaller().mo62079a((PutKeyPolicyRequest) putKeyPolicyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, putKeyPolicyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            putKeyPolicyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, putKeyPolicyRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.ReEncryptRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ReEncryptResult mo63767a(ReEncryptRequest reEncryptRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(reEncryptRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ReEncryptRequest> a2 = new ReEncryptRequestMarshaller().mo62079a((ReEncryptRequest) reEncryptRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ReEncryptResultJsonUnmarshaller()), a);
                        ReEncryptResult reEncryptResult = (ReEncryptResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return reEncryptResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, reEncryptRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            reEncryptRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, reEncryptRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.RetireGrantRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63766a(RetireGrantRequest retireGrantRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(retireGrantRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<RetireGrantRequest> a2 = new RetireGrantRequestMarshaller().mo62079a((RetireGrantRequest) retireGrantRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, retireGrantRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            retireGrantRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, retireGrantRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.RevokeGrantRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63765a(RevokeGrantRequest revokeGrantRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(revokeGrantRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<RevokeGrantRequest> a2 = new RevokeGrantRequestMarshaller().mo62079a((RevokeGrantRequest) revokeGrantRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, revokeGrantRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            revokeGrantRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, revokeGrantRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.ScheduleKeyDeletionRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public ScheduleKeyDeletionResult mo63764a(ScheduleKeyDeletionRequest scheduleKeyDeletionRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(scheduleKeyDeletionRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ScheduleKeyDeletionRequest> a2 = new ScheduleKeyDeletionRequestMarshaller().mo62079a((ScheduleKeyDeletionRequest) scheduleKeyDeletionRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new ScheduleKeyDeletionResultJsonUnmarshaller()), a);
                        ScheduleKeyDeletionResult scheduleKeyDeletionResult = (ScheduleKeyDeletionResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return scheduleKeyDeletionResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, scheduleKeyDeletionRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            scheduleKeyDeletionRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, scheduleKeyDeletionRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.SignRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public SignResult mo63763a(SignRequest signRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(signRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<SignRequest> a2 = new SignRequestMarshaller().mo62079a((SignRequest) signRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new SignResultJsonUnmarshaller()), a);
                        SignResult signResult = (SignResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return signResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, signRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            signRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, signRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.TagResourceRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63762a(TagResourceRequest tagResourceRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(tagResourceRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<TagResourceRequest> a2 = new TagResourceRequestMarshaller().mo62079a((TagResourceRequest) tagResourceRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, tagResourceRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            tagResourceRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, tagResourceRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.UntagResourceRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63761a(UntagResourceRequest untagResourceRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(untagResourceRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<UntagResourceRequest> a2 = new UntagResourceRequestMarshaller().mo62079a((UntagResourceRequest) untagResourceRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, untagResourceRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            untagResourceRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, untagResourceRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.UpdateAliasRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63760a(UpdateAliasRequest updateAliasRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(updateAliasRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<UpdateAliasRequest> a2 = new UpdateAliasRequestMarshaller().mo62079a((UpdateAliasRequest) updateAliasRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, updateAliasRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            updateAliasRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, updateAliasRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.kms.model.UpdateCustomKeyStoreRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public UpdateCustomKeyStoreResult mo63759a(UpdateCustomKeyStoreRequest updateCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(updateCustomKeyStoreRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<UpdateCustomKeyStoreRequest> a2 = new UpdateCustomKeyStoreRequestMarshaller().mo62079a((UpdateCustomKeyStoreRequest) updateCustomKeyStoreRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new UpdateCustomKeyStoreResultJsonUnmarshaller()), a);
                        UpdateCustomKeyStoreResult updateCustomKeyStoreResult = (UpdateCustomKeyStoreResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return updateCustomKeyStoreResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, updateCustomKeyStoreRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            updateCustomKeyStoreRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, updateCustomKeyStoreRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.UpdateKeyDescriptionRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public void mo63758a(UpdateKeyDescriptionRequest updateKeyDescriptionRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(updateKeyDescriptionRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<UpdateKeyDescriptionRequest> a2 = new UpdateKeyDescriptionRequestMarshaller().mo62079a((UpdateKeyDescriptionRequest) updateKeyDescriptionRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m63803a(a2, new JsonResponseHandler(null), a);
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, null, true);
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, updateKeyDescriptionRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            updateKeyDescriptionRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, updateKeyDescriptionRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.kms.AWSKMSClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.kms.model.VerifyRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public VerifyResult mo63757a(VerifyRequest verifyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(verifyRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<VerifyRequest> a2 = new VerifyRequestMarshaller().mo62079a((VerifyRequest) verifyRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m63803a(a2, new JsonResponseHandler(new VerifyResultJsonUnmarshaller()), a);
                        VerifyResult verifyResult = (VerifyResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return verifyResult;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66435a(c, verifyRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            verifyRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, verifyRequest, null, true);
            throw th;
        }
    }

    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: a */
    public CreateKeyResult mo63804a() throws AmazonServiceException, AmazonClientException {
        return mo63797a(new CreateKeyRequest());
    }

    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: b_ */
    public ListKeysResult mo63755b_() throws AmazonServiceException, AmazonClientException {
        return mo63771a(new ListKeysRequest());
    }

    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: c_ */
    public ListAliasesResult mo63754c_() throws AmazonServiceException, AmazonClientException {
        return mo63774a(new ListAliasesRequest());
    }

    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: d_ */
    public void mo63752d_() throws AmazonServiceException, AmazonClientException {
        mo63766a(new RetireGrantRequest());
    }

    @Override // com.amazonaws.services.kms.AWSKMS
    /* renamed from: e_ */
    public GenerateRandomResult mo63751e_() throws AmazonServiceException, AmazonClientException {
        return mo63780a(new GenerateRandomRequest());
    }

    @Override // com.amazonaws.services.kms.AWSKMS
    @Deprecated
    /* renamed from: c_ */
    public ResponseMetadata mo63753c_(AmazonWebServiceRequest amazonWebServiceRequest) {
        return this.f5873d.m66006a(amazonWebServiceRequest);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private <X, Y extends AmazonWebServiceRequest> Response<X> m63803a(Request<Y> request, HttpResponseHandler<AmazonWebServiceResponse<X>> httpResponseHandler, ExecutionContext executionContext) {
        request.mo66329a(this.f5871b);
        request.mo66335a(this.f5875f);
        AWSRequestMetrics c = executionContext.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.CredentialsRequestTime);
        try {
            AWSCredentials a = this.f8126i.mo65666a();
            c.mo62007b(AWSRequestMetrics.Field.CredentialsRequestTime);
            AmazonWebServiceRequest a2 = request.mo66336a();
            if (!(a2 == null || a2.getRequestCredentials() == null)) {
                a = a2.getRequestCredentials();
            }
            executionContext.m65982a(a);
            return this.f5873d.m65998a((Request<?>) request, (HttpResponseHandler) httpResponseHandler, (HttpResponseHandler<AmazonServiceException>) new JsonErrorResponseHandler(this.f8125h), executionContext);
        } catch (Throwable th) {
            c.mo62007b(AWSRequestMetrics.Field.CredentialsRequestTime);
            throw th;
        }
    }
}
