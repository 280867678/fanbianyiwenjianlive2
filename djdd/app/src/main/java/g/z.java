package g;

import g.e;
import g.e0;
import g.i0;
import g.k0.c;
import g.k0.f.f;
import g.k0.h.d;
import g.k0.h.g;
import g.r;
import g.u;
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
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: OkHttpClient.java */
/* loaded from: classes.dex */
public class z implements Cloneable, e.a, i0.a {
    static final List<a0> C = c.a(a0.HTTP_2, a0.HTTP_1_1);
    static final List<l> D = c.a(l.MODERN_TLS, l.CLEARTEXT);
    final int A;
    final int B;

    /* renamed from: a  reason: collision with root package name */
    final p f12430a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    final Proxy f12431b;

    /* renamed from: c  reason: collision with root package name */
    final List<a0> f12432c;

    /* renamed from: d  reason: collision with root package name */
    final List<l> f12433d;

    /* renamed from: e  reason: collision with root package name */
    final List<w> f12434e;

    /* renamed from: f  reason: collision with root package name */
    final List<w> f12435f;

    /* renamed from: g  reason: collision with root package name */
    final r.c f12436g;

    /* renamed from: h  reason: collision with root package name */
    final ProxySelector f12437h;

    /* renamed from: i  reason: collision with root package name */
    final n f12438i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    final c f12439j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    final f f12440k;
    final SocketFactory l;
    final SSLSocketFactory m;
    final g.k0.o.c n;
    final HostnameVerifier o;
    final g p;
    final g.b q;
    final g.b r;
    final k s;
    final q t;
    final boolean u;
    final boolean v;
    final boolean w;
    final int x;
    final int y;
    final int z;

    /* compiled from: OkHttpClient.java */
    /* loaded from: classes.dex */
    class a extends g.k0.a {
        a() {
        }

        @Override // g.k0.a
        public void a(u.a aVar, String str) {
            aVar.b(str);
        }

        @Override // g.k0.a
        public void b(k kVar, g.k0.h.c cVar) {
            kVar.b(cVar);
        }

        @Override // g.k0.a
        public void a(u.a aVar, String str, String str2) {
            aVar.b(str, str2);
        }

        @Override // g.k0.a
        public void a(b bVar, f fVar) {
            bVar.a(fVar);
        }

        @Override // g.k0.a
        public boolean a(k kVar, g.k0.h.c cVar) {
            return kVar.a(cVar);
        }

        @Override // g.k0.a
        public g.k0.h.c a(k kVar, g.a aVar, g gVar, g0 g0Var) {
            return kVar.a(aVar, gVar, g0Var);
        }

        @Override // g.k0.a
        public boolean a(g.a aVar, g.a aVar2) {
            return aVar.a(aVar2);
        }

        @Override // g.k0.a
        public Socket a(k kVar, g.a aVar, g gVar) {
            return kVar.a(aVar, gVar);
        }

        @Override // g.k0.a
        public d a(k kVar) {
            return kVar.f11874e;
        }

        @Override // g.k0.a
        public int a(e0.a aVar) {
            return aVar.f11833c;
        }

        @Override // g.k0.a
        public void a(l lVar, SSLSocket sSLSocket, boolean z) {
            lVar.a(sSLSocket, z);
        }

        @Override // g.k0.a
        public boolean a(IllegalArgumentException illegalArgumentException) {
            return illegalArgumentException.getMessage().startsWith("Invalid URL host");
        }

        @Override // g.k0.a
        public g a(e eVar) {
            return ((b0) eVar).c();
        }

        @Override // g.k0.a
        @Nullable
        public IOException a(e eVar, @Nullable IOException iOException) {
            return ((b0) eVar).a(iOException);
        }

        @Override // g.k0.a
        public e a(z zVar, c0 c0Var) {
            return b0.a(zVar, c0Var, true);
        }
    }

    /* compiled from: OkHttpClient.java */
    /* loaded from: classes.dex */
    public static final class b {
        int A;
        int B;

        /* renamed from: a  reason: collision with root package name */
        p f12441a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        Proxy f12442b;

        /* renamed from: c  reason: collision with root package name */
        List<a0> f12443c;

        /* renamed from: d  reason: collision with root package name */
        List<l> f12444d;

        /* renamed from: e  reason: collision with root package name */
        final List<w> f12445e;

        /* renamed from: f  reason: collision with root package name */
        final List<w> f12446f;

        /* renamed from: g  reason: collision with root package name */
        r.c f12447g;

        /* renamed from: h  reason: collision with root package name */
        ProxySelector f12448h;

        /* renamed from: i  reason: collision with root package name */
        n f12449i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        c f12450j;
        @Nullable

