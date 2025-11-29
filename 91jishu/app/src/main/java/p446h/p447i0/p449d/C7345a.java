package p446h.p447i0.p449d;

import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7318e;
import p446h.AbstractC7323f0;
import p446h.AbstractC7538s;
import p446h.AbstractC7557x;
import p446h.C7300c;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7550v;
import p446h.EnumC7298b0;
import p446h.p447i0.C7340b;
import p446h.p447i0.p449d.C7349c;
import p446h.p447i0.p451f.C7377e;
import p446h.p447i0.p452g.C7401e;
import p446h.p447i0.p452g.C7402f;
import p446h.p447i0.p452g.C7404h;
import p460i.AbstractC7570b0;
import p460i.AbstractC7587g;
import p460i.AbstractC7588h;
import p460i.AbstractC7610z;
import p460i.C7572c0;
import p460i.C7584f;
import p460i.C7597p;

/* renamed from: h.i0.d.a */
/* loaded from: classes2.dex */
public final class C7345a implements AbstractC7557x {

    /* renamed from: a */
    public static final C7346a f29567a = new C7346a(null);

    /* renamed from: c */
    private final C7300c f29568c;

    /* renamed from: h.i0.d.a$a */
    /* loaded from: classes2.dex */
    public static final class C7346a {
        private C7346a() {
        }

        public /* synthetic */ C7346a(C7256g c7256g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final C7550v m1484c(C7550v c7550v, C7550v c7550v2) {
            boolean m2145m;
            boolean m2132z;
            C7550v.C7551a c7551a = new C7550v.C7551a();
            int size = c7550v.size();
            for (int i = 0; i < size; i++) {
                String m800c = c7550v.m800c(i);
                String m797f = c7550v.m797f(i);
                m2145m = C7122p.m2145m("Warning", m800c, true);
                if (m2145m) {
                    m2132z = C7122p.m2132z(m797f, SdkVersion.MINI_VERSION, false, 2, null);
                    if (m2132z) {
                    }
                }
                if (m1483d(m800c) || !m1482e(m800c) || c7550v2.m801b(m800c) == null) {
                    c7551a.m792d(m800c, m797f);
                }
            }
            int size2 = c7550v2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String m800c2 = c7550v2.m800c(i2);
                if (!m1483d(m800c2) && m1482e(m800c2)) {
                    c7551a.m792d(m800c2, c7550v2.m797f(i2));
                }
            }
            return c7551a.m790f();
        }

        /* renamed from: d */
        private final boolean m1483d(String str) {
            boolean m2145m;
            boolean m2145m2;
            boolean m2145m3;
            m2145m = C7122p.m2145m("Content-Length", str, true);
            if (!m2145m) {
                m2145m2 = C7122p.m2145m("Content-Encoding", str, true);
                if (m2145m2) {
                    return true;
                }
                m2145m3 = C7122p.m2145m("Content-Type", str, true);
                return m2145m3;
            }
            return true;
        }

