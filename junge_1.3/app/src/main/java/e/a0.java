package e;

import e.j0.g.k;
import e.j0.k.h;
import e.j0.m.c;
import e.j0.m.d;
import e.t;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class a0 implements Cloneable {

    /* renamed from: b  reason: collision with root package name */
    public final q f2955b;

    /* renamed from: c  reason: collision with root package name */
    public final l f2956c;

    /* renamed from: d  reason: collision with root package name */
    public final List<y> f2957d;

    /* renamed from: e  reason: collision with root package name */
    public final List<y> f2958e;

    /* renamed from: f  reason: collision with root package name */
    public final t.b f2959f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f2960g;
    public final c h;
    public final boolean i;
    public final boolean j;
    public final p k;
    public final s l;
    public final ProxySelector m;
    public final c n;
    public final SocketFactory o;
    public final SSLSocketFactory p;
    public final X509TrustManager q;
    public final List<m> r;
    public final List<b0> s;
    public final HostnameVerifier t;
    public final g u;
    public final c v;
    public final int w;
    public final int x;
    public final int y;
    public final k z;
    public static final b C = new b(null);
    public static final List<b0> A = e.j0.c.k(b0.HTTP_2, b0.HTTP_1_1);
    public static final List<m> B = e.j0.c.k(m.f3374g, m.h);

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: e  reason: collision with root package name */
        public t.b f2965e;

        /* renamed from: g  reason: collision with root package name */
        public c f2967g;
        public c l;
        public SocketFactory m;

        /* renamed from: a  reason: collision with root package name */
        public q f2961a = new q();

        /* renamed from: b  reason: collision with root package name */
        public l f2962b = new l();

        /* renamed from: c  reason: collision with root package name */
        public final List<y> f2963c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        public final List<y> f2964d = new ArrayList();

        /* renamed from: f  reason: collision with root package name */
        public boolean f2966f = true;
        public boolean h = true;
        public boolean i = true;
        public p j = p.f3390a;
        public s k = s.f3395a;
        public List<m> n = a0.B;
        public List<? extends b0> o = a0.A;
        public HostnameVerifier p = d.f3370a;
        public g q = g.f3009c;
        public int r = 10000;
        public int s = 10000;
        public int t = 10000;
        public long u = 1024;

        public a() {
            t tVar = t.f3396a;
            d.j.b.d.d(tVar, "$this$asFactory");
            this.f2965e = new e.j0.a(tVar);
            c cVar = c.f2974a;
            this.f2967g = cVar;
            this.l = cVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            d.j.b.d.c(socketFactory, "SocketFactory.getDefault()");
            this.m = socketFactory;
            b bVar = a0.C;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public b(d.j.b.c cVar) {
        }
    }

    public a0() {
        this(new a());
    }

    public a0(a aVar) {
        boolean z;
        g gVar;
        boolean z2;
        d.j.b.d.d(aVar, "builder");
        this.f2955b = aVar.f2961a;
        this.f2956c = aVar.f2962b;
        this.f2957d = e.j0.c.w(aVar.f2963c);
        this.f2958e = e.j0.c.w(aVar.f2964d);
        this.f2959f = aVar.f2965e;
        this.f2960g = aVar.f2966f;
        this.h = aVar.f2967g;
        this.i = aVar.h;
        this.j = aVar.i;
        this.k = aVar.j;
        this.l = aVar.k;
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.m = proxySelector == null ? e.j0.l.a.f3367a : proxySelector;
        this.n = aVar.l;
        this.o = aVar.m;
        List<m> list = aVar.n;
        this.r = list;
        this.s = aVar.o;
        this.t = aVar.p;
        this.w = aVar.r;
        this.x = aVar.s;
        this.y = aVar.t;
        this.z = new k();
        boolean z3 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (m mVar : list) {
                if (mVar.f3375a) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        if (z) {
            this.p = null;
            this.v = null;
            this.q = null;
            gVar = g.f3009c;
        } else {
            h.a aVar2 = h.f3345c;
            X509TrustManager n = h.f3343a.n();
            this.q = n;
            h hVar = h.f3343a;
            d.j.b.d.b(n);
            this.p = hVar.m(n);
            d.j.b.d.b(n);
            d.j.b.d.d(n, "trustManager");
            c b2 = h.f3343a.b(n);
            this.v = b2;
            g gVar2 = aVar.q;
            d.j.b.d.b(b2);
            gVar = gVar2.b(b2);
        }
        this.u = gVar;
        List<y> list2 = this.f2957d;
        if (list2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        } else if (!list2.contains(null)) {
            List<y> list3 = this.f2958e;
            if (list3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
            } else if (!list3.contains(null)) {
                List<m> list4 = this.r;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    for (m mVar2 : list4) {
                        if (mVar2.f3375a) {
                            z2 = false;
                            break;
                        }
                    }
                }
                z2 = true;
                if (z2) {
                    if (!(this.p == null)) {
                        throw new IllegalStateException("Check failed.".toString());
                    } else if (!(this.v == null)) {
                        throw new IllegalStateException("Check failed.".toString());
                    } else if (!(this.q == null ? true : z3)) {
                        throw new IllegalStateException("Check failed.".toString());
                    } else if (!d.j.b.d.a(this.u, g.f3009c)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } else if (this.p == null) {
                    throw new IllegalStateException("sslSocketFactory == null".toString());
                } else if (this.v == null) {
                    throw new IllegalStateException("certificateChainCleaner == null".toString());
                } else if (this.q == null) {
                    throw new IllegalStateException("x509TrustManager == null".toString());
                }
            } else {
                StringBuilder i = b.a.a.a.a.i("Null network interceptor: ");
                i.append(this.f2958e);
                throw new IllegalStateException(i.toString().toString());
            }
        } else {
            StringBuilder i2 = b.a.a.a.a.i("Null interceptor: ");
            i2.append(this.f2957d);
            throw new IllegalStateException(i2.toString().toString());
        }
    }

    public Object clone() {
        return super.clone();
    }
}
