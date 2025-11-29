package com.amazonaws.services.securitytoken;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.DefaultAWSCredentialsProviderChain;
import com.amazonaws.handlers.HandlerChainFactory;
import com.amazonaws.http.DefaultErrorResponseHandler;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.http.HttpResponseHandler;
import com.amazonaws.http.StaxResponseHandler;
import com.amazonaws.http.UrlHttpClient;
import com.amazonaws.internal.StaticCredentialsProvider;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.regions.ServiceAbbreviations;
import com.amazonaws.services.securitytoken.model.AssumeRoleRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleResult;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithSAMLRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithSAMLResult;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityResult;
import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageRequest;
import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageResult;
import com.amazonaws.services.securitytoken.model.GetAccessKeyInfoRequest;
import com.amazonaws.services.securitytoken.model.GetAccessKeyInfoResult;
import com.amazonaws.services.securitytoken.model.GetCallerIdentityRequest;
import com.amazonaws.services.securitytoken.model.GetCallerIdentityResult;
import com.amazonaws.services.securitytoken.model.GetFederationTokenRequest;
import com.amazonaws.services.securitytoken.model.GetFederationTokenResult;
import com.amazonaws.services.securitytoken.model.GetSessionTokenRequest;
import com.amazonaws.services.securitytoken.model.GetSessionTokenResult;
import com.amazonaws.services.securitytoken.model.transform.AssumeRoleRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.AssumeRoleResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.AssumeRoleWithSAMLRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.AssumeRoleWithSAMLResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.AssumeRoleWithWebIdentityRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.AssumeRoleWithWebIdentityResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.DecodeAuthorizationMessageRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.DecodeAuthorizationMessageResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.ExpiredTokenExceptionUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetAccessKeyInfoRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetAccessKeyInfoResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetCallerIdentityRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetCallerIdentityResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetFederationTokenRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetFederationTokenResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetSessionTokenRequestMarshaller;
import com.amazonaws.services.securitytoken.model.transform.GetSessionTokenResultStaxUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.IDPCommunicationErrorExceptionUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.IDPRejectedClaimExceptionUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.InvalidAuthorizationMessageExceptionUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.InvalidIdentityTokenExceptionUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.MalformedPolicyDocumentExceptionUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.PackedPolicyTooLargeExceptionUnmarshaller;
import com.amazonaws.services.securitytoken.model.transform.RegionDisabledExceptionUnmarshaller;
import com.amazonaws.transform.StandardErrorUnmarshaller;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.AWSRequestMetrics;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;

/* loaded from: classes2.dex */
public class AWSSecurityTokenServiceClient extends AmazonWebServiceClient implements AWSSecurityTokenService {

    /* renamed from: h */
    protected final List<Unmarshaller<AmazonServiceException, Node>> f9040h;

    /* renamed from: i */
    private AWSCredentialsProvider f9041i;

    /* renamed from: b */
    private static ClientConfiguration m62138b(ClientConfiguration clientConfiguration) {
        return clientConfiguration;
    }

    @Deprecated
    public AWSSecurityTokenServiceClient() {
        this(new DefaultAWSCredentialsProviderChain(), new ClientConfiguration());
    }

    @Deprecated
    public AWSSecurityTokenServiceClient(ClientConfiguration clientConfiguration) {
        this(new DefaultAWSCredentialsProviderChain(), clientConfiguration);
    }

    public AWSSecurityTokenServiceClient(AWSCredentials aWSCredentials) {
        this(aWSCredentials, new ClientConfiguration());
    }

    public AWSSecurityTokenServiceClient(AWSCredentials aWSCredentials, ClientConfiguration clientConfiguration) {
        this(new StaticCredentialsProvider(aWSCredentials), clientConfiguration);
    }

    public AWSSecurityTokenServiceClient(AWSCredentialsProvider aWSCredentialsProvider) {
        this(aWSCredentialsProvider, new ClientConfiguration());
    }

    public AWSSecurityTokenServiceClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration) {
        this(aWSCredentialsProvider, clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    public AWSSecurityTokenServiceClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        super(m62138b(clientConfiguration), requestMetricCollector);
        this.f9040h = new ArrayList();
        this.f9041i = aWSCredentialsProvider;
        m62136o();
    }

    public AWSSecurityTokenServiceClient(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration, HttpClient httpClient) {
        super(m62138b(clientConfiguration), httpClient);
        this.f9040h = new ArrayList();
        this.f9041i = aWSCredentialsProvider;
        m62136o();
    }

    /* renamed from: o */
    private void m62136o() {
        this.f9040h.add(new ExpiredTokenExceptionUnmarshaller());
        this.f9040h.add(new IDPCommunicationErrorExceptionUnmarshaller());
        this.f9040h.add(new IDPRejectedClaimExceptionUnmarshaller());
        this.f9040h.add(new InvalidAuthorizationMessageExceptionUnmarshaller());
        this.f9040h.add(new InvalidIdentityTokenExceptionUnmarshaller());
        this.f9040h.add(new MalformedPolicyDocumentExceptionUnmarshaller());
        this.f9040h.add(new PackedPolicyTooLargeExceptionUnmarshaller());
        this.f9040h.add(new RegionDisabledExceptionUnmarshaller());
        this.f9040h.add(new StandardErrorUnmarshaller());
        mo63509a("sts.amazonaws.com");
        this.f5876g = ServiceAbbreviations.f7775t;
        HandlerChainFactory handlerChainFactory = new HandlerChainFactory();
        this.f5874e.addAll(handlerChainFactory.m66017a("/com/amazonaws/services/securitytoken/request.handlers"));
        this.f5874e.addAll(handlerChainFactory.m66015b("/com/amazonaws/services/securitytoken/request.handler2s"));
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public AssumeRoleResult mo62147a(AssumeRoleRequest assumeRoleRequest) throws AmazonServiceException, AmazonClientException {
        Request<AssumeRoleRequest> request;
        Throwable th;
        ExecutionContext a = mo63605a((AmazonWebServiceRequest) assumeRoleRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            request = new AssumeRoleRequestMarshaller().mo62079a(assumeRoleRequest);
            try {
                request.mo66333a(c);
                response = m62148a(request, new AssumeRoleResultStaxUnmarshaller(), a);
                AssumeRoleResult assumeRoleResult = (AssumeRoleResult) response.m66306a();
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                return assumeRoleResult;
            } catch (Throwable th2) {
                th = th2;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            request = null;
        }
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public AssumeRoleWithSAMLResult mo62146a(AssumeRoleWithSAMLRequest assumeRoleWithSAMLRequest) throws AmazonServiceException, AmazonClientException {
        Request<AssumeRoleWithSAMLRequest> request;
        Throwable th;
        ExecutionContext a = mo63605a((AmazonWebServiceRequest) assumeRoleWithSAMLRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            request = new AssumeRoleWithSAMLRequestMarshaller().mo62079a(assumeRoleWithSAMLRequest);
            try {
                request.mo66333a(c);
                response = m62148a(request, new AssumeRoleWithSAMLResultStaxUnmarshaller(), a);
                AssumeRoleWithSAMLResult assumeRoleWithSAMLResult = (AssumeRoleWithSAMLResult) response.m66306a();
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                return assumeRoleWithSAMLResult;
            } catch (Throwable th2) {
                th = th2;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            request = null;
        }
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public AssumeRoleWithWebIdentityResult mo62145a(AssumeRoleWithWebIdentityRequest assumeRoleWithWebIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Request<AssumeRoleWithWebIdentityRequest> request;
        Throwable th;
        ExecutionContext a = mo63605a((AmazonWebServiceRequest) assumeRoleWithWebIdentityRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            request = new AssumeRoleWithWebIdentityRequestMarshaller().mo62079a(assumeRoleWithWebIdentityRequest);
            try {
                request.mo66333a(c);
                response = m62148a(request, new AssumeRoleWithWebIdentityResultStaxUnmarshaller(), a);
                AssumeRoleWithWebIdentityResult assumeRoleWithWebIdentityResult = (AssumeRoleWithWebIdentityResult) response.m66306a();
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                return assumeRoleWithWebIdentityResult;
            } catch (Throwable th2) {
                th = th2;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            request = null;
        }
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public DecodeAuthorizationMessageResult mo62144a(DecodeAuthorizationMessageRequest decodeAuthorizationMessageRequest) throws AmazonServiceException, AmazonClientException {
        Request<DecodeAuthorizationMessageRequest> request;
        Throwable th;
        ExecutionContext a = mo63605a((AmazonWebServiceRequest) decodeAuthorizationMessageRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            request = new DecodeAuthorizationMessageRequestMarshaller().mo62079a(decodeAuthorizationMessageRequest);
            try {
                request.mo66333a(c);
                response = m62148a(request, new DecodeAuthorizationMessageResultStaxUnmarshaller(), a);
                DecodeAuthorizationMessageResult decodeAuthorizationMessageResult = (DecodeAuthorizationMessageResult) response.m66306a();
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                return decodeAuthorizationMessageResult;
            } catch (Throwable th2) {
                th = th2;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            request = null;
        }
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public GetAccessKeyInfoResult mo62143a(GetAccessKeyInfoRequest getAccessKeyInfoRequest) throws AmazonServiceException, AmazonClientException {
        Request<GetAccessKeyInfoRequest> request;
        Throwable th;
        ExecutionContext a = mo63605a((AmazonWebServiceRequest) getAccessKeyInfoRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            request = new GetAccessKeyInfoRequestMarshaller().mo62079a(getAccessKeyInfoRequest);
            try {
                request.mo66333a(c);
                response = m62148a(request, new GetAccessKeyInfoResultStaxUnmarshaller(), a);
                GetAccessKeyInfoResult getAccessKeyInfoResult = (GetAccessKeyInfoResult) response.m66306a();
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                return getAccessKeyInfoResult;
            } catch (Throwable th2) {
                th = th2;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            request = null;
        }
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public GetCallerIdentityResult mo62142a(GetCallerIdentityRequest getCallerIdentityRequest) throws AmazonServiceException, AmazonClientException {
        Request<GetCallerIdentityRequest> request;
        Throwable th;
        ExecutionContext a = mo63605a((AmazonWebServiceRequest) getCallerIdentityRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            request = new GetCallerIdentityRequestMarshaller().mo62079a(getCallerIdentityRequest);
            try {
                request.mo66333a(c);
                response = m62148a(request, new GetCallerIdentityResultStaxUnmarshaller(), a);
                GetCallerIdentityResult getCallerIdentityResult = (GetCallerIdentityResult) response.m66306a();
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                return getCallerIdentityResult;
            } catch (Throwable th2) {
                th = th2;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            request = null;
        }
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public GetFederationTokenResult mo62141a(GetFederationTokenRequest getFederationTokenRequest) throws AmazonServiceException, AmazonClientException {
        Request<GetFederationTokenRequest> request;
        Throwable th;
        ExecutionContext a = mo63605a((AmazonWebServiceRequest) getFederationTokenRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            request = new GetFederationTokenRequestMarshaller().mo62079a(getFederationTokenRequest);
            try {
                request.mo66333a(c);
                response = m62148a(request, new GetFederationTokenResultStaxUnmarshaller(), a);
                GetFederationTokenResult getFederationTokenResult = (GetFederationTokenResult) response.m66306a();
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                return getFederationTokenResult;
            } catch (Throwable th2) {
                th = th2;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            request = null;
        }
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public GetSessionTokenResult mo62140a(GetSessionTokenRequest getSessionTokenRequest) throws AmazonServiceException, AmazonClientException {
        Request<GetSessionTokenRequest> request;
        Throwable th;
        ExecutionContext a = mo63605a((AmazonWebServiceRequest) getSessionTokenRequest);
        AWSRequestMetrics c = a.m65979c();
        c.mo62015a(AWSRequestMetrics.Field.ClientExecuteTime);
        Response<?> response = null;
        try {
            request = new GetSessionTokenRequestMarshaller().mo62079a(getSessionTokenRequest);
            try {
                request.mo66333a(c);
                response = m62148a(request, new GetSessionTokenResultStaxUnmarshaller(), a);
                GetSessionTokenResult getSessionTokenResult = (GetSessionTokenResult) response.m66306a();
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                return getSessionTokenResult;
            } catch (Throwable th2) {
                th = th2;
                c.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
                m66436a(c, request, response);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            request = null;
        }
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: a */
    public GetSessionTokenResult mo62149a() throws AmazonServiceException, AmazonClientException {
        return mo62140a(new GetSessionTokenRequest());
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    /* renamed from: b */
    public GetCallerIdentityResult mo62139b() throws AmazonServiceException, AmazonClientException {
        return mo62142a(new GetCallerIdentityRequest());
    }

    @Override // com.amazonaws.services.securitytoken.AWSSecurityTokenService
    @Deprecated
    /* renamed from: e_ */
    public ResponseMetadata mo62137e_(AmazonWebServiceRequest amazonWebServiceRequest) {
        return this.f5873d.m66006a(amazonWebServiceRequest);
    }

    /* renamed from: a */
    private <X, Y extends AmazonWebServiceRequest> Response<X> m62148a(Request<Y> request, Unmarshaller<X, StaxUnmarshallerContext> unmarshaller, ExecutionContext executionContext) {
        request.mo66329a(this.f5871b);
        request.mo66335a(this.f5875f);
        AmazonWebServiceRequest a = request.mo66336a();
        AWSCredentials a2 = this.f9041i.mo65666a();
        if (a.getRequestCredentials() != null) {
            a2 = a.getRequestCredentials();
        }
        executionContext.m65982a(a2);
        return this.f5873d.m65998a((Request<?>) request, (HttpResponseHandler) new StaxResponseHandler(unmarshaller), (HttpResponseHandler<AmazonServiceException>) new DefaultErrorResponseHandler(this.f9040h), executionContext);
    }
}
