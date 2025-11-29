package okhttp3.internal.p322c;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.AbstractC6431e;
import okhttp3.Address;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.CertificatePinner;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.C6448c;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http2.ConnectionShutdownException;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: okhttp3.internal.c.j */
/* loaded from: classes2.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* renamed from: a */
    private static final int f33273a = 20;

    /* renamed from: b */
    private final OkHttpClient f33274b;

    /* renamed from: c */
    private final boolean f33275c;

    /* renamed from: d */
    private volatile StreamAllocation f33276d;

    /* renamed from: e */
    private Object f33277e;

    /* renamed from: f */
    private volatile boolean f33278f;

    public RetryAndFollowUpInterceptor(OkHttpClient zVar, boolean z) {
        this.f33274b = zVar;
        this.f33275c = z;
    }

    /* renamed from: a */
    public void m1565a() {
        this.f33278f = true;
        StreamAllocation fVar = this.f33276d;
        if (fVar != null) {
            fVar.m1506f();
        }
    }

    /* renamed from: b */
    public boolean m1557b() {
        return this.f33278f;
    }

    /* renamed from: a */
    public void m1562a(Object obj) {
        this.f33277e = obj;
    }

    /* renamed from: c */
    public StreamAllocation m1556c() {
        return this.f33276d;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        C6415ad a;
        C6410ab a2;
        C6410ab a3 = aVar.mo951a();
        RealInterceptorChain gVar = (RealInterceptorChain) aVar;
        AbstractC6431e c = gVar.mo946c();
        EventListener i = gVar.m1572i();
        StreamAllocation fVar = new StreamAllocation(this.f33274b.m890r(), m1558a(a3.m1892a()), c, i, this.f33277e);
        this.f33276d = fVar;
        C6415ad adVar = null;
        int i2 = 0;
        while (!this.f33278f) {
            try {
                try {
                    a = gVar.m1575a(a3, fVar, null, null);
                    if (adVar != null) {
                        a = a.m1845i().m1820c(adVar.m1845i().m1827a((ResponseBody) null).m1836a()).m1836a();
                    }
                    try {
                        a2 = m1560a(a, fVar.m1511b());
                    } catch (IOException e) {
                        fVar.m1508d();
                        throw e;
                    }
                } catch (IOException e2) {
                    if (!m1564a(e2, fVar, !(e2 instanceof ConnectionShutdownException), a3)) {
                        throw e2;
                    }
                } catch (RouteException e3) {
                    if (!m1564a(e3.getLastConnectException(), fVar, false, a3)) {
                        throw e3.getFirstConnectException();
                    }
                }
                if (a2 == null) {
                    fVar.m1508d();
                    return a;
                }
                C6448c.m1641a(a.m1846h());
                int i3 = i2 + 1;
                if (i3 > 20) {
                    fVar.m1508d();
                    throw new ProtocolException("Too many follow-up requests: " + i3);
                } else if (!(a2.m1886d() instanceof UnrepeatableRequestBody)) {
                    if (!m1559a(a, a2.m1892a())) {
                        fVar.m1508d();
                        fVar = new StreamAllocation(this.f33274b.m890r(), m1558a(a2.m1892a()), c, i, this.f33277e);
                        this.f33276d = fVar;
                    } else if (fVar.m1520a() != null) {
                        throw new IllegalStateException("Closing the body of " + a + " didn't close its backing stream. Bad interceptor?");
                    }
                    adVar = a;
                    a3 = a2;
                    i2 = i3;
                } else {
                    fVar.m1508d();
                    throw new HttpRetryException("Cannot retry streamed HTTP body", a.m1851c());
                }
            } catch (Throwable th) {
                fVar.m1517a((IOException) null);
                fVar.m1508d();
                throw th;
            }
        }
        fVar.m1508d();
        throw new IOException("Canceled");
    }

    /* renamed from: a */
    private Address m1558a(HttpUrl vVar) {
        CertificatePinner gVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (vVar.m1017d()) {
            sSLSocketFactory = this.f33274b.m895m();
            hostnameVerifier = this.f33274b.m894n();
            gVar = this.f33274b.m893o();
        } else {
            hostnameVerifier = null;
            gVar = null;
        }
        return new Address(vVar.m1007i(), vVar.m1006j(), this.f33274b.m897k(), this.f33274b.m896l(), sSLSocketFactory, hostnameVerifier, gVar, this.f33274b.m891q(), this.f33274b.m902f(), this.f33274b.m885w(), this.f33274b.m884x(), this.f33274b.m901g());
    }

    /* renamed from: a */
    private boolean m1564a(IOException iOException, StreamAllocation fVar, boolean z, C6410ab abVar) {
        fVar.m1517a(iOException);
        if (!this.f33274b.m887u()) {
            return false;
        }
        return (!z || !(abVar.m1886d() instanceof UnrepeatableRequestBody)) && m1563a(iOException, z) && fVar.m1505g();
    }

    /* renamed from: a */
    private boolean m1563a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private C6410ab m1560a(C6415ad adVar, Route afVar) throws IOException {
        String b;
        HttpUrl e;
        Proxy proxy;
        if (adVar != null) {
            int c = adVar.m1851c();
            String b2 = adVar.m1857a().m1889b();
            RequestBody acVar = null;
            switch (c) {
                case IjkMediaCodecInfo.f34387e /* 300 */:
                case 301:
                case 302:
                case 303:
                    break;
                case StatusLine.f33279a /* 307 */:
                case StatusLine.f33280b /* 308 */:
                    if (!b2.equals("GET") && !b2.equals("HEAD")) {
                        return null;
                    }
                    break;
                case 401:
                    return this.f33274b.m892p().mo1799a(afVar, adVar);
                case 407:
                    if (afVar != null) {
                        proxy = afVar.m1808b();
                    } else {
                        proxy = this.f33274b.m902f();
                    }
                    if (proxy.type() == Proxy.Type.HTTP) {
                        return this.f33274b.m891q().mo1799a(afVar, adVar);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                case 408:
                    if (!this.f33274b.m887u() || (adVar.m1857a().m1886d() instanceof UnrepeatableRequestBody)) {
                        return null;
                    }
                    if ((adVar.m1841m() == null || adVar.m1841m().m1851c() != 408) && m1561a(adVar, 0) <= 0) {
                        return adVar.m1857a();
                    }
                    return null;
                case 503:
                    if ((adVar.m1841m() == null || adVar.m1841m().m1851c() != 503) && m1561a(adVar, Integer.MAX_VALUE) == 0) {
                        return adVar.m1857a();
                    }
                    return null;
                default:
                    return null;
            }
            if (!this.f33274b.m888t() || (b = adVar.m1852b(HttpHeaders.HEAD_KEY_LOCATION)) == null || (e = adVar.m1857a().m1892a().m1014e(b)) == null) {
                return null;
            }
            if (!e.m1019c().equals(adVar.m1857a().m1892a().m1019c()) && !this.f33274b.m889s()) {
                return null;
            }
            C6410ab.C6411a f = adVar.m1857a().m1884f();
            if (HttpMethod.m1578c(b2)) {
                boolean d = HttpMethod.m1577d(b2);
                if (HttpMethod.m1576e(b2)) {
                    f.m1876a("GET", (RequestBody) null);
                } else {
                    if (d) {
                        acVar = adVar.m1857a().m1886d();
                    }
                    f.m1876a(b2, acVar);
                }
                if (!d) {
                    f.m1869b("Transfer-Encoding");
                    f.m1869b(HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
                    f.m1869b(HttpHeaders.HEAD_KEY_CONTENT_TYPE);
                }
            }
            if (!m1559a(adVar, e)) {
                f.m1869b("Authorization");
            }
            return f.m1871a(e).m1864d();
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    private int m1561a(C6415ad adVar, int i) {
        String b = adVar.m1852b("Retry-After");
        if (b == null) {
            return i;
        }
        if (b.matches("\\d+")) {
            return Integer.valueOf(b).intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: a */
    private boolean m1559a(C6415ad adVar, HttpUrl vVar) {
        HttpUrl a = adVar.m1857a().m1892a();
        return a.m1007i().equals(vVar.m1007i()) && a.m1006j() == vVar.m1006j() && a.m1019c().equals(vVar.m1019c());
    }
}
