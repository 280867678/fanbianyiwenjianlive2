package com.amazonaws.services.cognitosync;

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
import com.amazonaws.services.cognitosync.model.DeleteDatasetRequest;
import com.amazonaws.services.cognitosync.model.DeleteDatasetResult;
import com.amazonaws.services.cognitosync.model.DescribeDatasetRequest;
import com.amazonaws.services.cognitosync.model.DescribeDatasetResult;
import com.amazonaws.services.cognitosync.model.ListDatasetsRequest;
import com.amazonaws.services.cognitosync.model.ListDatasetsResult;
import com.amazonaws.services.cognitosync.model.ListRecordsRequest;
import com.amazonaws.services.cognitosync.model.ListRecordsResult;
import com.amazonaws.services.cognitosync.model.RegisterDeviceRequest;
import com.amazonaws.services.cognitosync.model.RegisterDeviceResult;
import com.amazonaws.services.cognitosync.model.SubscribeToDatasetRequest;
import com.amazonaws.services.cognitosync.model.SubscribeToDatasetResult;
import com.amazonaws.services.cognitosync.model.UnsubscribeFromDatasetRequest;
import com.amazonaws.services.cognitosync.model.UnsubscribeFromDatasetResult;
import com.amazonaws.services.cognitosync.model.UpdateRecordsRequest;
import com.amazonaws.services.cognitosync.model.UpdateRecordsResult;
import com.amazonaws.services.cognitosync.model.transform.DeleteDatasetRequestMarshaller;
import com.amazonaws.services.cognitosync.model.transform.DeleteDatasetResultJsonUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.DescribeDatasetRequestMarshaller;
import com.amazonaws.services.cognitosync.model.transform.DescribeDatasetResultJsonUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.InternalErrorExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.InvalidConfigurationExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.InvalidLambdaFunctionOutputExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.InvalidParameterExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.LambdaThrottledExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.LimitExceededExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.ListDatasetsRequestMarshaller;
import com.amazonaws.services.cognitosync.model.transform.ListDatasetsResultJsonUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.ListRecordsRequestMarshaller;
import com.amazonaws.services.cognitosync.model.transform.ListRecordsResultJsonUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.NotAuthorizedExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.RegisterDeviceRequestMarshaller;
import com.amazonaws.services.cognitosync.model.transform.RegisterDeviceResultJsonUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.ResourceConflictExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.ResourceNotFoundExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.SubscribeToDatasetRequestMarshaller;
import com.amazonaws.services.cognitosync.model.transform.SubscribeToDatasetResultJsonUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.TooManyRequestsExceptionUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.UnsubscribeFromDatasetRequestMarshaller;
import com.amazonaws.services.cognitosync.model.transform.UnsubscribeFromDatasetResultJsonUnmarshaller;
import com.amazonaws.services.cognitosync.model.transform.UpdateRecordsRequestMarshaller;
import com.amazonaws.services.cognitosync.model.transform.UpdateRecordsResultJsonUnmarshaller;
import com.amazonaws.transform.JsonErrorUnmarshaller;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetrics$Field;
import java.util.ArrayList;
import java.util.List;

public class AmazonCognitoSyncClient extends AmazonWebServiceClient implements AmazonCognitoSync {
    private AWSCredentialsProvider awsCredentialsProvider;
    protected List<JsonErrorUnmarshaller> jsonErrorUnmarshallers;

    private static ClientConfiguration adjustClientConfiguration(ClientConfiguration clientConfiguration) {
        return clientConfiguration;
    }

    @Deprecated
    public AmazonCognitoSyncClient() {
        this(new DefaultAWSCredentialsProviderChain(), new ClientConfiguration());
    }

    @Deprecated
    public AmazonCognitoSyncClient(ClientConfiguration clientConfiguration) {
        this(new DefaultAWSCredentialsProviderChain(), clientConfiguration);
    }

    public AmazonCognitoSyncClient(AWSCredentials aWSCredentials) {
        this(aWSCredentials, new ClientConfiguration());
    }

    public AmazonCognitoSyncClient(AWSCredentials aWSCredentials, ClientConfiguration clientConfiguration) {
        this(new StaticCredentialsProvider(aWSCredentials), clientConfiguration);
    }

    public AmazonCognitoSyncClient(AWSCredentialsProvider aWSCredentialsProvider) {
        this(aWSCredentialsProvider, new ClientConfiguration());
    }

