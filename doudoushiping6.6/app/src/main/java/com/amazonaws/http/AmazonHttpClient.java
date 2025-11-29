package com.amazonaws.http;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.AmazonWebServiceResponse;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.Response;
import com.amazonaws.ResponseMetadata;
import com.amazonaws.handlers.CredentialsRequestHandler;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.internal.CRC32MismatchException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.DateUtils;
import com.amazonaws.util.TimingInfo;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
public class AmazonHttpClient {

    /* renamed from: d */
    private static final String f6239d = "User-Agent";

    /* renamed from: e */
    private static final String f6240e = "aws-sdk-invocation-id";

    /* renamed from: f */
    private static final String f6241f = "aws-sdk-retry";

    /* renamed from: g */
    private static final int f6242g = 200;

    /* renamed from: h */
    private static final int f6243h = 307;

    /* renamed from: i */
    private static final int f6244i = 300;

    /* renamed from: j */
    private static final int f6245j = 413;

    /* renamed from: k */
    private static final int f6246k = 503;

    /* renamed from: l */
    private static final int f6247l = 1000;

    /* renamed from: b */
    final HttpClient f6249b;

    /* renamed from: c */
    final ClientConfiguration f6250c;

    /* renamed from: n */
    private final RequestMetricCollector f6251n;

    /* renamed from: o */
    private final HttpRequestFactory f6252o;

    /* renamed from: m */
    private static final Log f6248m = LogFactory.m65836a("com.amazonaws.request");

    /* renamed from: a */
    static final Log f6238a = LogFactory.m65837a(AmazonHttpClient.class);

