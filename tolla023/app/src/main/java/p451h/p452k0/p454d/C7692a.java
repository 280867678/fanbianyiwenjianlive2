package p451h.p452k0.p454d;

import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7661e;
import p451h.AbstractC7666f0;
import p451h.AbstractC7902s;
import p451h.AbstractC7921x;
import p451h.C7643c;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7914v;
import p451h.EnumC7641b0;
import p451h.p452k0.C7687b;
import p451h.p452k0.p454d.C7696c;
import p451h.p452k0.p456f.C7724e;
import p451h.p452k0.p457g.C7749e;
import p451h.p452k0.p457g.C7750f;
import p451h.p452k0.p457g.C7752h;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.C7942d0;
import p466i.C7949f;
import p466i.C7964q;

/* renamed from: h.k0.d.a */
/* loaded from: classes2.dex */
public final class C7692a implements AbstractC7921x {

    /* renamed from: a */
    public static final C7693a f30327a = new C7693a(null);

    /* renamed from: c */
    private final C7643c f30328c;

    /* renamed from: h.k0.d.a$a */
    /* loaded from: classes2.dex */
    public static final class C7693a {
        private C7693a() {
        }

        public /* synthetic */ C7693a(C7598g c7598g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final C7914v m1586c(C7914v c7914v, C7914v c7914v2) {
            boolean m2271m;
            boolean m2274A;
            C7914v.C7915a c7915a = new C7914v.C7915a();
            int size = c7914v.size();
            for (int i = 0; i < size; i++) {
                String m848c = c7914v.m848c(i);
                String m845f = c7914v.m845f(i);
                m2271m = C7464p.m2271m("Warning", m848c, true);
                if (m2271m) {
                    m2274A = C7464p.m2274A(m845f, SdkVersion.MINI_VERSION, false, 2, null);
                    if (m2274A) {
                    }
                }
                if (m1585d(m848c) || !m1584e(m848c) || c7914v2.m849b(m848c) == null) {
                    c7915a.m840d(m848c, m845f);
                }
            }
            int size2 = c7914v2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String m848c2 = c7914v2.m848c(i2);
                if (!m1585d(m848c2) && m1584e(m848c2)) {
                    c7915a.m840d(m848c2, c7914v2.m845f(i2));
                }
            }
            return c7915a.m838f();
        }

        /* renamed from: d */
        private final boolean m1585d(String str) {
            boolean m2271m;
            boolean m2271m2;
            boolean m2271m3;
            m2271m = C7464p.m2271m("Content-Length", str, true);
            if (!m2271m) {
                m2271m2 = C7464p.m2271m("Content-Encoding", str, true);
                if (m2271m2) {
                    return true;
                }
                m2271m3 = C7464p.m2271m("Content-Type", str, true);
                return m2271m3;
            }
            return true;
        }

