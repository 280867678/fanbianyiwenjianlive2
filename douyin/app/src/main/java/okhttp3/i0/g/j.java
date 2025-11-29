package okhttp3.i0.g;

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
import okhttp3.a;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g;
import okhttp3.i0.c;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.f;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.r;
import okhttp3.v;
import okhttp3.w;
import okhttp3.z;
import tv.danmaku.ijk.media.player.h;

/* compiled from: RetryAndFollowUpInterceptor.java */
/* loaded from: classes2.dex */
public final class j implements w {
    private static final int f = 20;

    /* renamed from: a  reason: collision with root package name */
    private final z f10385a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f10386b;

    /* renamed from: c  reason: collision with root package name */
    private volatile f f10387c;

    /* renamed from: d  reason: collision with root package name */
    private Object f10388d;
    private volatile boolean e;

    public j(z zVar, boolean z) {
        this.f10385a = zVar;
        this.f10386b = z;
    }

    public void a() {
        this.e = true;
        f fVar = this.f10387c;
        if (fVar != null) {
            fVar.a();
        }
    }

    public boolean b() {
        return this.e;
    }

    public f c() {
        return this.f10387c;
    }

    public void a(Object obj) {
        this.f10388d = obj;
    }

    @Override // okhttp3.w
    public d0 a(w.a aVar) throws IOException {
        d0 a2;
        b0 a3;
        b0 x = aVar.x();
        g gVar = (g) aVar;
        e call = gVar.call();
        r e = gVar.e();
        f fVar = new f(this.f10385a.h(), a(x.h()), call, e, this.f10388d);
        this.f10387c = fVar;
        d0 d0Var = null;
        int i = 0;
        while (!this.e) {
            try {
                try {
                    a2 = gVar.a(x, fVar, null, null);
                    if (d0Var != null) {
                        a2 = a2.b0().c(d0Var.b0().a((e0) null).a()).a();
                    }
                    try {
                        a3 = a(a2, fVar.g());
                    } catch (IOException e2) {
                        fVar.f();
                        throw e2;
                    }
                } catch (IOException e3) {
                    if (!a(e3, fVar, !(e3 instanceof ConnectionShutdownException), x)) {
                        throw e3;
                    }
                } catch (RouteException e4) {
                    if (!a(e4.getLastConnectException(), fVar, false, x)) {
                        throw e4.getFirstConnectException();
                    }
                }
                if (a3 == null) {
                    fVar.f();
                    return a2;
                }
                c.a(a2.Q());
                int i2 = i + 1;
                if (i2 > 20) {
                    fVar.f();
                    throw new ProtocolException("Too many follow-up requests: " + i2);
                } else if (!(a3.a() instanceof l)) {
                    if (!a(a2, a3.h())) {
                        fVar.f();
                        fVar = new f(this.f10385a.h(), a(a3.h()), call, e, this.f10388d);
                        this.f10387c = fVar;
                    } else if (fVar.b() != null) {
                        throw new IllegalStateException("Closing the body of " + a2 + " didn't close its backing stream. Bad interceptor?");
                    }
                    d0Var = a2;
                    x = a3;
                    i = i2;
                } else {
                    fVar.f();
                    throw new HttpRetryException("Cannot retry streamed HTTP body", a2.U());
                }
            } catch (Throwable th) {
                fVar.a((IOException) null);
                fVar.f();
                throw th;
            }
        }
        fVar.f();
        throw new IOException("Canceled");
    }

    private a a(v vVar) {
        g gVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (vVar.i()) {
            sSLSocketFactory = this.f10385a.H();
            hostnameVerifier = this.f10385a.p();
            gVar = this.f10385a.f();
        } else {
            hostnameVerifier = null;
            gVar = null;
        }
        return new a(vVar.h(), vVar.n(), this.f10385a.l(), this.f10385a.G(), sSLSocketFactory, hostnameVerifier, gVar, this.f10385a.C(), this.f10385a.B(), this.f10385a.A(), this.f10385a.i(), this.f10385a.D());
    }

    private boolean a(IOException iOException, f fVar, boolean z, b0 b0Var) {
        fVar.a(iOException);
        if (!this.f10385a.F()) {
            return false;
        }
        return (!z || !(b0Var.a() instanceof l)) && a(iOException, z) && fVar.d();
    }

    private boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    private b0 a(d0 d0Var, f0 f0Var) throws IOException {
        String e;
        v d2;
        Proxy proxy;
        if (d0Var != null) {
            int U = d0Var.U();
            String e2 = d0Var.f0().e();
            c0 c0Var = null;
            if (U == 307 || U == 308) {
                if (!e2.equals("GET") && !e2.equals("HEAD")) {
                    return null;
                }
            } else if (U == 401) {
                return this.f10385a.c().a(f0Var, d0Var);
            } else {
                if (U != 503) {
                    if (U == 407) {
                        if (f0Var != null) {
                            proxy = f0Var.b();
                        } else {
                            proxy = this.f10385a.B();
                        }
                        if (proxy.type() == Proxy.Type.HTTP) {
                            return this.f10385a.C().a(f0Var, d0Var);
                        }
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    } else if (U != 408) {
                        switch (U) {
                            case h.i /* 300 */:
                            case 301:
                            case 302:
                            case 303:
                                break;
                            default:
                                return null;
                        }
                    } else if (!this.f10385a.F() || (d0Var.f0().a() instanceof l)) {
                        return null;
                    } else {
                        if ((d0Var.c0() == null || d0Var.c0().U() != 408) && a(d0Var, 0) <= 0) {
                            return d0Var.f0();
                        }
                        return null;
                    }
                } else if ((d0Var.c0() == null || d0Var.c0().U() != 503) && a(d0Var, Integer.MAX_VALUE) == 0) {
                    return d0Var.f0();
                } else {
                    return null;
                }
            }
            if (!this.f10385a.n() || (e = d0Var.e(HttpHeaders.HEAD_KEY_LOCATION)) == null || (d2 = d0Var.f0().h().d(e)) == null) {
                return null;
            }
            if (!d2.s().equals(d0Var.f0().h().s()) && !this.f10385a.o()) {
                return null;
            }
            b0.a f2 = d0Var.f0().f();
            if (f.b(e2)) {
                boolean d3 = f.d(e2);
                if (f.c(e2)) {
                    f2.a("GET", (c0) null);
                } else {
                    if (d3) {
                        c0Var = d0Var.f0().a();
                    }
                    f2.a(e2, c0Var);
                }
                if (!d3) {
                    f2.a("Transfer-Encoding");
                    f2.a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
                    f2.a(HttpHeaders.HEAD_KEY_CONTENT_TYPE);
                }
            }
            if (!a(d0Var, d2)) {
                f2.a("Authorization");
            }
            return f2.a(d2).a();
        }
        throw new IllegalStateException();
    }

    private int a(d0 d0Var, int i) {
        String e = d0Var.e("Retry-After");
        if (e == null) {
            return i;
        }
        if (e.matches("\\d+")) {
            return Integer.valueOf(e).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean a(d0 d0Var, v vVar) {
        v h = d0Var.f0().h();
        return h.h().equals(vVar.h()) && h.n() == vVar.n() && h.s().equals(vVar.s());
    }
}
