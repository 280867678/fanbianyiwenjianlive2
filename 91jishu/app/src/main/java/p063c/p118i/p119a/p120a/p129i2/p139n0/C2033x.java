package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.n0.x */
/* loaded from: classes.dex */
public final class C2033x implements AbstractC1990c0 {

    /* renamed from: a */
    private C2521v0 f8939a;

    /* renamed from: b */
    private C2467m0 f8940b;

    /* renamed from: c */
    private AbstractC1867b0 f8941c;

    public C2033x(String str) {
        this.f8939a = new C2521v0.C2523b().m17007e0(str).m17038E();
    }

    @EnsuresNonNull({"timestampAdjuster", "output"})
    /* renamed from: c */
    private void m18963c() {
        C2445f.m17557h(this.f8940b);
        C2476p0.m17387i(this.f8941c);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1990c0
    /* renamed from: a */
    public void mo18965a(C2467m0 c2467m0, AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        this.f8940b = c2467m0;
        c2009d.m19073a();
        AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(c2009d.m19071c(), 5);
        this.f8941c = mo11906f;
        mo11906f.mo11880e(this.f8939a);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1990c0
    /* renamed from: b */
    public void mo18964b(C2437b0 c2437b0) {
        m18963c();
        long m17484e = this.f8940b.m17484e();
        if (m17484e == -9223372036854775807L) {
            return;
        }
        C2521v0 c2521v0 = this.f8939a;
        if (m17484e != c2521v0.f10672p) {
            C2521v0 m17038E = c2521v0.m17045l().m16999i0(m17484e).m17038E();
            this.f8939a = m17038E;
            this.f8941c.mo11880e(m17038E);
        }
        int m17607a = c2437b0.m17607a();
        this.f8941c.mo11881c(c2437b0, m17607a);
        this.f8941c.mo11875d(this.f8940b.m17485d(), 1, m17607a, 0, null);
    }
}