        /* renamed from: e */
        private final boolean m1482e(String str) {
            boolean m2145m;
            boolean m2145m2;
            boolean m2145m3;
            boolean m2145m4;
            boolean m2145m5;
            boolean m2145m6;
            boolean m2145m7;
            boolean m2145m8;
            m2145m = C7122p.m2145m("Connection", str, true);
            if (!m2145m) {
                m2145m2 = C7122p.m2145m("Keep-Alive", str, true);
                if (!m2145m2) {
                    m2145m3 = C7122p.m2145m("Proxy-Authenticate", str, true);
                    if (!m2145m3) {
                        m2145m4 = C7122p.m2145m("Proxy-Authorization", str, true);
                        if (!m2145m4) {
                            m2145m5 = C7122p.m2145m("TE", str, true);
                            if (!m2145m5) {
                                m2145m6 = C7122p.m2145m("Trailers", str, true);
                                if (!m2145m6) {
                                    m2145m7 = C7122p.m2145m("Transfer-Encoding", str, true);
                                    if (!m2145m7) {
                                        m2145m8 = C7122p.m2145m("Upgrade", str, true);
                                        if (!m2145m8) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final C7320e0 m1481f(C7320e0 c7320e0) {
            return (c7320e0 != null ? c7320e0.m1604b() : null) != null ? c7320e0.m1610M().m1600b(null).m1599c() : c7320e0;
        }
    }

    /* renamed from: h.i0.d.a$b */
    /* loaded from: classes2.dex */
    public static final class C7347b implements AbstractC7570b0 {

        /* renamed from: a */
        private boolean f29569a;

        /* renamed from: b */
        final /* synthetic */ AbstractC7588h f29570b;

        /* renamed from: c */
        final /* synthetic */ AbstractC7348b f29571c;

        /* renamed from: d */
        final /* synthetic */ AbstractC7587g f29572d;

        C7347b(AbstractC7588h abstractC7588h, AbstractC7348b abstractC7348b, AbstractC7587g abstractC7587g) {
            this.f29570b = abstractC7588h;
            this.f29571c = abstractC7348b;
            this.f29572d = abstractC7587g;
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: c */
        public long mo320c(C7584f c7584f, long j) {
            C7261l.m1863e(c7584f, "sink");
            try {
                long mo320c = this.f29570b.mo320c(c7584f, j);
                if (mo320c != -1) {
                    c7584f.m641D(this.f29572d.mo523e(), c7584f.m626X() - mo320c, mo320c);
                    this.f29572d.mo535i();
                    return mo320c;
                }
                if (!this.f29569a) {
                    this.f29569a = true;
                    this.f29572d.close();
                }
                return -1L;
            } catch (IOException e) {
                if (!this.f29569a) {
                    this.f29569a = true;
                    this.f29571c.mo1480a();
                }
                throw e;
            }
        }

        @Override // p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f29569a && !C7340b.m1500p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f29569a = true;
                this.f29571c.mo1480a();
            }
            this.f29570b.close();
        }

        @Override // p460i.AbstractC7570b0
        /* renamed from: f */
        public C7572c0 mo522f() {
            return this.f29570b.mo522f();
        }
    }

    public C7345a(C7300c c7300c) {
        this.f29568c = c7300c;
    }

    /* renamed from: a */
    private final C7320e0 m1487a(AbstractC7348b abstractC7348b, C7320e0 c7320e0) {
        if (abstractC7348b == null) {
            return c7320e0;
        }
        AbstractC7610z mo1479b = abstractC7348b.mo1479b();
        AbstractC7323f0 m1604b = c7320e0.m1604b();
        C7261l.m1865c(m1604b);
        C7347b c7347b = new C7347b(m1604b.source(), abstractC7348b, C7597p.m569c(mo1479b));
        return c7320e0.m1610M().m1600b(new C7404h(C7320e0.m1615H(c7320e0, "Content-Type", null, 2, null), c7320e0.m1604b().contentLength(), C7597p.m568d(c7347b))).m1599c();
    }

    @Override // p446h.AbstractC7557x
    public C7320e0 intercept(AbstractC7557x.AbstractC7558a abstractC7558a) {
        AbstractC7538s abstractC7538s;
        AbstractC7323f0 m1604b;
        AbstractC7323f0 m1604b2;
        C7261l.m1863e(abstractC7558a, "chain");
        AbstractC7318e call = abstractC7558a.call();
        C7300c c7300c = this.f29568c;
        C7377e c7377e = null;
        C7320e0 m1692d = c7300c != null ? c7300c.m1692d(abstractC7558a.mo714S()) : null;
        C7349c m1474b = new C7349c.C7351b(System.currentTimeMillis(), abstractC7558a.mo714S(), m1692d).m1474b();
        C7308c0 m1477b = m1474b.m1477b();
        C7320e0 m1478a = m1474b.m1478a();
        C7300c c7300c2 = this.f29568c;
        if (c7300c2 != null) {
            c7300c2.m1695H(m1474b);
        }
        if (call instanceof C7377e) {
            c7377e = call;
        }
        C7377e c7377e2 = c7377e;
        if (c7377e2 == null || (abstractC7538s = c7377e2.m1324m()) == null) {
            abstractC7538s = AbstractC7538s.NONE;
        }
        if (m1692d != null && m1478a == null && (m1604b2 = m1692d.m1604b()) != null) {
            C7340b.m1506j(m1604b2);
        }
        if (m1477b == null && m1478a == null) {
            C7320e0 m1599c = new C7320e0.C7321a().m1583s(abstractC7558a.mo714S()).m1586p(EnumC7298b0.HTTP_1_1).m1595g(504).m1589m("Unsatisfiable Request (only-if-cached)").m1600b(C7340b.f29555c).m1582t(-1L).m1585q(System.currentTimeMillis()).m1599c();
            abstractC7538s.satisfactionFailure(call, m1599c);
            return m1599c;
        } else if (m1477b == null) {
            C7261l.m1865c(m1478a);
            C7320e0 m1599c2 = m1478a.m1610M().m1598d(f29567a.m1481f(m1478a)).m1599c();
            abstractC7538s.cacheHit(call, m1599c2);
            return m1599c2;
        } else {
            if (m1478a != null) {
                abstractC7538s.cacheConditionalHit(call, m1478a);
            } else if (this.f29568c != null) {
                abstractC7538s.cacheMiss(call);
            }
            try {
                C7320e0 mo713a = abstractC7558a.mo713a(m1477b);
                if (mo713a == null && m1692d != null && m1604b != null) {
                }
                if (m1478a != null) {
                    if (mo713a != null && mo713a.m1620C() == 304) {
                        C7320e0.C7321a m1610M = m1478a.m1610M();
                        C7346a c7346a = f29567a;
                        C7320e0 m1599c3 = m1610M.m1591k(c7346a.m1484c(m1478a.m1614I(), mo713a.m1614I())).m1582t(mo713a.m1605R()).m1585q(mo713a.m1607P()).m1598d(c7346a.m1481f(m1478a)).m1588n(c7346a.m1481f(mo713a)).m1599c();
                        AbstractC7323f0 m1604b3 = mo713a.m1604b();
                        C7261l.m1865c(m1604b3);
                        m1604b3.close();
                        C7300c c7300c3 = this.f29568c;
                        C7261l.m1865c(c7300c3);
                        c7300c3.m1696G();
                        this.f29568c.m1694I(m1478a, m1599c3);
                        abstractC7538s.cacheHit(call, m1599c3);
                        return m1599c3;
                    }
                    AbstractC7323f0 m1604b4 = m1478a.m1604b();
                    if (m1604b4 != null) {
                        C7340b.m1506j(m1604b4);
                    }
                }
                C7261l.m1865c(mo713a);
                C7320e0.C7321a m1610M2 = mo713a.m1610M();
                C7346a c7346a2 = f29567a;
                C7320e0 m1599c4 = m1610M2.m1598d(c7346a2.m1481f(m1478a)).m1588n(c7346a2.m1481f(mo713a)).m1599c();
                if (this.f29568c != null) {
                    if (C7401e.m1243b(m1599c4) && C7349c.f29573a.m1476a(m1599c4, m1477b)) {
                        C7320e0 m1487a = m1487a(this.f29568c.m1700C(m1599c4), m1599c4);
                        if (m1478a != null) {
                            abstractC7538s.cacheMiss(call);
                        }
                        return m1487a;
                    } else if (C7402f.f29785a.m1236a(m1477b.m1666h())) {
                        try {
                            this.f29568c.m1699D(m1477b);
                        } catch (IOException unused) {
                        }
                    }
                }
                return m1599c4;
            } finally {
                if (m1692d != null && (m1604b = m1692d.m1604b()) != null) {
                    C7340b.m1506j(m1604b);
                }
            }
        }
    }
}
