package okhttp3;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.g0;
import okhttp3.i0.c;
import okhttp3.i0.e.f;
import okhttp3.internal.connection.d;
import okhttp3.r;
import okhttp3.u;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: OkHttpClient.java */
/* loaded from: classes2.dex */
public class z implements Cloneable, e.a, g0.a {
    static final List<Protocol> Q0 = c.a(Protocol.HTTP_2, Protocol.HTTP_1_1);
    static final List<l> R0 = c.a(l.h, l.j);
    final SSLSocketFactory A0;
    final okhttp3.i0.l.c B0;
    final HostnameVerifier C0;
    final g D0;
    final okhttp3.b E0;
    final okhttp3.b F0;
    final k G0;
    final q H0;
    final boolean I0;
    final boolean J0;
    final boolean K0;
    final int L0;
    final int M0;
    final int N0;
    final int O0;
    final int P0;
    final p o0;
    @Nullable
    final Proxy p0;
    final List<Protocol> q0;
    final List<l> r0;
    final List<w> s0;
    final List<w> t0;
    final r.c u0;
    final ProxySelector v0;
    final n w0;
    @Nullable
    final c x0;
    @Nullable
    final f y0;
    final SocketFactory z0;

    /* compiled from: OkHttpClient.java */
    /* loaded from: classes2.dex */
    class a extends okhttp3.i0.a {
        a() {
        }

        @Override // okhttp3.i0.a
        public void a(u.a aVar, String str) {
            aVar.b(str);
        }

        @Override // okhttp3.i0.a
        public void b(k kVar, okhttp3.internal.connection.c cVar) {
            kVar.b(cVar);
        }

        @Override // okhttp3.i0.a
        public void a(u.a aVar, String str, String str2) {
            aVar.b(str, str2);
        }

        @Override // okhttp3.i0.a
        public void a(b bVar, f fVar) {
            bVar.a(fVar);
        }

        @Override // okhttp3.i0.a
        public boolean a(k kVar, okhttp3.internal.connection.c cVar) {
            return kVar.a(cVar);
        }

        @Override // okhttp3.i0.a
        public okhttp3.internal.connection.c a(k kVar, okhttp3.a aVar, okhttp3.internal.connection.f fVar, f0 f0Var) {
            return kVar.a(aVar, fVar, f0Var);
        }

        @Override // okhttp3.i0.a
        public boolean a(okhttp3.a aVar, okhttp3.a aVar2) {
            return aVar.a(aVar2);
        }

        @Override // okhttp3.i0.a
        public Socket a(k kVar, okhttp3.a aVar, okhttp3.internal.connection.f fVar) {
            return kVar.a(aVar, fVar);
        }

        @Override // okhttp3.i0.a
        public d a(k kVar) {
            return kVar.e;
        }

        @Override // okhttp3.i0.a
        public int a(d0.a aVar) {
            return aVar.f10328c;
        }

        @Override // okhttp3.i0.a
        public void a(l lVar, SSLSocket sSLSocket, boolean z) {
            lVar.a(sSLSocket, z);
        }

        @Override // okhttp3.i0.a
        public boolean a(IllegalArgumentException illegalArgumentException) {
            return illegalArgumentException.getMessage().startsWith("Invalid URL host");
        }

        @Override // okhttp3.i0.a
        public okhttp3.internal.connection.f a(e eVar) {
            return ((a0) eVar).e();
        }

        @Override // okhttp3.i0.a
        @Nullable
        public IOException a(e eVar, @Nullable IOException iOException) {
            return ((a0) eVar).a(iOException);
        }

        @Override // okhttp3.i0.a
        public e a(z zVar, b0 b0Var) {
            return a0.a(zVar, b0Var, true);
        }
    }

    /* compiled from: OkHttpClient.java */
    /* loaded from: classes2.dex */
    public static final class b {
        int A;
        int B;

        /* renamed from: a  reason: collision with root package name */
        p f10571a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        Proxy f10572b;

        /* renamed from: c  reason: collision with root package name */
        List<Protocol> f10573c;

        /* renamed from: d  reason: collision with root package name */
        List<l> f10574d;
        final List<w> e;
        final List<w> f;
        r.c g;
        ProxySelector h;
        n i;
        @Nullable
        c j;
        @Nullable
        f k;
        SocketFactory l;
        @Nullable
        SSLSocketFactory m;
        @Nullable
        okhttp3.i0.l.c n;
        HostnameVerifier o;
        g p;
        okhttp3.b q;
        okhttp3.b r;
        k s;
        q t;
        boolean u;
        boolean v;
        boolean w;
        int x;
        int y;
        int z;

