package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1693m;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.n0.i */
/* loaded from: classes.dex */
public final class C1986i implements AbstractC1999o {

    /* renamed from: a */
    private final C2417a0 f8684a;

    /* renamed from: b */
    private final C2419b0 f8685b;

    /* renamed from: c */
    private final String f8686c;

    /* renamed from: d */
    private String f8687d;

    /* renamed from: e */
    private AbstractC1849b0 f8688e;

    /* renamed from: f */
    private int f8689f;

    /* renamed from: g */
    private int f8690g;

    /* renamed from: h */
    private boolean f8691h;

    /* renamed from: i */
    private boolean f8692i;

    /* renamed from: j */
    private long f8693j;

    /* renamed from: k */
    private C2503v0 f8694k;

    /* renamed from: l */
    private int f8695l;

    /* renamed from: m */
    private long f8696m;

    public C1986i() {
        this(null);
    }

    public C1986i(String str) {
        C2417a0 c2417a0 = new C2417a0(new byte[16]);
        this.f8684a = c2417a0;
        this.f8685b = new C2419b0(c2417a0.f10391a);
        this.f8689f = 0;
        this.f8690g = 0;
        this.f8691h = false;
        this.f8692i = false;
        this.f8686c = str;
    }

    /* renamed from: a */
    private boolean m9581a(C2419b0 c2419b0, byte[] bArr, int i) {
        int min = Math.min(c2419b0.mo8867a(), i - this.f8690g);
        c2419b0.mo8876j(bArr, this.f8690g, min);
        int i2 = this.f8690g + min;
        this.f8690g = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m9582g() {
        this.f8684a.mo8845p(0);
        C1693m.C1695b m8143d = C1693m.m8143d(this.f8684a);
        C2503v0 c2503v0 = this.f8694k;
        if (c2503v0 == null || m8143d.f7500c != c2503v0.f10675y || m8143d.f7499b != c2503v0.f10676z || !"audio/ac4".equals(c2503v0.f10662l)) {
            C2503v0 mo9050E = new C2503v0.C2505b().mo9064S(this.f8687d).mo9076e0("audio/ac4").mo9053H(m8143d.f7500c).mo9077f0(m8143d.f7499b).mo9067V(this.f8686c).mo9050E();
            this.f8694k = mo9050E;
            this.f8688e.mo7626e(mo9050E);
        }
        this.f8695l = m8143d.f7501d;
        this.f8693j = (m8143d.f7502e * 1000000) / this.f8694k.f10676z;
    }

    /* renamed from: h */
    private boolean m9583h(C2419b0 c2419b0) {
        boolean z;
        int mo8853D;
        while (true) {
            z = false;
            if (c2419b0.mo8867a() <= 0) {
                return false;
            }
            if (!this.f8691h) {
                if (c2419b0.mo8853D() == 172) {
                    z = true;
                }
                this.f8691h = z;
            } else {
                mo8853D = c2419b0.mo8853D();
                this.f8691h = mo8853D == 172;
                if (mo8853D == 64 || mo8853D == 65) {
                    break;
                }
            }
        }
        if (mo8853D == 65) {
            z = true;
        }
        this.f8692i = z;
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        C2427f.m11769h(this.f8688e);
        while (c2419b0.mo8867a() > 0) {
            int i = this.f8689f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(c2419b0.mo8867a(), this.f8695l - this.f8690g);
                        this.f8688e.mo7624c(c2419b0, min);
                        int i2 = this.f8690g + min;
                        this.f8690g = i2;
                        int i3 = this.f8695l;
                        if (i2 == i3) {
                            this.f8688e.mo7625d(this.f8696m, 1, i3, 0, null);
                            this.f8696m += this.f8693j;
                            this.f8689f = 0;
                        }
                    }
                } else if (m9581a(c2419b0, this.f8685b.mo8870d(), 16)) {
                    m9582g();
                    this.f8685b.mo8865P(0);
                    this.f8688e.mo7624c(this.f8685b, 16);
                    this.f8689f = 2;
                }
            } else if (m9583h(c2419b0)) {
                this.f8689f = 1;
                this.f8685b.mo8870d()[0] = -84;
                this.f8685b.mo8870d()[1] = (byte) (this.f8692i ? 65 : 64);
                this.f8690g = 2;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8689f = 0;
        this.f8690g = 0;
        this.f8691h = false;
        this.f8692i = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8687d = c1991d.mo7790b();
        this.f8688e = abstractC1944l.mo7663f(c1991d.mo7791c(), 1);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8696m = j;
    }
}
