package p063c.p120j.p121a.p122a.p131i2.p141n0;

import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1728k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.n0.u */
/* loaded from: classes.dex */
public final class C2054u implements AbstractC2041o {

    /* renamed from: a */
    private final String f8929a;

    /* renamed from: b */
    private final C2461b0 f8930b;

    /* renamed from: c */
    private final C2459a0 f8931c;

    /* renamed from: d */
    private AbstractC1891b0 f8932d;

    /* renamed from: e */
    private String f8933e;

    /* renamed from: f */
    private C2545v0 f8934f;

    /* renamed from: g */
    private int f8935g;

    /* renamed from: h */
    private int f8936h;

    /* renamed from: i */
    private int f8937i;

    /* renamed from: j */
    private int f8938j;

    /* renamed from: k */
    private long f8939k;

    /* renamed from: l */
    private boolean f8940l;

    /* renamed from: m */
    private int f8941m;

    /* renamed from: n */
    private int f8942n;

    /* renamed from: o */
    private int f8943o;

    /* renamed from: p */
    private boolean f8944p;

    /* renamed from: q */
    private long f8945q;

    /* renamed from: r */
    private int f8946r;

    /* renamed from: s */
    private long f8947s;

    /* renamed from: t */
    private int f8948t;

    /* renamed from: u */
    private String f8949u;

    public C2054u(String str) {
        this.f8929a = str;
        C2461b0 c2461b0 = new C2461b0(1024);
        this.f8930b = c2461b0;
        this.f8931c = new C2459a0(c2461b0.m18611d());
    }