    public AmazonCognitoSyncClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration) {
        this(aWSCredentialsProvider, clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    public AmazonCognitoSyncClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        super(adjustClientConfiguration(clientConfiguration), requestMetricCollector);
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init();
    }

    public AmazonCognitoSyncClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(adjustClientConfiguration(clientConfiguration), httpClient);
        this.awsCredentialsProvider = aWSCredentialsProvider;
        init();
    }

    private void init() {
        this.jsonErrorUnmarshallers = new ArrayList();
        this.jsonErrorUnmarshallers.add(new ResourceConflictExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new TooManyRequestsExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new LimitExceededExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new LambdaThrottledExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidLambdaFunctionOutputExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InternalErrorExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new NotAuthorizedExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidConfigurationExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new InvalidParameterExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new ResourceNotFoundExceptionUnmarshaller());
        this.jsonErrorUnmarshallers.add(new JsonErrorUnmarshaller());
        setEndpoint("cognito-sync.us-east-1.amazonaws.com");
        HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
        this.requestHandler2s.addAll(handlerChainFactory.newRequestHandlerChain("/com/amazonaws/services/cognitosync/request.handlers"));
        this.requestHandler2s.addAll(handlerChainFactory.newRequestHandler2Chain("/com/amazonaws/services/cognitosync/request.handler2s"));
    }

    public UpdateRecordsResult updateRecords(UpdateRecordsRequest updateRecordsRequest) {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) updateRecordsRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                updateRecordsRequest = new UpdateRecordsRequestMarshaller().marshall(updateRecordsRequest);
                try {
                    updateRecordsRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                updateRecordsRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(updateRecordsRequest, new JsonResponseHandler(new UpdateRecordsResultJsonUnmarshaller()), createExecutionContext);
                UpdateRecordsResult updateRecordsResult = (UpdateRecordsResult) response.getAwsResponse();
                endClientExecution(awsRequestMetrics, updateRecordsRequest, response, true);
                return updateRecordsResult;
            } catch (Throwable th4) {
                th = th4;
                endClientExecution(awsRequestMetrics, updateRecordsRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            updateRecordsRequest = null;
            endClientExecution(awsRequestMetrics, updateRecordsRequest, response, true);
            throw th;
        }
    }

    public UnsubscribeFromDatasetResult unsubscribeFromDataset(UnsubscribeFromDatasetRequest unsubscribeFromDatasetRequest) {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) unsubscribeFromDatasetRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                unsubscribeFromDatasetRequest = new UnsubscribeFromDatasetRequestMarshaller().marshall(unsubscribeFromDatasetRequest);
                try {
                    unsubscribeFromDatasetRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                unsubscribeFromDatasetRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(unsubscribeFromDatasetRequest, new JsonResponseHandler(new UnsubscribeFromDatasetResultJsonUnmarshaller()), createExecutionContext);
                UnsubscribeFromDatasetResult unsubscribeFromDatasetResult = (UnsubscribeFromDatasetResult) response.getAwsResponse();
                endClientExecution(awsRequestMetrics, unsubscribeFromDatasetRequest, response, true);
                return unsubscribeFromDatasetResult;
            } catch (Throwable th4) {
                th = th4;
                endClientExecution(awsRequestMetrics, unsubscribeFromDatasetRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            unsubscribeFromDatasetRequest = null;
            endClientExecution(awsRequestMetrics, unsubscribeFromDatasetRequest, response, true);
            throw th;
        }
    }

    public SubscribeToDatasetResult subscribeToDataset(SubscribeToDatasetRequest subscribeToDatasetRequest) {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) subscribeToDatasetRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                subscribeToDatasetRequest = new SubscribeToDatasetRequestMarshaller().marshall(subscribeToDatasetRequest);
                try {
                    subscribeToDatasetRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                subscribeToDatasetRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(subscribeToDatasetRequest, new JsonResponseHandler(new SubscribeToDatasetResultJsonUnmarshaller()), createExecutionContext);
                SubscribeToDatasetResult subscribeToDatasetResult = (SubscribeToDatasetResult) response.getAwsResponse();
                endClientExecution(awsRequestMetrics, subscribeToDatasetRequest, response, true);
                return subscribeToDatasetResult;
            } catch (Throwable th4) {
                th = th4;
                endClientExecution(awsRequestMetrics, subscribeToDatasetRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            subscribeToDatasetRequest = null;
            endClientExecution(awsRequestMetrics, subscribeToDatasetRequest, response, true);
            throw th;
        }
    }

    public ListDatasetsResult listDatasets(ListDatasetsRequest listDatasetsRequest) {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listDatasetsRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listDatasetsRequest = new ListDatasetsRequestMarshaller().marshall(listDatasetsRequest);
                try {
                    listDatasetsRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listDatasetsRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listDatasetsRequest, new JsonResponseHandler(new ListDatasetsResultJsonUnmarshaller()), createExecutionContext);
                ListDatasetsResult listDatasetsResult = (ListDatasetsResult) response.getAwsResponse();
                endClientExecution(awsRequestMetrics, listDatasetsRequest, response, true);
                return listDatasetsResult;
            } catch (Throwable th4) {
                th = th4;
                endClientExecution(awsRequestMetrics, listDatasetsRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listDatasetsRequest = null;
            endClientExecution(awsRequestMetrics, listDatasetsRequest, response, true);
            throw th;
        }
    }

    public ListRecordsResult listRecords(ListRecordsRequest listRecordsRequest) {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) listRecordsRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                listRecordsRequest = new ListRecordsRequestMarshaller().marshall(listRecordsRequest);
                try {
                    listRecordsRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                listRecordsRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(listRecordsRequest, new JsonResponseHandler(new ListRecordsResultJsonUnmarshaller()), createExecutionContext);
                ListRecordsResult listRecordsResult = (ListRecordsResult) response.getAwsResponse();
                endClientExecution(awsRequestMetrics, listRecordsRequest, response, true);
                return listRecordsResult;
            } catch (Throwable th4) {
                th = th4;
                endClientExecution(awsRequestMetrics, listRecordsRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            listRecordsRequest = null;
            endClientExecution(awsRequestMetrics, listRecordsRequest, response, true);
            throw th;
        }
    }

    public DescribeDatasetResult describeDataset(DescribeDatasetRequest describeDatasetRequest) {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) describeDatasetRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                describeDatasetRequest = new DescribeDatasetRequestMarshaller().marshall(describeDatasetRequest);
                try {
                    describeDatasetRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                describeDatasetRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(describeDatasetRequest, new JsonResponseHandler(new DescribeDatasetResultJsonUnmarshaller()), createExecutionContext);
                DescribeDatasetResult describeDatasetResult = (DescribeDatasetResult) response.getAwsResponse();
                endClientExecution(awsRequestMetrics, describeDatasetRequest, response, true);
                return describeDatasetResult;
            } catch (Throwable th4) {
                th = th4;
                endClientExecution(awsRequestMetrics, describeDatasetRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            describeDatasetRequest = null;
            endClientExecution(awsRequestMetrics, describeDatasetRequest, response, true);
            throw th;
        }
    }

    public DeleteDatasetResult deleteDataset(DeleteDatasetRequest deleteDatasetRequest) {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) deleteDatasetRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                deleteDatasetRequest = new DeleteDatasetRequestMarshaller().marshall(deleteDatasetRequest);
                try {
                    deleteDatasetRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                deleteDatasetRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(deleteDatasetRequest, new JsonResponseHandler(new DeleteDatasetResultJsonUnmarshaller()), createExecutionContext);
                DeleteDatasetResult deleteDatasetResult = (DeleteDatasetResult) response.getAwsResponse();
                endClientExecution(awsRequestMetrics, deleteDatasetRequest, response, true);
                return deleteDatasetResult;
            } catch (Throwable th4) {
                th = th4;
                endClientExecution(awsRequestMetrics, deleteDatasetRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            deleteDatasetRequest = null;
            endClientExecution(awsRequestMetrics, deleteDatasetRequest, response, true);
            throw th;
        }
    }

    public RegisterDeviceResult registerDevice(RegisterDeviceRequest registerDeviceRequest) {
        Throwable th;
        ExecutionContext createExecutionContext = createExecutionContext((AmazonWebServiceRequest) registerDeviceRequest);
        AWSRequestMetrics awsRequestMetrics = createExecutionContext.getAwsRequestMetrics();
        awsRequestMetrics.startEvent(AWSRequestMetrics$Field.ClientExecuteTime);
        Response response = null;
        try {
            awsRequestMetrics.startEvent(AWSRequestMetrics$Field.RequestMarshallTime);
            try {
                registerDeviceRequest = new RegisterDeviceRequestMarshaller().marshall(registerDeviceRequest);
                try {
                    registerDeviceRequest.setAWSRequestMetrics(awsRequestMetrics);
                } catch (Throwable th2) {
                    th = th2;
                    awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                registerDeviceRequest = null;
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                throw th;
            }
            try {
                awsRequestMetrics.endEvent(AWSRequestMetrics$Field.RequestMarshallTime);
                response = invoke(registerDeviceRequest, new JsonResponseHandler(new RegisterDeviceResultJsonUnmarshaller()), createExecutionContext);
                RegisterDeviceResult registerDeviceResult = (RegisterDeviceResult) response.getAwsResponse();
                endClientExecution(awsRequestMetrics, registerDeviceRequest, response, true);
                return registerDeviceResult;
            } catch (Throwable th4) {
                th = th4;
                endClientExecution(awsRequestMetrics, registerDeviceRequest, response, true);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            registerDeviceRequest = null;
            endClientExecution(awsRequestMetrics, registerDeviceRequest, response, true);
            throw th;
        }
    }

    public void setEndpoint(String str) {
        super.setEndpoint(str);
    }

    public void setEndpoint(String str, String str2, String str3) throws IllegalArgumentException {
        super.setEndpoint(str, str2, str3);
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
