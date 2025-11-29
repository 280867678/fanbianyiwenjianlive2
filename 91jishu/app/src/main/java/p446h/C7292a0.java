package p446h;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import p421f.p425s.C7175q;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7318e;
import p446h.AbstractC7538s;
import p446h.p447i0.C7340b;
import p446h.p447i0.p451f.C7377e;
import p446h.p447i0.p451f.C7389i;
import p446h.p447i0.p456k.C7489h;
import p446h.p447i0.p458l.C7514a;
import p446h.p447i0.p459m.AbstractC7518c;
import p446h.p447i0.p459m.C7520d;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.a0 */
/* loaded from: classes2.dex */
public class C7292a0 implements Cloneable, AbstractC7318e.AbstractC7319a {

    /* renamed from: A */
    private final int f29241A;

    /* renamed from: B */
    private final int f29242B;

    /* renamed from: C */
    private final int f29243C;

    /* renamed from: D */
    private final int f29244D;

    /* renamed from: G */
    private final int f29245G;

    /* renamed from: H */
    private final long f29246H;

    /* renamed from: I */
    private final C7389i f29247I;

    /* renamed from: d */
    private final C7534q f29248d;

    /* renamed from: e */
    private final C7523k f29249e;

    /* renamed from: f */
    private final List<AbstractC7557x> f29250f;

    /* renamed from: g */
    private final List<AbstractC7557x> f29251g;

    /* renamed from: h */
    private final AbstractC7538s.AbstractC7541c f29252h;

    /* renamed from: i */
    private final boolean f29253i;

    /* renamed from: j */
    private final AbstractC7295b f29254j;

    /* renamed from: k */
    private final boolean f29255k;

    /* renamed from: l */
    private final boolean f29256l;

    /* renamed from: m */
    private final AbstractC7530o f29257m;

    /* renamed from: n */
    private final C7300c f29258n;

    /* renamed from: o */
    private final AbstractC7535r f29259o;

    /* renamed from: p */
    private final Proxy f29260p;

    /* renamed from: q */
    private final ProxySelector f29261q;

    /* renamed from: r */
    private final AbstractC7295b f29262r;

    /* renamed from: s */
    private final SocketFactory f29263s;

    /* renamed from: t */
    private final SSLSocketFactory f29264t;

    /* renamed from: u */
    private final X509TrustManager f29265u;

    /* renamed from: v */
    private final List<C7524l> f29266v;

    /* renamed from: w */
    private final List<EnumC7298b0> f29267w;

    /* renamed from: x */
    private final HostnameVerifier f29268x;

    /* renamed from: y */
    private final C7327g f29269y;

    /* renamed from: z */
    private final AbstractC7518c f29270z;

    /* renamed from: c */
    public static final C7294b f29240c = new C7294b(null);

    /* renamed from: a */
    private static final List<EnumC7298b0> f29238a = C7340b.m1496t(EnumC7298b0.HTTP_2, EnumC7298b0.HTTP_1_1);

    /* renamed from: b */
    private static final List<C7524l> f29239b = C7340b.m1496t(C7524l.f30121d, C7524l.f30123f);

    /* renamed from: h.a0$a */
    /* loaded from: classes2.dex */
    public static final class C7293a {

        /* renamed from: A */
        private int f29271A;

        /* renamed from: B */
        private int f29272B;

        /* renamed from: C */
        private long f29273C;

        /* renamed from: D */
        private C7389i f29274D;

        /* renamed from: a */
        private C7534q f29275a;

        /* renamed from: b */
        private C7523k f29276b;

        /* renamed from: c */
        private final List<AbstractC7557x> f29277c;

        /* renamed from: d */
        private final List<AbstractC7557x> f29278d;

        /* renamed from: e */
        private AbstractC7538s.AbstractC7541c f29279e;

        /* renamed from: f */
        private boolean f29280f;

        /* renamed from: g */
        private AbstractC7295b f29281g;

        /* renamed from: h */
        private boolean f29282h;

        /* renamed from: i */
        private boolean f29283i;

        /* renamed from: j */
        private AbstractC7530o f29284j;

        /* renamed from: k */
        private C7300c f29285k;

        /* renamed from: l */
        private AbstractC7535r f29286l;

