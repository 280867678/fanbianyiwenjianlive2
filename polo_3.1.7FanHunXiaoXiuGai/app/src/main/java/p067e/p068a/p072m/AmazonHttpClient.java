package p067e.p068a.p072m;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.RequestClientOptions;
import com.amazonaws.internal.CRC32MismatchException;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.AWSRequestMetrics;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import p067e.p068a.AmazonWebServiceRequest;
import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.ClientConfiguration;
import p067e.p068a.Request;
import p067e.p068a.Response;
import p067e.p068a.p071l.CredentialsRequestHandler;
import p067e.p068a.p071l.RequestHandler2;
import p067e.p068a.p075o.Log;
import p067e.p068a.p076p.RequestMetricCollector;
import p067e.p068a.p088t.RetryPolicy;
import p067e.p068a.p097w.DateUtils;
import p067e.p068a.p097w.TimingInfo;

/* renamed from: e.a.m.a */
/* loaded from: classes.dex */
public class AmazonHttpClient {

    /* renamed from: e */
    public static final Log f11819e = LogFactory.m21443a("com.amazonaws.request");

    /* renamed from: f */
    public static final Log f11820f = LogFactory.m21444a(AmazonHttpClient.class);

    /* renamed from: a */
    public final HttpClient f11821a;

    /* renamed from: b */
    public final ClientConfiguration f11822b;

    /* renamed from: d */
    public final HttpRequestFactory f11824d = new HttpRequestFactory();

    /* renamed from: c */
    public final RequestMetricCollector f11823c = null;

    public AmazonHttpClient(ClientConfiguration dVar, HttpClient cVar) {
        this.f11822b = dVar;
        this.f11821a = cVar;
    }

