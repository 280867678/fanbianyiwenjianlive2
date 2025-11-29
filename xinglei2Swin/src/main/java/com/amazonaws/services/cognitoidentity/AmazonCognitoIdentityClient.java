package com.amazonaws.services.cognitoidentity;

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
import com.amazonaws.services.cognitoidentity.model.CreateIdentityPoolRequest;
import com.amazonaws.services.cognitoidentity.model.CreateIdentityPoolResult;
import com.amazonaws.services.cognitoidentity.model.DeleteIdentitiesRequest;
import com.amazonaws.services.cognitoidentity.model.DeleteIdentitiesResult;
import com.amazonaws.services.cognitoidentity.model.DeleteIdentityPoolRequest;
import com.amazonaws.services.cognitoidentity.model.DescribeIdentityPoolRequest;
import com.amazonaws.services.cognitoidentity.model.DescribeIdentityPoolResult;
import com.amazonaws.services.cognitoidentity.model.DescribeIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.DescribeIdentityResult;
import com.amazonaws.services.cognitoidentity.model.GetCredentialsForIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.GetCredentialsForIdentityResult;
import com.amazonaws.services.cognitoidentity.model.GetIdRequest;
import com.amazonaws.services.cognitoidentity.model.GetIdResult;
import com.amazonaws.services.cognitoidentity.model.GetIdentityPoolRolesRequest;
import com.amazonaws.services.cognitoidentity.model.GetIdentityPoolRolesResult;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenForDeveloperIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenForDeveloperIdentityResult;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenRequest;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenResult;
import com.amazonaws.services.cognitoidentity.model.ListIdentitiesRequest;
import com.amazonaws.services.cognitoidentity.model.ListIdentitiesResult;
import com.amazonaws.services.cognitoidentity.model.ListIdentityPoolsRequest;
import com.amazonaws.services.cognitoidentity.model.ListIdentityPoolsResult;
import com.amazonaws.services.cognitoidentity.model.ListTagsForResourceRequest;
import com.amazonaws.services.cognitoidentity.model.ListTagsForResourceResult;
import com.amazonaws.services.cognitoidentity.model.LookupDeveloperIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.LookupDeveloperIdentityResult;
import com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesRequest;
import com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesResult;
import com.amazonaws.services.cognitoidentity.model.SetIdentityPoolRolesRequest;
import com.amazonaws.services.cognitoidentity.model.TagResourceRequest;
import com.amazonaws.services.cognitoidentity.model.TagResourceResult;
import com.amazonaws.services.cognitoidentity.model.UnlinkDeveloperIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.UnlinkIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.UntagResourceRequest;
import com.amazonaws.services.cognitoidentity.model.UntagResourceResult;
import com.amazonaws.services.cognitoidentity.model.UpdateIdentityPoolRequest;
import com.amazonaws.services.cognitoidentity.model.UpdateIdentityPoolResult;
import com.amazonaws.services.cognitoidentity.model.transform.ConcurrentModificationExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.CreateIdentityPoolRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.CreateIdentityPoolResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.DeleteIdentitiesRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.DeleteIdentitiesResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.DeleteIdentityPoolRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.DescribeIdentityPoolRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.DescribeIdentityPoolResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.DescribeIdentityRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.DescribeIdentityResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.DeveloperUserAlreadyRegisteredExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ExternalServiceExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetCredentialsForIdentityRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetCredentialsForIdentityResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetIdRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetIdResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetIdentityPoolRolesRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetIdentityPoolRolesResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetOpenIdTokenForDeveloperIdentityRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetOpenIdTokenForDeveloperIdentityResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetOpenIdTokenRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.GetOpenIdTokenResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.InternalErrorExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.InvalidIdentityPoolConfigurationExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.InvalidParameterExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.LimitExceededExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ListIdentitiesRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ListIdentitiesResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ListIdentityPoolsRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ListIdentityPoolsResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ListTagsForResourceRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ListTagsForResourceResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.LookupDeveloperIdentityRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.LookupDeveloperIdentityResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.MergeDeveloperIdentitiesRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.MergeDeveloperIdentitiesResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.NotAuthorizedExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ResourceConflictExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.ResourceNotFoundExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.SetIdentityPoolRolesRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.TagResourceRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.TagResourceResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.TooManyRequestsExceptionUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.UnlinkDeveloperIdentityRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.UnlinkIdentityRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.UntagResourceRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.UntagResourceResultJsonUnmarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.UpdateIdentityPoolRequestMarshaller;
import com.amazonaws.services.cognitoidentity.model.transform.UpdateIdentityPoolResultJsonUnmarshaller;
import com.amazonaws.transform.JsonErrorUnmarshaller;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetrics$Field;
import java.util.ArrayList;
import java.util.List;

