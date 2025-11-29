package p451h;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import p426f.p430s.C7517q;
import p426f.p430s.C7520t;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7661e;
import p451h.AbstractC7902s;
import p451h.p452k0.C7687b;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p456f.C7724e;
import p451h.p452k0.p456f.C7737i;
import p451h.p452k0.p461k.C7837h;
import p451h.p452k0.p463l.C7862a;
import p451h.p452k0.p464m.AbstractC7866c;
import p451h.p452k0.p464m.C7868d;
import p451h.p452k0.p465n.C7873d;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.a0 */
/* loaded from: classes2.dex */
public class C7635a0 implements Cloneable, AbstractC7661e.AbstractC7662a {

    /* renamed from: A */
    private final int f30000A;

    /* renamed from: B */
    private final int f30001B;

    /* renamed from: C */
    private final int f30002C;

    /* renamed from: D */
    private final int f30003D;

    /* renamed from: G */
    private final int f30004G;

    /* renamed from: H */
    private final long f30005H;

    /* renamed from: I */
    private final C7737i f30006I;

    /* renamed from: d */
    private final C7898q f30007d;

    /* renamed from: e */
    private final C7685k f30008e;

    /* renamed from: f */
    private final List<AbstractC7921x> f30009f;

    /* renamed from: g */
    private final List<AbstractC7921x> f30010g;

    /* renamed from: h */
    private final AbstractC7902s.AbstractC7905c f30011h;

    /* renamed from: i */
    private final boolean f30012i;

    /* renamed from: j */
    private final AbstractC7638b f30013j;

    /* renamed from: k */
    private final boolean f30014k;

    /* renamed from: l */
    private final boolean f30015l;

    /* renamed from: m */
    private final AbstractC7894o f30016m;

    /* renamed from: n */
    private final C7643c f30017n;

    /* renamed from: o */
    private final AbstractC7899r f30018o;

    /* renamed from: p */
    private final Proxy f30019p;

    /* renamed from: q */
    private final ProxySelector f30020q;

    /* renamed from: r */
    private final AbstractC7638b f30021r;

    /* renamed from: s */
    private final SocketFactory f30022s;

    /* renamed from: t */
    private final SSLSocketFactory f30023t;

    /* renamed from: u */
    private final X509TrustManager f30024u;

    /* renamed from: v */
    private final List<C7888l> f30025v;

    /* renamed from: w */
    private final List<EnumC7641b0> f30026w;

    /* renamed from: x */
    private final HostnameVerifier f30027x;

    /* renamed from: y */
    private final C7670g f30028y;

    /* renamed from: z */
    private final AbstractC7866c f30029z;

    /* renamed from: c */
    public static final C7637b f29999c = new C7637b(null);

    /* renamed from: a */
    private static final List<EnumC7641b0> f29997a = C7687b.m1598t(EnumC7641b0.HTTP_2, EnumC7641b0.HTTP_1_1);

    /* renamed from: b */
    private static final List<C7888l> f29998b = C7687b.m1598t(C7888l.f30983d, C7888l.f30985f);

    /* renamed from: h.a0$a */
    /* loaded from: classes2.dex */
    public static final class C7636a {

        /* renamed from: A */
        private int f30030A;

        /* renamed from: B */
        private int f30031B;

        /* renamed from: C */
        private long f30032C;

        /* renamed from: D */
        private C7737i f30033D;

        /* renamed from: a */
        private C7898q f30034a;

        /* renamed from: b */
        private C7685k f30035b;

        /* renamed from: c */
        private final List<AbstractC7921x> f30036c;

        /* renamed from: d */
        private final List<AbstractC7921x> f30037d;

        /* renamed from: e */
        private AbstractC7902s.AbstractC7905c f30038e;

        /* renamed from: f */
        private boolean f30039f;

        /* renamed from: g */
        private AbstractC7638b f30040g;

