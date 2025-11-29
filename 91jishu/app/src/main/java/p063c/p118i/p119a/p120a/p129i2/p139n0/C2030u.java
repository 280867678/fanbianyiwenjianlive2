package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1704k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.n0.u */
/* loaded from: classes.dex */
public final class C2030u implements AbstractC2017o {

    /* renamed from: a */
    private final String f8901a;

    /* renamed from: b */
    private final C2437b0 f8902b;

    /* renamed from: c */
    private final C2435a0 f8903c;

    /* renamed from: d */
    private AbstractC1867b0 f8904d;

    /* renamed from: e */
    private String f8905e;

    /* renamed from: f */
    private C2521v0 f8906f;

    /* renamed from: g */
    private int f8907g;

    /* renamed from: h */
    private int f8908h;

    /* renamed from: i */
    private int f8909i;

    /* renamed from: j */
    private int f8910j;

    /* renamed from: k */
    private long f8911k;

    /* renamed from: l */
    private boolean f8912l;

    /* renamed from: m */
    private int f8913m;

    /* renamed from: n */
    private int f8914n;

    /* renamed from: o */
    private int f8915o;

    /* renamed from: p */
    private boolean f8916p;

    /* renamed from: q */
    private long f8917q;

    /* renamed from: r */
    private int f8918r;

    /* renamed from: s */
    private long f8919s;

    /* renamed from: t */
    private int f8920t;

    /* renamed from: u */
    private String f8921u;

    public C2030u(String str) {
        this.f8901a = str;
        C2437b0 c2437b0 = new C2437b0(1024);
        this.f8902b = c2437b0;
        this.f8903c = new C2435a0(c2437b0.m17604d());
    }

