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
import java.net.URI;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import p067e.p068a.AmazonWebServiceRequest;
import p067e.p068a.AmazonWebServiceResponse;
import p067e.p068a.ClientConfiguration;
import p067e.p068a.Request;
import p067e.p068a.Response;
import p067e.p068a.SDKGlobalConfiguration;
import p067e.p068a.p069j.AWSCredentials;
import p067e.p068a.p069j.Signer;
import p067e.p068a.p071l.CredentialsRequestHandler;
import p067e.p068a.p071l.RequestHandler2;
import p067e.p068a.p075o.Log;
import p067e.p068a.p076p.RequestMetricCollector;
import p067e.p068a.p088t.RetryPolicy;
import p067e.p068a.p088t.RetryUtils;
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
    */
    public <T> Response<T> m10854b(Request<?> fVar, HttpResponseHandler<AmazonWebServiceResponse<T>> gVar, HttpResponseHandler<AmazonServiceException> gVar2, ExecutionContext bVar) {
        Throwable th;
        AmazonClientException amazonClientException;
        HttpRequest a;
        String str;
        Log cVar;
        StringBuilder sb;
        ExecutionContext bVar2;
        ExecutionContext bVar3 = bVar;
        AWSRequestMetrics a2 = bVar.m10852a();
        a2.mo10521a(AWSRequestMetrics.Field.ServiceName, fVar.mo10977b());
        a2.mo10521a(AWSRequestMetrics.Field.ServiceEndpoint, fVar.mo10968i());
        m10868a(fVar);
        fVar.mo10976b("aws-sdk-invocation-id", UUID.randomUUID().toString());
        LinkedHashMap linkedHashMap = new LinkedHashMap(fVar.mo10972e());
        HashMap hashMap = new HashMap(fVar.getHeaders());
        InputStream g = fVar.mo10970g();
        if (g != null && g.markSupported()) {
            g.mark(-1);
        }
        AWSCredentials c = bVar.m10849c();
        int i = 0;
        long j = 0;
        AmazonClientException amazonClientException2 = null;
        Signer uVar = null;
        HttpResponse fVar2 = null;
        HttpRequest dVar = null;
        URI uri = null;
        boolean z = false;
        while (true) {
            int i2 = i + 1;
            a2.mo10522a(AWSRequestMetrics.Field.RequestCount, i2);
            if (i2 > 1) {
                fVar.mo10979a(linkedHashMap);
                fVar.mo10975b(hashMap);
                fVar.mo10983a(g);
            }
            if (uri != null && fVar.mo10968i() == null && fVar.mo10969h() == null) {
                fVar.mo10980a(URI.create(uri.getScheme() + "://" + uri.getAuthority()));
                fVar.mo10982a(uri.getPath());
            }
            try {
                if (i2 > 1) {
                    try {
                        try {
                            try {
                                a2.mo10513c(AWSRequestMetrics.Field.RetryPauseTime);
                                try {
                                    j = m10870a(fVar.mo10973d(), amazonClientException2, i2, this.f11822b.m10995d());
                                    a2.mo10523a(AWSRequestMetrics.Field.RetryPauseTime);
                                    InputStream g2 = fVar.mo10970g();
                                    if (g2 != null && g2.markSupported()) {
                                        g2.reset();
                                    }
                                } catch (Throwable th2) {
                                    a2.mo10523a(AWSRequestMetrics.Field.RetryPauseTime);
                                    throw th2;
                                    break;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bVar3 = "Cannot close the response content.";
                                if (!z && fVar2 != null) {
                                    try {
                                        if (fVar2.m10835c() != null) {
                                            fVar2.m10835c().close();
                                        }
                                    } catch (IOException e) {
                                        f11820f.mo10788b(bVar3, e);
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            bVar3 = "Cannot close the response content.";
                            linkedHashMap = linkedHashMap;
                            hashMap = hashMap;
                            j = j;
                            uVar = uVar;
                            i = i2;
                            if (f11820f.mo10793a()) {
                            }
                            a2.mo10515b(AWSRequestMetrics.Field.Exception);
                            a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                            a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                            if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                            }
                        }
                    } catch (Error e3) {
                        e = e3;
                        m10856a((AmazonHttpClient) e, a2);
                        throw e;
                    } catch (RuntimeException e4) {
                        e = e4;
                        m10856a((AmazonHttpClient) e, a2);
                        throw e;
                    }
                }
                linkedHashMap = linkedHashMap;
                hashMap = hashMap;
                try {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i2 - 1);
                        sb2.append("/");
                        sb2.append(j);
                        fVar.mo10976b("aws-sdk-retry", sb2.toString());
                        if (uVar == null) {
                            try {
                                uVar = bVar3.mo10584a(fVar.mo10968i());
                            } catch (IOException e5) {
                                e = e5;
                                uVar = uVar;
                                bVar3 = "Cannot close the response content.";
                                j = j;
                                i = i2;
                                if (f11820f.mo10793a()) {
                                }
                                a2.mo10515b(AWSRequestMetrics.Field.Exception);
                                a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                                a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                                }
                            }
                        }
                        if (!(uVar == null || c == null)) {
                            try {
                                a2.mo10513c(AWSRequestMetrics.Field.RequestSigningTime);
                                try {
                                    uVar.mo10580a(fVar, c);
                                    a2.mo10523a(AWSRequestMetrics.Field.RequestSigningTime);
                                } catch (Throwable th4) {
                                    a2.mo10523a(AWSRequestMetrics.Field.RequestSigningTime);
                                    throw th4;
                                    break;
                                }
                            } catch (IOException e6) {
                                e = e6;
                                uVar = uVar;
                                bVar3 = "Cannot close the response content.";
                                j = j;
                                i = i2;
                                if (f11820f.mo10793a()) {
                                }
                                a2.mo10515b(AWSRequestMetrics.Field.Exception);
                                a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                                a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                                }
                            }
                        }
                    } catch (IOException e7) {
                        e = e7;
                        bVar3 = "Cannot close the response content.";
                        j = j;
                        i = i2;
                        uVar = uVar;
                    }
                    try {
                        if (f11819e.mo10793a()) {
                            Log cVar2 = f11819e;
                            cVar2.mo10792a("Sending Request: " + fVar.toString());
                        }
                        a = this.f11824d.m10839a(fVar, this.f11822b, bVar3);
                        try {
                            a2.mo10513c(AWSRequestMetrics.Field.HttpRequestTime);
                            try {
                                fVar2 = this.f11821a.mo10826a(a);
                                try {
                                    a2.mo10523a(AWSRequestMetrics.Field.HttpRequestTime);
                                } catch (IOException e8) {
                                    e = e8;
                                    dVar = a;
                                    uVar = uVar;
                                    bVar3 = "Cannot close the response content.";
                                    j = j;
                                } catch (Error e9) {
                                    e = e9;
                                } catch (RuntimeException e10) {
                                    e = e10;
                                } catch (Throwable th5) {
                                    th = th5;
                                    bVar3 = "Cannot close the response content.";
                                }
                            } catch (Throwable th6) {
                                dVar = a;
                                uVar = uVar;
                                bVar3 = "Cannot close the response content.";
                                j = j;
                                i = i2;
                                try {
                                    a2.mo10523a(AWSRequestMetrics.Field.HttpRequestTime);
                                    throw th6;
                                    break;
                                } catch (IOException e11) {
                                    e = e11;
                                    fVar2 = fVar2;
                                    if (f11820f.mo10793a()) {
                                    }
                                    a2.mo10515b(AWSRequestMetrics.Field.Exception);
                                    a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                                    a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                    amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                    if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                                    }
                                } catch (Error e12) {
                                    e = e12;
                                    m10856a((AmazonHttpClient) e, a2);
                                    throw e;
                                } catch (RuntimeException e13) {
                                    e = e13;
                                    m10856a((AmazonHttpClient) e, a2);
                                    throw e;
                                }
                            }
                        } catch (IOException e14) {
                            e = e14;
                            dVar = a;
                            uVar = uVar;
                            bVar3 = "Cannot close the response content.";
                            j = j;
                            i = i2;
                        }
                    } catch (IOException e15) {
                        e = e15;
                        uVar = uVar;
                        bVar3 = "Cannot close the response content.";
                        j = j;
                        i = i2;
                        fVar2 = fVar2;
                        if (f11820f.mo10793a()) {
                        }
                        a2.mo10515b(AWSRequestMetrics.Field.Exception);
                        a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                        a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                        amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                        if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                        }
                    }
                    if (m10860a(fVar2)) {
                        try {
                            a2.mo10521a(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(fVar2.m10834d()));
                            z = gVar.mo10582a();
                            Response<T> gVar3 = new Response<>(m10864a(fVar, gVar, fVar2, bVar3), fVar2);
                            if (!z && fVar2 != null) {
                                try {
                                    if (fVar2.m10835c() != null) {
                                        fVar2.m10835c().close();
                                    }
                                } catch (IOException e16) {
                                    f11820f.mo10788b("Cannot close the response content.", e16);
                                }
                            }
                            return gVar3;
                        } catch (IOException e17) {
                            e = e17;
                            dVar = a;
                            uVar = uVar;
                            bVar3 = "Cannot close the response content.";
                            j = j;
                            i = i2;
                            if (f11820f.mo10793a()) {
                                Log cVar3 = f11820f;
                                cVar3.mo10791a("Unable to execute HTTP request: " + e.getMessage(), e);
                            }
                            a2.mo10515b(AWSRequestMetrics.Field.Exception);
                            a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                            a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                            amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                            if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                                m10862a(fVar, e);
                                if (!z && fVar2 != null) {
                                    try {
                                        if (fVar2.m10835c() != null) {
                                            fVar2.m10835c().close();
                                        }
                                    } catch (IOException e18) {
                                        f11820f.mo10788b(bVar3, e18);
                                    }
                                }
                                fVar2 = fVar2;
                                dVar = dVar;
                                amazonClientException2 = amazonClientException;
                                bVar3 = bVar;
                            } else {
                                throw amazonClientException;
                            }
                        }
                    } else {
                        if (m10853b(fVar2)) {
                            try {
                                str = fVar2.m10836b().get(HttpHeaders.HEAD_KEY_LOCATION);
                                cVar = f11820f;
                                uVar = uVar;
                            } catch (IOException e19) {
                                e = e19;
                                uVar = uVar;
                            }
                            try {
                                sb = new StringBuilder();
                                bVar2 = "Cannot close the response content.";
                            } catch (IOException e20) {
                                e = e20;
                                dVar = a;
                                bVar3 = "Cannot close the response content.";
                                j = j;
                                i = i2;
                                if (f11820f.mo10793a()) {
                                }
                                a2.mo10515b(AWSRequestMetrics.Field.Exception);
                                a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                                a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                                }
                            }
                            try {
                                sb.append("Redirecting to: ");
                                sb.append(str);
                                cVar.mo10792a(sb.toString());
                                uri = URI.create(str);
                                fVar.mo10980a((URI) null);
                                fVar.mo10982a((String) null);
                                a2.mo10521a(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(fVar2.m10834d()));
                                a2.mo10521a(AWSRequestMetrics.Field.RedirectLocation, str);
                                a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                dVar = a;
                                j = j;
                                bVar3 = bVar2;
                                amazonClientException2 = null;
                                fVar2 = fVar2;
                                i = i2;
                            } catch (IOException e21) {
                                e = e21;
                                dVar = a;
                                j = j;
                                bVar3 = bVar2;
                                i = i2;
                                if (f11820f.mo10793a()) {
                                }
                                a2.mo10515b(AWSRequestMetrics.Field.Exception);
                                a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                                a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                                }
                            } catch (Error e22) {
                                e = e22;
                                m10856a((AmazonHttpClient) e, a2);
                                throw e;
                            } catch (RuntimeException e23) {
                                e = e23;
                                m10856a((AmazonHttpClient) e, a2);
                                throw e;
                            } catch (Throwable th7) {
                                th = th7;
                                bVar3 = bVar2;
                                if (!z) {
                                }
                                throw th;
                            }
                        } else {
                            uVar = uVar;
                            bVar2 = "Cannot close the response content.";
                            try {
                                z = gVar2.mo10582a();
                                AmazonServiceException a3 = m10865a(fVar, gVar2, fVar2);
                                a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, a3.getRequestId());
                                a2.mo10521a(AWSRequestMetrics.Field.AWSErrorCode, a3.getErrorCode());
                                a2.mo10521a(AWSRequestMetrics.Field.StatusCode, Integer.valueOf(a3.getStatusCode()));
                                dVar = a;
                                bVar3 = bVar2;
                                j = j;
                                fVar2 = fVar2;
                                i = i2;
                                try {
                                    try {
                                        if (!m10869a(fVar.mo10973d(), a.m10847a(), a3, i2, this.f11822b.m10995d())) {
                                            throw a3;
                                            break;
                                        }
                                        if (RetryUtils.m10640a(a3)) {
                                            SDKGlobalConfiguration.m10963a(m10859a(fVar2, a3));
                                        }
                                        m10862a(fVar, a3);
                                        amazonClientException2 = a3;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        fVar2 = fVar2;
                                        if (!z) {
                                            if (fVar2.m10835c() != null) {
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (IOException e24) {
                                    e = e24;
                                    if (f11820f.mo10793a()) {
                                    }
                                    a2.mo10515b(AWSRequestMetrics.Field.Exception);
                                    a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                                    a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                    amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                    if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                                    }
                                } catch (Error e25) {
                                    e = e25;
                                    m10856a((AmazonHttpClient) e, a2);
                                    throw e;
                                } catch (RuntimeException e26) {
                                    e = e26;
                                    m10856a((AmazonHttpClient) e, a2);
                                    throw e;
                                }
                            } catch (IOException e27) {
                                e = e27;
                                dVar = a;
                                j = j;
                                bVar3 = bVar2;
                                fVar2 = fVar2;
                                i = i2;
                                if (f11820f.mo10793a()) {
                                }
                                a2.mo10515b(AWSRequestMetrics.Field.Exception);
                                a2.mo10521a(AWSRequestMetrics.Field.Exception, e);
                                a2.mo10521a(AWSRequestMetrics.Field.AWSRequestID, (Object) null);
                                amazonClientException = new AmazonClientException("Unable to execute HTTP request: " + e.getMessage(), e);
                                if (!m10869a(fVar.mo10973d(), dVar.m10847a(), amazonClientException, i, this.f11822b.m10995d())) {
                                }
                            } catch (Error e28) {
                                e = e28;
                                m10856a((AmazonHttpClient) e, a2);
                                throw e;
                            } catch (RuntimeException e29) {
                                e = e29;
                                m10856a((AmazonHttpClient) e, a2);
                                throw e;
                            } catch (Throwable th9) {
                                th = th9;
                                bVar3 = bVar2;
                                if (!z) {
                                }
                                throw th;
                            }
                        }
                        if (!z && fVar2 != null) {
                            try {
                                if (fVar2.m10835c() != null) {
                                    fVar2.m10835c().close();
                                }
                            } catch (IOException e30) {
                                f11820f.mo10788b(bVar3, e30);
                            }
                        }
                        fVar2 = fVar2;
                        bVar3 = bVar;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    bVar3 = "Cannot close the response content.";
                }
            } catch (Throwable th11) {
                th = th11;
            }
        }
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
