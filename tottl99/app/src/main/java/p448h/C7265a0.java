package p448h;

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
import p423f.p427s.C7148q;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7291e;
import p448h.AbstractC7511s;
import p448h.p449i0.C7313b;
import p448h.p449i0.p453f.C7350e;
import p448h.p449i0.p453f.C7362i;
import p448h.p449i0.p458k.C7462h;
import p448h.p449i0.p460l.C7487a;
import p448h.p449i0.p461m.AbstractC7491c;
import p448h.p449i0.p461m.C7493d;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.a0 */
/* loaded from: classes2.dex */
public class C7265a0 implements Cloneable, AbstractC7291e.AbstractC7292a {

    /* renamed from: A */
    private final int f26392A;

    /* renamed from: B */
    private final int f26393B;

    /* renamed from: C */
    private final int f26394C;

    /* renamed from: D */
    private final int f26395D;

    /* renamed from: G */
    private final int f26396G;

    /* renamed from: H */
    private final long f26397H;

    /* renamed from: I */
    private final C7362i f26398I;

    /* renamed from: d */
    private final C7507q f26399d;

    /* renamed from: e */
    private final C7496k f26400e;

    /* renamed from: f */
    private final List<AbstractC7530x> f26401f;

    /* renamed from: g */
    private final List<AbstractC7530x> f26402g;

    /* renamed from: h */
    private final AbstractC7511s.AbstractC7514c f26403h;

    /* renamed from: i */
    private final boolean f26404i;

    /* renamed from: j */
    private final AbstractC7268b f26405j;

    /* renamed from: k */
    private final boolean f26406k;

    /* renamed from: l */
    private final boolean f26407l;

    /* renamed from: m */
    private final AbstractC7503o f26408m;

    /* renamed from: n */
    private final C7273c f26409n;

    /* renamed from: o */
    private final AbstractC7508r f26410o;

    /* renamed from: p */
    private final Proxy f26411p;

    /* renamed from: q */
    private final ProxySelector f26412q;

    /* renamed from: r */
    private final AbstractC7268b f26413r;

    /* renamed from: s */
    private final SocketFactory f26414s;

    /* renamed from: t */
    private final SSLSocketFactory f26415t;

    /* renamed from: u */
    private final X509TrustManager f26416u;

    /* renamed from: v */
    private final List<C7497l> f26417v;

    /* renamed from: w */
    private final List<EnumC7271b0> f26418w;

    /* renamed from: x */
    private final HostnameVerifier f26419x;

    /* renamed from: y */
    private final C7300g f26420y;

    /* renamed from: z */
    private final AbstractC7491c f26421z;

    /* renamed from: c */
    public static final C7267b f26391c = new C7267b(null);

    /* renamed from: a */
    private static final List<EnumC7271b0> f26389a = C7313b.m31018t(EnumC7271b0.HTTP_2, EnumC7271b0.HTTP_1_1);

    /* renamed from: b */
    private static final List<C7497l> f26390b = C7313b.m31018t(C7497l.f27272d, C7497l.f27274f);

    /* renamed from: h.a0$a */
    /* loaded from: classes2.dex */
    public static final class C7266a {

        /* renamed from: A */
        private int f26422A;

        /* renamed from: B */
        private int f26423B;

        /* renamed from: C */
        private long f26424C;

        /* renamed from: D */
        private C7362i f26425D;

        /* renamed from: a */
        private C7507q f26426a;

        /* renamed from: b */
        private C7496k f26427b;

        /* renamed from: c */
        private final List<AbstractC7530x> f26428c;

        /* renamed from: d */
        private final List<AbstractC7530x> f26429d;

        /* renamed from: e */
        private AbstractC7511s.AbstractC7514c f26430e;

        /* renamed from: f */
        private boolean f26431f;

        /* renamed from: g */
        private AbstractC7268b f26432g;

        /* renamed from: h */
        private boolean f26433h;

        /* renamed from: i */
        private boolean f26434i;

        /* renamed from: j */
        private AbstractC7503o f26435j;

        /* renamed from: k */
        private C7273c f26436k;

        /* renamed from: l */
        private AbstractC7508r f26437l;

        /* renamed from: m */
        private Proxy f26438m;

        /* renamed from: n */
        private ProxySelector f26439n;

        /* renamed from: o */
        private AbstractC7268b f26440o;