    /* renamed from: a */
    private static long m19993a(C2459a0 c2459a0) {
        return c2459a0.m18643h((c2459a0.m18643h(2) + 1) * 8);
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m19992g(C2459a0 c2459a0) {
        if (!c2459a0.m18644g()) {
            this.f8940l = true;
            m19987l(c2459a0);
        } else if (!this.f8940l) {
            return;
        }
        if (this.f8941m == 0) {
            if (this.f8942n != 0) {
                throw new C1876h1();
            }
            m19988k(c2459a0, m19989j(c2459a0));
            if (!this.f8944p) {
                return;
            }
            c2459a0.m18633r((int) this.f8945q);
            return;
        }
        throw new C1876h1();
    }

    /* renamed from: h */
    private int m19991h(C2459a0 c2459a0) {
        int m18649b = c2459a0.m18649b();
        C1728k.C1730b m21114f = C1728k.m21114f(c2459a0, true);
        this.f8949u = m21114f.f7518c;
        this.f8946r = m21114f.f7516a;
        this.f8948t = m21114f.f7517b;
        return m18649b - c2459a0.m18649b();
    }

    /* renamed from: i */
    private void m19990i(C2459a0 c2459a0) {
        int i;
        int m18643h = c2459a0.m18643h(3);
        this.f8943o = m18643h;
        if (m18643h == 0) {
            i = 8;
        } else if (m18643h != 1) {
            if (m18643h == 3 || m18643h == 4 || m18643h == 5) {
                c2459a0.m18633r(6);
                return;
            } else if (m18643h != 6 && m18643h != 7) {
                throw new IllegalStateException();
            } else {
                c2459a0.m18633r(1);
                return;
            }
        } else {
            i = 9;
        }
        c2459a0.m18633r(i);
    }

    /* renamed from: j */
    private int m19989j(C2459a0 c2459a0) {
        int m18643h;
        if (this.f8943o == 0) {
            int i = 0;
            do {
                m18643h = c2459a0.m18643h(8);
                i += m18643h;
            } while (m18643h == 255);
            return i;
        }
        throw new C1876h1();
    }

    @RequiresNonNull({"output"})
    /* renamed from: k */
    private void m19988k(C2459a0 c2459a0, int i) {
        int m18646e = c2459a0.m18646e();
        if ((m18646e & 7) == 0) {
            this.f8930b.m18616P(m18646e >> 3);
        } else {
            c2459a0.m18642i(this.f8930b.m18611d(), 0, i * 8);
            this.f8930b.m18616P(0);
        }
        this.f8932d.mo12791c(this.f8930b, i);
        this.f8932d.mo12785d(this.f8939k, 1, i, 0, null);
        this.f8939k += this.f8947s;
    }

    @RequiresNonNull({"output"})
    /* renamed from: l */
    private void m19987l(C2459a0 c2459a0) {
        boolean m18644g;
        int m18643h = c2459a0.m18643h(1);
        int m18643h2 = m18643h == 1 ? c2459a0.m18643h(1) : 0;
        this.f8941m = m18643h2;
        if (m18643h2 == 0) {
            if (m18643h == 1) {
                m19993a(c2459a0);
            }
            if (!c2459a0.m18644g()) {
                throw new C1876h1();
            }
            this.f8942n = c2459a0.m18643h(6);
            int m18643h3 = c2459a0.m18643h(4);
            int m18643h4 = c2459a0.m18643h(3);
            if (m18643h3 != 0 || m18643h4 != 0) {
                throw new C1876h1();
            }
            if (m18643h == 0) {
                int m18646e = c2459a0.m18646e();
                int m19991h = m19991h(c2459a0);
                c2459a0.m18635p(m18646e);
                byte[] bArr = new byte[(m19991h + 7) / 8];
                c2459a0.m18642i(bArr, 0, m19991h);
                C2545v0 m18045E = new C2545v0.C2547b().m18031S(this.f8933e).m18014e0("audio/mp4a-latm").m18041I(this.f8949u).m18042H(this.f8948t).m18012f0(this.f8946r).m18030T(Collections.singletonList(bArr)).m18028V(this.f8929a).m18045E();
                if (!m18045E.equals(this.f8934f)) {
                    this.f8934f = m18045E;
                    this.f8947s = 1024000000 / m18045E.f10710z;
                    this.f8932d.mo12790e(m18045E);
                }
            } else {
                c2459a0.m18633r(((int) m19993a(c2459a0)) - m19991h(c2459a0));
            }
            m19990i(c2459a0);
            boolean m18644g2 = c2459a0.m18644g();
            this.f8944p = m18644g2;
            this.f8945q = 0L;
            if (m18644g2) {
                if (m18643h == 1) {
                    this.f8945q = m19993a(c2459a0);
                } else {
                    do {
                        m18644g = c2459a0.m18644g();
                        this.f8945q = (this.f8945q << 8) + c2459a0.m18643h(8);
                    } while (m18644g);
                }
            }
            if (!c2459a0.m18644g()) {
                return;
            }
            c2459a0.m18633r(8);
            return;
        }
        throw new C1876h1();
    }

    /* renamed from: m */
    private void m19986m(int i) {
        this.f8930b.m18620L(i);
        this.f8931c.m18637n(this.f8930b.m18611d());
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        C2469f.m18564h(this.f8932d);
        while (c2461b0.m18614a() > 0) {
            int i = this.f8935g;
            if (i != 0) {
                if (i == 1) {
                    int m18628D = c2461b0.m18628D();
                    if ((m18628D & 224) == 224) {
                        this.f8938j = m18628D;
                        this.f8935g = 2;
                    } else if (m18628D != 86) {
                        this.f8935g = 0;
                    }
                } else if (i == 2) {
                    int m18628D2 = ((this.f8938j & (-225)) << 8) | c2461b0.m18628D();
                    this.f8937i = m18628D2;
                    if (m18628D2 > this.f8930b.m18611d().length) {
                        m19986m(this.f8937i);
                    }
                    this.f8936h = 0;
                    this.f8935g = 3;
                } else if (i != 3) {
                    throw new IllegalStateException();
                } else {
                    int min = Math.min(c2461b0.m18614a(), this.f8937i - this.f8936h);
                    c2461b0.m18605j(this.f8931c.f10425a, this.f8936h, min);
                    int i2 = this.f8936h + min;
                    this.f8936h = i2;
                    if (i2 == this.f8937i) {
                        this.f8931c.m18635p(0);
                        m19992g(this.f8931c);
                        this.f8935g = 0;
                    }
                }
            } else if (c2461b0.m18628D() == 86) {
                this.f8935g = 1;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8935g = 0;
        this.f8940l = false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8932d = abstractC1986l.mo12816f(c2033d.m20078c(), 1);
        this.f8933e = c2033d.m20079b();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8939k = j;
    }
}