    @Deprecated
    /* renamed from: a */
    public ResponseMetadata m66006a(AmazonWebServiceRequest amazonWebServiceRequest) {
        return null;
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration), requestMetricCollector);
    }

    public AmazonHttpClient(ClientConfiguration clientConfiguration, HttpClient httpClient) {
        this.f6252o = new HttpRequestFactory();
        this.f6250c = clientConfiguration;
        this.f6249b = httpClient;
        this.f6251n = null;
    }

    @Deprecated
    public AmazonHttpClient(ClientConfiguration clientConfiguration, HttpClient httpClient, RequestMetricCollector requestMetricCollector) {
        this.f6252o = new HttpRequestFactory();
        this.f6250c = clientConfiguration;
        this.f6249b = httpClient;
        this.f6251n = requestMetricCollector;
    }

    /* renamed from: a */
    public <T> Response<T> m65998a(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponseHandler<AmazonServiceException> httpResponseHandler2, ExecutionContext executionContext) {
        if (executionContext != null) {
            List<RequestHandler2> a = m66001a(request, executionContext);
            AWSRequestMetrics c = executionContext.m65979c();
            Response<T> response = null;
            try {
                response = m65989b(request, httpResponseHandler, httpResponseHandler2, executionContext);
                m65996a(request, a, response, c.m62016a().mo61852q());
                return response;
            } catch (AmazonClientException e) {
                m66002a(request, (Response<?>) response, a, e);
                throw e;
            }
        } else {
            throw new AmazonClientException("Internal SDK Error: No execution context parameter specified.");
        }
    }

    /* renamed from: a */
    void m66002a(Request<?> request, Response<?> response, List<RequestHandler2> list, AmazonClientException amazonClientException) {
        for (RequestHandler2 requestHandler2 : list) {
            requestHandler2.mo66008a(request, response, amazonClientException);
        }
    }

    /* renamed from: a */
    <T> void m65996a(Request<?> request, List<RequestHandler2> list, Response<T> response, TimingInfo timingInfo) {
        for (RequestHandler2 requestHandler2 : list) {
            requestHandler2.mo66009a(request, response);
        }
    }

    /* renamed from: a */
    List<RequestHandler2> m66001a(Request<?> request, ExecutionContext executionContext) {
        List<RequestHandler2> b = executionContext.m65980b();
        if (b == null) {
            return Collections.emptyList();
        }
        for (RequestHandler2 requestHandler2 : b) {
            if (requestHandler2 instanceof CredentialsRequestHandler) {
                ((CredentialsRequestHandler) requestHandler2).m66018a(executionContext.m65978d());
            }
            requestHandler2.mo66010a(request);
        }
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x034d A[Catch: all -> 0x03d8, TRY_ENTER, TryCatch #36 {all -> 0x03d8, blocks: (B:92:0x0281, B:94:0x0287, B:96:0x028d, B:97:0x0294, B:107:0x02bb, B:160:0x0343, B:163:0x034d, B:164:0x0365, B:166:0x03ab, B:176:0x03d7), top: B:216:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ab A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #36 {all -> 0x03d8, blocks: (B:92:0x0281, B:94:0x0287, B:96:0x028d, B:97:0x0294, B:107:0x02bb, B:160:0x0343, B:163:0x034d, B:164:0x0365, B:166:0x03ab, B:176:0x03d7), top: B:216:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03dd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03e5 A[Catch: IOException -> 0x03ed, TRY_LEAVE, TryCatch #7 {IOException -> 0x03ed, blocks: (B:181:0x03df, B:183:0x03e5), top: B:194:0x03df }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03d7 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    <T> com.amazonaws.Response<T> m65989b(com.amazonaws.Request<?> r28, com.amazonaws.http.HttpResponseHandler<com.amazonaws.AmazonWebServiceResponse<T>> r29, com.amazonaws.http.HttpResponseHandler<com.amazonaws.AmazonServiceException> r30, com.amazonaws.http.ExecutionContext r31) {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.http.AmazonHttpClient.m65989b(com.amazonaws.Request, com.amazonaws.http.HttpResponseHandler, com.amazonaws.http.HttpResponseHandler, com.amazonaws.http.ExecutionContext):com.amazonaws.Response");
    }

    /* renamed from: a */
    private <T extends Throwable> T m65991a(T t, AWSRequestMetrics aWSRequestMetrics) {
        aWSRequestMetrics.mo62004c(AWSRequestMetrics.Field.Exception);
        aWSRequestMetrics.mo62013a(AWSRequestMetrics.Field.Exception, t);
        return t;
    }

    /* renamed from: a */
    void m65997a(Request<?> request, Exception exc) {
        if (request.mo66316h() != null) {
            if (request.mo66316h().markSupported()) {
                try {
                    request.mo66316h().reset();
                } catch (IOException unused) {
                    throw new AmazonClientException("Encountered an exception and couldn't reset the stream to retry", exc);
                }
            } else {
                throw new AmazonClientException("Encountered an exception and stream is not resettable", exc);
            }
        }
    }

    /* renamed from: a */
    void m66003a(Request<?> request) {
        RequestClientOptions requestClientOptions;
        String a;
        String str = ClientConfiguration.f5886d;
        AmazonWebServiceRequest a2 = request.mo66336a();
        if (!(a2 == null || (requestClientOptions = a2.getRequestClientOptions()) == null || (a = requestClientOptions.m66311a(RequestClientOptions.Marker.USER_AGENT)) == null)) {
            str = m65992a(str, a);
        }
        if (!ClientConfiguration.f5886d.equals(this.f6250c.m66380c())) {
            str = m65992a(str, this.f6250c.m66380c());
        }
        request.mo66330a("User-Agent", str);
    }

    /* renamed from: a */
    static String m65992a(String str, String str2) {
        if (str.contains(str2)) {
            return str;
        }
        return str.trim() + ConstantUtils.PLACEHOLDER_STR_ONE + str2.trim();
    }

    /* renamed from: a */
    public void m66007a() {
        this.f6249b.mo65936a();
    }

    /* renamed from: a */
    private boolean m66004a(AmazonWebServiceRequest amazonWebServiceRequest, InputStream inputStream, AmazonClientException amazonClientException, int i, RetryPolicy retryPolicy) {
        int i2 = i - 1;
        int l = this.f6250c.m66349l();
        if (l < 0 || !retryPolicy.m64557d()) {
            l = retryPolicy.m64558c();
        }
        if (i2 >= l) {
            return false;
        }
        if (inputStream == null || inputStream.markSupported()) {
            return retryPolicy.m64560a().mo63331a(amazonWebServiceRequest, amazonClientException, i2);
        }
        if (f6238a.mo65855a()) {
            f6238a.mo65850b("Content not repeatable");
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m65995a(HttpResponse httpResponse) {
        int e = httpResponse.m65959e();
        String str = httpResponse.m65963a().get("Location");
        return e == 307 && str != null && !str.isEmpty();
    }

    /* renamed from: b */
    private boolean m65988b(HttpResponse httpResponse) {
        int e = httpResponse.m65959e();
        return e >= 200 && e < 300;
    }

    /* renamed from: a */
    <T> T m65999a(Request<?> request, HttpResponseHandler<AmazonWebServiceResponse<T>> httpResponseHandler, HttpResponse httpResponse, ExecutionContext executionContext) throws IOException {
        try {
            AWSRequestMetrics c = executionContext.m65979c();
            c.mo62015a(AWSRequestMetrics.Field.ResponseProcessingTime);
            try {
                AmazonWebServiceResponse<T> b = httpResponseHandler.mo62299b(httpResponse);
                if (b != null) {
                    if (f6248m.mo65855a()) {
                        Log log = f6248m;
                        log.mo65850b("Received successful response: " + httpResponse.m65959e() + ", AWS Request ID: " + b.m66400c());
                    }
                    c.mo62013a(AWSRequestMetrics.Field.AWSRequestID, b.m66400c());
                    return b.m66404a();
                }
                throw new RuntimeException("Unable to unmarshall response metadata. Response Code: " + httpResponse.m65959e() + ", Response Text: " + httpResponse.m65960d());
            } finally {
                c.mo62007b(AWSRequestMetrics.Field.ResponseProcessingTime);
            }
        } catch (CRC32MismatchException e) {
            throw e;
        } catch (IOException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new AmazonClientException("Unable to unmarshall response (" + e3.getMessage() + "). Response Code: " + httpResponse.m65959e() + ", Response Text: " + httpResponse.m65960d(), e3);
        }
    }

    /* renamed from: a */
    AmazonServiceException m66000a(Request<?> request, HttpResponseHandler<AmazonServiceException> httpResponseHandler, HttpResponse httpResponse) throws IOException {
        AmazonServiceException amazonServiceException;
        int e = httpResponse.m65959e();
        try {
            amazonServiceException = httpResponseHandler.mo62299b(httpResponse);
            Log log = f6248m;
            log.mo65850b("Received error response: " + amazonServiceException.toString());
        } catch (Exception e2) {
            if (e == 413) {
                amazonServiceException = new AmazonServiceException("Request entity too large");
                amazonServiceException.setServiceName(request.mo66317g());
                amazonServiceException.setStatusCode(413);
                amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Client);
                amazonServiceException.setErrorCode("Request entity too large");
            } else if (e == 503 && "Service Unavailable".equalsIgnoreCase(httpResponse.m65960d())) {
                amazonServiceException = new AmazonServiceException("Service unavailable");
                amazonServiceException.setServiceName(request.mo66317g());
                amazonServiceException.setStatusCode(503);
                amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Service);
                amazonServiceException.setErrorCode("Service unavailable");
            } else if (e2 instanceof IOException) {
                throw ((IOException) e2);
            } else {
                throw new AmazonClientException("Unable to unmarshall error response (" + e2.getMessage() + "). Response Code: " + e + ", Response Text: " + httpResponse.m65960d() + ", Response Headers: " + httpResponse.m65963a(), e2);
            }
        }
        amazonServiceException.setStatusCode(e);
        amazonServiceException.setServiceName(request.mo66317g());
        amazonServiceException.fillInStackTrace();
        return amazonServiceException;
    }

    /* renamed from: a */
    private long m66005a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i, RetryPolicy retryPolicy) {
        int i2 = (i - 1) - 1;
        long a = retryPolicy.m64559b().mo64556a(amazonWebServiceRequest, amazonClientException, i2);
        if (f6238a.mo65855a()) {
            f6238a.mo65850b("Retriable error detected, will retry in " + a + "ms, attempt number: " + i2);
        }
        try {
            Thread.sleep(a);
            return a;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AmazonClientException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private String m65993a(String str) {
        int i;
        int indexOf = str.indexOf("(");
        if (str.contains(" + 15")) {
            i = str.indexOf(" + 15");
        } else {
            i = str.indexOf(" - 15");
        }
        return str.substring(indexOf + 1, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* renamed from: a */
    int m65994a(HttpResponse httpResponse, AmazonServiceException amazonServiceException) {
        RuntimeException e;
        Date b;
        Date date = new Date();
        String str = httpResponse.m65963a().get("Date");
        String str2 = null;
        try {
            if (str != 0) {
                try {
                    if (!str.isEmpty()) {
                        b = DateUtils.m61952b(str);
                        str = (int) ((date.getTime() - b.getTime()) / 1000);
                        return str;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    Log log = f6238a;
                    log.mo65843d("Unable to parse clock skew offset from response: " + str2, e);
                    return 0;
                }
            }
            b = DateUtils.m61950c(m65993a(amazonServiceException.getMessage()));
            str = (int) ((date.getTime() - b.getTime()) / 1000);
            return str;
        } catch (RuntimeException e3) {
            e = e3;
            str2 = str;
        }
    }

    protected void finalize() throws Throwable {
        m66007a();
        super.finalize();
    }

    /* renamed from: b */
    public RequestMetricCollector m65990b() {
        return this.f6251n;
    }
}