        /* renamed from: k  reason: collision with root package name */
        f f12451k;
        SocketFactory l;
        @Nullable
        SSLSocketFactory m;
        @Nullable
        g.k0.o.c n;
        HostnameVerifier o;
        g p;
        g.b q;
        g.b r;
        k s;
        q t;
        boolean u;
        boolean v;
        boolean w;
        int x;
        int y;
        int z;

        public b() {
            this.f12445e = new ArrayList();
            this.f12446f = new ArrayList();
            this.f12441a = new p();
            this.f12443c = z.C;
            this.f12444d = z.D;
            this.f12447g = r.a(r.NONE);
            this.f12448h = ProxySelector.getDefault();
            if (this.f12448h == null) {
                this.f12448h = new g.k0.n.a();
            }
            this.f12449i = n.NO_COOKIES;
            this.l = SocketFactory.getDefault();
            this.o = g.k0.o.e.INSTANCE;
            this.p = g.DEFAULT;
            g.b bVar = g.b.NONE;
            this.q = bVar;
            this.r = bVar;
            this.s = new k();
            this.t = q.SYSTEM;
            this.u = true;
            this.v = true;
            this.w = true;
            this.x = 0;
            this.y = 10000;
            this.z = 10000;
            this.A = 10000;
            this.B = 0;
        }

        public b a(long j2, TimeUnit timeUnit) {
            this.x = c.a("timeout", j2, timeUnit);
            return this;
        }

        public b b(long j2, TimeUnit timeUnit) {
            this.y = c.a("timeout", j2, timeUnit);
            return this;
        }

        public b c(long j2, TimeUnit timeUnit) {
            this.B = c.a("interval", j2, timeUnit);
            return this;
        }

        public b d(long j2, TimeUnit timeUnit) {
            this.z = c.a("timeout", j2, timeUnit);
            return this;
        }

        public b e(long j2, TimeUnit timeUnit) {
            this.A = c.a("timeout", j2, timeUnit);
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
            this.f12442b = proxy;
            return this;
        }

        public b b(g.b bVar) {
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
                this.f12448h = proxySelector;
                return this;
            }
            throw new NullPointerException("proxySelector == null");
        }

        public List<w> c() {
            return this.f12446f;
        }

        public b b(boolean z) {
            this.u = z;
            return this;
        }

        public b a(n nVar) {
            if (nVar != null) {
                this.f12449i = nVar;
                return this;
            }
            throw new NullPointerException("cookieJar == null");
        }

