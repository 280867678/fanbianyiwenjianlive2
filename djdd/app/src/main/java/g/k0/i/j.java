package g.k0.i;

import f.d.h.a;
import g.c0;
import g.d0;
import g.e;
import g.e0;
import g.f0;
import g.g0;
import g.k0.c;
import g.k0.h.g;
import g.k0.k.a;
import g.r;
import g.v;
import g.w;
import g.z;
import java.io.FileNotFoundException;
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

/* compiled from: RetryAndFollowUpInterceptor.java */
/* loaded from: classes.dex */
public final class j implements w {

    /* renamed from: f  reason: collision with root package name */
    private static final int f12028f = 20;

    /* renamed from: a  reason: collision with root package name */
    private final z f12029a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f12030b;

    /* renamed from: c  reason: collision with root package name */
    private volatile g f12031c;

    /* renamed from: d  reason: collision with root package name */
    private Object f12032d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f12033e;

    public j(z zVar, boolean z) {
        this.f12029a = zVar;
        this.f12030b = z;
    }

    public void a() {
        this.f12033e = true;
        g gVar = this.f12031c;
        if (gVar != null) {
            gVar.a();
        }
    }

    public boolean b() {
        return this.f12033e;
    }

    public g c() {
        return this.f12031c;
    }

    public void a(Object obj) {
        this.f12032d = obj;
    }

    @Override // g.w
    public e0 a(w.a aVar) throws IOException {
        e0 a2;
        c0 a3;
        c0 W = aVar.W();
        g gVar = (g) aVar;
        e call = gVar.call();
        r e2 = gVar.e();
        g gVar2 = new g(this.f12029a.f(), a(W.h()), call, e2, this.f12032d);
        this.f12031c = gVar2;
        e0 e0Var = null;
        int i2 = 0;
        while (!this.f12033e) {
            try {
                try {
                    a2 = gVar.a(W, gVar2, null, null);
                    if (e0Var != null) {
                        a2 = a2.K().c(e0Var.K().a((f0) null).a()).a();
                    }
                    try {
                        a3 = a(a2, gVar2.g());
                    } catch (IOException e3) {
                        gVar2.f();
                        throw e3;
                    }
                } catch (g.k0.h.e e4) {
                    if (!a(e4.b(), gVar2, false, W)) {
                        throw e4.a();
                    }
                } catch (IOException e5) {
                    if (!a(e5, gVar2, !(e5 instanceof a), W)) {
                        throw e5;
                    }
                }
                if (a3 == null) {
                    gVar2.f();
                    return a2;
                }
                c.a(a2.z());
                int i3 = i2 + 1;
                if (i3 > 20) {
                    gVar2.f();
                    throw new ProtocolException("Too many follow-up requests: " + i3);
                } else if (!(a3.a() instanceof l)) {
                    if (!a(a2, a3.h())) {
                        gVar2.f();
                        gVar2 = new g(this.f12029a.f(), a(a3.h()), call, e2, this.f12032d);
                        this.f12031c = gVar2;
                    } else if (gVar2.b() != null) {
                        throw new IllegalStateException("Closing the body of " + a2 + " didn't close its backing stream. Bad interceptor?");
                    }
                    e0Var = a2;
                    W = a3;
                    i2 = i3;
                } else {
                    gVar2.f();
                    throw new HttpRetryException("Cannot retry streamed HTTP body", a2.D());
                }
            } catch (Throwable th) {
                gVar2.a((IOException) null);
                gVar2.f();
                throw th;
            }
        }
        gVar2.f();
        throw new IOException("Canceled");
    }

    private g.a a(v vVar) {
        g.g gVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (vVar.i()) {
            sSLSocketFactory = this.f12029a.A();
            hostnameVerifier = this.f12029a.n();
            gVar = this.f12029a.d();
        } else {
            hostnameVerifier = null;
            gVar = null;
        }
        return new g.a(vVar.h(), vVar.n(), this.f12029a.j(), this.f12029a.z(), sSLSocketFactory, hostnameVerifier, gVar, this.f12029a.v(), this.f12029a.u(), this.f12029a.t(), this.f12029a.g(), this.f12029a.w());
    }

    private boolean a(IOException iOException, g gVar, boolean z, c0 c0Var) {
        gVar.a(iOException);
        if (!this.f12029a.y()) {
            return false;
        }
        return (!z || !a(iOException, c0Var)) && a(iOException, z) && gVar.d();
    }

    private boolean a(IOException iOException, c0 c0Var) {
        return (c0Var.a() instanceof l) || (iOException instanceof FileNotFoundException);
    }

    private boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    private c0 a(e0 e0Var, g0 g0Var) throws IOException {
        String e2;
        v d2;
        if (e0Var != null) {
            int D = e0Var.D();
            String e3 = e0Var.O().e();
            d0 d0Var = null;
            if (D == 307 || D == 308) {
                if (!e3.equals("GET") && !e3.equals("HEAD")) {
                    return null;
                }
            } else if (D == 401) {
                return this.f12029a.a().a(g0Var, e0Var);
            } else {
                if (D != 503) {
                    if (D != 407) {
                        if (D != 408) {
                            switch (D) {
                                case 300:
                                case 301:
                                case 302:
                                case 303:
                                    break;
                                default:
                                    return null;
                            }
                        } else if (!this.f12029a.y() || (e0Var.O().a() instanceof l)) {
                            return null;
                        } else {
                            if ((e0Var.L() == null || e0Var.L().D() != 408) && a(e0Var, 0) <= 0) {
                                return e0Var.O();
                            }
                            return null;
                        }
                    } else if (g0Var.b().type() == Proxy.Type.HTTP) {
                        return this.f12029a.v().a(g0Var, e0Var);
                    } else {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                } else if ((e0Var.L() == null || e0Var.L().D() != 503) && a(e0Var, Integer.MAX_VALUE) == 0) {
                    return e0Var.O();
                } else {
                    return null;
                }
            }
            if (!this.f12029a.l() || (e2 = e0Var.e("Location")) == null || (d2 = e0Var.O().h().d(e2)) == null) {
                return null;
            }
            if (!d2.s().equals(e0Var.O().h().s()) && !this.f12029a.m()) {
                return null;
            }
            c0.a f2 = e0Var.O().f();
            if (f.b(e3)) {
                boolean d3 = f.d(e3);
                if (f.c(e3)) {
                    f2.a("GET", (d0) null);
                } else {
                    if (d3) {
                        d0Var = e0Var.O().a();
                    }
                    f2.a(e3, d0Var);
                }
                if (!d3) {
                    f2.a("Transfer-Encoding");
                    f2.a(a.b.CONTENT_LENGTH);
                    f2.a("Content-Type");
                }
            }
            if (!a(e0Var, d2)) {
                f2.a("Authorization");
            }
            return f2.a(d2).a();
        }
        throw new IllegalStateException();
    }

    private int a(e0 e0Var, int i2) {
        String e2 = e0Var.e("Retry-After");
        if (e2 == null) {
            return i2;
        }
        if (e2.matches("\\d+")) {
            return Integer.valueOf(e2).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean a(e0 e0Var, v vVar) {
        v h2 = e0Var.O().h();
        return h2.h().equals(vVar.h()) && h2.n() == vVar.n() && h2.s().equals(vVar.s());
    }
}
