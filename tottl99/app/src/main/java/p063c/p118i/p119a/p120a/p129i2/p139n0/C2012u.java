package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1686k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.n0.u */
/* loaded from: classes.dex */
public final class C2012u implements AbstractC1999o {

    /* renamed from: a */
    private final String f8895a;

    /* renamed from: b */
    private final C2419b0 f8896b;

    /* renamed from: c */
    private final C2417a0 f8897c;

    /* renamed from: d */
    private AbstractC1849b0 f8898d;

    /* renamed from: e */
    private String f8899e;

    /* renamed from: f */
    private C2503v0 f8900f;

    /* renamed from: g */
    private int f8901g;

    /* renamed from: h */
    private int f8902h;

    /* renamed from: i */
    private int f8903i;

    /* renamed from: j */
    private int f8904j;

    /* renamed from: k */
    private long f8905k;

    /* renamed from: l */
    private boolean f8906l;

    /* renamed from: m */
    private int f8907m;

    /* renamed from: n */
    private int f8908n;

    /* renamed from: o */
    private int f8909o;

    /* renamed from: p */
    private boolean f8910p;

    /* renamed from: q */
    private long f8911q;

    /* renamed from: r */
    private int f8912r;

    /* renamed from: s */
    private long f8913s;

    /* renamed from: t */
    private int f8914t;

    /* renamed from: u */
    private String f8915u;

    public C2012u(String str) {
        this.f8895a = str;
        C2419b0 c2419b0 = new C2419b0(1024);
        this.f8896b = c2419b0;
        this.f8897c = new C2417a0(c2419b0.mo8870d());
    }

