package p006b.p021e.p024b.p025k;

import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.p026n.C0970b;

/* renamed from: b.e.b.k.l */
/* loaded from: classes.dex */
public class C0967l extends C0965j {

    /* renamed from: P0 */
    private int f5307P0 = 0;

    /* renamed from: Q0 */
    private int f5308Q0 = 0;

    /* renamed from: R0 */
    private int f5309R0 = 0;

    /* renamed from: S0 */
    private int f5310S0 = 0;

    /* renamed from: T0 */
    private int f5311T0 = 0;

    /* renamed from: U0 */
    private int f5312U0 = 0;

    /* renamed from: V0 */
    private int f5313V0 = 0;

    /* renamed from: W0 */
    private int f5314W0 = 0;

    /* renamed from: X0 */
    private boolean f5315X0 = false;

    /* renamed from: Y0 */
    private int f5316Y0 = 0;

    /* renamed from: Z0 */
    private int f5317Z0 = 0;

    /* renamed from: a1 */
    protected C0970b.C0971a f5318a1 = new C0970b.C0971a();

    /* renamed from: b1 */
    C0970b.AbstractC0972b f5319b1 = null;

    /* renamed from: A1 */
    public void mo5741A1(int i) {
        this.f5307P0 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0965j, p006b.p021e.p024b.p025k.AbstractC0964i
    /* renamed from: c */
    public void mo5738c(C0959f c0959f) {
        mo5743h1();
    }

    /* renamed from: g1 */
    public void mo5742g1(boolean z) {
        int i = this.f5311T0;
        if (i > 0 || this.f5312U0 > 0) {
            if (z) {
                this.f5313V0 = this.f5312U0;
                this.f5314W0 = i;
                return;
            }
            this.f5313V0 = i;
            this.f5314W0 = this.f5312U0;
        }
    }

    /* renamed from: h1 */
    public void mo5743h1() {
        for (int i = 0; i < this.f5305O0; i++) {
            C0956e c0956e = this.f5304N0[i];
            if (c0956e != null) {
                c0956e.mo5592I0(true);
            }
        }
    }

    /* renamed from: i1 */
    public int mo5744i1() {
        return this.f5317Z0;
    }

    /* renamed from: j1 */
    public int mo5745j1() {
        return this.f5316Y0;
    }

    /* renamed from: k1 */
    public int mo5746k1() {
        return this.f5308Q0;
    }

    /* renamed from: l1 */
    public int mo5747l1() {
        return this.f5313V0;
    }

    /* renamed from: m1 */
    public int mo5748m1() {
        return this.f5314W0;
    }

    /* renamed from: n1 */
    public int mo5749n1() {
        return this.f5307P0;
    }

    /* renamed from: o1 */
    public void mo5711o1(int i, int i2, int i3, int i4) {
    }

    /* renamed from: p1 */
    public void mo5750p1(C0956e c0956e, C0956e.EnumC0958b enumC0958b, int i, C0956e.EnumC0958b enumC0958b2, int i2) {
        while (this.f5319b1 == null && mo5597L() != null) {
            this.f5319b1 = ((C0959f) mo5597L()).mo5693v1();
        }
        C0970b.C0971a c0971a = this.f5318a1;
        c0971a.f5327d = enumC0958b;
        c0971a.f5328e = enumC0958b2;
        c0971a.f5329f = i;
        c0971a.f5330g = i2;
        this.f5319b1.mo2414b(c0956e, c0971a);
        c0956e.mo5624Y0(this.f5318a1.f5331h);
        c0956e.mo5671z0(this.f5318a1.f5332i);
        c0956e.mo5669y0(this.f5318a1.f5334k);
        c0956e.mo5649o0(this.f5318a1.f5333j);
    }

    /* renamed from: q1 */
    public boolean mo5751q1() {
        C0956e c0956e = this.f5167W;
        C0970b.AbstractC0972b mo5693v1 = c0956e != null ? ((C0959f) c0956e).mo5693v1() : null;
        if (mo5693v1 == null) {
            return false;
        }
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= this.f5305O0) {
                return true;
            }
            C0956e c0956e2 = this.f5304N0[i];
            if (c0956e2 != null && !(c0956e2 instanceof C0962h)) {
                C0956e.EnumC0958b mo5662v = c0956e2.mo5662v(0);
                C0956e.EnumC0958b mo5662v2 = c0956e2.mo5662v(1);
                C0956e.EnumC0958b enumC0958b = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                if (mo5662v != enumC0958b || c0956e2.f5202q == 1 || mo5662v2 != enumC0958b || c0956e2.f5204r == 1) {
                    z = false;
                }
                if (!z) {
                    if (mo5662v == enumC0958b) {
                        mo5662v = C0956e.EnumC0958b.WRAP_CONTENT;
                    }
                    if (mo5662v2 == enumC0958b) {
                        mo5662v2 = C0956e.EnumC0958b.WRAP_CONTENT;
                    }
                    C0970b.C0971a c0971a = this.f5318a1;
                    c0971a.f5327d = mo5662v;
                    c0971a.f5328e = mo5662v2;
                    c0971a.f5329f = c0956e2.mo5615U();
                    this.f5318a1.f5330g = c0956e2.mo5668y();
                    mo5693v1.mo2414b(c0956e2, this.f5318a1);
                    c0956e2.mo5624Y0(this.f5318a1.f5331h);
                    c0956e2.mo5671z0(this.f5318a1.f5332i);
                    c0956e2.mo5649o0(this.f5318a1.f5333j);
                }
            }
            i++;
        }
    }

    /* renamed from: r1 */
    public boolean mo5752r1() {
        return this.f5315X0;
    }

    /* renamed from: s1 */
    public void mo5753s1(boolean z) {
        this.f5315X0 = z;
    }

    /* renamed from: t1 */
    public void mo5754t1(int i, int i2) {
        this.f5316Y0 = i;
        this.f5317Z0 = i2;
    }

    /* renamed from: u1 */
    public void mo5755u1(int i) {
        this.f5309R0 = i;
        this.f5307P0 = i;
        this.f5310S0 = i;
        this.f5308Q0 = i;
        this.f5311T0 = i;
        this.f5312U0 = i;
    }

    /* renamed from: v1 */
    public void mo5756v1(int i) {
        this.f5308Q0 = i;
    }

    /* renamed from: w1 */
    public void mo5757w1(int i) {
        this.f5312U0 = i;
    }

    /* renamed from: x1 */
    public void mo5758x1(int i) {
        this.f5309R0 = i;
        this.f5313V0 = i;
    }

    /* renamed from: y1 */
    public void mo5759y1(int i) {
        this.f5310S0 = i;
        this.f5314W0 = i;
    }

    /* renamed from: z1 */
    public void mo5760z1(int i) {
        this.f5311T0 = i;
        this.f5313V0 = i;
        this.f5314W0 = i;
    }
}