        public b() {
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.f10571a = new p();
            this.f10573c = z.Q0;
            this.f10574d = z.R0;
            this.g = r.a(r.f10536a);
            this.h = ProxySelector.getDefault();
            if (this.h == null) {
                this.h = new okhttp3.i0.k.a();
            }
            this.i = n.f10530a;
            this.l = SocketFactory.getDefault();
            this.o = okhttp3.i0.l.e.f10418a;
            this.p = g.f10333c;
            okhttp3.b bVar = okhttp3.b.f10292a;
            this.q = bVar;
            this.r = bVar;
            this.s = new k();
            this.t = q.f10535a;
            this.u = true;
            this.v = true;
            this.w = true;
            this.x = 0;
            this.y = 10000;
            this.z = 10000;
            this.A = 10000;
            this.B = 0;
        }

        public b a(long j, TimeUnit timeUnit) {
            this.x = c.a("timeout", j, timeUnit);
            return this;
        }

        public b b(long j, TimeUnit timeUnit) {
            this.y = c.a("timeout", j, timeUnit);
            return this;
        }

        public b c(long j, TimeUnit timeUnit) {
            this.B = c.a("interval", j, timeUnit);
            return this;
        }

        public b d(long j, TimeUnit timeUnit) {
            this.z = c.a("timeout", j, timeUnit);
            return this;
        }

