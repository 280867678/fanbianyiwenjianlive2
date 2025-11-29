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
import com.amazonaws.util.AWSRequestMetrics$Field;
import java.util.ArrayList;
import java.util.List;

public class AWSKMSClient extends AmazonWebServiceClient implements AWSKMS {
    private AWSCredentialsProvider awsCredentialsProvider;
    protected List<JsonErrorUnmarshaller> jsonErrorUnmarshallers;

    private static ClientConfiguration adjustClientConfiguration(ClientConfiguration clientConfiguration) {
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
        super(adjustClientConfiguration(clientConfiguration), requestMetricCollector);
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init();
    }

    public AWSKMSClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(adjustClientConfiguration(clientConfiguration), httpClient);
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init();
    }

    private void init() {
        this.jsonErrorUnmarshallers = new ArrayList();
        this.jsonErrorUnmarshallers.add(new AlreadyExistsExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CloudHsmClusterInUseExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CloudHsmClusterInvalidConfigurationExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CloudHsmClusterNotActiveExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CloudHsmClusterNotFoundExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CloudHsmClusterNotRelatedExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CustomKeyStoreHasCMKsExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CustomKeyStoreInvalidStateExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CustomKeyStoreNameInUseExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new CustomKeyStoreNotFoundExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new DependencyTimeoutExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new DisabledExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new ExpiredImportTokenExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new IncorrectKeyExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new IncorrectKeyMaterialExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new IncorrectTrustAnchorExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidAliasNameExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidArnExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidCiphertextExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidGrantIdExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidGrantTokenExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidImportTokenExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidKeyUsageExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidMarkerExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new KMSInternalExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new KMSInvalidSignatureExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new KMSInvalidStateExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new KeyUnavailableExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new LimitExceededExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new MalformedPolicyDocumentExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new NotFoundExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new TagExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new UnsupportedOperationExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new JsonErrorUnmarshaller());
        setEndpoint("kms.us-east-1.amazonaws.com");
        this.endpointPrefix = "kms";
        HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
        this.requestHandler2s.addAll(handlerChainFactory.newRequestHandlerChain("/com/amazonaws/services/kms/request.handlers"));
        this.requestHandler2s.addAll(handlerChainFactory.newRequestHandler2Chain("/com/amazonaws/services/kms/request.handler2s"));
    }

    public CancelKeyDeletionResult cancelKeyDeletion(CancelKeyDeletionRequest cancelKeyDeletionRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) cancelKeyDeletionRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                cancelKeyDeletionRequest = new CancelKeyDeletionRequestMarshaller().marshall(cancelKeyDeletionRequest);
                try {
                    cancelKeyDeletionRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cancelKeyDeletionRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(cancelKeyDeletionRequest, new JsonResponseHandler(new CancelKeyDeletionResultJsonUnmarshaller()), createExecutionContext);
                CancelKeyDeletionResult cancelKeyDeletionResult = (CancelKeyDeletionResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, cancelKeyDeletionRequest, response, true);
                return cancelKeyDeletionResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, cancelKeyDeletionRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            cancelKeyDeletionRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, cancelKeyDeletionRequest, response, true);
            throw th;
        }
    }

    public ConnectCustomKeyStoreResult connectCustomKeyStore(ConnectCustomKeyStoreRequest connectCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) connectCustomKeyStoreRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                connectCustomKeyStoreRequest = new ConnectCustomKeyStoreRequestMarshaller().marshall(connectCustomKeyStoreRequest);
                try {
                    connectCustomKeyStoreRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                connectCustomKeyStoreRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(connectCustomKeyStoreRequest, new JsonResponseHandler(new ConnectCustomKeyStoreResultJsonUnmarshaller()), createExecutionContext);
                ConnectCustomKeyStoreResult connectCustomKeyStoreResult = (ConnectCustomKeyStoreResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, connectCustomKeyStoreRequest, response, true);
                return connectCustomKeyStoreResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, connectCustomKeyStoreRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            connectCustomKeyStoreRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, connectCustomKeyStoreRequest, response, true);
            throw th;
        }
    }

    public void createAlias(CreateAliasRequest createAliasRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) createAliasRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                createAliasRequest = new CreateAliasRequestMarshaller().marshall(createAliasRequest);
                try {
                    createAliasRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                createAliasRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(createAliasRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createAliasRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createAliasRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            createAliasRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, createAliasRequest, null, true);
            throw th;
        }
    }

    public CreateCustomKeyStoreResult createCustomKeyStore(CreateCustomKeyStoreRequest createCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) createCustomKeyStoreRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                createCustomKeyStoreRequest = new CreateCustomKeyStoreRequestMarshaller().marshall(createCustomKeyStoreRequest);
                try {
                    createCustomKeyStoreRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                createCustomKeyStoreRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(createCustomKeyStoreRequest, new JsonResponseHandler(new CreateCustomKeyStoreResultJsonUnmarshaller()), createExecutionContext);
                CreateCustomKeyStoreResult createCustomKeyStoreResult = (CreateCustomKeyStoreResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createCustomKeyStoreRequest, response, true);
                return createCustomKeyStoreResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createCustomKeyStoreRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            createCustomKeyStoreRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, createCustomKeyStoreRequest, response, true);
            throw th;
        }
    }

    public CreateGrantResult createGrant(CreateGrantRequest createGrantRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) createGrantRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                createGrantRequest = new CreateGrantRequestMarshaller().marshall(createGrantRequest);
                try {
                    createGrantRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                createGrantRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(createGrantRequest, new JsonResponseHandler(new CreateGrantResultJsonUnmarshaller()), createExecutionContext);
                CreateGrantResult createGrantResult = (CreateGrantResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createGrantRequest, response, true);
                return createGrantResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createGrantRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            createGrantRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, createGrantRequest, response, true);
            throw th;
        }
    }

    public CreateKeyResult createKey(CreateKeyRequest createKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) createKeyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                createKeyRequest = new CreateKeyRequestMarshaller().marshall(createKeyRequest);
                try {
                    createKeyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                createKeyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(createKeyRequest, new JsonResponseHandler(new CreateKeyResultJsonUnmarshaller()), createExecutionContext);
                CreateKeyResult createKeyResult = (CreateKeyResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createKeyRequest, response, true);
                return createKeyResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createKeyRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            createKeyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, createKeyRequest, response, true);
            throw th;
        }
    }

    public DecryptResult decrypt(DecryptRequest decryptRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) decryptRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                decryptRequest = new DecryptRequestMarshaller().marshall(decryptRequest);
                try {
                    decryptRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                decryptRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(decryptRequest, new JsonResponseHandler(new DecryptResultJsonUnmarshaller()), createExecutionContext);
                DecryptResult decryptResult = (DecryptResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, decryptRequest, response, true);
                return decryptResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, decryptRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            decryptRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, decryptRequest, response, true);
            throw th;
        }
    }

    public void deleteAlias(DeleteAliasRequest deleteAliasRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) deleteAliasRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                deleteAliasRequest = new DeleteAliasRequestMarshaller().marshall(deleteAliasRequest);
                try {
                    deleteAliasRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                deleteAliasRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(deleteAliasRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteAliasRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteAliasRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            deleteAliasRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, deleteAliasRequest, null, true);
            throw th;
        }
    }

    public DeleteCustomKeyStoreResult deleteCustomKeyStore(DeleteCustomKeyStoreRequest deleteCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) deleteCustomKeyStoreRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                deleteCustomKeyStoreRequest = new DeleteCustomKeyStoreRequestMarshaller().marshall(deleteCustomKeyStoreRequest);
                try {
                    deleteCustomKeyStoreRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                deleteCustomKeyStoreRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(deleteCustomKeyStoreRequest, new JsonResponseHandler(new DeleteCustomKeyStoreResultJsonUnmarshaller()), createExecutionContext);
                DeleteCustomKeyStoreResult deleteCustomKeyStoreResult = (DeleteCustomKeyStoreResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteCustomKeyStoreRequest, response, true);
                return deleteCustomKeyStoreResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteCustomKeyStoreRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            deleteCustomKeyStoreRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, deleteCustomKeyStoreRequest, response, true);
            throw th;
        }
    }

    public void deleteImportedKeyMaterial(DeleteImportedKeyMaterialRequest deleteImportedKeyMaterialRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) deleteImportedKeyMaterialRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                deleteImportedKeyMaterialRequest = new DeleteImportedKeyMaterialRequestMarshaller().marshall(deleteImportedKeyMaterialRequest);
                try {
                    deleteImportedKeyMaterialRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                deleteImportedKeyMaterialRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(deleteImportedKeyMaterialRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteImportedKeyMaterialRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteImportedKeyMaterialRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            deleteImportedKeyMaterialRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, deleteImportedKeyMaterialRequest, null, true);
            throw th;
        }
    }

    public DescribeCustomKeyStoresResult describeCustomKeyStores(DescribeCustomKeyStoresRequest describeCustomKeyStoresRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) describeCustomKeyStoresRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                describeCustomKeyStoresRequest = new DescribeCustomKeyStoresRequestMarshaller().marshall(describeCustomKeyStoresRequest);
                try {
                    describeCustomKeyStoresRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                describeCustomKeyStoresRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(describeCustomKeyStoresRequest, new JsonResponseHandler(new DescribeCustomKeyStoresResultJsonUnmarshaller()), createExecutionContext);
                DescribeCustomKeyStoresResult describeCustomKeyStoresResult = (DescribeCustomKeyStoresResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, describeCustomKeyStoresRequest, response, true);
                return describeCustomKeyStoresResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, describeCustomKeyStoresRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            describeCustomKeyStoresRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, describeCustomKeyStoresRequest, response, true);
            throw th;
        }
    }

    public DescribeKeyResult describeKey(DescribeKeyRequest describeKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) describeKeyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                describeKeyRequest = new DescribeKeyRequestMarshaller().marshall(describeKeyRequest);
                try {
                    describeKeyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                describeKeyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(describeKeyRequest, new JsonResponseHandler(new DescribeKeyResultJsonUnmarshaller()), createExecutionContext);
                DescribeKeyResult describeKeyResult = (DescribeKeyResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, describeKeyRequest, response, true);
                return describeKeyResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, describeKeyRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            describeKeyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, describeKeyRequest, response, true);
            throw th;
        }
    }

    public void disableKey(DisableKeyRequest disableKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) disableKeyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                disableKeyRequest = new DisableKeyRequestMarshaller().marshall(disableKeyRequest);
                try {
                    disableKeyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                disableKeyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(disableKeyRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, disableKeyRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, disableKeyRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            disableKeyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, disableKeyRequest, null, true);
            throw th;
        }
    }

    public void disableKeyRotation(DisableKeyRotationRequest disableKeyRotationRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) disableKeyRotationRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                disableKeyRotationRequest = new DisableKeyRotationRequestMarshaller().marshall(disableKeyRotationRequest);
                try {
                    disableKeyRotationRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                disableKeyRotationRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(disableKeyRotationRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, disableKeyRotationRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, disableKeyRotationRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            disableKeyRotationRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, disableKeyRotationRequest, null, true);
            throw th;
        }
    }

    public DisconnectCustomKeyStoreResult disconnectCustomKeyStore(DisconnectCustomKeyStoreRequest disconnectCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) disconnectCustomKeyStoreRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                disconnectCustomKeyStoreRequest = new DisconnectCustomKeyStoreRequestMarshaller().marshall(disconnectCustomKeyStoreRequest);
                try {
                    disconnectCustomKeyStoreRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                disconnectCustomKeyStoreRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(disconnectCustomKeyStoreRequest, new JsonResponseHandler(new DisconnectCustomKeyStoreResultJsonUnmarshaller()), createExecutionContext);
                DisconnectCustomKeyStoreResult disconnectCustomKeyStoreResult = (DisconnectCustomKeyStoreResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, disconnectCustomKeyStoreRequest, response, true);
                return disconnectCustomKeyStoreResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, disconnectCustomKeyStoreRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            disconnectCustomKeyStoreRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, disconnectCustomKeyStoreRequest, response, true);
            throw th;
        }
    }

    public void enableKey(EnableKeyRequest enableKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) enableKeyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                enableKeyRequest = new EnableKeyRequestMarshaller().marshall(enableKeyRequest);
                try {
                    enableKeyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                enableKeyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(enableKeyRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, enableKeyRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, enableKeyRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            enableKeyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, enableKeyRequest, null, true);
            throw th;
        }
    }

    public void enableKeyRotation(EnableKeyRotationRequest enableKeyRotationRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) enableKeyRotationRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                enableKeyRotationRequest = new EnableKeyRotationRequestMarshaller().marshall(enableKeyRotationRequest);
                try {
                    enableKeyRotationRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                enableKeyRotationRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(enableKeyRotationRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, enableKeyRotationRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, enableKeyRotationRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            enableKeyRotationRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, enableKeyRotationRequest, null, true);
            throw th;
        }
    }

    public EncryptResult encrypt(EncryptRequest encryptRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) encryptRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                encryptRequest = new EncryptRequestMarshaller().marshall(encryptRequest);
                try {
                    encryptRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                encryptRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(encryptRequest, new JsonResponseHandler(new EncryptResultJsonUnmarshaller()), createExecutionContext);
                EncryptResult encryptResult = (EncryptResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, encryptRequest, response, true);
                return encryptResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, encryptRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            encryptRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, encryptRequest, response, true);
            throw th;
        }
    }

    public GenerateDataKeyResult generateDataKey(GenerateDataKeyRequest generateDataKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) generateDataKeyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                generateDataKeyRequest = new GenerateDataKeyRequestMarshaller().marshall(generateDataKeyRequest);
                try {
                    generateDataKeyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                generateDataKeyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(generateDataKeyRequest, new JsonResponseHandler(new GenerateDataKeyResultJsonUnmarshaller()), createExecutionContext);
                GenerateDataKeyResult generateDataKeyResult = (GenerateDataKeyResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateDataKeyRequest, response, true);
                return generateDataKeyResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateDataKeyRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            generateDataKeyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, generateDataKeyRequest, response, true);
            throw th;
        }
    }

    public GenerateDataKeyPairResult generateDataKeyPair(GenerateDataKeyPairRequest generateDataKeyPairRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) generateDataKeyPairRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                generateDataKeyPairRequest = new GenerateDataKeyPairRequestMarshaller().marshall(generateDataKeyPairRequest);
                try {
                    generateDataKeyPairRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                generateDataKeyPairRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(generateDataKeyPairRequest, new JsonResponseHandler(new GenerateDataKeyPairResultJsonUnmarshaller()), createExecutionContext);
                GenerateDataKeyPairResult generateDataKeyPairResult = (GenerateDataKeyPairResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateDataKeyPairRequest, response, true);
                return generateDataKeyPairResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateDataKeyPairRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            generateDataKeyPairRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, generateDataKeyPairRequest, response, true);
            throw th;
        }
    }

    public GenerateDataKeyPairWithoutPlaintextResult generateDataKeyPairWithoutPlaintext(GenerateDataKeyPairWithoutPlaintextRequest generateDataKeyPairWithoutPlaintextRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) generateDataKeyPairWithoutPlaintextRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                generateDataKeyPairWithoutPlaintextRequest = new GenerateDataKeyPairWithoutPlaintextRequestMarshaller().marshall(generateDataKeyPairWithoutPlaintextRequest);
                try {
                    generateDataKeyPairWithoutPlaintextRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                generateDataKeyPairWithoutPlaintextRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(generateDataKeyPairWithoutPlaintextRequest, new JsonResponseHandler(new GenerateDataKeyPairWithoutPlaintextResultJsonUnmarshaller()), createExecutionContext);
                GenerateDataKeyPairWithoutPlaintextResult generateDataKeyPairWithoutPlaintextResult = (GenerateDataKeyPairWithoutPlaintextResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateDataKeyPairWithoutPlaintextRequest, response, true);
                return generateDataKeyPairWithoutPlaintextResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateDataKeyPairWithoutPlaintextRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            generateDataKeyPairWithoutPlaintextRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, generateDataKeyPairWithoutPlaintextRequest, response, true);
            throw th;
        }
    }

    public GenerateDataKeyWithoutPlaintextResult generateDataKeyWithoutPlaintext(GenerateDataKeyWithoutPlaintextRequest generateDataKeyWithoutPlaintextRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) generateDataKeyWithoutPlaintextRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                generateDataKeyWithoutPlaintextRequest = new GenerateDataKeyWithoutPlaintextRequestMarshaller().marshall(generateDataKeyWithoutPlaintextRequest);
                try {
                    generateDataKeyWithoutPlaintextRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                generateDataKeyWithoutPlaintextRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(generateDataKeyWithoutPlaintextRequest, new JsonResponseHandler(new GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller()), createExecutionContext);
                GenerateDataKeyWithoutPlaintextResult generateDataKeyWithoutPlaintextResult = (GenerateDataKeyWithoutPlaintextResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateDataKeyWithoutPlaintextRequest, response, true);
                return generateDataKeyWithoutPlaintextResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateDataKeyWithoutPlaintextRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            generateDataKeyWithoutPlaintextRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, generateDataKeyWithoutPlaintextRequest, response, true);
            throw th;
        }
    }

    public GenerateRandomResult generateRandom(GenerateRandomRequest generateRandomRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) generateRandomRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                generateRandomRequest = new GenerateRandomRequestMarshaller().marshall(generateRandomRequest);
                try {
                    generateRandomRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                generateRandomRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(generateRandomRequest, new JsonResponseHandler(new GenerateRandomResultJsonUnmarshaller()), createExecutionContext);
                GenerateRandomResult generateRandomResult = (GenerateRandomResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateRandomRequest, response, true);
                return generateRandomResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, generateRandomRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            generateRandomRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, generateRandomRequest, response, true);
            throw th;
        }
    }

    public GetKeyPolicyResult getKeyPolicy(GetKeyPolicyRequest getKeyPolicyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getKeyPolicyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getKeyPolicyRequest = new GetKeyPolicyRequestMarshaller().marshall(getKeyPolicyRequest);
                try {
                    getKeyPolicyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getKeyPolicyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getKeyPolicyRequest, new JsonResponseHandler(new GetKeyPolicyResultJsonUnmarshaller()), createExecutionContext);
                GetKeyPolicyResult getKeyPolicyResult = (GetKeyPolicyResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getKeyPolicyRequest, response, true);
                return getKeyPolicyResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getKeyPolicyRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getKeyPolicyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getKeyPolicyRequest, response, true);
            throw th;
        }
    }

    public GetKeyRotationStatusResult getKeyRotationStatus(GetKeyRotationStatusRequest getKeyRotationStatusRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getKeyRotationStatusRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getKeyRotationStatusRequest = new GetKeyRotationStatusRequestMarshaller().marshall(getKeyRotationStatusRequest);
                try {
                    getKeyRotationStatusRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getKeyRotationStatusRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getKeyRotationStatusRequest, new JsonResponseHandler(new GetKeyRotationStatusResultJsonUnmarshaller()), createExecutionContext);
                GetKeyRotationStatusResult getKeyRotationStatusResult = (GetKeyRotationStatusResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getKeyRotationStatusRequest, response, true);
                return getKeyRotationStatusResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getKeyRotationStatusRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getKeyRotationStatusRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getKeyRotationStatusRequest, response, true);
            throw th;
        }
    }

    public GetParametersForImportResult getParametersForImport(GetParametersForImportRequest getParametersForImportRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getParametersForImportRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getParametersForImportRequest = new GetParametersForImportRequestMarshaller().marshall(getParametersForImportRequest);
                try {
                    getParametersForImportRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getParametersForImportRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getParametersForImportRequest, new JsonResponseHandler(new GetParametersForImportResultJsonUnmarshaller()), createExecutionContext);
                GetParametersForImportResult getParametersForImportResult = (GetParametersForImportResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getParametersForImportRequest, response, true);
                return getParametersForImportResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getParametersForImportRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getParametersForImportRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getParametersForImportRequest, response, true);
            throw th;
        }
    }

    public GetPublicKeyResult getPublicKey(GetPublicKeyRequest getPublicKeyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getPublicKeyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getPublicKeyRequest = new GetPublicKeyRequestMarshaller().marshall(getPublicKeyRequest);
                try {
                    getPublicKeyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getPublicKeyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getPublicKeyRequest, new JsonResponseHandler(new GetPublicKeyResultJsonUnmarshaller()), createExecutionContext);
                GetPublicKeyResult getPublicKeyResult = (GetPublicKeyResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getPublicKeyRequest, response, true);
                return getPublicKeyResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getPublicKeyRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getPublicKeyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getPublicKeyRequest, response, true);
            throw th;
        }
    }

    public ImportKeyMaterialResult importKeyMaterial(ImportKeyMaterialRequest importKeyMaterialRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) importKeyMaterialRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                importKeyMaterialRequest = new ImportKeyMaterialRequestMarshaller().marshall(importKeyMaterialRequest);
                try {
                    importKeyMaterialRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                importKeyMaterialRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(importKeyMaterialRequest, new JsonResponseHandler(new ImportKeyMaterialResultJsonUnmarshaller()), createExecutionContext);
                ImportKeyMaterialResult importKeyMaterialResult = (ImportKeyMaterialResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, importKeyMaterialRequest, response, true);
                return importKeyMaterialResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, importKeyMaterialRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            importKeyMaterialRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, importKeyMaterialRequest, response, true);
            throw th;
        }
    }

    public ListAliasesResult listAliases(ListAliasesRequest listAliasesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listAliasesRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listAliasesRequest = new ListAliasesRequestMarshaller().marshall(listAliasesRequest);
                try {
                    listAliasesRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listAliasesRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listAliasesRequest, new JsonResponseHandler(new ListAliasesResultJsonUnmarshaller()), createExecutionContext);
                ListAliasesResult listAliasesResult = (ListAliasesResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listAliasesRequest, response, true);
                return listAliasesResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listAliasesRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listAliasesRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listAliasesRequest, response, true);
            throw th;
        }
    }

    public ListGrantsResult listGrants(ListGrantsRequest listGrantsRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listGrantsRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listGrantsRequest = new ListGrantsRequestMarshaller().marshall(listGrantsRequest);
                try {
                    listGrantsRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listGrantsRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listGrantsRequest, new JsonResponseHandler(new ListGrantsResultJsonUnmarshaller()), createExecutionContext);
                ListGrantsResult listGrantsResult = (ListGrantsResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listGrantsRequest, response, true);
                return listGrantsResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listGrantsRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listGrantsRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listGrantsRequest, response, true);
            throw th;
        }
    }

    public ListKeyPoliciesResult listKeyPolicies(ListKeyPoliciesRequest listKeyPoliciesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listKeyPoliciesRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listKeyPoliciesRequest = new ListKeyPoliciesRequestMarshaller().marshall(listKeyPoliciesRequest);
                try {
                    listKeyPoliciesRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listKeyPoliciesRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listKeyPoliciesRequest, new JsonResponseHandler(new ListKeyPoliciesResultJsonUnmarshaller()), createExecutionContext);
                ListKeyPoliciesResult listKeyPoliciesResult = (ListKeyPoliciesResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listKeyPoliciesRequest, response, true);
                return listKeyPoliciesResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listKeyPoliciesRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listKeyPoliciesRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listKeyPoliciesRequest, response, true);
            throw th;
        }
    }

    public ListKeysResult listKeys(ListKeysRequest listKeysRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listKeysRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listKeysRequest = new ListKeysRequestMarshaller().marshall(listKeysRequest);
                try {
                    listKeysRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listKeysRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listKeysRequest, new JsonResponseHandler(new ListKeysResultJsonUnmarshaller()), createExecutionContext);
                ListKeysResult listKeysResult = (ListKeysResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listKeysRequest, response, true);
                return listKeysResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listKeysRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listKeysRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listKeysRequest, response, true);
            throw th;
        }
    }

    public ListResourceTagsResult listResourceTags(ListResourceTagsRequest listResourceTagsRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listResourceTagsRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listResourceTagsRequest = new ListResourceTagsRequestMarshaller().marshall(listResourceTagsRequest);
                try {
                    listResourceTagsRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listResourceTagsRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listResourceTagsRequest, new JsonResponseHandler(new ListResourceTagsResultJsonUnmarshaller()), createExecutionContext);
                ListResourceTagsResult listResourceTagsResult = (ListResourceTagsResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listResourceTagsRequest, response, true);
                return listResourceTagsResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listResourceTagsRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listResourceTagsRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listResourceTagsRequest, response, true);
            throw th;
        }
    }

    public ListRetirableGrantsResult listRetirableGrants(ListRetirableGrantsRequest listRetirableGrantsRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listRetirableGrantsRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listRetirableGrantsRequest = new ListRetirableGrantsRequestMarshaller().marshall(listRetirableGrantsRequest);
                try {
                    listRetirableGrantsRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listRetirableGrantsRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listRetirableGrantsRequest, new JsonResponseHandler(new ListRetirableGrantsResultJsonUnmarshaller()), createExecutionContext);
                ListRetirableGrantsResult listRetirableGrantsResult = (ListRetirableGrantsResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listRetirableGrantsRequest, response, true);
                return listRetirableGrantsResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listRetirableGrantsRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listRetirableGrantsRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listRetirableGrantsRequest, response, true);
            throw th;
        }
    }

    public void putKeyPolicy(PutKeyPolicyRequest putKeyPolicyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) putKeyPolicyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                putKeyPolicyRequest = new PutKeyPolicyRequestMarshaller().marshall(putKeyPolicyRequest);
                try {
                    putKeyPolicyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                putKeyPolicyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(putKeyPolicyRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, putKeyPolicyRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, putKeyPolicyRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            putKeyPolicyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, putKeyPolicyRequest, null, true);
            throw th;
        }
    }

    public ReEncryptResult reEncrypt(ReEncryptRequest reEncryptRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) reEncryptRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                reEncryptRequest = new ReEncryptRequestMarshaller().marshall(reEncryptRequest);
                try {
                    reEncryptRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                reEncryptRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(reEncryptRequest, new JsonResponseHandler(new ReEncryptResultJsonUnmarshaller()), createExecutionContext);
                ReEncryptResult reEncryptResult = (ReEncryptResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, reEncryptRequest, response, true);
                return reEncryptResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, reEncryptRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            reEncryptRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, reEncryptRequest, response, true);
            throw th;
        }
    }

    public void retireGrant(RetireGrantRequest retireGrantRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) retireGrantRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                retireGrantRequest = new RetireGrantRequestMarshaller().marshall(retireGrantRequest);
                try {
                    retireGrantRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                retireGrantRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(retireGrantRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, retireGrantRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, retireGrantRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            retireGrantRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, retireGrantRequest, null, true);
            throw th;
        }
    }

    public void revokeGrant(RevokeGrantRequest revokeGrantRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) revokeGrantRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                revokeGrantRequest = new RevokeGrantRequestMarshaller().marshall(revokeGrantRequest);
                try {
                    revokeGrantRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                revokeGrantRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(revokeGrantRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, revokeGrantRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, revokeGrantRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            revokeGrantRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, revokeGrantRequest, null, true);
            throw th;
        }
    }

    public ScheduleKeyDeletionResult scheduleKeyDeletion(ScheduleKeyDeletionRequest scheduleKeyDeletionRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) scheduleKeyDeletionRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                scheduleKeyDeletionRequest = new ScheduleKeyDeletionRequestMarshaller().marshall(scheduleKeyDeletionRequest);
                try {
                    scheduleKeyDeletionRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                scheduleKeyDeletionRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(scheduleKeyDeletionRequest, new JsonResponseHandler(new ScheduleKeyDeletionResultJsonUnmarshaller()), createExecutionContext);
                ScheduleKeyDeletionResult scheduleKeyDeletionResult = (ScheduleKeyDeletionResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, scheduleKeyDeletionRequest, response, true);
                return scheduleKeyDeletionResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, scheduleKeyDeletionRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            scheduleKeyDeletionRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, scheduleKeyDeletionRequest, response, true);
            throw th;
        }
    }

    public SignResult sign(SignRequest signRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) signRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                signRequest = new SignRequestMarshaller().marshall(signRequest);
                try {
                    signRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                signRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(signRequest, new JsonResponseHandler(new SignResultJsonUnmarshaller()), createExecutionContext);
                SignResult signResult = (SignResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, signRequest, response, true);
                return signResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, signRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            signRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, signRequest, response, true);
            throw th;
        }
    }

    public void tagResource(TagResourceRequest tagResourceRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) tagResourceRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                tagResourceRequest = new TagResourceRequestMarshaller().marshall(tagResourceRequest);
                try {
                    tagResourceRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                tagResourceRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(tagResourceRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, tagResourceRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, tagResourceRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            tagResourceRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, tagResourceRequest, null, true);
            throw th;
        }
    }

    public void untagResource(UntagResourceRequest untagResourceRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) untagResourceRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                untagResourceRequest = new UntagResourceRequestMarshaller().marshall(untagResourceRequest);
                try {
                    untagResourceRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                untagResourceRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(untagResourceRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, untagResourceRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, untagResourceRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            untagResourceRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, untagResourceRequest, null, true);
            throw th;
        }
    }

    public void updateAlias(UpdateAliasRequest updateAliasRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) updateAliasRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                updateAliasRequest = new UpdateAliasRequestMarshaller().marshall(updateAliasRequest);
                try {
                    updateAliasRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                updateAliasRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(updateAliasRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, updateAliasRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, updateAliasRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            updateAliasRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, updateAliasRequest, null, true);
            throw th;
        }
    }

    public UpdateCustomKeyStoreResult updateCustomKeyStore(UpdateCustomKeyStoreRequest updateCustomKeyStoreRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) updateCustomKeyStoreRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                updateCustomKeyStoreRequest = new UpdateCustomKeyStoreRequestMarshaller().marshall(updateCustomKeyStoreRequest);
                try {
                    updateCustomKeyStoreRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                updateCustomKeyStoreRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(updateCustomKeyStoreRequest, new JsonResponseHandler(new UpdateCustomKeyStoreResultJsonUnmarshaller()), createExecutionContext);
                UpdateCustomKeyStoreResult updateCustomKeyStoreResult = (UpdateCustomKeyStoreResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, updateCustomKeyStoreRequest, response, true);
                return updateCustomKeyStoreResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, updateCustomKeyStoreRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            updateCustomKeyStoreRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, updateCustomKeyStoreRequest, response, true);
            throw th;
        }
    }

    public void updateKeyDescription(UpdateKeyDescriptionRequest updateKeyDescriptionRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) updateKeyDescriptionRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                updateKeyDescriptionRequest = new UpdateKeyDescriptionRequestMarshaller().marshall(updateKeyDescriptionRequest);
                try {
                    updateKeyDescriptionRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                updateKeyDescriptionRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(updateKeyDescriptionRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, updateKeyDescriptionRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, updateKeyDescriptionRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            updateKeyDescriptionRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, updateKeyDescriptionRequest, null, true);
            throw th;
        }
    }

    public VerifyResult verify(VerifyRequest verifyRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) verifyRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                verifyRequest = new VerifyRequestMarshaller().marshall(verifyRequest);
                try {
                    verifyRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                verifyRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(verifyRequest, new JsonResponseHandler(new VerifyResultJsonUnmarshaller()), createExecutionContext);
                VerifyResult verifyResult = (VerifyResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, verifyRequest, response, true);
                return verifyResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, verifyRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            verifyRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, verifyRequest, response, true);
            throw th;
        }
    }

    public CreateKeyResult createKey() throws AmazonServiceException, AmazonClientException {
        return createKey(new CreateKeyRequest());
    }

    public ListKeysResult listKeys() throws AmazonServiceException, AmazonClientException {
        return listKeys(new ListKeysRequest());
    }

    public ListAliasesResult listAliases() throws AmazonServiceException, AmazonClientException {
        return listAliases(new ListAliasesRequest());
    }

    public void retireGrant() throws AmazonServiceException, AmazonClientException {
        retireGrant(new RetireGrantRequest());
    }

    public GenerateRandomResult generateRandom() throws AmazonServiceException, AmazonClientException {
        return generateRandom(new GenerateRandomRequest());
    }

    @Deprecated
    public ResponseMetadata getCachedResponseMetadata(AmazonWebServiceRequest amazonWebServiceRequest) {
        return this.client.getResponseMetadataForRequest(amazonWebServiceRequest);
    }

    private <X, Y extends AmazonWebServiceRequest> Response<X> invoke(Request<Y> request, HttpResponseHandler<AmazonWebServiceResponse<X>> httpResponseHandler, ExecutionContext executionContext) {
        request.setEndpoint(this.endpoint);
        request.setTimeOffset(this.timeOffset);
        AWSRequestMetrics awsRequestMetrics = executionContext.getAwsRequestMetrics();
        AWSCredentials aWSCredentials = AWSRequestMetrics$Field.CredentialsRequestTime;
        awsRequestMetrics.startEvent(aWSCredentials);
        try {
            aWSCredentials = this.awsCredentialsProvider.getCredentials();
            AmazonWebServiceRequest originalRequest = request.getOriginalRequest();
            if (!(originalRequest == null || originalRequest.getRequestCredentials() == null)) {
                aWSCredentials = originalRequest.getRequestCredentials();
            }
            executionContext.setCredentials(aWSCredentials);
            return this.client.execute(request, httpResponseHandler, new JsonErrorResponseHandler(this.jsonErrorUnmarshallers), executionContext);
        } finally {
            httpResponseHandler = AWSRequestMetrics$Field.CredentialsRequestTime;
            awsRequestMetrics.endEvent(httpResponseHandler);
        }
    }
}