    /* renamed from: a */
    private static long m9730a(C2417a0 c2417a0) {
        return c2417a0.mo8837h((c2417a0.mo8837h(2) + 1) * 8);
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m9731g(C2417a0 c2417a0) {
        if (!c2417a0.mo8836g()) {
            this.f8906l = true;
            m9736l(c2417a0);
        } else if (!this.f8906l) {
            return;
        }
        if (this.f8907m == 0) {
            if (this.f8908n != 0) {
                throw new C1834h1();
            }
            m9735k(c2417a0, m9734j(c2417a0));
            if (!this.f8910p) {
                return;
            }
            c2417a0.mo8847r((int) this.f8911q);
            return;
        }
        throw new C1834h1();
    }

    /* renamed from: h */
    private int m9732h(C2417a0 c2417a0) {
        int mo8831b = c2417a0.mo8831b();
        C1686k.C1688b m8127f = C1686k.m8127f(c2417a0, true);
        this.f8915u = m8127f.f7484c;
        this.f8912r = m8127f.f7482a;
        this.f8914t = m8127f.f7483b;
        return mo8831b - c2417a0.mo8831b();
    }

    /* renamed from: i */
    private void m9733i(C2417a0 c2417a0) {
        int i;
        int mo8837h = c2417a0.mo8837h(3);
        this.f8909o = mo8837h;
        if (mo8837h == 0) {
            i = 8;
        } else if (mo8837h != 1) {
            if (mo8837h == 3 || mo8837h == 4 || mo8837h == 5) {
                c2417a0.mo8847r(6);
                return;
            } else if (mo8837h != 6 && mo8837h != 7) {
                throw new IllegalStateException();
            } else {
                c2417a0.mo8847r(1);
                return;
            }
        } else {
            i = 9;
        }
        c2417a0.mo8847r(i);
    }

    /* renamed from: j */
    private int m9734j(C2417a0 c2417a0) {
        int mo8837h;
        if (this.f8909o == 0) {
            int i = 0;
            do {
                mo8837h = c2417a0.mo8837h(8);
                i += mo8837h;
            } while (mo8837h == 255);
            return i;
        }
        throw new C1834h1();
    }

    @RequiresNonNull({"output"})
    /* renamed from: k */
    private void m9735k(C2417a0 c2417a0, int i) {
        int mo8834e = c2417a0.mo8834e();
        if ((mo8834e & 7) == 0) {
            this.f8896b.mo8865P(mo8834e >> 3);
        } else {
            c2417a0.mo8838i(this.f8896b.mo8870d(), 0, i * 8);
            this.f8896b.mo8865P(0);
        }
        this.f8898d.mo7624c(this.f8896b, i);
        this.f8898d.mo7625d(this.f8905k, 1, i, 0, null);
        this.f8905k += this.f8913s;
    }

    @RequiresNonNull({"output"})
    /* renamed from: l */
    private void m9736l(C2417a0 c2417a0) {
        boolean mo8836g;
        int mo8837h = c2417a0.mo8837h(1);
        int mo8837h2 = mo8837h == 1 ? c2417a0.mo8837h(1) : 0;
        this.f8907m = mo8837h2;
        if (mo8837h2 == 0) {
            if (mo8837h == 1) {
                m9730a(c2417a0);
            }
            if (!c2417a0.mo8836g()) {
                throw new C1834h1();
            }
            this.f8908n = c2417a0.mo8837h(6);
            int mo8837h3 = c2417a0.mo8837h(4);
            int mo8837h4 = c2417a0.mo8837h(3);
            if (mo8837h3 != 0 || mo8837h4 != 0) {
                throw new C1834h1();
            }
            if (mo8837h == 0) {
                int mo8834e = c2417a0.mo8834e();
                int m9732h = m9732h(c2417a0);
                c2417a0.mo8845p(mo8834e);
                byte[] bArr = new byte[(m9732h + 7) / 8];
                c2417a0.mo8838i(bArr, 0, m9732h);
                C2503v0 mo9050E = new C2503v0.C2505b().mo9064S(this.f8899e).mo9076e0("audio/mp4a-latm").mo9054I(this.f8915u).mo9053H(this.f8914t).mo9077f0(this.f8912r).mo9065T(Collections.singletonList(bArr)).mo9067V(this.f8895a).mo9050E();
                if (!mo9050E.equals(this.f8900f)) {
                    this.f8900f = mo9050E;
                    this.f8913s = 1024000000 / mo9050E.f10676z;
                    this.f8898d.mo7626e(mo9050E);
                }
            } else {
                c2417a0.mo8847r(((int) m9730a(c2417a0)) - m9732h(c2417a0));
            }
            m9733i(c2417a0);
            boolean mo8836g2 = c2417a0.mo8836g();
            this.f8910p = mo8836g2;
            this.f8911q = 0L;
            if (mo8836g2) {
                if (mo8837h == 1) {
                    this.f8911q = m9730a(c2417a0);
                } else {
                    do {
                        mo8836g = c2417a0.mo8836g();
                        this.f8911q = (this.f8911q << 8) + c2417a0.mo8837h(8);
                    } while (mo8836g);
                }
            }
            if (!c2417a0.mo8836g()) {
                return;
            }
            c2417a0.mo8847r(8);
            return;
        }
        throw new C1834h1();
    }

    /* renamed from: m */
    private void m9737m(int i) {
        this.f8896b.mo8861L(i);
        this.f8897c.mo8843n(this.f8896b.mo8870d());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        C2427f.m11769h(this.f8898d);
        while (c2419b0.mo8867a() > 0) {
            int i = this.f8901g;
            if (i != 0) {
                if (i == 1) {
                    int mo8853D = c2419b0.mo8853D();
                    if ((mo8853D & 224) == 224) {
                        this.f8904j = mo8853D;
                        this.f8901g = 2;
                    } else if (mo8853D != 86) {
                        this.f8901g = 0;
                    }
                } else if (i == 2) {
                    int mo8853D2 = ((this.f8904j & (-225)) << 8) | c2419b0.mo8853D();
                    this.f8903i = mo8853D2;
                    if (mo8853D2 > this.f8896b.mo8870d().length) {
                        m9737m(this.f8903i);
                    }
                    this.f8902h = 0;
                    this.f8901g = 3;
                } else if (i != 3) {
                    throw new IllegalStateException();
                } else {
                    int min = Math.min(c2419b0.mo8867a(), this.f8903i - this.f8902h);
                    c2419b0.mo8876j(this.f8897c.f10391a, this.f8902h, min);
                    int i2 = this.f8902h + min;
                    this.f8902h = i2;
                    if (i2 == this.f8903i) {
                        this.f8897c.mo8845p(0);
                        m9731g(this.f8897c);
                        this.f8901g = 0;
                    }
                }
            } else if (c2419b0.mo8853D() == 86) {
                this.f8901g = 1;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8901g = 0;
        this.f8906l = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8898d = abstractC1944l.mo7663f(c1991d.mo7791c(), 1);
        this.f8899e = c1991d.mo7790b();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8905k = j;
    }
}
