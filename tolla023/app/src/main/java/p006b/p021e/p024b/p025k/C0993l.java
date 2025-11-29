package p006b.p021e.p024b.p025k;

import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.p026n.C0996b;

/* renamed from: b.e.b.k.l */
/* loaded from: classes.dex */
public class C0993l extends C0991j {

    /* renamed from: P0 */
    private int f5298P0 = 0;

    /* renamed from: Q0 */
    private int f5299Q0 = 0;

    /* renamed from: R0 */
    private int f5300R0 = 0;

    /* renamed from: S0 */
    private int f5301S0 = 0;

    /* renamed from: T0 */
    private int f5302T0 = 0;

    /* renamed from: U0 */
    private int f5303U0 = 0;

    /* renamed from: V0 */
    private int f5304V0 = 0;

    /* renamed from: W0 */
    private int f5305W0 = 0;

    /* renamed from: X0 */
    private boolean f5306X0 = false;

    /* renamed from: Y0 */
    private int f5307Y0 = 0;

    /* renamed from: Z0 */
    private int f5308Z0 = 0;

    /* renamed from: a1 */
    protected C0996b.C0997a f5309a1 = new C0996b.C0997a();

    /* renamed from: b1 */
    C0996b.AbstractC0998b f5310b1 = null;

    /* renamed from: A1 */
    public void m23175A1(int i) {
        this.f5298P0 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0991j, p006b.p021e.p024b.p025k.AbstractC0990i
    /* renamed from: c */
    public void mo23174c(C0985f c0985f) {
        m23172h1();
    }

    /* renamed from: g1 */
    public void m23173g1(boolean z) {
        int i = this.f5302T0;
        if (i > 0 || this.f5303U0 > 0) {
            if (z) {
                this.f5304V0 = this.f5303U0;
                this.f5305W0 = i;
                return;
            }
            this.f5304V0 = i;
            this.f5305W0 = this.f5303U0;
        }
    }

    /* renamed from: h1 */
    public void m23172h1() {
        for (int i = 0; i < this.f5296O0; i++) {
            C0982e c0982e = this.f5295N0[i];
            if (c0982e != null) {
                c0982e.m23363I0(true);
            }
        }
    }

    /* renamed from: i1 */
    public int m23171i1() {
        return this.f5308Z0;
    }

    /* renamed from: j1 */
    public int m23170j1() {
        return this.f5307Y0;
    }

    /* renamed from: k1 */
    public int m23169k1() {
        return this.f5299Q0;
    }

    /* renamed from: l1 */
    public int m23168l1() {
        return this.f5304V0;
    }

    /* renamed from: m1 */
    public int m23167m1() {
        return this.f5305W0;
    }

    /* renamed from: n1 */
    public int m23166n1() {
        return this.f5298P0;
    }

    /* renamed from: o1 */
    public void mo23165o1(int i, int i2, int i3, int i4) {
    }

    /* renamed from: p1 */
    public void m23164p1(C0982e c0982e, C0982e.EnumC0984b enumC0984b, int i, C0982e.EnumC0984b enumC0984b2, int i2) {
        while (this.f5310b1 == null && m23358L() != null) {
            this.f5310b1 = ((C0985f) m23358L()).m23258v1();
        }
        C0996b.C0997a c0997a = this.f5309a1;
        c0997a.f5318d = enumC0984b;
        c0997a.f5319e = enumC0984b2;
        c0997a.f5320f = i;
        c0997a.f5321g = i2;
        this.f5310b1.mo23140b(c0982e, c0997a);
        c0982e.m23331Y0(this.f5309a1.f5322h);
        c0982e.m23286z0(this.f5309a1.f5323i);
        c0982e.m23288y0(this.f5309a1.f5325k);
        c0982e.m23307o0(this.f5309a1.f5324j);
    }

    /* renamed from: q1 */
    public boolean m23163q1() {
        C0982e c0982e = this.f5158W;
        C0996b.AbstractC0998b m23258v1 = c0982e != null ? ((C0985f) c0982e).m23258v1() : null;
        if (m23258v1 == null) {
            return false;
        }
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= this.f5296O0) {
                return true;
            }
            C0982e c0982e2 = this.f5295N0[i];
            if (c0982e2 != null && !(c0982e2 instanceof C0988h)) {
                C0982e.EnumC0984b m23295v = c0982e2.m23295v(0);
                C0982e.EnumC0984b m23295v2 = c0982e2.m23295v(1);
                C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                if (m23295v != enumC0984b || c0982e2.f5193q == 1 || m23295v2 != enumC0984b || c0982e2.f5195r == 1) {
                    z = false;
                }
                if (!z) {
                    if (m23295v == enumC0984b) {
                        m23295v = C0982e.EnumC0984b.WRAP_CONTENT;
                    }
                    if (m23295v2 == enumC0984b) {
                        m23295v2 = C0982e.EnumC0984b.WRAP_CONTENT;
                    }
                    C0996b.C0997a c0997a = this.f5309a1;
                    c0997a.f5318d = m23295v;
                    c0997a.f5319e = m23295v2;
                    c0997a.f5320f = c0982e2.m23340U();
                    this.f5309a1.f5321g = c0982e2.m23289y();
                    m23258v1.mo23140b(c0982e2, this.f5309a1);
                    c0982e2.m23331Y0(this.f5309a1.f5322h);
                    c0982e2.m23286z0(this.f5309a1.f5323i);
                    c0982e2.m23307o0(this.f5309a1.f5324j);
                }
            }
            i++;
        }
    }

    /* renamed from: r1 */
    public boolean m23162r1() {
        return this.f5306X0;
    }

    /* renamed from: s1 */
    public void m23161s1(boolean z) {
        this.f5306X0 = z;
    }

    /* renamed from: t1 */
    public void m23160t1(int i, int i2) {
        this.f5307Y0 = i;
        this.f5308Z0 = i2;
    }

    /* renamed from: u1 */
    public void m23159u1(int i) {
        this.f5300R0 = i;
        this.f5298P0 = i;
        this.f5301S0 = i;
        this.f5299Q0 = i;
        this.f5302T0 = i;
        this.f5303U0 = i;
    }

    /* renamed from: v1 */
    public void m23158v1(int i) {
        this.f5299Q0 = i;
    }

    /* renamed from: w1 */
    public void m23157w1(int i) {
        this.f5303U0 = i;
    }

    /* renamed from: x1 */
    public void m23156x1(int i) {
        this.f5300R0 = i;
        this.f5304V0 = i;
    }

    /* renamed from: y1 */
    public void m23155y1(int i) {
        this.f5301S0 = i;
        this.f5305W0 = i;
    }

    /* renamed from: z1 */
    public void m23154z1(int i) {
        this.f5302T0 = i;
        this.f5304V0 = i;
        this.f5305W0 = i;
    }
}