        /* renamed from: p */
        private SocketFactory f26441p;

        /* renamed from: q */
        private SSLSocketFactory f26442q;

        /* renamed from: r */
        private X509TrustManager f26443r;

        /* renamed from: s */
        private List<C7497l> f26444s;

        /* renamed from: t */
        private List<? extends EnumC7271b0> f26445t;

        /* renamed from: u */
        private HostnameVerifier f26446u;

        /* renamed from: v */
        private C7300g f26447v;

        /* renamed from: w */
        private AbstractC7491c f26448w;

        /* renamed from: x */
        private int f26449x;

        /* renamed from: y */
        private int f26450y;

        /* renamed from: z */
        private int f26451z;

        public C7266a() {
            this.f26426a = new C7507q();
            this.f26427b = new C7496k();
            this.f26428c = new ArrayList();
            this.f26429d = new ArrayList();
            this.f26430e = C7313b.m31003e(AbstractC7511s.NONE);
            this.f26431f = true;
            AbstractC7268b abstractC7268b = AbstractC7268b.f26452a;
            this.f26432g = abstractC7268b;
            this.f26433h = true;
            this.f26434i = true;
            this.f26435j = AbstractC7503o.f27298a;
            this.f26437l = AbstractC7508r.f27308a;
            this.f26440o = abstractC7268b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            C7234l.m30616d(socketFactory, "SocketFactory.getDefault()");
            this.f26441p = socketFactory;
            C7267b c7267b = C7265a0.f26391c;
            this.f26444s = c7267b.mo25151a();
            this.f26445t = c7267b.mo25152b();
            this.f26446u = C7493d.f27267a;
            this.f26447v = C7300g.f26565a;
            this.f26450y = 10000;
            this.f26451z = 10000;
            this.f26422A = 10000;
            this.f26424C = IjkMediaMeta.AV_CH_SIDE_RIGHT;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C7266a(C7265a0 c7265a0) {
            this();
            C7234l.m30617e(c7265a0, "okHttpClient");
            this.f26426a = c7265a0.mo25098o();
            this.f26427b = c7265a0.mo25095k();
            C7148q.m30497r(this.f26428c, c7265a0.mo25105v());
            C7148q.m30497r(this.f26429d, c7265a0.mo25107x());
            this.f26430e = c7265a0.mo25100q();
            this.f26431f = c7265a0.mo25082F();
            this.f26432g = c7265a0.mo25089e();
            this.f26433h = c7265a0.mo25101r();
            this.f26434i = c7265a0.mo25102s();
            this.f26435j = c7265a0.mo25097n();
            this.f26436k = c7265a0.mo25090f();
            this.f26437l = c7265a0.mo25099p();
            this.f26438m = c7265a0.mo25078B();
            this.f26439n = c7265a0.mo25080D();
            this.f26440o = c7265a0.mo25079C();
            this.f26441p = c7265a0.mo25083G();
            this.f26442q = c7265a0.f26415t;
            this.f26443r = c7265a0.mo25086K();
            this.f26444s = c7265a0.mo25096m();
            this.f26445t = c7265a0.mo25077A();
            this.f26446u = c7265a0.mo25104u();
            this.f26447v = c7265a0.mo25093i();
            this.f26448w = c7265a0.mo25092h();
            this.f26449x = c7265a0.mo25091g();
            this.f26450y = c7265a0.mo25094j();
            this.f26451z = c7265a0.mo25081E();
            this.f26422A = c7265a0.mo25085J();
            this.f26423B = c7265a0.mo25109z();
            this.f26424C = c7265a0.mo25106w();
            this.f26425D = c7265a0.mo25103t();
        }

        /* renamed from: A */
        public final List<EnumC7271b0> mo25110A() {
            return this.f26445t;
        }

        /* renamed from: B */
        public final Proxy mo25111B() {
            return this.f26438m;
        }

        /* renamed from: C */
        public final AbstractC7268b mo25112C() {
            return this.f26440o;
        }

        /* renamed from: D */
        public final ProxySelector mo25113D() {
            return this.f26439n;
        }

        /* renamed from: E */
        public final int mo25114E() {
            return this.f26451z;
        }

        /* renamed from: F */
        public final boolean mo25115F() {
            return this.f26431f;
        }

        /* renamed from: G */
        public final C7362i mo25116G() {
            return this.f26425D;
        }

        /* renamed from: H */
        public final SocketFactory mo25117H() {
            return this.f26441p;
        }

        /* renamed from: I */
        public final SSLSocketFactory mo25118I() {
            return this.f26442q;
        }

        /* renamed from: J */
        public final int mo25119J() {
            return this.f26422A;
        }

        /* renamed from: K */
        public final X509TrustManager mo25120K() {
            return this.f26443r;
        }

        /* renamed from: L */
        public final C7266a mo25121L(Proxy proxy) {
            if (!C7234l.m30613a(proxy, this.f26438m)) {
                this.f26425D = null;
            }
            this.f26438m = proxy;
            return this;
        }

        /* renamed from: M */
        public final C7266a mo25122M(long j, TimeUnit timeUnit) {
            C7234l.m30617e(timeUnit, "unit");
            this.f26451z = C7313b.m31006h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: N */
        public final C7266a mo25123N(boolean z) {
            this.f26431f = z;
            return this;
        }

        /* renamed from: O */
        public final C7266a mo25124O(long j, TimeUnit timeUnit) {
            C7234l.m30617e(timeUnit, "unit");
            this.f26422A = C7313b.m31006h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: a */
        public final C7266a mo25125a(AbstractC7530x abstractC7530x) {
            C7234l.m30617e(abstractC7530x, "interceptor");
            this.f26428c.add(abstractC7530x);
            return this;
        }

        /* renamed from: b */
        public final C7266a mo25126b(AbstractC7530x abstractC7530x) {
            C7234l.m30617e(abstractC7530x, "interceptor");
            this.f26429d.add(abstractC7530x);
            return this;
        }

        /* renamed from: c */
        public final C7265a0 mo25127c() {
            return new C7265a0(this);
        }

        /* renamed from: d */
        public final C7266a mo25128d(C7273c c7273c) {
            this.f26436k = c7273c;
            return this;
        }

        /* renamed from: e */
        public final C7266a mo25129e(long j, TimeUnit timeUnit) {
            C7234l.m30617e(timeUnit, "unit");
            this.f26449x = C7313b.m31006h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: f */
        public final C7266a mo25130f(long j, TimeUnit timeUnit) {
            C7234l.m30617e(timeUnit, "unit");
            this.f26450y = C7313b.m31006h("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: g */
        public final C7266a mo25131g(AbstractC7511s.AbstractC7514c abstractC7514c) {
            C7234l.m30617e(abstractC7514c, "eventListenerFactory");
            this.f26430e = abstractC7514c;
            return this;
        }

        /* renamed from: h */
        public final AbstractC7268b mo25132h() {
            return this.f26432g;
        }

        /* renamed from: i */
        public final C7273c mo25133i() {
            return this.f26436k;
        }

        /* renamed from: j */
        public final int mo25134j() {
            return this.f26449x;
        }

        /* renamed from: k */
        public final AbstractC7491c mo25135k() {
            return this.f26448w;
        }

        /* renamed from: l */
        public final C7300g mo25136l() {
            return this.f26447v;
        }

        /* renamed from: m */
        public final int mo25137m() {
            return this.f26450y;
        }

        /* renamed from: n */
        public final C7496k mo25138n() {
            return this.f26427b;
        }

        /* renamed from: o */
        public final List<C7497l> mo25139o() {
            return this.f26444s;
        }

        /* renamed from: p */
        public final AbstractC7503o mo25140p() {
            return this.f26435j;
        }

        /* renamed from: q */
        public final C7507q mo25141q() {
            return this.f26426a;
        }

        /* renamed from: r */
        public final AbstractC7508r mo25142r() {
            return this.f26437l;
        }

        /* renamed from: s */
        public final AbstractC7511s.AbstractC7514c mo25143s() {
            return this.f26430e;
        }

        /* renamed from: t */
        public final boolean mo25144t() {
            return this.f26433h;
        }

        /* renamed from: u */
        public final boolean mo25145u() {
            return this.f26434i;
        }

        /* renamed from: v */
        public final HostnameVerifier mo25146v() {
            return this.f26446u;
        }

        /* renamed from: w */
        public final List<AbstractC7530x> mo25147w() {
            return this.f26428c;
        }

        /* renamed from: x */
        public final long mo25148x() {
            return this.f26424C;
        }

        /* renamed from: y */
        public final List<AbstractC7530x> mo25149y() {
            return this.f26429d;
        }

        /* renamed from: z */
        public final int mo25150z() {
            return this.f26423B;
        }
    }

    /* renamed from: h.a0$b */
    /* loaded from: classes2.dex */
    public static final class C7267b {
        private C7267b() {
        }

        public /* synthetic */ C7267b(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final List<C7497l> mo25151a() {
            return C7265a0.f26390b;
        }

        /* renamed from: b */
        public final List<EnumC7271b0> mo25152b() {
            return C7265a0.f26389a;
        }
    }

    public C7265a0() {
        this(new C7266a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
        if (r0 != null) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7265a0(C7266a c7266a) {
        ProxySelector mo25113D;
        AbstractC7491c mo25799a;
        C7300g mo25296e;
        C7234l.m30617e(c7266a, "builder");
        this.f26399d = c7266a.mo25141q();
        this.f26400e = c7266a.mo25138n();
        this.f26401f = C7313b.m30991O(c7266a.mo25147w());
        this.f26402g = C7313b.m30991O(c7266a.mo25149y());
        this.f26403h = c7266a.mo25143s();
        this.f26404i = c7266a.mo25115F();
        this.f26405j = c7266a.mo25132h();
        this.f26406k = c7266a.mo25144t();
        this.f26407l = c7266a.mo25145u();
        this.f26408m = c7266a.mo25140p();
        this.f26409n = c7266a.mo25133i();
        this.f26410o = c7266a.mo25142r();
        this.f26411p = c7266a.mo25111B();
        if (c7266a.mo25111B() == null) {
            mo25113D = c7266a.mo25113D();
            mo25113D = mo25113D == null ? ProxySelector.getDefault() : mo25113D;
        }
        mo25113D = C7487a.f27262a;
        this.f26412q = mo25113D;
        this.f26413r = c7266a.mo25112C();
        this.f26414s = c7266a.mo25117H();
        List<C7497l> mo25139o = c7266a.mo25139o();
        this.f26417v = mo25139o;
        this.f26418w = c7266a.mo25110A();
        this.f26419x = c7266a.mo25146v();
        this.f26392A = c7266a.mo25134j();
        this.f26393B = c7266a.mo25137m();
        this.f26394C = c7266a.mo25114E();
        this.f26395D = c7266a.mo25119J();
        this.f26396G = c7266a.mo25150z();
        this.f26397H = c7266a.mo25148x();
        C7362i mo25116G = c7266a.mo25116G();
        this.f26398I = mo25116G == null ? new C7362i() : mo25116G;
        boolean z = true;
        if (!(mo25139o instanceof Collection) || !mo25139o.isEmpty()) {
            Iterator<T> it = mo25139o.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((C7497l) it.next()).mo25808f()) {
                        z = false;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z) {
            this.f26415t = null;
            this.f26421z = null;
            this.f26416u = null;
            mo25296e = C7300g.f26565a;
        } else {
            if (c7266a.mo25118I() != null) {
                this.f26415t = c7266a.mo25118I();
                mo25799a = c7266a.mo25135k();
                C7234l.m30615c(mo25799a);
                this.f26421z = mo25799a;
                X509TrustManager mo25120K = c7266a.mo25120K();
                C7234l.m30615c(mo25120K);
                this.f26416u = mo25120K;
            } else {
                C7462h.C7463a c7463a = C7462h.f27232c;
                X509TrustManager mo25745p = c7463a.mo25766g().mo25745p();
                this.f26416u = mo25745p;
                C7462h mo25766g = c7463a.mo25766g();
                C7234l.m30615c(mo25745p);
                this.f26415t = mo25766g.mo25748o(mo25745p);
                AbstractC7491c.C7492a c7492a = AbstractC7491c.f27266a;
                C7234l.m30615c(mo25745p);
                mo25799a = c7492a.mo25799a(mo25745p);
                this.f26421z = mo25799a;
            }
            C7300g mo25136l = c7266a.mo25136l();
            C7234l.m30615c(mo25799a);
            mo25296e = mo25136l.mo25296e(mo25799a);
        }
        this.f26420y = mo25296e;
        m30710I();
    }

    /* renamed from: I */
    private final void m30710I() {
        boolean z;
        List<AbstractC7530x> list = this.f26401f;
        Objects.requireNonNull(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        boolean z2 = true;
        if (!(!list.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + this.f26401f).toString());
        }
        List<AbstractC7530x> list2 = this.f26402g;
        Objects.requireNonNull(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!(!list2.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + this.f26402g).toString());
        }
        List<C7497l> list3 = this.f26417v;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (C7497l c7497l : list3) {
                if (c7497l.mo25808f()) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        if (!z) {
            if (this.f26415t == null) {
                throw new IllegalStateException("sslSocketFactory == null".toString());
            }
            if (this.f26421z == null) {
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.f26416u == null) {
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
            return;
        }
        if (!(this.f26415t == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.f26421z == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.f26416u != null) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!C7234l.m30613a(this.f26420y, C7300g.f26565a)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* renamed from: A */
    public final List<EnumC7271b0> mo25077A() {
        return this.f26418w;
    }

    /* renamed from: B */
    public final Proxy mo25078B() {
        return this.f26411p;
    }

    /* renamed from: C */
    public final AbstractC7268b mo25079C() {
        return this.f26413r;
    }

    /* renamed from: D */
    public final ProxySelector mo25080D() {
        return this.f26412q;
    }

    /* renamed from: E */
    public final int mo25081E() {
        return this.f26394C;
    }

    /* renamed from: F */
    public final boolean mo25082F() {
        return this.f26404i;
    }

    /* renamed from: G */
    public final SocketFactory mo25083G() {
        return this.f26414s;
    }

    /* renamed from: H */
    public final SSLSocketFactory mo25084H() {
        SSLSocketFactory sSLSocketFactory = this.f26415t;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* renamed from: J */
    public final int mo25085J() {
        return this.f26395D;
    }

    /* renamed from: K */
    public final X509TrustManager mo25086K() {
        return this.f26416u;
    }

    @Override // p448h.AbstractC7291e.AbstractC7292a
    /* renamed from: a */
    public AbstractC7291e mo25087a(C7281c0 c7281c0) {
        C7234l.m30617e(c7281c0, "request");
        return new C7350e(this, c7281c0, false);
    }

    public Object clone() {
        return super.clone();
    }

    /* renamed from: e */
    public final AbstractC7268b mo25089e() {
        return this.f26405j;
    }

    /* renamed from: f */
    public final C7273c mo25090f() {
        return this.f26409n;
    }

    /* renamed from: g */
    public final int mo25091g() {
        return this.f26392A;
    }

    /* renamed from: h */
    public final AbstractC7491c mo25092h() {
        return this.f26421z;
    }

    /* renamed from: i */
    public final C7300g mo25093i() {
        return this.f26420y;
    }

    /* renamed from: j */
    public final int mo25094j() {
        return this.f26393B;
    }

    /* renamed from: k */
    public final C7496k mo25095k() {
        return this.f26400e;
    }

    /* renamed from: m */
    public final List<C7497l> mo25096m() {
        return this.f26417v;
    }

    /* renamed from: n */
    public final AbstractC7503o mo25097n() {
        return this.f26408m;
    }

    /* renamed from: o */
    public final C7507q mo25098o() {
        return this.f26399d;
    }

    /* renamed from: p */
    public final AbstractC7508r mo25099p() {
        return this.f26410o;
    }

    /* renamed from: q */
    public final AbstractC7511s.AbstractC7514c mo25100q() {
        return this.f26403h;
    }

    /* renamed from: r */
    public final boolean mo25101r() {
        return this.f26406k;
    }

    /* renamed from: s */
    public final boolean mo25102s() {
        return this.f26407l;
    }

    /* renamed from: t */
    public final C7362i mo25103t() {
        return this.f26398I;
    }

    /* renamed from: u */
    public final HostnameVerifier mo25104u() {
        return this.f26419x;
    }

    /* renamed from: v */
    public final List<AbstractC7530x> mo25105v() {
        return this.f26401f;
    }

    /* renamed from: w */
    public final long mo25106w() {
        return this.f26397H;
    }

    /* renamed from: x */
    public final List<AbstractC7530x> mo25107x() {
        return this.f26402g;
    }

    /* renamed from: y */
    public C7266a mo25108y() {
        return new C7266a(this);
    }

    /* renamed from: z */
    public final int mo25109z() {
        return this.f26396G;
    }
}