        /* renamed from: e */
        private final boolean m1584e(String str) {
            boolean m2271m;
            boolean m2271m2;
            boolean m2271m3;
            boolean m2271m4;
            boolean m2271m5;
            boolean m2271m6;
            boolean m2271m7;
            boolean m2271m8;
            m2271m = C7464p.m2271m("Connection", str, true);
            if (!m2271m) {
                m2271m2 = C7464p.m2271m("Keep-Alive", str, true);
                if (!m2271m2) {
                    m2271m3 = C7464p.m2271m("Proxy-Authenticate", str, true);
                    if (!m2271m3) {
                        m2271m4 = C7464p.m2271m("Proxy-Authorization", str, true);
                        if (!m2271m4) {
                            m2271m5 = C7464p.m2271m("TE", str, true);
                            if (!m2271m5) {
                                m2271m6 = C7464p.m2271m("Trailers", str, true);
                                if (!m2271m6) {
                                    m2271m7 = C7464p.m2271m("Transfer-Encoding", str, true);
                                    if (!m2271m7) {
                                        m2271m8 = C7464p.m2271m("Upgrade", str, true);
                                        if (!m2271m8) {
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
        public final C7663e0 m1583f(C7663e0 c7663e0) {
            return (c7663e0 != null ? c7663e0.m1715b() : null) != null ? c7663e0.m1721O().m1711b(null).m1710c() : c7663e0;
        }
    }

    /* renamed from: h.k0.d.a$b */
    /* loaded from: classes2.dex */
    public static final class C7694b implements AbstractC7936c0 {

        /* renamed from: a */
        private boolean f30329a;

        /* renamed from: b */
        final /* synthetic */ AbstractC7954h f30330b;

        /* renamed from: c */
        final /* synthetic */ AbstractC7695b f30331c;

        /* renamed from: d */
        final /* synthetic */ AbstractC7953g f30332d;

        C7694b(AbstractC7954h abstractC7954h, AbstractC7695b abstractC7695b, AbstractC7953g abstractC7953g) {
            this.f30330b = abstractC7954h;
            this.f30331c = abstractC7695b;
            this.f30332d = abstractC7953g;
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: c */
        public long mo352c(C7949f c7949f, long j) {
            C7603l.m1980e(c7949f, "sink");
            try {
                long mo352c = this.f30330b.mo352c(c7949f, j);
                if (mo352c != -1) {
                    c7949f.m687F(this.f30332d.mo553e(), c7949f.m666d0() - mo352c, mo352c);
                    this.f30332d.mo568k();
                    return mo352c;
                }
                if (!this.f30329a) {
                    this.f30329a = true;
                    this.f30332d.close();
                }
                return -1L;
            } catch (IOException e) {
                if (!this.f30329a) {
                    this.f30329a = true;
                    this.f30331c.mo1582a();
                }
                throw e;
            }
        }

        @Override // p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f30329a && !C7687b.m1602p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f30329a = true;
                this.f30331c.mo1582a();
            }
            this.f30330b.close();
        }

        @Override // p466i.AbstractC7936c0
        /* renamed from: f */
        public C7942d0 mo552f() {
            return this.f30330b.mo552f();
        }
    }

    public C7692a(C7643c c7643c) {
        this.f30328c = c7643c;
    }

    /* renamed from: a */
    private final C7663e0 m1589a(AbstractC7695b abstractC7695b, C7663e0 c7663e0) {
        if (abstractC7695b == null) {
            return c7663e0;
        }
        AbstractC7932a0 mo1581b = abstractC7695b.mo1581b();
        AbstractC7666f0 m1715b = c7663e0.m1715b();
        C7603l.m1982c(m1715b);
        C7694b c7694b = new C7694b(m1715b.source(), abstractC7695b, C7964q.m604c(mo1581b));
        return c7663e0.m1721O().m1711b(new C7752h(C7663e0.m1726J(c7663e0, "Content-Type", null, 2, null), c7663e0.m1715b().contentLength(), C7964q.m603d(c7694b))).m1710c();
    }

    @Override // p451h.AbstractC7921x
    public C7663e0 intercept(AbstractC7921x.AbstractC7922a abstractC7922a) {
        AbstractC7902s abstractC7902s;
        AbstractC7666f0 m1715b;
        AbstractC7666f0 m1715b2;
        C7603l.m1980e(abstractC7922a, "chain");
        AbstractC7661e call = abstractC7922a.call();
        C7643c c7643c = this.f30328c;
        C7724e c7724e = null;
        C7663e0 m1806d = c7643c != null ? c7643c.m1806d(abstractC7922a.mo762S()) : null;
        C7696c m1576b = new C7696c.C7698b(System.currentTimeMillis(), abstractC7922a.mo762S(), m1806d).m1576b();
        C7651c0 m1579b = m1576b.m1579b();
        C7663e0 m1580a = m1576b.m1580a();
        C7643c c7643c2 = this.f30328c;
        if (c7643c2 != null) {
            c7643c2.m1809J(m1576b);
        }
        if (call instanceof C7724e) {
            c7724e = call;
        }
        C7724e c7724e2 = c7724e;
        if (c7724e2 == null || (abstractC7902s = c7724e2.m1424l()) == null) {
            abstractC7902s = AbstractC7902s.NONE;
        }
        if (m1806d != null && m1580a == null && (m1715b2 = m1806d.m1715b()) != null) {
            C7687b.m1608j(m1715b2);
        }
        if (m1579b == null && m1580a == null) {
            C7663e0 m1710c = new C7663e0.C7664a().m1694s(abstractC7922a.mo762S()).m1697p(EnumC7641b0.HTTP_1_1).m1706g(504).m1700m("Unsatisfiable Request (only-if-cached)").m1711b(C7687b.f30315c).m1693t(-1L).m1696q(System.currentTimeMillis()).m1710c();
            abstractC7902s.satisfactionFailure(call, m1710c);
            return m1710c;
        } else if (m1579b == null) {
            C7603l.m1982c(m1580a);
            C7663e0 m1710c2 = m1580a.m1721O().m1709d(f30327a.m1583f(m1580a)).m1710c();
            abstractC7902s.cacheHit(call, m1710c2);
            return m1710c2;
        } else {
            if (m1580a != null) {
                abstractC7902s.cacheConditionalHit(call, m1580a);
            } else if (this.f30328c != null) {
                abstractC7902s.cacheMiss(call);
            }
            try {
                C7663e0 mo761a = abstractC7922a.mo761a(m1579b);
                if (mo761a == null && m1806d != null && m1715b != null) {
                }
                if (m1580a != null) {
                    if (mo761a != null && mo761a.m1731E() == 304) {
                        C7663e0.C7664a m1721O = m1580a.m1721O();
                        C7693a c7693a = f30327a;
                        C7663e0 m1710c3 = m1721O.m1702k(c7693a.m1586c(m1580a.m1725K(), mo761a.m1725K())).m1693t(mo761a.m1716T()).m1696q(mo761a.m1718R()).m1709d(c7693a.m1583f(m1580a)).m1699n(c7693a.m1583f(mo761a)).m1710c();
                        AbstractC7666f0 m1715b3 = mo761a.m1715b();
                        C7603l.m1982c(m1715b3);
                        m1715b3.close();
                        C7643c c7643c3 = this.f30328c;
                        C7603l.m1982c(c7643c3);
                        c7643c3.m1810I();
                        this.f30328c.m1808K(m1580a, m1710c3);
                        abstractC7902s.cacheHit(call, m1710c3);
                        return m1710c3;
                    }
                    AbstractC7666f0 m1715b4 = m1580a.m1715b();
                    if (m1715b4 != null) {
                        C7687b.m1608j(m1715b4);
                    }
                }
                C7603l.m1982c(mo761a);
                C7663e0.C7664a m1721O2 = mo761a.m1721O();
                C7693a c7693a2 = f30327a;
                C7663e0 m1710c4 = m1721O2.m1709d(c7693a2.m1583f(m1580a)).m1699n(c7693a2.m1583f(mo761a)).m1710c();
                if (this.f30328c != null) {
                    if (C7749e.m1342b(m1710c4) && C7696c.f30333a.m1578a(m1710c4, m1579b)) {
                        C7663e0 m1589a = m1589a(this.f30328c.m1814E(m1710c4), m1710c4);
                        if (m1580a != null) {
                            abstractC7902s.cacheMiss(call);
                        }
                        return m1589a;
                    } else if (C7750f.f30548a.m1335a(m1579b.m1780h())) {
                        try {
                            this.f30328c.m1813F(m1579b);
                        } catch (IOException unused) {
                        }
                    }
                }
                return m1710c4;
            } finally {
                if (m1806d != null && (m1715b = m1806d.m1715b()) != null) {
                    C7687b.m1608j(m1715b);
                }
            }
        }
    }
}
