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
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AmazonCognitoIdentityClient extends AmazonWebServiceClient implements AmazonCognitoIdentity {

    /* renamed from: h */
    protected List<JsonErrorUnmarshaller> f7800h;

    /* renamed from: i */
    private AWSCredentialsProvider f7801i;

    /* renamed from: b */
    private static ClientConfiguration m64525b(ClientConfiguration clientConfiguration) {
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
        super(m64525b(clientConfiguration), requestMetricCollector);
        this.f7801i = aWSCredentialsProvider;
        m64524o();
    }

    public AmazonCognitoIdentityClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(m64525b(clientConfiguration), httpClient);
        this.f7801i = aWSCredentialsProvider;
        m64524o();
    }

    /* renamed from: o */
    private void m64524o() {
        this.f7800h = new ArrayList();
        this.f7800h.add(new ConcurrentModificationExceptionUnmarshaller());
        this.f7800h.add(new DeveloperUserAlreadyRegisteredExceptionUnmarshaller());
        this.f7800h.add(new ExternalServiceExceptionUnmarshaller());
        this.f7800h.add(new InternalErrorExceptionUnmarshaller());
        this.f7800h.add(new InvalidIdentityPoolConfigurationExceptionUnmarshaller());
        this.f7800h.add(new InvalidParameterExceptionUnmarshaller());
        this.f7800h.add(new LimitExceededExceptionUnmarshaller());
        this.f7800h.add(new NotAuthorizedExceptionUnmarshaller());
        this.f7800h.add(new ResourceConflictExceptionUnmarshaller());
        this.f7800h.add(new ResourceNotFoundExceptionUnmarshaller());
        this.f7800h.add(new TooManyRequestsExceptionUnmarshaller());
        this.f7800h.add(new JsonErrorUnmarshaller());
        mo63509a("cognito-identity.us-east-1.amazonaws.com");
        this.f5876g = "cognito-identity";
        HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
        this.f5874e.addAll(handlerChainFactory.m66017a("/com/amazonaws/services/cognitoidentity/request.handlers"));
        this.f5874e.addAll(handlerChainFactory.m66015b("/com/amazonaws/services/cognitoidentity/request.handler2s"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.CreateIdentityPoolRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public CreateIdentityPoolResult mo64547a(CreateIdentityPoolRequest createIdentityPoolRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(createIdentityPoolRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<CreateIdentityPoolRequest> a2 = new CreateIdentityPoolRequestMarshaller().mo62079a((CreateIdentityPoolRequest) createIdentityPoolRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new CreateIdentityPoolResultJsonUnmarshaller()), a);
                        CreateIdentityPoolResult createIdentityPoolResult = (CreateIdentityPoolResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return createIdentityPoolResult;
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
                m66435a(c, createIdentityPoolRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            createIdentityPoolRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, createIdentityPoolRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.cognitoidentity.model.DeleteIdentitiesRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public DeleteIdentitiesResult mo64546a(DeleteIdentitiesRequest deleteIdentitiesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(deleteIdentitiesRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DeleteIdentitiesRequest> a2 = new DeleteIdentitiesRequestMarshaller().mo62079a((DeleteIdentitiesRequest) deleteIdentitiesRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new DeleteIdentitiesResultJsonUnmarshaller()), a);
                        DeleteIdentitiesResult deleteIdentitiesResult = (DeleteIdentitiesResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return deleteIdentitiesResult;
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
                m66435a(c, deleteIdentitiesRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            deleteIdentitiesRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, deleteIdentitiesRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.DeleteIdentityPoolRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public void mo64545a(DeleteIdentityPoolRequest deleteIdentityPoolRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(deleteIdentityPoolRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DeleteIdentityPoolRequest> a2 = new DeleteIdentityPoolRequestMarshaller().mo62079a((DeleteIdentityPoolRequest) deleteIdentityPoolRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m64548a(a2, new JsonResponseHandler(null), a);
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
                m66435a(c, deleteIdentityPoolRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            deleteIdentityPoolRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, deleteIdentityPoolRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.cognitoidentity.model.DescribeIdentityRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public DescribeIdentityResult mo64543a(DescribeIdentityRequest describeIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(describeIdentityRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DescribeIdentityRequest> a2 = new DescribeIdentityRequestMarshaller().mo62079a((DescribeIdentityRequest) describeIdentityRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new DescribeIdentityResultJsonUnmarshaller()), a);
                        DescribeIdentityResult describeIdentityResult = (DescribeIdentityResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return describeIdentityResult;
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
                m66435a(c, describeIdentityRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            describeIdentityRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, describeIdentityRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.DescribeIdentityPoolRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public DescribeIdentityPoolResult mo64544a(DescribeIdentityPoolRequest describeIdentityPoolRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(describeIdentityPoolRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<DescribeIdentityPoolRequest> a2 = new DescribeIdentityPoolRequestMarshaller().mo62079a((DescribeIdentityPoolRequest) describeIdentityPoolRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new DescribeIdentityPoolResultJsonUnmarshaller()), a);
                        DescribeIdentityPoolResult describeIdentityPoolResult = (DescribeIdentityPoolResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return describeIdentityPoolResult;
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
                m66435a(c, describeIdentityPoolRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            describeIdentityPoolRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, describeIdentityPoolRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.GetCredentialsForIdentityRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public GetCredentialsForIdentityResult mo64542a(GetCredentialsForIdentityRequest getCredentialsForIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getCredentialsForIdentityRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetCredentialsForIdentityRequest> a2 = new GetCredentialsForIdentityRequestMarshaller().mo62079a((GetCredentialsForIdentityRequest) getCredentialsForIdentityRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new GetCredentialsForIdentityResultJsonUnmarshaller()), a);
                        GetCredentialsForIdentityResult getCredentialsForIdentityResult = (GetCredentialsForIdentityResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getCredentialsForIdentityResult;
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
                m66435a(c, getCredentialsForIdentityRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getCredentialsForIdentityRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getCredentialsForIdentityRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.GetIdRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public GetIdResult mo64541a(GetIdRequest getIdRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getIdRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetIdRequest> a2 = new GetIdRequestMarshaller().mo62079a((GetIdRequest) getIdRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new GetIdResultJsonUnmarshaller()), a);
                        GetIdResult getIdResult = (GetIdResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getIdResult;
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
                m66435a(c, getIdRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getIdRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getIdRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.cognitoidentity.model.GetIdentityPoolRolesRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public GetIdentityPoolRolesResult mo64540a(GetIdentityPoolRolesRequest getIdentityPoolRolesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getIdentityPoolRolesRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetIdentityPoolRolesRequest> a2 = new GetIdentityPoolRolesRequestMarshaller().mo62079a((GetIdentityPoolRolesRequest) getIdentityPoolRolesRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new GetIdentityPoolRolesResultJsonUnmarshaller()), a);
                        GetIdentityPoolRolesResult getIdentityPoolRolesResult = (GetIdentityPoolRolesResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getIdentityPoolRolesResult;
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
                m66435a(c, getIdentityPoolRolesRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getIdentityPoolRolesRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getIdentityPoolRolesRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public GetOpenIdTokenResult mo64538a(GetOpenIdTokenRequest getOpenIdTokenRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getOpenIdTokenRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetOpenIdTokenRequest> a2 = new GetOpenIdTokenRequestMarshaller().mo62079a((GetOpenIdTokenRequest) getOpenIdTokenRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new GetOpenIdTokenResultJsonUnmarshaller()), a);
                        GetOpenIdTokenResult getOpenIdTokenResult = (GetOpenIdTokenResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getOpenIdTokenResult;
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
                m66435a(c, getOpenIdTokenRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getOpenIdTokenRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getOpenIdTokenRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenForDeveloperIdentityRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public GetOpenIdTokenForDeveloperIdentityResult mo64539a(GetOpenIdTokenForDeveloperIdentityRequest getOpenIdTokenForDeveloperIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(getOpenIdTokenForDeveloperIdentityRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<GetOpenIdTokenForDeveloperIdentityRequest> a2 = new GetOpenIdTokenForDeveloperIdentityRequestMarshaller().mo62079a((GetOpenIdTokenForDeveloperIdentityRequest) getOpenIdTokenForDeveloperIdentityRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new GetOpenIdTokenForDeveloperIdentityResultJsonUnmarshaller()), a);
                        GetOpenIdTokenForDeveloperIdentityResult getOpenIdTokenForDeveloperIdentityResult = (GetOpenIdTokenForDeveloperIdentityResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return getOpenIdTokenForDeveloperIdentityResult;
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
                m66435a(c, getOpenIdTokenForDeveloperIdentityRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            getOpenIdTokenForDeveloperIdentityRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, getOpenIdTokenForDeveloperIdentityRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.ListIdentitiesRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public ListIdentitiesResult mo64537a(ListIdentitiesRequest listIdentitiesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listIdentitiesRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListIdentitiesRequest> a2 = new ListIdentitiesRequestMarshaller().mo62079a((ListIdentitiesRequest) listIdentitiesRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new ListIdentitiesResultJsonUnmarshaller()), a);
                        ListIdentitiesResult listIdentitiesResult = (ListIdentitiesResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listIdentitiesResult;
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
                m66435a(c, listIdentitiesRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listIdentitiesRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listIdentitiesRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.ListIdentityPoolsRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public ListIdentityPoolsResult mo64536a(ListIdentityPoolsRequest listIdentityPoolsRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listIdentityPoolsRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListIdentityPoolsRequest> a2 = new ListIdentityPoolsRequestMarshaller().mo62079a((ListIdentityPoolsRequest) listIdentityPoolsRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new ListIdentityPoolsResultJsonUnmarshaller()), a);
                        ListIdentityPoolsResult listIdentityPoolsResult = (ListIdentityPoolsResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listIdentityPoolsResult;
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
                m66435a(c, listIdentityPoolsRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listIdentityPoolsRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listIdentityPoolsRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.ListTagsForResourceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public ListTagsForResourceResult mo64535a(ListTagsForResourceRequest listTagsForResourceRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(listTagsForResourceRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<ListTagsForResourceRequest> a2 = new ListTagsForResourceRequestMarshaller().mo62079a((ListTagsForResourceRequest) listTagsForResourceRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new ListTagsForResourceResultJsonUnmarshaller()), a);
                        ListTagsForResourceResult listTagsForResourceResult = (ListTagsForResourceResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return listTagsForResourceResult;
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
                m66435a(c, listTagsForResourceRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            listTagsForResourceRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, listTagsForResourceRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.cognitoidentity.model.LookupDeveloperIdentityRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public LookupDeveloperIdentityResult mo64534a(LookupDeveloperIdentityRequest lookupDeveloperIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(lookupDeveloperIdentityRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<LookupDeveloperIdentityRequest> a2 = new LookupDeveloperIdentityRequestMarshaller().mo62079a((LookupDeveloperIdentityRequest) lookupDeveloperIdentityRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new LookupDeveloperIdentityResultJsonUnmarshaller()), a);
                        LookupDeveloperIdentityResult lookupDeveloperIdentityResult = (LookupDeveloperIdentityResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return lookupDeveloperIdentityResult;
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
                m66435a(c, lookupDeveloperIdentityRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            lookupDeveloperIdentityRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, lookupDeveloperIdentityRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public MergeDeveloperIdentitiesResult mo64533a(MergeDeveloperIdentitiesRequest mergeDeveloperIdentitiesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(mergeDeveloperIdentitiesRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<MergeDeveloperIdentitiesRequest> a2 = new MergeDeveloperIdentitiesRequestMarshaller().mo62079a((MergeDeveloperIdentitiesRequest) mergeDeveloperIdentitiesRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new MergeDeveloperIdentitiesResultJsonUnmarshaller()), a);
                        MergeDeveloperIdentitiesResult mergeDeveloperIdentitiesResult = (MergeDeveloperIdentitiesResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return mergeDeveloperIdentitiesResult;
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
                m66435a(c, mergeDeveloperIdentitiesRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            mergeDeveloperIdentitiesRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, mergeDeveloperIdentitiesRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.model.SetIdentityPoolRolesRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public void mo64532a(SetIdentityPoolRolesRequest setIdentityPoolRolesRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(setIdentityPoolRolesRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<SetIdentityPoolRolesRequest> a2 = new SetIdentityPoolRolesRequestMarshaller().mo62079a((SetIdentityPoolRolesRequest) setIdentityPoolRolesRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m64548a(a2, new JsonResponseHandler(null), a);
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
                m66435a(c, setIdentityPoolRolesRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            setIdentityPoolRolesRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, setIdentityPoolRolesRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.services.cognitoidentity.model.TagResourceRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public TagResourceResult mo64531a(TagResourceRequest tagResourceRequest) throws AmazonServiceException, AmazonClientException {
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
                        Response a3 = m64548a(a2, new JsonResponseHandler(new TagResourceResultJsonUnmarshaller()), a);
                        TagResourceResult tagResourceResult = (TagResourceResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return tagResourceResult;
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
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.UnlinkDeveloperIdentityRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public void mo64530a(UnlinkDeveloperIdentityRequest unlinkDeveloperIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(unlinkDeveloperIdentityRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<UnlinkDeveloperIdentityRequest> a2 = new UnlinkDeveloperIdentityRequestMarshaller().mo62079a((UnlinkDeveloperIdentityRequest) unlinkDeveloperIdentityRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m64548a(a2, new JsonResponseHandler(null), a);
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
                m66435a(c, unlinkDeveloperIdentityRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            unlinkDeveloperIdentityRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, unlinkDeveloperIdentityRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.model.UnlinkIdentityRequest, com.amazonaws.AmazonWebServiceRequest] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public void mo64529a(UnlinkIdentityRequest unlinkIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(unlinkIdentityRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<UnlinkIdentityRequest> a2 = new UnlinkIdentityRequestMarshaller().mo62079a((UnlinkIdentityRequest) unlinkIdentityRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        m64548a(a2, new JsonResponseHandler(null), a);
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
                m66435a(c, unlinkIdentityRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            unlinkIdentityRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, unlinkIdentityRequest, null, true);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.UntagResourceRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public UntagResourceResult mo64528a(UntagResourceRequest untagResourceRequest) throws AmazonServiceException, AmazonClientException {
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
                        Response a3 = m64548a(a2, new JsonResponseHandler(new UntagResourceResultJsonUnmarshaller()), a);
                        UntagResourceResult untagResourceResult = (UntagResourceResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return untagResourceResult;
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
    /* JADX WARN: Type inference failed for: r6v0, types: [com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.amazonaws.AmazonWebServiceRequest, com.amazonaws.services.cognitoidentity.model.UpdateIdentityPoolRequest] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.amazonaws.Request] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    /* renamed from: a */
    public UpdateIdentityPoolResult mo64527a(UpdateIdentityPoolRequest updateIdentityPoolRequest) throws AmazonServiceException, AmazonClientException {
        Throwable th;
        Throwable th2;
        ExecutionContext a = mo63605a(updateIdentityPoolRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        try {
            try {
                c.mo62015a(AWSRequestMetrics.Field.RequestMarshallTime);
                try {
                    Request<UpdateIdentityPoolRequest> a2 = new UpdateIdentityPoolRequestMarshaller().mo62079a((UpdateIdentityPoolRequest) updateIdentityPoolRequest);
                    try {
                        a2.mo66333a(c);
                        c.mo62007b(AWSRequestMetrics.Field.RequestMarshallTime);
                        Response a3 = m64548a(a2, new JsonResponseHandler(new UpdateIdentityPoolResultJsonUnmarshaller()), a);
                        UpdateIdentityPoolResult updateIdentityPoolResult = (UpdateIdentityPoolResult) a3.m66306a();
                        c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                        m66435a(c, a2, a3, true);
                        return updateIdentityPoolResult;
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
                m66435a(c, updateIdentityPoolRequest, null, true);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            updateIdentityPoolRequest = 0;
            c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            m66435a(c, updateIdentityPoolRequest, null, true);
            throw th;
        }
    }

    @Override // com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity
    @Deprecated
    /* renamed from: a_ */
    public ResponseMetadata mo64526a_(AmazonWebServiceRequest amazonWebServiceRequest) {
        return this.f5873d.m66006a(amazonWebServiceRequest);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    private <X, Y extends AmazonWebServiceRequest> Response<X> m64548a(Request<Y> request, HttpResponseHandler<AmazonWebServiceResponse<X>> httpResponseHandler, ExecutionContext executionContext) {
        request.mo66329a(this.f5871b);
        request.mo66335a(this.f5875f);
        AWSRequestMetrics c = executionContext.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.CredentialsRequestTime);
        try {
            AWSCredentials a = this.f7801i.mo65666a();
            c.mo62007b(AWSRequestMetrics.Field.CredentialsRequestTime);
            AmazonWebServiceRequest a2 = request.mo66336a();
            if (!(a2 == null || a2.getRequestCredentials() == null)) {
                a = a2.getRequestCredentials();
            }
            executionContext.m65982a(a);
            return this.f5873d.m65998a((Request<?>) request, (HttpResponseHandler) httpResponseHandler, (HttpResponseHandler<AmazonServiceException>) new JsonErrorResponseHandler(this.f7800h), executionContext);
        } catch (Throwable th) {
            c.mo62007b(AWSRequestMetrics.Field.CredentialsRequestTime);
            throw th;
        }
    }
}
