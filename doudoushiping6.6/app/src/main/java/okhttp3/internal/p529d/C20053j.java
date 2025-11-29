package okhttp3.internal.p529d;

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
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20147r;
import okhttp3.AbstractC20158w;
import okhttp3.C19967a;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C19982af;
import okhttp3.C20002g;
import okhttp3.C20156v;
import okhttp3.C20164z;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20039f;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.eclipse.jetty.http.C20552k;

/* renamed from: okhttp3.internal.d.j */
/* loaded from: classes.dex */
public final class C20053j implements AbstractC20158w {

    /* renamed from: a */
    private static final int f61790a = 20;

    /* renamed from: b */
    private final C20164z f61791b;

    /* renamed from: c */
    private final boolean f61792c;

    /* renamed from: d */
    private volatile C20039f f61793d;

    /* renamed from: e */
    private Object f61794e;

    /* renamed from: f */
    private volatile boolean f61795f;

    public C20053j(C20164z zVar, boolean z) {
        this.f61791b = zVar;
        this.f61792c = z;
    }

    /* renamed from: a */
    public void m8201a() {
        this.f61795f = true;
        C20039f fVar = this.f61793d;
        if (fVar != null) {
            fVar.m8244f();
        }
    }

    /* renamed from: b */
    public boolean m8193b() {
        return this.f61795f;
    }

    /* renamed from: a */
    public void m8198a(Object obj) {
        this.f61794e = obj;
    }

    /* renamed from: c */
    public C20039f m8192c() {
        return this.f61793d;
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19977ad a;
        C19971ab a2;
        C19971ab a3 = aVar.mo7636a();
        C20050g gVar = (C20050g) aVar;
        AbstractC19999e c = gVar.mo7631c();
        AbstractC20147r i = gVar.m8205i();
        C20039f fVar = new C20039f(this.f61791b.m7578r(), m8194a(a3.m8572a()), c, i, this.f61794e);
        this.f61793d = fVar;
        C19977ad adVar = null;
        int i2 = 0;
        while (!this.f61795f) {
            try {
                try {
                    a = gVar.m8208a(a3, fVar, null, null);
                    if (adVar != null) {
                        a = a.m8530i().m8505c(adVar.m8530i().m8512a((AbstractC19979ae) null).m8521a()).m8521a();
                    }
                    try {
                        a2 = m8196a(a, fVar.m8249b());
                    } catch (IOException e) {
                        fVar.m8246d();
                        throw e;
                    }
                } catch (IOException e2) {
                    if (!m8200a(e2, fVar, !(e2 instanceof ConnectionShutdownException), a3)) {
                        throw e2;
                    }
                } catch (RouteException e3) {
                    if (!m8200a(e3.getLastConnectException(), fVar, false, a3)) {
                        throw e3.getFirstConnectException();
                    }
                }
                if (a2 == null) {
                    fVar.m8246d();
                    return a;
                }
                C20026c.m8336a(a.m8531h());
                int i3 = i2 + 1;
                if (i3 > 20) {
                    fVar.m8246d();
                    throw new ProtocolException("Too many follow-up requests: " + i3);
                } else if (!(a2.m8566d() instanceof AbstractC20055l)) {
                    if (!m8195a(a, a2.m8572a())) {
                        fVar.m8246d();
                        fVar = new C20039f(this.f61791b.m7578r(), m8194a(a2.m8572a()), c, i, this.f61794e);
                        this.f61793d = fVar;
                    } else if (fVar.m8258a() != null) {
                        throw new IllegalStateException("Closing the body of " + a + " didn't close its backing stream. Bad interceptor?");
                    }
                    adVar = a;
                    a3 = a2;
                    i2 = i3;
                } else {
                    fVar.m8246d();
                    throw new HttpRetryException("Cannot retry streamed HTTP body", a.m8536c());
                }
            } catch (Throwable th) {
                fVar.m8255a((IOException) null);
                fVar.m8246d();
                throw th;
            }
        }
        fVar.m8246d();
        throw new IOException("Canceled");
    }