        public b b(List<a0> list) {
            ArrayList arrayList = new ArrayList(list);
            if (!arrayList.contains(a0.H2_PRIOR_KNOWLEDGE) && !arrayList.contains(a0.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            } else if (arrayList.contains(a0.H2_PRIOR_KNOWLEDGE) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            } else if (arrayList.contains(a0.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            } else if (!arrayList.contains(null)) {
                arrayList.remove(a0.SPDY_3);
                this.f12443c = Collections.unmodifiableList(arrayList);
                return this;
            } else {
                throw new IllegalArgumentException("protocols must not contain null");
            }
        }

        void a(@Nullable f fVar) {
            this.f12451k = fVar;
            this.f12450j = null;
        }

        public b a(@Nullable c cVar) {
            this.f12450j = cVar;
            this.f12451k = null;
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
                this.n = g.k0.m.f.d().a(sSLSocketFactory);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        public List<w> b() {
            return this.f12445e;
        }

        public b a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            } else if (x509TrustManager != null) {
                this.m = sSLSocketFactory;
                this.n = g.k0.o.c.a(x509TrustManager);
                return this;
            } else {
                throw new NullPointerException("trustManager == null");
            }
        }

        public b b(w wVar) {
            if (wVar != null) {
                this.f12446f.add(wVar);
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
            this.f12445e = new ArrayList();
            this.f12446f = new ArrayList();
            this.f12441a = zVar.f12430a;
            this.f12442b = zVar.f12431b;
            this.f12443c = zVar.f12432c;
            this.f12444d = zVar.f12433d;
            this.f12445e.addAll(zVar.f12434e);
            this.f12446f.addAll(zVar.f12435f);
            this.f12447g = zVar.f12436g;
            this.f12448h = zVar.f12437h;
            this.f12449i = zVar.f12438i;
            this.f12451k = zVar.f12440k;
            this.f12450j = zVar.f12439j;
            this.l = zVar.l;
            this.m = zVar.m;
            this.n = zVar.n;
            this.o = zVar.o;
            this.p = zVar.p;
            this.q = zVar.q;
            this.r = zVar.r;
            this.s = zVar.s;
            this.t = zVar.t;
            this.u = zVar.u;
            this.v = zVar.v;
            this.w = zVar.w;
            this.x = zVar.x;
            this.y = zVar.y;
            this.z = zVar.z;
            this.A = zVar.A;
            this.B = zVar.B;
        }

        public b a(g.b bVar) {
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
                this.f12441a = pVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        public b a(List<l> list) {
            this.f12444d = c.a(list);
            return this;
        }

        public b a(w wVar) {
            if (wVar != null) {
                this.f12445e.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public b a(r rVar) {
            if (rVar != null) {
                this.f12447g = r.a(rVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public b a(r.c cVar) {
            if (cVar != null) {
                this.f12447g = cVar;
                return this;
            }
            throw new NullPointerException("eventListenerFactory == null");
        }

        public z a() {
            return new z(this);
        }
    }

    static {
        g.k0.a.instance = new a();
    }

    public z() {
        this(new b());
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext b2 = g.k0.m.f.d().b();
            b2.init(null, new TrustManager[]{x509TrustManager}, null);
            return b2.getSocketFactory();
        } catch (GeneralSecurityException e2) {
            throw c.a("No System TLS", (Exception) e2);
        }
    }

    public SSLSocketFactory A() {
        return this.m;
    }

    public int B() {
        return this.A;
    }

    @Nullable
    public c b() {
        return this.f12439j;
    }

    public int c() {
        return this.x;
    }

    public g d() {
        return this.p;
    }

    public int e() {
        return this.y;
    }

    public k f() {
        return this.s;
    }

    public List<l> g() {
        return this.f12433d;
    }

    public n h() {
        return this.f12438i;
    }

    public p i() {
        return this.f12430a;
    }

    public q j() {
        return this.t;
    }

    public r.c k() {
        return this.f12436g;
    }

    public boolean l() {
        return this.v;
    }

    public boolean m() {
        return this.u;
    }

    public HostnameVerifier n() {
        return this.o;
    }

    public List<w> o() {
        return this.f12434e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f p() {
        c cVar = this.f12439j;
        return cVar != null ? cVar.f11745a : this.f12440k;
    }

    public List<w> q() {
        return this.f12435f;
    }

    public b r() {
        return new b(this);
    }

    public int s() {
        return this.B;
    }

    public List<a0> t() {
        return this.f12432c;
    }

    @Nullable
    public Proxy u() {
        return this.f12431b;
    }

    public g.b v() {
        return this.q;
    }

    public ProxySelector w() {
        return this.f12437h;
    }

    public int x() {
        return this.z;
    }

    public boolean y() {
        return this.w;
    }

    public SocketFactory z() {
        return this.l;
    }

    z(b bVar) {
        boolean z;
        this.f12430a = bVar.f12441a;
        this.f12431b = bVar.f12442b;
        this.f12432c = bVar.f12443c;
        this.f12433d = bVar.f12444d;
        this.f12434e = c.a(bVar.f12445e);
        this.f12435f = c.a(bVar.f12446f);
        this.f12436g = bVar.f12447g;
        this.f12437h = bVar.f12448h;
        this.f12438i = bVar.f12449i;
        this.f12439j = bVar.f12450j;
        this.f12440k = bVar.f12451k;
        this.l = bVar.l;
        loop0: while (true) {
            z = false;
            for (l lVar : this.f12433d) {
                z = (z || lVar.b()) ? true : z;
            }
        }
        if (bVar.m != null || !z) {
            this.m = bVar.m;
            this.n = bVar.n;
        } else {
            X509TrustManager a2 = c.a();
            this.m = a(a2);
            this.n = g.k0.o.c.a(a2);
        }
        if (this.m != null) {
            g.k0.m.f.d().b(this.m);
        }
        this.o = bVar.o;
        this.p = bVar.p.a(this.n);
        this.q = bVar.q;
        this.r = bVar.r;
        this.s = bVar.s;
        this.t = bVar.t;
        this.u = bVar.u;
        this.v = bVar.v;
        this.w = bVar.w;
        this.x = bVar.x;
        this.y = bVar.y;
        this.z = bVar.z;
        this.A = bVar.A;
        this.B = bVar.B;
        if (this.f12434e.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f12434e);
        } else if (this.f12435f.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f12435f);
        }
    }

    public g.b a() {
        return this.r;
    }

    @Override // g.e.a
    public e a(c0 c0Var) {
        return b0.a(this, c0Var, false);
    }

    @Override // g.i0.a
    public i0 a(c0 c0Var, j0 j0Var) {
        g.k0.p.a aVar = new g.k0.p.a(c0Var, j0Var, new Random(), this.B);
        aVar.a(this);
        return aVar;
    }
}