    /* renamed from: a */
    private static long m18986a(C2435a0 c2435a0) {
        return c2435a0.m17636h((c2435a0.m17636h(2) + 1) * 8);
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m18985g(C2435a0 c2435a0) {
        if (!c2435a0.m17637g()) {
            this.f8912l = true;
            m18980l(c2435a0);
        } else if (!this.f8912l) {
            return;
        }
        if (this.f8913m == 0) {
            if (this.f8914n != 0) {
                throw new C1852h1();
            }
            m18981k(c2435a0, m18982j(c2435a0));
            if (!this.f8916p) {
                return;
            }
            c2435a0.m17626r((int) this.f8917q);
            return;
        }
        throw new C1852h1();
    }

    /* renamed from: h */
    private int m18984h(C2435a0 c2435a0) {
        int m17642b = c2435a0.m17642b();
        C1704k.C1706b m20107f = C1704k.m20107f(c2435a0, true);
        this.f8921u = m20107f.f7490c;
        this.f8918r = m20107f.f7488a;
        this.f8920t = m20107f.f7489b;
        return m17642b - c2435a0.m17642b();
    }

    /* renamed from: i */
    private void m18983i(C2435a0 c2435a0) {
        int i;
        int m17636h = c2435a0.m17636h(3);
        this.f8915o = m17636h;
        if (m17636h == 0) {
            i = 8;
        } else if (m17636h != 1) {
            if (m17636h == 3 || m17636h == 4 || m17636h == 5) {
                c2435a0.m17626r(6);
                return;
            } else if (m17636h != 6 && m17636h != 7) {
                throw new IllegalStateException();
            } else {
                c2435a0.m17626r(1);
                return;
            }
        } else {
            i = 9;
        }
        c2435a0.m17626r(i);
    }

    /* renamed from: j */
    private int m18982j(C2435a0 c2435a0) {
        int m17636h;
        if (this.f8915o == 0) {
            int i = 0;
            do {
                m17636h = c2435a0.m17636h(8);
                i += m17636h;
            } while (m17636h == 255);
            return i;
        }
        throw new C1852h1();
    }

    @RequiresNonNull({"output"})
    /* renamed from: k */
    private void m18981k(C2435a0 c2435a0, int i) {
        int m17639e = c2435a0.m17639e();
        if ((m17639e & 7) == 0) {
            this.f8902b.m17609P(m17639e >> 3);
        } else {
            c2435a0.m17635i(this.f8902b.m17604d(), 0, i * 8);
            this.f8902b.m17609P(0);
        }
        this.f8904d.mo11881c(this.f8902b, i);
        this.f8904d.mo11875d(this.f8911k, 1, i, 0, null);
        this.f8911k += this.f8919s;
    }

    @RequiresNonNull({"output"})
    /* renamed from: l */
    private void m18980l(C2435a0 c2435a0) {
        boolean m17637g;
        int m17636h = c2435a0.m17636h(1);
        int m17636h2 = m17636h == 1 ? c2435a0.m17636h(1) : 0;
        this.f8913m = m17636h2;
        if (m17636h2 == 0) {
            if (m17636h == 1) {
                m18986a(c2435a0);
            }
            if (!c2435a0.m17637g()) {
                throw new C1852h1();
            }
            this.f8914n = c2435a0.m17636h(6);
            int m17636h3 = c2435a0.m17636h(4);
            int m17636h4 = c2435a0.m17636h(3);
            if (m17636h3 != 0 || m17636h4 != 0) {
                throw new C1852h1();
            }
            if (m17636h == 0) {
                int m17639e = c2435a0.m17639e();
                int m18984h = m18984h(c2435a0);
                c2435a0.m17628p(m17639e);
                byte[] bArr = new byte[(m18984h + 7) / 8];
                c2435a0.m17635i(bArr, 0, m18984h);
                C2521v0 m17038E = new C2521v0.C2523b().m17024S(this.f8905e).m17007e0("audio/mp4a-latm").m17034I(this.f8921u).m17035H(this.f8920t).m17005f0(this.f8918r).m17023T(Collections.singletonList(bArr)).m17021V(this.f8901a).m17038E();
                if (!m17038E.equals(this.f8906f)) {
                    this.f8906f = m17038E;
                    this.f8919s = 1024000000 / m17038E.f10682z;
                    this.f8904d.mo11880e(m17038E);
                }
            } else {
                c2435a0.m17626r(((int) m18986a(c2435a0)) - m18984h(c2435a0));
            }
            m18983i(c2435a0);
            boolean m17637g2 = c2435a0.m17637g();
            this.f8916p = m17637g2;
            this.f8917q = 0L;
            if (m17637g2) {
                if (m17636h == 1) {
                    this.f8917q = m18986a(c2435a0);
                } else {
                    do {
                        m17637g = c2435a0.m17637g();
                        this.f8917q = (this.f8917q << 8) + c2435a0.m17636h(8);
                    } while (m17637g);
                }
            }
            if (!c2435a0.m17637g()) {
                return;
            }
            c2435a0.m17626r(8);
            return;
        }
        throw new C1852h1();
    }

    /* renamed from: m */
    private void m18979m(int i) {
        this.f8902b.m17613L(i);
        this.f8903c.m17630n(this.f8902b.m17604d());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        C2445f.m17557h(this.f8904d);
        while (c2437b0.m17607a() > 0) {
            int i = this.f8907g;
            if (i != 0) {
                if (i == 1) {
                    int m17621D = c2437b0.m17621D();
                    if ((m17621D & 224) == 224) {
                        this.f8910j = m17621D;
                        this.f8907g = 2;
                    } else if (m17621D != 86) {
                        this.f8907g = 0;
                    }
                } else if (i == 2) {
                    int m17621D2 = ((this.f8910j & (-225)) << 8) | c2437b0.m17621D();
                    this.f8909i = m17621D2;
                    if (m17621D2 > this.f8902b.m17604d().length) {
                        m18979m(this.f8909i);
                    }
                    this.f8908h = 0;
                    this.f8907g = 3;
                } else if (i != 3) {
                    throw new IllegalStateException();
                } else {
                    int min = Math.min(c2437b0.m17607a(), this.f8909i - this.f8908h);
                    c2437b0.m17598j(this.f8903c.f10397a, this.f8908h, min);
                    int i2 = this.f8908h + min;
                    this.f8908h = i2;
                    if (i2 == this.f8909i) {
                        this.f8903c.m17628p(0);
                        m18985g(this.f8903c);
                        this.f8907g = 0;
                    }
                }
            } else if (c2437b0.m17621D() == 86) {
                this.f8907g = 1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8907g = 0;
        this.f8912l = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8904d = abstractC1962l.mo11906f(c2009d.m19071c(), 1);
        this.f8905e = c2009d.m19072b();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8911k = j;
    }
}