    /* renamed from: a */
    private C19967a m8194a(C20156v vVar) {
        C20002g gVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (vVar.m7702d()) {
            sSLSocketFactory = this.f61791b.m7583m();
            hostnameVerifier = this.f61791b.m7582n();
            gVar = this.f61791b.m7581o();
        } else {
            hostnameVerifier = null;
            gVar = null;
        }
        return new C19967a(vVar.m7692i(), vVar.m7691j(), this.f61791b.m7585k(), this.f61791b.m7584l(), sSLSocketFactory, hostnameVerifier, gVar, this.f61791b.m7579q(), this.f61791b.m7590f(), this.f61791b.m7573w(), this.f61791b.m7572x(), this.f61791b.m7589g());
    }

    /* renamed from: a */
    private boolean m8200a(IOException iOException, C20039f fVar, boolean z, C19971ab abVar) {
        fVar.m8255a(iOException);
        if (!this.f61791b.m7575u()) {
            return false;
        }
        return (!z || !(abVar.m8566d() instanceof AbstractC20055l)) && m8199a(iOException, z) && fVar.m8243g();
    }

    /* renamed from: a */
    private boolean m8199a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }

    /* renamed from: a */
    private C19971ab m8196a(C19977ad adVar, C19982af afVar) throws IOException {
        String b;
        C20156v e;
        Proxy proxy;
        if (adVar != null) {
            int c = adVar.m8536c();
            String b2 = adVar.m8542a().m8569b();
            AbstractC19973ac acVar = null;
            if (c == 307 || c == 308) {
                if (!b2.equals("GET") && !b2.equals("HEAD")) {
                    return null;
                }
            } else if (c == 401) {
                return this.f61791b.m7580p().mo8484a(afVar, adVar);
            } else {
                if (c != 503) {
                    if (c == 407) {
                        if (afVar != null) {
                            proxy = afVar.m8493b();
                        } else {
                            proxy = this.f61791b.m7590f();
                        }
                        if (proxy.type() == Proxy.Type.HTTP) {
                            return this.f61791b.m7579q().mo8484a(afVar, adVar);
                        }
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    } else if (c != 408) {
                        switch (c) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                break;
                            default:
                                return null;
                        }
                    } else if (!this.f61791b.m7575u() || (adVar.m8542a().m8566d() instanceof AbstractC20055l)) {
                        return null;
                    } else {
                        if ((adVar.m8526m() == null || adVar.m8526m().m8536c() != 408) && m8197a(adVar, 0) <= 0) {
                            return adVar.m8542a();
                        }
                        return null;
                    }
                } else if ((adVar.m8526m() == null || adVar.m8526m().m8536c() != 503) && m8197a(adVar, Integer.MAX_VALUE) == 0) {
                    return adVar.m8542a();
                } else {
                    return null;
                }
            }
            if (!this.f61791b.m7576t() || (b = adVar.m8537b("Location")) == null || (e = adVar.m8542a().m8572a().m7699e(b)) == null) {
                return null;
            }
            if (!e.m7704c().equals(adVar.m8542a().m8572a().m7704c()) && !this.f61791b.m7577s()) {
                return null;
            }
            C19971ab.C19972a f = adVar.m8542a().m8564f();
            if (C20049f.m8211c(b2)) {
                boolean d = C20049f.m8210d(b2);
                if (C20049f.m8209e(b2)) {
                    f.m8556a("GET", (AbstractC19973ac) null);
                } else {
                    if (d) {
                        acVar = adVar.m8542a().m8566d();
                    }
                    f.m8556a(b2, acVar);
                }
                if (!d) {
                    f.m8549b(C20552k.f63617g);
                    f.m8549b("Content-Length");
                    f.m8549b("Content-Type");
                }
            }
            if (!m8195a(adVar, e)) {
                f.m8549b("Authorization");
            }
            return f.m8551a(e).m8544d();
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    private int m8197a(C19977ad adVar, int i) {
        String b = adVar.m8537b(C20552k.f63505aa);
        if (b == null) {
            return i;
        }
        if (b.matches("\\d+")) {
            return Integer.valueOf(b).intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: a */
    private boolean m8195a(C19977ad adVar, C20156v vVar) {
        C20156v a = adVar.m8542a().m8572a();
        return a.m7692i().equals(vVar.m7692i()) && a.m7691j() == vVar.m7691j() && a.m7704c().equals(vVar.m7704c());
    }
}
