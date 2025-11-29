package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1708l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.n0.g */
/* loaded from: classes.dex */
public final class C1998g implements AbstractC2017o {

    /* renamed from: a */
    private final C2435a0 f8638a;

    /* renamed from: b */
    private final C2437b0 f8639b;

    /* renamed from: c */
    private final String f8640c;

    /* renamed from: d */
    private String f8641d;

    /* renamed from: e */
    private AbstractC1867b0 f8642e;

    /* renamed from: f */
    private int f8643f;

    /* renamed from: g */
    private int f8644g;

    /* renamed from: h */
    private boolean f8645h;

    /* renamed from: i */
    private long f8646i;

    /* renamed from: j */
    private C2521v0 f8647j;

    /* renamed from: k */
    private int f8648k;

    /* renamed from: l */
    private long f8649l;

    public C1998g() {
        this(null);
    }

    public C1998g(String str) {
        C2435a0 c2435a0 = new C2435a0(new byte[128]);
        this.f8638a = c2435a0;
        this.f8639b = new C2437b0(c2435a0.f10397a);
        this.f8643f = 0;
        this.f8640c = str;
    }

    /* renamed from: a */
    private boolean m19111a(C2437b0 c2437b0, byte[] bArr, int i) {
        int min = Math.min(c2437b0.m17607a(), i - this.f8644g);
        c2437b0.m17598j(bArr, this.f8644g, min);
        int i2 = this.f8644g + min;
        this.f8644g = i2;
        return i2 == i;
    }

    @RequiresNonNull({"output"})
    /* renamed from: g */
    private void m19110g() {
        this.f8638a.m17628p(0);
        C1708l.C1710b m20099e = C1708l.m20099e(this.f8638a);
        C2521v0 c2521v0 = this.f8647j;
        if (c2521v0 == null || m20099e.f7500d != c2521v0.f10681y || m20099e.f7499c != c2521v0.f10682z || !C2476p0.m17401b(m20099e.f7497a, c2521v0.f10668l)) {
            C2521v0 m17038E = new C2521v0.C2523b().m17024S(this.f8641d).m17007e0(m20099e.f7497a).m17035H(m20099e.f7500d).m17005f0(m20099e.f7499c).m17021V(this.f8640c).m17038E();
            this.f8647j = m17038E;
            this.f8642e.mo11880e(m17038E);
        }
        this.f8648k = m20099e.f7501e;
        this.f8646i = (m20099e.f7502f * 1000000) / this.f8647j.f10682z;
    }

    /* renamed from: h */
    private boolean m19109h(C2437b0 c2437b0) {
        while (true) {
            boolean z = false;
            if (c2437b0.m17607a() > 0) {
                if (!this.f8645h) {
                    if (c2437b0.m17621D() != 11) {
                        this.f8645h = z;
                    }
                    z = true;
                    this.f8645h = z;
                } else {
                    int m17621D = c2437b0.m17621D();
                    if (m17621D == 119) {
                        this.f8645h = false;
                        return true;
                    }
                    if (m17621D != 11) {
                        this.f8645h = z;
                    }
                    z = true;
                    this.f8645h = z;
                }
            } else {
                return false;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        C2445f.m17557h(this.f8642e);
        while (c2437b0.m17607a() > 0) {
            int i = this.f8643f;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(c2437b0.m17607a(), this.f8648k - this.f8644g);
                        this.f8642e.mo11881c(c2437b0, min);
                        int i2 = this.f8644g + min;
                        this.f8644g = i2;
                        int i3 = this.f8648k;
                        if (i2 == i3) {
                            this.f8642e.mo11875d(this.f8649l, 1, i3, 0, null);
                            this.f8649l += this.f8646i;
                            this.f8643f = 0;
                        }
                    }
                } else if (m19111a(c2437b0, this.f8639b.m17604d(), 128)) {
                    m19110g();
                    this.f8639b.m17609P(0);
                    this.f8642e.mo11881c(this.f8639b, 128);
                    this.f8643f = 2;
                }
            } else if (m19109h(c2437b0)) {
                this.f8643f = 1;
                this.f8639b.m17604d()[0] = 11;
                this.f8639b.m17604d()[1] = 119;
                this.f8644g = 2;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8643f = 0;
        this.f8644g = 0;
        this.f8645h = false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8641d = c2009d.m19072b();
        this.f8642e = abstractC1962l.mo11906f(c2009d.m19071c(), 1);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8649l = j;
    }
}