        /* renamed from: m */
        private Proxy f29287m;

        /* renamed from: n */
        private ProxySelector f29288n;

        /* renamed from: o */
        private AbstractC7295b f29289o;

        /* renamed from: p */
        private SocketFactory f29290p;

        /* renamed from: q */
        private SSLSocketFactory f29291q;

        /* renamed from: r */
        private X509TrustManager f29292r;

        /* renamed from: s */
        private List<C7524l> f29293s;

        /* renamed from: t */
        private List<? extends EnumC7298b0> f29294t;

        /* renamed from: u */
        private HostnameVerifier f29295u;

        /* renamed from: v */
        private C7327g f29296v;

        /* renamed from: w */
        private AbstractC7518c f29297w;

        /* renamed from: x */
        private int f29298x;

        /* renamed from: y */
        private int f29299y;

        /* renamed from: z */
        private int f29300z;

        public C7293a() {
            this.f29275a = new C7534q();
            this.f29276b = new C7523k();
            this.f29277c = new ArrayList();
            this.f29278d = new ArrayList();
            this.f29279e = C7340b.m1511e(AbstractC7538s.NONE);
            this.f29280f = true;
            AbstractC7295b abstractC7295b = AbstractC7295b.f29301a;
            this.f29281g = abstractC7295b;
            this.f29282h = true;
            this.f29283i = true;
            this.f29284j = AbstractC7530o.f30147a;
            this.f29286l = AbstractC7535r.f30157a;
            this.f29289o = abstractC7295b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            C7261l.m1864d(socketFactory, "SocketFactory.getDefault()");
            this.f29290p = socketFactory;
            C7294b c7294b = C7292a0.f29240c;
            this.f29293s = c7294b.m1704a();
            this.f29294t = c7294b.m1703b();
            this.f29295u = C7520d.f30116a;
            this.f29296v = C7327g.f29414a;
            this.f29299y = 10000;
            this.f29300z = 10000;
            this.f29271A = 10000;
            this.f29273C = IjkMediaMeta.AV_CH_SIDE_RIGHT;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C7293a(C7292a0 c7292a0) {
            this();
            C7261l.m1863e(c7292a0, "okHttpClient");
            this.f29275a = c7292a0.m1757o();
            this.f29276b = c7292a0.m1760k();
            C7175q.m1969r(this.f29277c, c7292a0.m1750v());
            C7175q.m1969r(this.f29278d, c7292a0.m1748x());
            this.f29279e = c7292a0.m1755q();
            this.f29280f = c7292a0.m1775F();
            this.f29281g = c7292a0.m1766e();
            this.f29282h = c7292a0.m1754r();
            this.f29283i = c7292a0.m1753s();
            this.f29284j = c7292a0.m1758n();
            this.f29285k = c7292a0.m1765f();
            this.f29286l = c7292a0.m1756p();
            this.f29287m = c7292a0.m1779B();
            this.f29288n = c7292a0.m1777D();
            this.f29289o = c7292a0.m1778C();
            this.f29290p = c7292a0.m1774G();
            this.f29291q = c7292a0.f29264t;
            this.f29292r = c7292a0.m1770K();
            this.f29293s = c7292a0.m1759m();
            this.f29294t = c7292a0.m1780A();
            this.f29295u = c7292a0.m1751u();
            this.f29296v = c7292a0.m1762i();
            this.f29297w = c7292a0.m1763h();
            this.f29298x = c7292a0.m1764g();
            this.f29299y = c7292a0.m1761j();
            this.f29300z = c7292a0.m1776E();
            this.f29271A = c7292a0.m1771J();
            this.f29272B = c7292a0.m1746z();
            this.f29273C = c7292a0.m1749w();
            this.f29274D = c7292a0.m1752t();
        }

        /* renamed from: A */
        public final List<EnumC7298b0> m1745A() {
            return this.f29294t;
        }

        /* renamed from: B */
        public final Proxy m1744B() {
            return this.f29287m;
        }

        /* renamed from: C */
        public final AbstractC7295b m1743C() {
            return this.f29289o;
        }

        /* renamed from: D */
        public final ProxySelector m1742D() {
            return this.f29288n;
        }

        /* renamed from: E */
        public final int m1741E() {
            return this.f29300z;
        }

        /* renamed from: F */
        public final boolean m1740F() {
            return this.f29280f;
        }

        /* renamed from: G */
        public final C7389i m1739G() {
            return this.f29274D;
        }

        /* renamed from: H */
        public final SocketFactory m1738H() {
            return this.f29290p;
        }

        /* renamed from: I */
        public final SSLSocketFactory m1737I() {
            return this.f29291q;
        }

        /* renamed from: J */
        public final int m1736J() {
            return this.f29271A;
        }

        /* renamed from: K */
        public final X509TrustManager m1735K() {
            return this.f29292r;
        }

        /* renamed from: L */
        public final C7293a m1734L(Proxy proxy) {
            if (!C7261l.m1867a(proxy, this.f29287m)) {
                this.f29274D = null;
            }
            this.f29287m = proxy;
            return this;
        }

        /* renamed from: M */
        public final C7293a m1733M(long j, TimeUnit timeUnit) {
            C7261l.m1863e(timeUnit, "unit");
            this.f29300z = C7340b.m1508h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: N */
        public final C7293a m1732N(boolean z) {
            this.f29280f = z;
            return this;
        }

        /* renamed from: O */
        public final C7293a m1731O(long j, TimeUnit timeUnit) {
            C7261l.m1863e(timeUnit, "unit");
            this.f29271A = C7340b.m1508h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: a */
        public final C7293a m1730a(AbstractC7557x abstractC7557x) {
            C7261l.m1863e(abstractC7557x, "interceptor");
            this.f29277c.add(abstractC7557x);
            return this;
        }

        /* renamed from: b */
        public final C7293a m1729b(AbstractC7557x abstractC7557x) {
            C7261l.m1863e(abstractC7557x, "interceptor");
            this.f29278d.add(abstractC7557x);
            return this;
        }

        /* renamed from: c */
        public final C7292a0 m1728c() {
            return new C7292a0(this);
        }

        /* renamed from: d */
        public final C7293a m1727d(C7300c c7300c) {
            this.f29285k = c7300c;
            return this;
        }

        /* renamed from: e */
        public final C7293a m1726e(long j, TimeUnit timeUnit) {
            C7261l.m1863e(timeUnit, "unit");
            this.f29298x = C7340b.m1508h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: f */
        public final C7293a m1725f(long j, TimeUnit timeUnit) {
            C7261l.m1863e(timeUnit, "unit");
            this.f29299y = C7340b.m1508h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: g */
        public final C7293a m1724g(AbstractC7538s.AbstractC7541c abstractC7541c) {
            C7261l.m1863e(abstractC7541c, "eventListenerFactory");
            this.f29279e = abstractC7541c;
            return this;
        }

        /* renamed from: h */
        public final AbstractC7295b m1723h() {
            return this.f29281g;
        }

        /* renamed from: i */
        public final C7300c m1722i() {
            return this.f29285k;
        }

        /* renamed from: j */
        public final int m1721j() {
            return this.f29298x;
        }

        /* renamed from: k */
        public final AbstractC7518c m1720k() {
            return this.f29297w;
        }

        /* renamed from: l */
        public final C7327g m1719l() {
            return this.f29296v;
        }

        /* renamed from: m */
        public final int m1718m() {
            return this.f29299y;
        }

        /* renamed from: n */
        public final C7523k m1717n() {
            return this.f29276b;
        }

        /* renamed from: o */
        public final List<C7524l> m1716o() {
            return this.f29293s;
        }

        /* renamed from: p */
        public final AbstractC7530o m1715p() {
            return this.f29284j;
        }

        /* renamed from: q */
        public final C7534q m1714q() {
            return this.f29275a;
        }

        /* renamed from: r */
        public final AbstractC7535r m1713r() {
            return this.f29286l;
        }

        /* renamed from: s */
        public final AbstractC7538s.AbstractC7541c m1712s() {
            return this.f29279e;
        }

        /* renamed from: t */
        public final boolean m1711t() {
            return this.f29282h;
        }

        /* renamed from: u */
        public final boolean m1710u() {
            return this.f29283i;
        }

        /* renamed from: v */
        public final HostnameVerifier m1709v() {
            return this.f29295u;
        }

        /* renamed from: w */
        public final List<AbstractC7557x> m1708w() {
            return this.f29277c;
        }

        /* renamed from: x */
        public final long m1707x() {
            return this.f29273C;
        }

        /* renamed from: y */
        public final List<AbstractC7557x> m1706y() {
            return this.f29278d;
        }

        /* renamed from: z */
        public final int m1705z() {
            return this.f29272B;
        }
    }

    /* renamed from: h.a0$b */
    /* loaded from: classes2.dex */
    public static final class C7294b {
        private C7294b() {
        }

        public /* synthetic */ C7294b(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final List<C7524l> m1704a() {
            return C7292a0.f29239b;
        }

        /* renamed from: b */
        public final List<EnumC7298b0> m1703b() {
            return C7292a0.f29238a;
        }
    }

    public C7292a0() {
        this(new C7293a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
        if (r0 != null) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7292a0(C7293a c7293a) {
        ProxySelector m1742D;
        AbstractC7518c m871a;
        C7327g m1568e;
        C7261l.m1863e(c7293a, "builder");
        this.f29248d = c7293a.m1714q();
        this.f29249e = c7293a.m1717n();
        this.f29250f = C7340b.m1523O(c7293a.m1708w());
        this.f29251g = C7340b.m1523O(c7293a.m1706y());
        this.f29252h = c7293a.m1712s();
        this.f29253i = c7293a.m1740F();
        this.f29254j = c7293a.m1723h();
        this.f29255k = c7293a.m1711t();
        this.f29256l = c7293a.m1710u();
        this.f29257m = c7293a.m1715p();
        this.f29258n = c7293a.m1722i();
        this.f29259o = c7293a.m1713r();
        this.f29260p = c7293a.m1744B();
        if (c7293a.m1744B() == null) {
            m1742D = c7293a.m1742D();
            m1742D = m1742D == null ? ProxySelector.getDefault() : m1742D;
        }
        m1742D = C7514a.f30111a;
        this.f29261q = m1742D;
        this.f29262r = c7293a.m1743C();
        this.f29263s = c7293a.m1738H();
        List<C7524l> m1716o = c7293a.m1716o();
        this.f29266v = m1716o;
        this.f29267w = c7293a.m1745A();
        this.f29268x = c7293a.m1709v();
        this.f29241A = c7293a.m1721j();
        this.f29242B = c7293a.m1718m();
        this.f29243C = c7293a.m1741E();
        this.f29244D = c7293a.m1736J();
        this.f29245G = c7293a.m1705z();
        this.f29246H = c7293a.m1707x();
        C7389i m1739G = c7293a.m1739G();
        this.f29247I = m1739G == null ? new C7389i() : m1739G;
        boolean z = true;
        if (!(m1716o instanceof Collection) || !m1716o.isEmpty()) {
            Iterator<T> it = m1716o.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((C7524l) it.next()).m857f()) {
                        z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z) {
            this.f29264t = null;
            this.f29270z = null;
            this.f29265u = null;
            m1568e = C7327g.f29414a;
        } else {
            if (c7293a.m1737I() != null) {
                this.f29264t = c7293a.m1737I();
                m871a = c7293a.m1720k();
                C7261l.m1865c(m871a);
                this.f29270z = m871a;
                X509TrustManager m1735K = c7293a.m1735K();
                C7261l.m1865c(m1735K);
                this.f29265u = m1735K;
            } else {
                C7489h.C7490a c7490a = C7489h.f30081c;
                X509TrustManager mo915p = c7490a.m908g().mo915p();
                this.f29265u = mo915p;
                C7489h m908g = c7490a.m908g();
                C7261l.m1865c(mo915p);
                this.f29264t = m908g.mo916o(mo915p);
                AbstractC7518c.C7519a c7519a = AbstractC7518c.f30115a;
                C7261l.m1865c(mo915p);
                m871a = c7519a.m871a(mo915p);
                this.f29270z = m871a;
            }
            C7327g m1719l = c7293a.m1719l();
            C7261l.m1865c(m871a);
            m1568e = m1719l.m1568e(m871a);
        }
        this.f29269y = m1568e;
        m1772I();
    }

    /* renamed from: I */
    private final void m1772I() {
        boolean z;
        List<AbstractC7557x> list = this.f29250f;
        Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        boolean z2 = true;
        if (!(!list.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + this.f29250f).toString());
        }
        List<AbstractC7557x> list2 = this.f29251g;
        Objects.requireNonNull(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!list2.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + this.f29251g).toString());
        }
        List<C7524l> list3 = this.f29266v;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (C7524l c7524l : list3) {
                if (c7524l.m857f()) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        if (!z) {
            if (this.f29264t == null) {
                throw new IllegalStateException("sslSocketFactory == null".toString());
            }
            if (this.f29270z == null) {
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.f29265u == null) {
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
            return;
        }
        if (!(this.f29264t == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f29270z == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.f29265u != null) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!C7261l.m1867a(this.f29269y, C7327g.f29414a)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* renamed from: A */
    public final List<EnumC7298b0> m1780A() {
        return this.f29267w;
    }

    /* renamed from: B */
    public final Proxy m1779B() {
        return this.f29260p;
    }

    /* renamed from: C */
    public final AbstractC7295b m1778C() {
        return this.f29262r;
    }

    /* renamed from: D */
    public final ProxySelector m1777D() {
        return this.f29261q;
    }

    /* renamed from: E */
    public final int m1776E() {
        return this.f29243C;
    }

    /* renamed from: F */
    public final boolean m1775F() {
        return this.f29253i;
    }

    /* renamed from: G */
    public final SocketFactory m1774G() {
        return this.f29263s;
    }

    /* renamed from: H */
    public final SSLSocketFactory m1773H() {
        SSLSocketFactory sSLSocketFactory = this.f29264t;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* renamed from: J */
    public final int m1771J() {
        return this.f29244D;
    }

    /* renamed from: K */
    public final X509TrustManager m1770K() {
        return this.f29265u;
    }

    @Override // p446h.AbstractC7318e.AbstractC7319a
    /* renamed from: a */
    public AbstractC7318e mo1622a(C7308c0 c7308c0) {
        C7261l.m1863e(c7308c0, "request");
        return new C7377e(this, c7308c0, false);
    }

    public Object clone() {
        return super.clone();
    }

    /* renamed from: e */
    public final AbstractC7295b m1766e() {
        return this.f29254j;
    }

    /* renamed from: f */
    public final C7300c m1765f() {
        return this.f29258n;
    }

    /* renamed from: g */
    public final int m1764g() {
        return this.f29241A;
    }

    /* renamed from: h */
    public final AbstractC7518c m1763h() {
        return this.f29270z;
    }

    /* renamed from: i */
    public final C7327g m1762i() {
        return this.f29269y;
    }

    /* renamed from: j */
    public final int m1761j() {
        return this.f29242B;
    }

    /* renamed from: k */
    public final C7523k m1760k() {
        return this.f29249e;
    }

    /* renamed from: m */
    public final List<C7524l> m1759m() {
        return this.f29266v;
    }

    /* renamed from: n */
    public final AbstractC7530o m1758n() {
        return this.f29257m;
    }

    /* renamed from: o */
    public final C7534q m1757o() {
        return this.f29248d;
    }

    /* renamed from: p */
    public final AbstractC7535r m1756p() {
        return this.f29259o;
    }

    /* renamed from: q */
    public final AbstractC7538s.AbstractC7541c m1755q() {
        return this.f29252h;
    }

    /* renamed from: r */
    public final boolean m1754r() {
        return this.f29255k;
    }

    /* renamed from: s */
    public final boolean m1753s() {
        return this.f29256l;
    }

    /* renamed from: t */
    public final C7389i m1752t() {
        return this.f29247I;
    }

    /* renamed from: u */
    public final HostnameVerifier m1751u() {
        return this.f29268x;
    }

    /* renamed from: v */
    public final List<AbstractC7557x> m1750v() {
        return this.f29250f;
    }

    /* renamed from: w */
    public final long m1749w() {
        return this.f29246H;
    }

    /* renamed from: x */
    public final List<AbstractC7557x> m1748x() {
        return this.f29251g;
    }

    /* renamed from: y */
    public C7293a m1747y() {
        return new C7293a(this);
    }

    /* renamed from: z */
    public final int m1746z() {
        return this.f29245G;
    }
}
