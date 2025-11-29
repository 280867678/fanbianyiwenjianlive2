package p006b.p021e.p024b.p025k;

import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.p026n.C0988b;

/* renamed from: b.e.b.k.l */
/* loaded from: classes.dex */
public class C0985l extends C0983j {

    /* renamed from: P0 */
    private int f5313P0 = 0;

    /* renamed from: Q0 */
    private int f5314Q0 = 0;

    /* renamed from: R0 */
    private int f5315R0 = 0;

    /* renamed from: S0 */
    private int f5316S0 = 0;

    /* renamed from: T0 */
    private int f5317T0 = 0;

    /* renamed from: U0 */
    private int f5318U0 = 0;

    /* renamed from: V0 */
    private int f5319V0 = 0;

    /* renamed from: W0 */
    private int f5320W0 = 0;

    /* renamed from: X0 */
    private boolean f5321X0 = false;

    /* renamed from: Y0 */
    private int f5322Y0 = 0;

    /* renamed from: Z0 */
    private int f5323Z0 = 0;

    /* renamed from: a1 */
    protected C0988b.C0989a f5324a1 = new C0988b.C0989a();

    /* renamed from: b1 */
    C0988b.AbstractC0990b f5325b1 = null;

    /* renamed from: A1 */
    public void m22130A1(int i) {
        this.f5313P0 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0983j, p006b.p021e.p024b.p025k.AbstractC0982i
    /* renamed from: c */
    public void mo22129c(C0977f c0977f) {
        m22127h1();
    }

    /* renamed from: g1 */
    public void m22128g1(boolean z) {
        int i = this.f5317T0;
        if (i > 0 || this.f5318U0 > 0) {
            if (z) {
                this.f5319V0 = this.f5318U0;
                this.f5320W0 = i;
                return;
            }
            this.f5319V0 = i;
            this.f5320W0 = this.f5318U0;
        }
    }

    /* renamed from: h1 */
    public void m22127h1() {
        for (int i = 0; i < this.f5311O0; i++) {
            C0974e c0974e = this.f5310N0[i];
            if (c0974e != null) {
                c0974e.m22318I0(true);
            }
        }
    }

    /* renamed from: i1 */
    public int m22126i1() {
        return this.f5323Z0;
    }

    /* renamed from: j1 */
    public int m22125j1() {
        return this.f5322Y0;
    }

    /* renamed from: k1 */
    public int m22124k1() {
        return this.f5314Q0;
    }

    /* renamed from: l1 */
    public int m22123l1() {
        return this.f5319V0;
    }

    /* renamed from: m1 */
    public int m22122m1() {
        return this.f5320W0;
    }

    /* renamed from: n1 */
    public int m22121n1() {
        return this.f5313P0;
    }

    /* renamed from: o1 */
    public void mo22120o1(int i, int i2, int i3, int i4) {
    }

    /* renamed from: p1 */
    public void m22119p1(C0974e c0974e, C0974e.EnumC0976b enumC0976b, int i, C0974e.EnumC0976b enumC0976b2, int i2) {
        while (this.f5325b1 == null && m22313L() != null) {
            this.f5325b1 = ((C0977f) m22313L()).m22213v1();
        }
        C0988b.C0989a c0989a = this.f5324a1;
        c0989a.f5333d = enumC0976b;
        c0989a.f5334e = enumC0976b2;
        c0989a.f5335f = i;
        c0989a.f5336g = i2;
        this.f5325b1.mo22095b(c0974e, c0989a);
        c0974e.m22286Y0(this.f5324a1.f5337h);
        c0974e.m22241z0(this.f5324a1.f5338i);
        c0974e.m22243y0(this.f5324a1.f5340k);
        c0974e.m22262o0(this.f5324a1.f5339j);
    }

    /* renamed from: q1 */
    public boolean m22118q1() {
        C0974e c0974e = this.f5173W;
        C0988b.AbstractC0990b m22213v1 = c0974e != null ? ((C0977f) c0974e).m22213v1() : null;
        if (m22213v1 == null) {
            return false;
        }
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= this.f5311O0) {
                return true;
            }
            C0974e c0974e2 = this.f5310N0[i];
            if (c0974e2 != null && !(c0974e2 instanceof C0980h)) {
                C0974e.EnumC0976b m22250v = c0974e2.m22250v(0);
                C0974e.EnumC0976b m22250v2 = c0974e2.m22250v(1);
                C0974e.EnumC0976b enumC0976b = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                if (m22250v != enumC0976b || c0974e2.f5208q == 1 || m22250v2 != enumC0976b || c0974e2.f5210r == 1) {
                    z = false;
                }
                if (!z) {
                    if (m22250v == enumC0976b) {
                        m22250v = C0974e.EnumC0976b.WRAP_CONTENT;
                    }
                    if (m22250v2 == enumC0976b) {
                        m22250v2 = C0974e.EnumC0976b.WRAP_CONTENT;
                    }
                    C0988b.C0989a c0989a = this.f5324a1;
                    c0989a.f5333d = m22250v;
                    c0989a.f5334e = m22250v2;
                    c0989a.f5335f = c0974e2.m22295U();
                    this.f5324a1.f5336g = c0974e2.m22244y();
                    m22213v1.mo22095b(c0974e2, this.f5324a1);
                    c0974e2.m22286Y0(this.f5324a1.f5337h);
                    c0974e2.m22241z0(this.f5324a1.f5338i);
                    c0974e2.m22262o0(this.f5324a1.f5339j);
                }
            }
            i++;
        }
    }

    /* renamed from: r1 */
    public boolean m22117r1() {
        return this.f5321X0;
    }

    /* renamed from: s1 */
    public void m22116s1(boolean z) {
        this.f5321X0 = z;
    }

    /* renamed from: t1 */
    public void m22115t1(int i, int i2) {
        this.f5322Y0 = i;
        this.f5323Z0 = i2;
    }

    /* renamed from: u1 */
    public void m22114u1(int i) {
        this.f5315R0 = i;
        this.f5313P0 = i;
        this.f5316S0 = i;
        this.f5314Q0 = i;
        this.f5317T0 = i;
        this.f5318U0 = i;
    }

    /* renamed from: v1 */
    public void m22113v1(int i) {
        this.f5314Q0 = i;
    }

    /* renamed from: w1 */
    public void m22112w1(int i) {
        this.f5318U0 = i;
    }

    /* renamed from: x1 */
    public void m22111x1(int i) {
        this.f5315R0 = i;
        this.f5319V0 = i;
    }

    /* renamed from: y1 */
    public void m22110y1(int i) {
        this.f5316S0 = i;
        this.f5320W0 = i;
    }

    /* renamed from: z1 */
    public void m22109z1(int i) {
        this.f5317T0 = i;
        this.f5319V0 = i;
        this.f5320W0 = i;
    }
}