public class AmazonCognitoIdentityClient extends AmazonWebServiceClient implements AmazonCognitoIdentity {
    private AWSCredentialsProvider awsCredentialsProvider;
    protected List<JsonErrorUnmarshaller> jsonErrorUnmarshallers;

    private static ClientConfiguration adjustClientConfiguration(ClientConfiguration clientConfiguration) {
        return clientConfiguration;
    }

    @Deprecated
    public AmazonCognitoIdentityClient() {
        this(new DefaultAWSCredentialsProviderChain(), new ClientConfiguration());
    }

    @Deprecated
    public AmazonCognitoIdentityClient(ClientConfiguration clientConfiguration) {
        this(new DefaultAWSCredentialsProviderChain(), clientConfiguration);
    }

    public AmazonCognitoIdentityClient(AWSCredentials aWSCredentials) {
        this(aWSCredentials, new ClientConfiguration());
    }

    public AmazonCognitoIdentityClient(AWSCredentials aWSCredentials, ClientConfiguration clientConfiguration) {
        this(new StaticCredentialsProvider(aWSCredentials), clientConfiguration);
    }

    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider) {
        this(aWSCredentialsProvider, new ClientConfiguration());
    }

    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration) {
        this(aWSCredentialsProvider, clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        super(adjustClientConfiguration(clientConfiguration), requestMetricCollector);
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init();
    }

    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(adjustClientConfiguration(clientConfiguration), httpClient);
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init();
    }

    private void init() {
        this.jsonErrorUnmarshallers = new ArrayList();
        this.jsonErrorUnmarshallers.add(new ConcurrentModificationExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new DeveloperUserAlreadyRegisteredExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new ExternalServiceExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InternalErrorExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidIdentityPoolConfigurationExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidParameterExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new LimitExceededExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new NotAuthorizedExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new ResourceConflictExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new ResourceNotFoundExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new TooManyRequestsExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new JsonErrorUnmarshaller());
        setEndpoint("cognito-identity.us-east-1.amazonaws.com");
        this.endpointPrefix = "cognito-identity";
        HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
        this.requestHandler2s.addAll(handlerChainFactory.newRequestHandlerChain("/com/amazonaws/services/cognitoidentity/request.handlers"));
        this.requestHandler2s.addAll(handlerChainFactory.newRequestHandler2Chain("/com/amazonaws/services/cognitoidentity/request.handler2s"));
    }

    public CreateIdentityPoolResult createIdentityPool(CreateIdentityPoolRequest createIdentityPoolRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) createIdentityPoolRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                createIdentityPoolRequest = new CreateIdentityPoolRequestMarshaller().marshall(createIdentityPoolRequest);
                try {
                    createIdentityPoolRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                createIdentityPoolRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(createIdentityPoolRequest, new JsonResponseHandler(new CreateIdentityPoolResultJsonUnmarshaller()), createExecutionContext);
                CreateIdentityPoolResult createIdentityPoolResult = (CreateIdentityPoolResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createIdentityPoolRequest, response, true);
                return createIdentityPoolResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, createIdentityPoolRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            createIdentityPoolRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, createIdentityPoolRequest, response, true);
            throw th;
        }
    }

    public DeleteIdentitiesResult deleteIdentities(DeleteIdentitiesRequest deleteIdentitiesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) deleteIdentitiesRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                deleteIdentitiesRequest = new DeleteIdentitiesRequestMarshaller().marshall(deleteIdentitiesRequest);
                try {
                    deleteIdentitiesRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                deleteIdentitiesRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(deleteIdentitiesRequest, new JsonResponseHandler(new DeleteIdentitiesResultJsonUnmarshaller()), createExecutionContext);
                DeleteIdentitiesResult deleteIdentitiesResult = (DeleteIdentitiesResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteIdentitiesRequest, response, true);
                return deleteIdentitiesResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteIdentitiesRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            deleteIdentitiesRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, deleteIdentitiesRequest, response, true);
            throw th;
        }
    }

    public void deleteIdentityPool(DeleteIdentityPoolRequest deleteIdentityPoolRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) deleteIdentityPoolRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                deleteIdentityPoolRequest = new DeleteIdentityPoolRequestMarshaller().marshall(deleteIdentityPoolRequest);
                try {
                    deleteIdentityPoolRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                deleteIdentityPoolRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(deleteIdentityPoolRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteIdentityPoolRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, deleteIdentityPoolRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            deleteIdentityPoolRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, deleteIdentityPoolRequest, null, true);
            throw th;
        }
    }

    public DescribeIdentityResult describeIdentity(DescribeIdentityRequest describeIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) describeIdentityRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                describeIdentityRequest = new DescribeIdentityRequestMarshaller().marshall(describeIdentityRequest);
                try {
                    describeIdentityRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                describeIdentityRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(describeIdentityRequest, new JsonResponseHandler(new DescribeIdentityResultJsonUnmarshaller()), createExecutionContext);
                DescribeIdentityResult describeIdentityResult = (DescribeIdentityResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, describeIdentityRequest, response, true);
                return describeIdentityResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, describeIdentityRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            describeIdentityRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, describeIdentityRequest, response, true);
            throw th;
        }
    }

    public DescribeIdentityPoolResult describeIdentityPool(DescribeIdentityPoolRequest describeIdentityPoolRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) describeIdentityPoolRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                describeIdentityPoolRequest = new DescribeIdentityPoolRequestMarshaller().marshall(describeIdentityPoolRequest);
                try {
                    describeIdentityPoolRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                describeIdentityPoolRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(describeIdentityPoolRequest, new JsonResponseHandler(new DescribeIdentityPoolResultJsonUnmarshaller()), createExecutionContext);
                DescribeIdentityPoolResult describeIdentityPoolResult = (DescribeIdentityPoolResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, describeIdentityPoolRequest, response, true);
                return describeIdentityPoolResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, describeIdentityPoolRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            describeIdentityPoolRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, describeIdentityPoolRequest, response, true);
            throw th;
        }
    }

    public GetCredentialsForIdentityResult getCredentialsForIdentity(GetCredentialsForIdentityRequest getCredentialsForIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getCredentialsForIdentityRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getCredentialsForIdentityRequest = new GetCredentialsForIdentityRequestMarshaller().marshall(getCredentialsForIdentityRequest);
                try {
                    getCredentialsForIdentityRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getCredentialsForIdentityRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getCredentialsForIdentityRequest, new JsonResponseHandler(new GetCredentialsForIdentityResultJsonUnmarshaller()), createExecutionContext);
                GetCredentialsForIdentityResult getCredentialsForIdentityResult = (GetCredentialsForIdentityResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getCredentialsForIdentityRequest, response, true);
                return getCredentialsForIdentityResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getCredentialsForIdentityRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getCredentialsForIdentityRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getCredentialsForIdentityRequest, response, true);
            throw th;
        }
    }

    public GetIdResult getId(GetIdRequest getIdRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getIdRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getIdRequest = new GetIdRequestMarshaller().marshall(getIdRequest);
                try {
                    getIdRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getIdRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getIdRequest, new JsonResponseHandler(new GetIdResultJsonUnmarshaller()), createExecutionContext);
                GetIdResult getIdResult = (GetIdResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getIdRequest, response, true);
                return getIdResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getIdRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getIdRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getIdRequest, response, true);
            throw th;
        }
    }

    public GetIdentityPoolRolesResult getIdentityPoolRoles(GetIdentityPoolRolesRequest getIdentityPoolRolesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getIdentityPoolRolesRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getIdentityPoolRolesRequest = new GetIdentityPoolRolesRequestMarshaller().marshall(getIdentityPoolRolesRequest);
                try {
                    getIdentityPoolRolesRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getIdentityPoolRolesRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getIdentityPoolRolesRequest, new JsonResponseHandler(new GetIdentityPoolRolesResultJsonUnmarshaller()), createExecutionContext);
                GetIdentityPoolRolesResult getIdentityPoolRolesResult = (GetIdentityPoolRolesResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getIdentityPoolRolesRequest, response, true);
                return getIdentityPoolRolesResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getIdentityPoolRolesRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getIdentityPoolRolesRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getIdentityPoolRolesRequest, response, true);
            throw th;
        }
    }

    public GetOpenIdTokenResult getOpenIdToken(GetOpenIdTokenRequest getOpenIdTokenRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getOpenIdTokenRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getOpenIdTokenRequest = new GetOpenIdTokenRequestMarshaller().marshall(getOpenIdTokenRequest);
                try {
                    getOpenIdTokenRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getOpenIdTokenRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getOpenIdTokenRequest, new JsonResponseHandler(new GetOpenIdTokenResultJsonUnmarshaller()), createExecutionContext);
                GetOpenIdTokenResult getOpenIdTokenResult = (GetOpenIdTokenResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getOpenIdTokenRequest, response, true);
                return getOpenIdTokenResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getOpenIdTokenRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getOpenIdTokenRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getOpenIdTokenRequest, response, true);
            throw th;
        }
    }

    public GetOpenIdTokenForDeveloperIdentityResult getOpenIdTokenForDeveloperIdentity(GetOpenIdTokenForDeveloperIdentityRequest getOpenIdTokenForDeveloperIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) getOpenIdTokenForDeveloperIdentityRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                getOpenIdTokenForDeveloperIdentityRequest = new GetOpenIdTokenForDeveloperIdentityRequestMarshaller().marshall(getOpenIdTokenForDeveloperIdentityRequest);
                try {
                    getOpenIdTokenForDeveloperIdentityRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getOpenIdTokenForDeveloperIdentityRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(getOpenIdTokenForDeveloperIdentityRequest, new JsonResponseHandler(new GetOpenIdTokenForDeveloperIdentityResultJsonUnmarshaller()), createExecutionContext);
                GetOpenIdTokenForDeveloperIdentityResult getOpenIdTokenForDeveloperIdentityResult = (GetOpenIdTokenForDeveloperIdentityResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getOpenIdTokenForDeveloperIdentityRequest, response, true);
                return getOpenIdTokenForDeveloperIdentityResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, getOpenIdTokenForDeveloperIdentityRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            getOpenIdTokenForDeveloperIdentityRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, getOpenIdTokenForDeveloperIdentityRequest, response, true);
            throw th;
        }
    }

    public ListIdentitiesResult listIdentities(ListIdentitiesRequest listIdentitiesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listIdentitiesRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listIdentitiesRequest = new ListIdentitiesRequestMarshaller().marshall(listIdentitiesRequest);
                try {
                    listIdentitiesRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listIdentitiesRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listIdentitiesRequest, new JsonResponseHandler(new ListIdentitiesResultJsonUnmarshaller()), createExecutionContext);
                ListIdentitiesResult listIdentitiesResult = (ListIdentitiesResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listIdentitiesRequest, response, true);
                return listIdentitiesResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listIdentitiesRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listIdentitiesRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listIdentitiesRequest, response, true);
            throw th;
        }
    }

    public ListIdentityPoolsResult listIdentityPools(ListIdentityPoolsRequest listIdentityPoolsRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listIdentityPoolsRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listIdentityPoolsRequest = new ListIdentityPoolsRequestMarshaller().marshall(listIdentityPoolsRequest);
                try {
                    listIdentityPoolsRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listIdentityPoolsRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listIdentityPoolsRequest, new JsonResponseHandler(new ListIdentityPoolsResultJsonUnmarshaller()), createExecutionContext);
                ListIdentityPoolsResult listIdentityPoolsResult = (ListIdentityPoolsResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listIdentityPoolsRequest, response, true);
                return listIdentityPoolsResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listIdentityPoolsRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listIdentityPoolsRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listIdentityPoolsRequest, response, true);
            throw th;
        }
    }

    public ListTagsForResourceResult listTagsForResource(ListTagsForResourceRequest listTagsForResourceRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listTagsForResourceRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listTagsForResourceRequest = new ListTagsForResourceRequestMarshaller().marshall(listTagsForResourceRequest);
                try {
                    listTagsForResourceRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listTagsForResourceRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listTagsForResourceRequest, new JsonResponseHandler(new ListTagsForResourceResultJsonUnmarshaller()), createExecutionContext);
                ListTagsForResourceResult listTagsForResourceResult = (ListTagsForResourceResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listTagsForResourceRequest, response, true);
                return listTagsForResourceResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, listTagsForResourceRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listTagsForResourceRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, listTagsForResourceRequest, response, true);
            throw th;
        }
    }

    public LookupDeveloperIdentityResult lookupDeveloperIdentity(LookupDeveloperIdentityRequest lookupDeveloperIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) lookupDeveloperIdentityRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                lookupDeveloperIdentityRequest = new LookupDeveloperIdentityRequestMarshaller().marshall(lookupDeveloperIdentityRequest);
                try {
                    lookupDeveloperIdentityRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                lookupDeveloperIdentityRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(lookupDeveloperIdentityRequest, new JsonResponseHandler(new LookupDeveloperIdentityResultJsonUnmarshaller()), createExecutionContext);
                LookupDeveloperIdentityResult lookupDeveloperIdentityResult = (LookupDeveloperIdentityResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, lookupDeveloperIdentityRequest, response, true);
                return lookupDeveloperIdentityResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, lookupDeveloperIdentityRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            lookupDeveloperIdentityRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, lookupDeveloperIdentityRequest, response, true);
            throw th;
        }
    }

    public MergeDeveloperIdentitiesResult mergeDeveloperIdentities(MergeDeveloperIdentitiesRequest mergeDeveloperIdentitiesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) mergeDeveloperIdentitiesRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                mergeDeveloperIdentitiesRequest = new MergeDeveloperIdentitiesRequestMarshaller().marshall(mergeDeveloperIdentitiesRequest);
                try {
                    mergeDeveloperIdentitiesRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                mergeDeveloperIdentitiesRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(mergeDeveloperIdentitiesRequest, new JsonResponseHandler(new MergeDeveloperIdentitiesResultJsonUnmarshaller()), createExecutionContext);
                MergeDeveloperIdentitiesResult mergeDeveloperIdentitiesResult = (MergeDeveloperIdentitiesResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, mergeDeveloperIdentitiesRequest, response, true);
                return mergeDeveloperIdentitiesResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, mergeDeveloperIdentitiesRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            mergeDeveloperIdentitiesRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, mergeDeveloperIdentitiesRequest, response, true);
            throw th;
        }
    }

    public void setIdentityPoolRoles(SetIdentityPoolRolesRequest setIdentityPoolRolesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) setIdentityPoolRolesRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                setIdentityPoolRolesRequest = new SetIdentityPoolRolesRequestMarshaller().marshall(setIdentityPoolRolesRequest);
                try {
                    setIdentityPoolRolesRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                setIdentityPoolRolesRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(setIdentityPoolRolesRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, setIdentityPoolRolesRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, setIdentityPoolRolesRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            setIdentityPoolRolesRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, setIdentityPoolRolesRequest, null, true);
            throw th;
        }
    }

    public TagResourceResult tagResource(TagResourceRequest tagResourceRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) tagResourceRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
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
                response = invoke(tagResourceRequest, new JsonResponseHandler(new TagResourceResultJsonUnmarshaller()), createExecutionContext);
                TagResourceResult tagResourceResult = (TagResourceResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, tagResourceRequest, response, true);
                return tagResourceResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, tagResourceRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            tagResourceRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, tagResourceRequest, response, true);
            throw th;
        }
    }

    public void unlinkDeveloperIdentity(UnlinkDeveloperIdentityRequest unlinkDeveloperIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) unlinkDeveloperIdentityRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                unlinkDeveloperIdentityRequest = new UnlinkDeveloperIdentityRequestMarshaller().marshall(unlinkDeveloperIdentityRequest);
                try {
                    unlinkDeveloperIdentityRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                unlinkDeveloperIdentityRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(unlinkDeveloperIdentityRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, unlinkDeveloperIdentityRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, unlinkDeveloperIdentityRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            unlinkDeveloperIdentityRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, unlinkDeveloperIdentityRequest, null, true);
            throw th;
        }
    }

    public void unlinkIdentity(UnlinkIdentityRequest unlinkIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) unlinkIdentityRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                unlinkIdentityRequest = new UnlinkIdentityRequestMarshaller().marshall(unlinkIdentityRequest);
                try {
                    unlinkIdentityRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                unlinkIdentityRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                invoke(unlinkIdentityRequest, new JsonResponseHandler(null), createExecutionContext);
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, unlinkIdentityRequest, null, true);
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, unlinkIdentityRequest, null, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            unlinkIdentityRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, unlinkIdentityRequest, null, true);
            throw th;
        }
    }

    public UntagResourceResult untagResource(UntagResourceRequest untagResourceRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) untagResourceRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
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
                response = invoke(untagResourceRequest, new JsonResponseHandler(new UntagResourceResultJsonUnmarshaller()), createExecutionContext);
                UntagResourceResult untagResourceResult = (UntagResourceResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, untagResourceRequest, response, true);
                return untagResourceResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, untagResourceRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            untagResourceRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, untagResourceRequest, response, true);
            throw th;
        }
    }

    public UpdateIdentityPoolResult updateIdentityPool(UpdateIdentityPoolRequest updateIdentityPoolRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) updateIdentityPoolRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                updateIdentityPoolRequest = new UpdateIdentityPoolRequestMarshaller().marshall(updateIdentityPoolRequest);
                try {
                    updateIdentityPoolRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                updateIdentityPoolRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(updateIdentityPoolRequest, new JsonResponseHandler(new UpdateIdentityPoolResultJsonUnmarshaller()), createExecutionContext);
                UpdateIdentityPoolResult updateIdentityPoolResult = (UpdateIdentityPoolResult) response.getAwsResponse();
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, updateIdentityPoolRequest, response, true);
                return updateIdentityPoolResult;
            } catch (Throwable th4) {
                th = th4;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
                endClientExecution(awsRequestMetrics, updateIdentityPoolRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            updateIdentityPoolRequest = null;
            awsRequestMetrics.endEvent(AWSRequestMetrics$Field.ClientExecuteTime);
            endClientExecution(awsRequestMetrics, updateIdentityPoolRequest, response, true);
            throw th;
        }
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