    /* renamed from: a */
    public <T> Response<T> m10863a(Request<?> fVar, HttpResponseHandler<AmazonWebServiceResponse<T>> gVar, HttpResponseHandler<AmazonServiceException> gVar2, ExecutionContext bVar) {
        if (bVar != null) {
            List<RequestHandler2> a = m10866a(fVar, bVar);
            AWSRequestMetrics a2 = bVar.m10852a();
            Response<T> gVar3 = null;
            try {
                gVar3 = m10854b(fVar, gVar, gVar2, bVar);
                m10861a(fVar, a, gVar3, a2.m21375a().mo10448a());
                return gVar3;
            } catch (AmazonClientException e) {
                m10867a(fVar, (Response<?>) gVar3, a, e);
                throw e;
            }
        } else {
            throw new AmazonClientException("Internal SDK Error: No execution context parameter specified.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x034b A[Catch: all -> 0x03d6, TRY_ENTER, TryCatch #34 {all -> 0x03d6, blocks: (B:92:0x0281, B:94:0x0287, B:96:0x028d, B:97:0x0294, B:107:0x02bb, B:160:0x0341, B:163:0x034b, B:164:0x0363, B:166:0x03a9, B:176:0x03d5), top: B:216:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a9 A[Catch: all -> 0x03d6, TRY_LEAVE, TryCatch #34 {all -> 0x03d6, blocks: (B:92:0x0281, B:94:0x0287, B:96:0x028d, B:97:0x0294, B:107:0x02bb, B:160:0x0341, B:163:0x034b, B:164:0x0363, B:166:0x03a9, B:176:0x03d5), top: B:216:0x0281 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03e3 A[Catch: IOException -> 0x03eb, TRY_LEAVE, TryCatch #12 {IOException -> 0x03eb, blocks: (B:181:0x03dd, B:183:0x03e3), top: B:196:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03d5 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> p067e.p068a.Response<T> m10854b(p067e.p068a.Request<?> r28, p067e.p068a.p072m.HttpResponseHandler<p067e.p068a.AmazonWebServiceResponse<T>> r29, p067e.p068a.p072m.HttpResponseHandler<com.amazonaws.AmazonServiceException> r30, p067e.p068a.p072m.ExecutionContext r31) {
        /*
            Method dump skipped, instructions count: 1012
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p068a.p072m.AmazonHttpClient.m10854b(e.a.f, e.a.m.g, e.a.m.g, e.a.m.b):e.a.g");
    }

    public void finalize() throws Throwable {
        m10855b();
        super.finalize();
    }

    /* renamed from: a */
    public void m10867a(Request<?> fVar, Response<?> gVar, List<RequestHandler2> list, AmazonClientException amazonClientException) {
        for (RequestHandler2 cVar : list) {
            cVar.mo10875a(fVar, gVar, amazonClientException);
        }
    }

    /* renamed from: a */
    public <T> void m10861a(Request<?> fVar, List<RequestHandler2> list, Response<T> gVar, TimingInfo nVar) {
        for (RequestHandler2 cVar : list) {
            cVar.mo10876a(fVar, gVar);
        }
    }

    /* renamed from: a */
    public List<RequestHandler2> m10866a(Request<?> fVar, ExecutionContext bVar) {
        List<RequestHandler2> d = bVar.m10848d();
        if (d == null) {
            return Collections.emptyList();
        }
        for (RequestHandler2 cVar : d) {
            if (cVar instanceof CredentialsRequestHandler) {
                ((CredentialsRequestHandler) cVar).m10882a(bVar.m10849c());
            }
            cVar.mo10877a(fVar);
        }
        return d;
    }

    /* renamed from: a */
    public final <T extends Throwable> T m10856a(T t, AWSRequestMetrics aWSRequestMetrics) {
        aWSRequestMetrics.mo10515b(AWSRequestMetrics.Field.Exception);
        aWSRequestMetrics.mo10521a(AWSRequestMetrics.Field.Exception, t);
        return t;
    }

    /* renamed from: a */
    public void m10862a(Request<?> fVar, Exception exc) {
        if (fVar.mo10970g() != null) {
            if (fVar.mo10970g().markSupported()) {
                try {
                    fVar.mo10970g().reset();
                } catch (IOException unused) {
                    throw new AmazonClientException("Encountered an exception and couldn't reset the stream to retry", exc);
                }
            } else {
                throw new AmazonClientException("Encountered an exception and stream is not resettable", exc);
            }
        }
    }

    /* renamed from: a */
    public void m10868a(Request<?> fVar) {
        RequestClientOptions requestClientOptions;
        String a;
        String str = ClientConfiguration.f11733k;
        AmazonWebServiceRequest d = fVar.mo10973d();
        if (!(d == null || (requestClientOptions = d.getRequestClientOptions()) == null || (a = requestClientOptions.m21449a(RequestClientOptions.Marker.USER_AGENT)) == null)) {
            str = m10857a(str, a);
        }
        if (!ClientConfiguration.f11733k.equals(this.f11822b.m10990h())) {
            str = m10857a(str, this.f11822b.m10990h());
        }
        fVar.mo10976b("User-Agent", str);
    }

    /* renamed from: a */
    public static String m10857a(String str, String str2) {
        if (str.contains(str2)) {
            return str;
        }
        return str.trim() + ConstantUtils.PLACEHOLDER_STR_ONE + str2.trim();
    }

    /* renamed from: a */
    public final boolean m10869a(AmazonWebServiceRequest bVar, InputStream inputStream, AmazonClientException amazonClientException, int i, RetryPolicy bVar2) {
        int i2 = i - 1;
        int b = this.f11822b.m10999b();
        if (b < 0 || !bVar2.m10642d()) {
            b = bVar2.m10644b();
        }
        if (i2 >= b) {
            return false;
        }
        if (inputStream == null || inputStream.markSupported()) {
            return bVar2.m10643c().mo10612a(bVar, amazonClientException, i2);
        }
        if (f11820f.mo10793a()) {
            f11820f.mo10792a("Content not repeatable");
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m10860a(HttpResponse fVar) {
        int d = fVar.m10834d();
        return d >= 200 && d < 300;
    }

    /* renamed from: a */
    public <T> T m10864a(Request<?> fVar, HttpResponseHandler<AmazonWebServiceResponse<T>> gVar, HttpResponse fVar2, ExecutionContext bVar) throws IOException {
        try {
            AWSRequestMetrics a = bVar.m10852a();
            a.mo10513c(AWSRequestMetrics.Field.ResponseProcessingTime);
            try {
                AmazonWebServiceResponse<T> a2 = gVar.mo10541a(fVar2);
                if (a2 != null) {
                    if (f11819e.mo10793a()) {
                        Log cVar = f11819e;
                        cVar.mo10792a("Received successful response: " + fVar2.m10834d() + ", AWS Request ID: " + a2.m11006a());
                    }
                    a.mo10521a(AWSRequestMetrics.Field.AWSRequestID, a2.m11006a());
                    return a2.m11003b();
                }
                throw new RuntimeException("Unable to unmarshall response metadata. Response Code: " + fVar2.m10834d() + ", Response Text: " + fVar2.m10833e());
            } finally {
                a.mo10523a(AWSRequestMetrics.Field.ResponseProcessingTime);
            }
        } catch (CRC32MismatchException e) {
            throw e;
        } catch (IOException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new AmazonClientException("Unable to unmarshall response (" + e3.getMessage() + "). Response Code: " + fVar2.m10834d() + ", Response Text: " + fVar2.m10833e(), e3);
        }
    }

    /* renamed from: a */
    public AmazonServiceException m10865a(Request<?> fVar, HttpResponseHandler<AmazonServiceException> gVar, HttpResponse fVar2) throws IOException {
        AmazonServiceException amazonServiceException;
        int d = fVar2.m10834d();
        try {
            amazonServiceException = gVar.mo10541a(fVar2);
            Log cVar = f11819e;
            cVar.mo10792a("Received error response: " + amazonServiceException.toString());
        } catch (Exception e) {
            if (d == 413) {
                amazonServiceException = new AmazonServiceException("Request entity too large");
                amazonServiceException.setServiceName(fVar.mo10977b());
                amazonServiceException.setStatusCode(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX);
                amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Client);
                amazonServiceException.setErrorCode("Request entity too large");
            } else if (d == 503 && "Service Unavailable".equalsIgnoreCase(fVar2.m10833e())) {
                amazonServiceException = new AmazonServiceException("Service unavailable");
                amazonServiceException.setServiceName(fVar.mo10977b());
                amazonServiceException.setStatusCode(503);
                amazonServiceException.setErrorType(AmazonServiceException.ErrorType.Service);
                amazonServiceException.setErrorCode("Service unavailable");
            } else if (e instanceof IOException) {
                throw ((IOException) e);
            } else {
                throw new AmazonClientException("Unable to unmarshall error response (" + e.getMessage() + "). Response Code: " + d + ", Response Text: " + fVar2.m10833e() + ", Response Headers: " + fVar2.m10836b(), e);
            }
        }
        amazonServiceException.setStatusCode(d);
        amazonServiceException.setServiceName(fVar.mo10977b());
        amazonServiceException.fillInStackTrace();
        return amazonServiceException;
    }

    /* renamed from: a */
    public final long m10870a(AmazonWebServiceRequest bVar, AmazonClientException amazonClientException, int i, RetryPolicy bVar2) {
        int i2 = (i - 1) - 1;
        long a = bVar2.m10645a().mo10641a(bVar, amazonClientException, i2);
        if (f11820f.mo10793a()) {
            f11820f.mo10792a("Retriable error detected, will retry in " + a + "ms, attempt number: " + i2);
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
    public final String m10858a(String str) {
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
    /* renamed from: a */
    public int m10859a(HttpResponse fVar, AmazonServiceException amazonServiceException) {
        RuntimeException e;
        Date c;
        Date date = new Date();
        String str = fVar.m10836b().get("Date");
        str = 0;
        try {
            if (str != 0) {
                try {
                    if (!str.isEmpty()) {
                        c = DateUtils.m10486c(str);
                        str = (int) ((date.getTime() - c.getTime()) / 1000);
                        return str;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    Log cVar = f11820f;
                    cVar.mo10788b("Unable to parse clock skew offset from response: " + str, e);
                    return 0;
                }
            }
            c = DateUtils.m10488b(m10858a(amazonServiceException.getMessage()));
            str = (int) ((date.getTime() - c.getTime()) / 1000);
            return str;
        } catch (RuntimeException e3) {
            e = e3;
        }
    }

    /* renamed from: b */
    public void m10855b() {
        this.f11821a.shutdown();
    }

    /* renamed from: b */
    public static boolean m10853b(HttpResponse fVar) {
        int d = fVar.m10834d();
        String str = fVar.m10836b().get(HttpHeaders.HEAD_KEY_LOCATION);
        return d == 307 && str != null && !str.isEmpty();
    }

    /* renamed from: a */
    public RequestMetricCollector m10871a() {
        return this.f11823c;
    }
}
