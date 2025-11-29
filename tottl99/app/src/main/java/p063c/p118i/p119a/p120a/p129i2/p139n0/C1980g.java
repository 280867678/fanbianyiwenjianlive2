package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1690l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.n0.g */
/* loaded from: classes.dex */
public final class C1980g implements AbstractC1999o {

    /* renamed from: a */
    private final C2417a0 f8632a;

    /* renamed from: b */
    private final C2419b0 f8633b;

    /* renamed from: c */
    private final String f8634c;

    /* renamed from: d */
    private String f8635d;

    /* renamed from: e */
    private AbstractC1849b0 f8636e;

    /* renamed from: f */
    private int f8637f;

    /* renamed from: g */
    private int f8638g;

    /* renamed from: h */
    private boolean f8639h;

    /* renamed from: i */
    private long f8640i;

    /* renamed from: j */
    private C2503v0 f8641j;

    /* renamed from: k */
    private int f8642k;

    /* renamed from: l */
    private long f8643l;

    public C1980g() {
        this(null);
    }

    public C1980g(String str) {
        C2417a0 c2417a0 = new C2417a0(new byte[128]);
        this.f8632a = c2417a0;
        this.f8633b = new C2419b0(c2417a0.f10391a);
        this.f8637f = 0;
        this.f8634c = str;
    }

    /* renamed from: a */
    private boolean m9529a(C2419b0 c2419b0, byte[] bArr, int i) {
        int min = Math.min(c2419b0.mo8867a(), i - this.f8638g);
        c2419b0.mo8876j(bArr, this.f8638g, min);
        int i2 = this.f8638g + min;
        this.f8638g = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m9530g() {
        this.f8632a.mo8845p(0);
        C1690l.C1692b m8135e = C1690l.m8135e(this.f8632a);
        C2503v0 c2503v0 = this.f8641j;
        if (c2503v0 == null || m8135e.f7494d != c2503v0.f10675y || m8135e.f7493c != c2503v0.f10676z || !C2458p0.m11948b(m8135e.f7491a, c2503v0.f10662l)) {
            C2503v0 mo9050E = new C2503v0.C2505b().mo9064S(this.f8635d).mo9076e0(m8135e.f7491a).mo9053H(m8135e.f7494d).mo9077f0(m8135e.f7493c).mo9067V(this.f8634c).mo9050E();
            this.f8641j = mo9050E;
            this.f8636e.mo7626e(mo9050E);
        }
        this.f8642k = m8135e.f7495e;
        this.f8640i = (m8135e.f7496f * 1000000) / this.f8641j.f10676z;
    }

    /* renamed from: h */
    private boolean m9531h(C2419b0 c2419b0) {
        while (true) {
            boolean z = false;
            if (c2419b0.mo8867a() > 0) {
                if (!this.f8639h) {
                    if (c2419b0.mo8853D() != 11) {
                        this.f8639h = z;
                    }
                    z = true;
                    this.f8639h = z;
                } else {
                    int mo8853D = c2419b0.mo8853D();
                    if (mo8853D == 119) {
                        this.f8639h = false;
                        return true;
                    }
                    if (mo8853D != 11) {
                        this.f8639h = z;
                    }
                    z = true;
                    this.f8639h = z;
                }
            } else {
                return false;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        C2427f.m11769h(this.f8636e);
        while (c2419b0.mo8867a() > 0) {
            int i = this.f8637f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(c2419b0.mo8867a(), this.f8642k - this.f8638g);
                        this.f8636e.mo7624c(c2419b0, min);
                        int i2 = this.f8638g + min;
                        this.f8638g = i2;
                        int i3 = this.f8642k;
                        if (i2 == i3) {
                            this.f8636e.mo7625d(this.f8643l, 1, i3, 0, null);
                            this.f8643l += this.f8640i;
                            this.f8637f = 0;
                        }
                    }
                } else if (m9529a(c2419b0, this.f8633b.mo8870d(), 128)) {
                    m9530g();
                    this.f8633b.mo8865P(0);
                    this.f8636e.mo7624c(this.f8633b, 128);
                    this.f8637f = 2;
                }
            } else if (m9531h(c2419b0)) {
                this.f8637f = 1;
                this.f8633b.mo8870d()[0] = 11;
                this.f8633b.mo8870d()[1] = 119;
                this.f8638g = 2;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8637f = 0;
        this.f8638g = 0;
        this.f8639h = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8635d = c1991d.mo7790b();
        this.f8636e = abstractC1944l.mo7663f(c1991d.mo7791c(), 1);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8643l = j;
    }
}