        public b e(long j, TimeUnit timeUnit) {
            this.A = c.a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        public b a(Duration duration) {
            this.x = c.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @IgnoreJRERequirement
        public b b(Duration duration) {
            this.y = c.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @IgnoreJRERequirement
        public b c(Duration duration) {
            this.B = c.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @IgnoreJRERequirement
        public b d(Duration duration) {
            this.z = c.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @IgnoreJRERequirement
        public b e(Duration duration) {
            this.A = c.a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public b a(@Nullable Proxy proxy) {
            this.f10572b = proxy;
            return this;
        }

        public b b(okhttp3.b bVar) {
            if (bVar != null) {
                this.q = bVar;
                return this;
            }
            throw new NullPointerException("proxyAuthenticator == null");
        }

        public b c(boolean z) {
            this.w = z;
            return this;
        }

        public b a(ProxySelector proxySelector) {
            if (proxySelector != null) {
                this.h = proxySelector;
                return this;
            }
            throw new NullPointerException("proxySelector == null");
        }

        public List<w> c() {
            return this.f;
        }

        public b b(boolean z) {
            this.u = z;
            return this;
        }

        public b a(n nVar) {
            if (nVar != null) {
                this.i = nVar;
                return this;
            }
            throw new NullPointerException("cookieJar == null");
        }

        public b b(List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list);
            if (!arrayList.contains(Protocol.H2_PRIOR_KNOWLEDGE) && !arrayList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            } else if (arrayList.contains(Protocol.H2_PRIOR_KNOWLEDGE) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            } else if (arrayList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            } else if (!arrayList.contains(null)) {
                arrayList.remove(Protocol.SPDY_3);
                this.f10573c = Collections.unmodifiableList(arrayList);
                return this;
            } else {
                throw new IllegalArgumentException("protocols must not contain null");
            }
        }

        void a(@Nullable f fVar) {
            this.k = fVar;
            this.j = null;
        }

        public b a(@Nullable c cVar) {
            this.j = cVar;
            this.k = null;
            return this;
        }

        public b a(q qVar) {
            if (qVar != null) {
                this.t = qVar;
                return this;
            }
            throw new NullPointerException("dns == null");
        }

        public b a(SocketFactory socketFactory) {
            if (socketFactory != null) {
                this.l = socketFactory;
                return this;
            }
            throw new NullPointerException("socketFactory == null");
        }

        public b a(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory != null) {
                this.m = sSLSocketFactory;
                this.n = okhttp3.i0.j.f.d().a(sSLSocketFactory);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        public List<w> b() {
            return this.e;
        }

        public b a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            } else if (x509TrustManager != null) {
                this.m = sSLSocketFactory;
                this.n = okhttp3.i0.l.c.a(x509TrustManager);
                return this;
            } else {
                throw new NullPointerException("trustManager == null");
            }
        }

        public b b(w wVar) {
            if (wVar != null) {
                this.f.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public b a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.o = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        public b a(g gVar) {
            if (gVar != null) {
                this.p = gVar;
                return this;
            }
            throw new NullPointerException("certificatePinner == null");
        }

        b(z zVar) {
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.f10571a = zVar.o0;
            this.f10572b = zVar.p0;
            this.f10573c = zVar.q0;
            this.f10574d = zVar.r0;
            this.e.addAll(zVar.s0);
            this.f.addAll(zVar.t0);
            this.g = zVar.u0;
            this.h = zVar.v0;
            this.i = zVar.w0;
            this.k = zVar.y0;
            this.j = zVar.x0;
            this.l = zVar.z0;
            this.m = zVar.A0;
            this.n = zVar.B0;
            this.o = zVar.C0;
            this.p = zVar.D0;
            this.q = zVar.E0;
            this.r = zVar.F0;
            this.s = zVar.G0;
            this.t = zVar.H0;
            this.u = zVar.I0;
            this.v = zVar.J0;
            this.w = zVar.K0;
            this.x = zVar.L0;
            this.y = zVar.M0;
            this.z = zVar.N0;
            this.A = zVar.O0;
            this.B = zVar.P0;
        }

        public b a(okhttp3.b bVar) {
            if (bVar != null) {
                this.r = bVar;
                return this;
            }
            throw new NullPointerException("authenticator == null");
        }

        public b a(k kVar) {
            if (kVar != null) {
                this.s = kVar;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
        }

        public b a(boolean z) {
            this.v = z;
            return this;
        }

        public b a(p pVar) {
            if (pVar != null) {
                this.f10571a = pVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        public b a(List<l> list) {
            this.f10574d = c.a(list);
            return this;
        }

        public b a(w wVar) {
            if (wVar != null) {
                this.e.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public b a(r rVar) {
            if (rVar != null) {
                this.g = r.a(rVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public b a(r.c cVar) {
            if (cVar != null) {
                this.g = cVar;
                return this;
            }
            throw new NullPointerException("eventListenerFactory == null");
        }

        public z a() {
            return new z(this);
        }
    }

    static {
        okhttp3.i0.a.f10347a = new a();
    }

    public z() {
        this(new b());
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext b2 = okhttp3.i0.j.f.d().b();
            b2.init(null, new TrustManager[]{x509TrustManager}, null);
            return b2.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw c.a("No System TLS", (Exception) e);
        }
    }

    public List<Protocol> A() {
        return this.q0;
    }

    @Nullable
    public Proxy B() {
        return this.p0;
    }

    public okhttp3.b C() {
        return this.E0;
    }

    public ProxySelector D() {
        return this.v0;
    }

    public int E() {
        return this.N0;
    }

    public boolean F() {
        return this.K0;
    }

    public SocketFactory G() {
        return this.z0;
    }

    public SSLSocketFactory H() {
        return this.A0;
    }

    public int I() {
        return this.O0;
    }

    public okhttp3.b c() {
        return this.F0;
    }

    @Nullable
    public c d() {
        return this.x0;
    }

    public int e() {
        return this.L0;
    }

    public g f() {
        return this.D0;
    }

    public int g() {
        return this.M0;
    }

    public k h() {
        return this.G0;
    }

    public List<l> i() {
        return this.r0;
    }

    public n j() {
        return this.w0;
    }

    public p k() {
        return this.o0;
    }

    public q l() {
        return this.H0;
    }

    public r.c m() {
        return this.u0;
    }

    public boolean n() {
        return this.J0;
    }

    public boolean o() {
        return this.I0;
    }

    public HostnameVerifier p() {
        return this.C0;
    }

    public List<w> q() {
        return this.s0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f r() {
        c cVar = this.x0;
        return cVar != null ? cVar.o0 : this.y0;
    }

    public List<w> s() {
        return this.t0;
    }

    public b y() {
        return new b(this);
    }

    public int z() {
        return this.P0;
    }

    z(b bVar) {
        boolean z;
        this.o0 = bVar.f10571a;
        this.p0 = bVar.f10572b;
        this.q0 = bVar.f10573c;
        this.r0 = bVar.f10574d;
        this.s0 = c.a(bVar.e);
        this.t0 = c.a(bVar.f);
        this.u0 = bVar.g;
        this.v0 = bVar.h;
        this.w0 = bVar.i;
        this.x0 = bVar.j;
        this.y0 = bVar.k;
        this.z0 = bVar.l;
        loop0: while (true) {
            z = false;
            for (l lVar : this.r0) {
                z = (z || lVar.b()) ? true : z;
            }
        }
        if (bVar.m != null || !z) {
            this.A0 = bVar.m;
            this.B0 = bVar.n;
        } else {
            X509TrustManager a2 = c.a();
            this.A0 = a(a2);
            this.B0 = okhttp3.i0.l.c.a(a2);
        }
        if (this.A0 != null) {
            okhttp3.i0.j.f.d().b(this.A0);
        }
        this.C0 = bVar.o;
        this.D0 = bVar.p.a(this.B0);
        this.E0 = bVar.q;
        this.F0 = bVar.r;
        this.G0 = bVar.s;
        this.H0 = bVar.t;
        this.I0 = bVar.u;
        this.J0 = bVar.v;
        this.K0 = bVar.w;
        this.L0 = bVar.x;
        this.M0 = bVar.y;
        this.N0 = bVar.z;
        this.O0 = bVar.A;
        this.P0 = bVar.B;
        if (this.s0.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.s0);
        } else if (this.t0.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.t0);
        }
    }

    @Override // okhttp3.e.a
    public e a(b0 b0Var) {
        return a0.a(this, b0Var, false);
    }

    @Override // okhttp3.g0.a
    public g0 a(b0 b0Var, h0 h0Var) {
        okhttp3.i0.m.a aVar = new okhttp3.i0.m.a(b0Var, h0Var, new Random(), this.P0);
        aVar.a(this);
        return aVar;
    }
}