        /* renamed from: h */
        private boolean f30041h;

        /* renamed from: i */
        private boolean f30042i;

        /* renamed from: j */
        private AbstractC7894o f30043j;

        /* renamed from: k */
        private C7643c f30044k;

        /* renamed from: l */
        private AbstractC7899r f30045l;

        /* renamed from: m */
        private Proxy f30046m;

        /* renamed from: n */
        private ProxySelector f30047n;

        /* renamed from: o */
        private AbstractC7638b f30048o;

        /* renamed from: p */
        private SocketFactory f30049p;

        /* renamed from: q */
        private SSLSocketFactory f30050q;

        /* renamed from: r */
        private X509TrustManager f30051r;

        /* renamed from: s */
        private List<C7888l> f30052s;

        /* renamed from: t */
        private List<? extends EnumC7641b0> f30053t;

        /* renamed from: u */
        private HostnameVerifier f30054u;

        /* renamed from: v */
        private C7670g f30055v;

        /* renamed from: w */
        private AbstractC7866c f30056w;

        /* renamed from: x */
        private int f30057x;

        /* renamed from: y */
        private int f30058y;

        /* renamed from: z */
        private int f30059z;

        public C7636a() {
            this.f30034a = new C7898q();
            this.f30035b = new C7685k();
            this.f30036c = new ArrayList();
            this.f30037d = new ArrayList();
            this.f30038e = C7687b.m1613e(AbstractC7902s.NONE);
            this.f30039f = true;
            AbstractC7638b abstractC7638b = AbstractC7638b.f30060a;
            this.f30040g = abstractC7638b;
            this.f30041h = true;
            this.f30042i = true;
            this.f30043j = AbstractC7894o.f31009a;
            this.f30045l = AbstractC7899r.f31019a;
            this.f30048o = abstractC7638b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            C7603l.m1981d(socketFactory, "SocketFactory.getDefault()");
            this.f30049p = socketFactory;
            C7637b c7637b = C7635a0.f29999c;
            this.f30052s = c7637b.m1818a();
            this.f30053t = c7637b.m1817b();
            this.f30054u = C7868d.f30879a;
            this.f30055v = C7670g.f30173a;
            this.f30058y = 10000;
            this.f30059z = 10000;
            this.f30030A = 10000;
            this.f30032C = IjkMediaMeta.AV_CH_SIDE_RIGHT;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C7636a(C7635a0 c7635a0) {
            this();
            C7603l.m1980e(c7635a0, "okHttpClient");
            this.f30034a = c7635a0.m1873o();
            this.f30035b = c7635a0.m1876k();
            C7517q.m2087t(this.f30036c, c7635a0.m1866v());
            C7517q.m2087t(this.f30037d, c7635a0.m1864x());
            this.f30038e = c7635a0.m1871q();
            this.f30039f = c7635a0.m1891G();
            this.f30040g = c7635a0.m1882e();
            this.f30041h = c7635a0.m1870r();
            this.f30042i = c7635a0.m1869s();
            this.f30043j = c7635a0.m1874m();
            this.f30044k = c7635a0.m1881f();
            this.f30045l = c7635a0.m1872p();
            this.f30046m = c7635a0.m1895C();
            this.f30047n = c7635a0.m1893E();
            this.f30048o = c7635a0.m1894D();
            this.f30049p = c7635a0.m1890H();
            this.f30050q = c7635a0.f30023t;
            this.f30051r = c7635a0.m1886L();
            this.f30052s = c7635a0.m1875l();
            this.f30053t = c7635a0.m1896B();
            this.f30054u = c7635a0.m1867u();
            this.f30055v = c7635a0.m1878i();
            this.f30056w = c7635a0.m1879h();
            this.f30057x = c7635a0.m1880g();
            this.f30058y = c7635a0.m1877j();
            this.f30059z = c7635a0.m1892F();
            this.f30030A = c7635a0.m1887K();
            this.f30031B = c7635a0.m1897A();
            this.f30032C = c7635a0.m1865w();
            this.f30033D = c7635a0.m1868t();
        }

        /* renamed from: A */
        public final int m1861A() {
            return this.f30031B;
        }

        /* renamed from: B */
        public final List<EnumC7641b0> m1860B() {
            return this.f30053t;
        }

        /* renamed from: C */
        public final Proxy m1859C() {
            return this.f30046m;
        }

        /* renamed from: D */
        public final AbstractC7638b m1858D() {
            return this.f30048o;
        }

        /* renamed from: E */
        public final ProxySelector m1857E() {
            return this.f30047n;
        }

        /* renamed from: F */
        public final int m1856F() {
            return this.f30059z;
        }

        /* renamed from: G */
        public final boolean m1855G() {
            return this.f30039f;
        }

        /* renamed from: H */
        public final C7737i m1854H() {
            return this.f30033D;
        }

        /* renamed from: I */
        public final SocketFactory m1853I() {
            return this.f30049p;
        }

        /* renamed from: J */
        public final SSLSocketFactory m1852J() {
            return this.f30050q;
        }

        /* renamed from: K */
        public final int m1851K() {
            return this.f30030A;
        }

        /* renamed from: L */
        public final X509TrustManager m1850L() {
            return this.f30051r;
        }

        /* renamed from: M */
        public final C7636a m1849M(List<? extends EnumC7641b0> list) {
            List m2071O;
            C7603l.m1980e(list, "protocols");
            m2071O = C7520t.m2071O(list);
            EnumC7641b0 enumC7641b0 = EnumC7641b0.H2_PRIOR_KNOWLEDGE;
            boolean z = false;
            if (!(m2071O.contains(enumC7641b0) || m2071O.contains(EnumC7641b0.HTTP_1_1))) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + m2071O).toString());
            }
            if (!m2071O.contains(enumC7641b0) || m2071O.size() <= 1) {
                z = true;
            }
            if (!z) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + m2071O).toString());
            } else if (!(!m2071O.contains(EnumC7641b0.HTTP_1_0))) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + m2071O).toString());
            } else if (!(!m2071O.contains(null))) {
                throw new IllegalArgumentException("protocols must not contain null".toString());
            } else {
                m2071O.remove(EnumC7641b0.SPDY_3);
                if (!C7603l.m1984a(m2071O, this.f30053t)) {
                    this.f30033D = null;
                }
                List<? extends EnumC7641b0> unmodifiableList = Collections.unmodifiableList(m2071O);
                C7603l.m1981d(unmodifiableList, "Collections.unmodifiableList(protocolsCopy)");
                this.f30053t = unmodifiableList;
                return this;
            }
        }

        /* renamed from: N */
        public final C7636a m1848N(Proxy proxy) {
            if (!C7603l.m1984a(proxy, this.f30046m)) {
                this.f30033D = null;
            }
            this.f30046m = proxy;
            return this;
        }

        /* renamed from: O */
        public final C7636a m1847O(long j, TimeUnit timeUnit) {
            C7603l.m1980e(timeUnit, "unit");
            this.f30059z = C7687b.m1610h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: P */
        public final C7636a m1846P(boolean z) {
            this.f30039f = z;
            return this;
        }

        /* renamed from: Q */
        public final C7636a m1845Q(long j, TimeUnit timeUnit) {
            C7603l.m1980e(timeUnit, "unit");
            this.f30030A = C7687b.m1610h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: a */
        public final C7636a m1844a(AbstractC7921x abstractC7921x) {
            C7603l.m1980e(abstractC7921x, "interceptor");
            this.f30036c.add(abstractC7921x);
            return this;
        }

        /* renamed from: b */
        public final C7636a m1843b(AbstractC7921x abstractC7921x) {
            C7603l.m1980e(abstractC7921x, "interceptor");
            this.f30037d.add(abstractC7921x);
            return this;
        }

        /* renamed from: c */
        public final C7635a0 m1842c() {
            return new C7635a0(this);
        }

        /* renamed from: d */
        public final C7636a m1841d(C7643c c7643c) {
            this.f30044k = c7643c;
            return this;
        }

        /* renamed from: e */
        public final C7636a m1840e(long j, TimeUnit timeUnit) {
            C7603l.m1980e(timeUnit, "unit");
            this.f30057x = C7687b.m1610h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: f */
        public final C7636a m1839f(long j, TimeUnit timeUnit) {
            C7603l.m1980e(timeUnit, "unit");
            this.f30058y = C7687b.m1610h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: g */
        public final C7636a m1838g(AbstractC7902s abstractC7902s) {
            C7603l.m1980e(abstractC7902s, "eventListener");
            this.f30038e = C7687b.m1613e(abstractC7902s);
            return this;
        }

        /* renamed from: h */
        public final C7636a m1837h(AbstractC7902s.AbstractC7905c abstractC7905c) {
            C7603l.m1980e(abstractC7905c, "eventListenerFactory");
            this.f30038e = abstractC7905c;
            return this;
        }

        /* renamed from: i */
        public final AbstractC7638b m1836i() {
            return this.f30040g;
        }

        /* renamed from: j */
        public final C7643c m1835j() {
            return this.f30044k;
        }

        /* renamed from: k */
        public final int m1834k() {
            return this.f30057x;
        }

        /* renamed from: l */
        public final AbstractC7866c m1833l() {
            return this.f30056w;
        }

        /* renamed from: m */
        public final C7670g m1832m() {
            return this.f30055v;
        }

        /* renamed from: n */
        public final int m1831n() {
            return this.f30058y;
        }

        /* renamed from: o */
        public final C7685k m1830o() {
            return this.f30035b;
        }

        /* renamed from: p */
        public final List<C7888l> m1829p() {
            return this.f30052s;
        }

        /* renamed from: q */
        public final AbstractC7894o m1828q() {
            return this.f30043j;
        }

        /* renamed from: r */
        public final C7898q m1827r() {
            return this.f30034a;
        }

        /* renamed from: s */
        public final AbstractC7899r m1826s() {
            return this.f30045l;
        }

        /* renamed from: t */
        public final AbstractC7902s.AbstractC7905c m1825t() {
            return this.f30038e;
        }

        /* renamed from: u */
        public final boolean m1824u() {
            return this.f30041h;
        }

        /* renamed from: v */
        public final boolean m1823v() {
            return this.f30042i;
        }

        /* renamed from: w */
        public final HostnameVerifier m1822w() {
            return this.f30054u;
        }

        /* renamed from: x */
        public final List<AbstractC7921x> m1821x() {
            return this.f30036c;
        }

        /* renamed from: y */
        public final long m1820y() {
            return this.f30032C;
        }

        /* renamed from: z */
        public final List<AbstractC7921x> m1819z() {
            return this.f30037d;
        }
    }

    /* renamed from: h.a0$b */
    /* loaded from: classes2.dex */
    public static final class C7637b {
        private C7637b() {
        }

        public /* synthetic */ C7637b(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final List<C7888l> m1818a() {
            return C7635a0.f29998b;
        }

        /* renamed from: b */
        public final List<EnumC7641b0> m1817b() {
            return C7635a0.f29997a;
        }
    }

    public C7635a0() {
        this(new C7636a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
        if (r0 != null) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7635a0(C7636a c7636a) {
        ProxySelector m1857E;
        AbstractC7866c m971a;
        C7670g m1679e;
        C7603l.m1980e(c7636a, "builder");
        this.f30007d = c7636a.m1827r();
        this.f30008e = c7636a.m1830o();
        this.f30009f = C7687b.m1625Q(c7636a.m1821x());
        this.f30010g = C7687b.m1625Q(c7636a.m1819z());
        this.f30011h = c7636a.m1825t();
        this.f30012i = c7636a.m1855G();
        this.f30013j = c7636a.m1836i();
        this.f30014k = c7636a.m1824u();
        this.f30015l = c7636a.m1823v();
        this.f30016m = c7636a.m1828q();
        this.f30017n = c7636a.m1835j();
        this.f30018o = c7636a.m1826s();
        this.f30019p = c7636a.m1859C();
        if (c7636a.m1859C() == null) {
            m1857E = c7636a.m1857E();
            m1857E = m1857E == null ? ProxySelector.getDefault() : m1857E;
        }
        m1857E = C7862a.f30874a;
        this.f30020q = m1857E;
        this.f30021r = c7636a.m1858D();
        this.f30022s = c7636a.m1853I();
        List<C7888l> m1829p = c7636a.m1829p();
        this.f30025v = m1829p;
        this.f30026w = c7636a.m1860B();
        this.f30027x = c7636a.m1822w();
        this.f30000A = c7636a.m1834k();
        this.f30001B = c7636a.m1831n();
        this.f30002C = c7636a.m1856F();
        this.f30003D = c7636a.m1851K();
        this.f30004G = c7636a.m1861A();
        this.f30005H = c7636a.m1820y();
        C7737i m1854H = c7636a.m1854H();
        this.f30006I = m1854H == null ? new C7737i() : m1854H;
        boolean z = true;
        if (!(m1829p instanceof Collection) || !m1829p.isEmpty()) {
            Iterator<T> it = m1829p.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((C7888l) it.next()).m905f()) {
                        z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z) {
            this.f30023t = null;
            this.f30029z = null;
            this.f30024u = null;
            m1679e = C7670g.f30173a;
        } else {
            if (c7636a.m1852J() != null) {
                this.f30023t = c7636a.m1852J();
                m971a = c7636a.m1833l();
                C7603l.m1982c(m971a);
                this.f30029z = m971a;
                X509TrustManager m1850L = c7636a.m1850L();
                C7603l.m1982c(m1850L);
                this.f30024u = m1850L;
            } else {
                C7837h.C7838a c7838a = C7837h.f30844c;
                X509TrustManager mo1015p = c7838a.m1008g().mo1015p();
                this.f30024u = mo1015p;
                C7837h m1008g = c7838a.m1008g();
                C7603l.m1982c(mo1015p);
                this.f30023t = m1008g.mo1016o(mo1015p);
                AbstractC7866c.C7867a c7867a = AbstractC7866c.f30878a;
                C7603l.m1982c(mo1015p);
                m971a = c7867a.m971a(mo1015p);
                this.f30029z = m971a;
            }
            C7670g m1832m = c7636a.m1832m();
            C7603l.m1982c(m971a);
            m1679e = m1832m.m1679e(m971a);
        }
        this.f30028y = m1679e;
        m1888J();
    }

    /* renamed from: J */
    private final void m1888J() {
        boolean z;
        List<AbstractC7921x> list = this.f30009f;
        Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        boolean z2 = true;
        if (!(!list.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + this.f30009f).toString());
        }
        List<AbstractC7921x> list2 = this.f30010g;
        Objects.requireNonNull(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!list2.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + this.f30010g).toString());
        }
        List<C7888l> list3 = this.f30025v;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (C7888l c7888l : list3) {
                if (c7888l.m905f()) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        if (!z) {
            if (this.f30023t == null) {
                throw new IllegalStateException("sslSocketFactory == null".toString());
            }
            if (this.f30029z == null) {
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.f30024u == null) {
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
            return;
        }
        if (!(this.f30023t == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f30029z == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.f30024u != null) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!C7603l.m1984a(this.f30028y, C7670g.f30173a)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* renamed from: A */
    public final int m1897A() {
        return this.f30004G;
    }

    /* renamed from: B */
    public final List<EnumC7641b0> m1896B() {
        return this.f30026w;
    }

    /* renamed from: C */
    public final Proxy m1895C() {
        return this.f30019p;
    }

    /* renamed from: D */
    public final AbstractC7638b m1894D() {
        return this.f30021r;
    }

    /* renamed from: E */
    public final ProxySelector m1893E() {
        return this.f30020q;
    }

    /* renamed from: F */
    public final int m1892F() {
        return this.f30002C;
    }

    /* renamed from: G */
    public final boolean m1891G() {
        return this.f30012i;
    }

    /* renamed from: H */
    public final SocketFactory m1890H() {
        return this.f30022s;
    }

    /* renamed from: I */
    public final SSLSocketFactory m1889I() {
        SSLSocketFactory sSLSocketFactory = this.f30023t;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* renamed from: K */
    public final int m1887K() {
        return this.f30003D;
    }

    /* renamed from: L */
    public final X509TrustManager m1886L() {
        return this.f30024u;
    }

    @Override // p451h.AbstractC7661e.AbstractC7662a
    /* renamed from: a */
    public AbstractC7661e mo1733a(C7651c0 c7651c0) {
        C7603l.m1980e(c7651c0, "request");
        return new C7724e(this, c7651c0, false);
    }

    public Object clone() {
        return super.clone();
    }

    /* renamed from: e */
    public final AbstractC7638b m1882e() {
        return this.f30013j;
    }

    /* renamed from: f */
    public final C7643c m1881f() {
        return this.f30017n;
    }

    /* renamed from: g */
    public final int m1880g() {
        return this.f30000A;
    }

    /* renamed from: h */
    public final AbstractC7866c m1879h() {
        return this.f30029z;
    }

    /* renamed from: i */
    public final C7670g m1878i() {
        return this.f30028y;
    }

    /* renamed from: j */
    public final int m1877j() {
        return this.f30001B;
    }

    /* renamed from: k */
    public final C7685k m1876k() {
        return this.f30008e;
    }

    /* renamed from: l */
    public final List<C7888l> m1875l() {
        return this.f30025v;
    }

    /* renamed from: m */
    public final AbstractC7894o m1874m() {
        return this.f30016m;
    }

    /* renamed from: o */
    public final C7898q m1873o() {
        return this.f30007d;
    }

    /* renamed from: p */
    public final AbstractC7899r m1872p() {
        return this.f30018o;
    }

    /* renamed from: q */
    public final AbstractC7902s.AbstractC7905c m1871q() {
        return this.f30011h;
    }

    /* renamed from: r */
    public final boolean m1870r() {
        return this.f30014k;
    }

    /* renamed from: s */
    public final boolean m1869s() {
        return this.f30015l;
    }

    /* renamed from: t */
    public final C7737i m1868t() {
        return this.f30006I;
    }

    /* renamed from: u */
    public final HostnameVerifier m1867u() {
        return this.f30027x;
    }

    /* renamed from: v */
    public final List<AbstractC7921x> m1866v() {
        return this.f30009f;
    }

    /* renamed from: w */
    public final long m1865w() {
        return this.f30005H;
    }

    /* renamed from: x */
    public final List<AbstractC7921x> m1864x() {
        return this.f30010g;
    }

    /* renamed from: y */
    public C7636a m1863y() {
        return new C7636a(this);
    }

    /* renamed from: z */
    public AbstractC7682i0 m1862z(C7651c0 c7651c0, AbstractC7684j0 abstractC7684j0) {
        C7603l.m1980e(c7651c0, "request");
        C7603l.m1980e(abstractC7684j0, "listener");
        C7873d c7873d = new C7873d(C7713e.f30422a, c7651c0, abstractC7684j0, new Random(), this.f30004G, null, this.f30005H);
        c7873d.m950n(this);
        return c7873d;
    }
}
