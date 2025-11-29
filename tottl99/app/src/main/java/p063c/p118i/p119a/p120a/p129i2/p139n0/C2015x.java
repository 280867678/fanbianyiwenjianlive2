package p063c.p118i.p119a.p120a.p129i2.p139n0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.n0.x */
/* loaded from: classes.dex */
public final class C2015x implements AbstractC1972c0 {

    /* renamed from: a */
    private C2503v0 f8933a;

    /* renamed from: b */
    private C2449m0 f8934b;

    /* renamed from: c */
    private AbstractC1849b0 f8935c;

    public C2015x(String str) {
        this.f8933a = new C2503v0.C2505b().mo9076e0(str).mo9050E();
    }

    @EnsuresNonNull({"timestampAdjuster", "output"})
    /* renamed from: c */
    private void m9756c() {
        C2427f.m11769h(this.f8934b);
        C2458p0.m11962i(this.f8935c);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1972c0
    /* renamed from: a */
    public void mo7771a(C2449m0 c2449m0, AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        this.f8934b = c2449m0;
        c1991d.mo7789a();
        AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(c1991d.mo7791c(), 5);
        this.f8935c = mo7663f;
        mo7663f.mo7626e(this.f8933a);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1972c0
    /* renamed from: b */
    public void mo7772b(C2419b0 c2419b0) {
        m9756c();
        long mo8959e = this.f8934b.mo8959e();
        if (mo8959e == -9223372036854775807L) {
            return;
        }
        C2503v0 c2503v0 = this.f8933a;
        if (mo8959e != c2503v0.f10666p) {
            C2503v0 mo9050E = c2503v0.mo9043l().mo9080i0(mo8959e).mo9050E();
            this.f8933a = mo9050E;
            this.f8935c.mo7626e(mo9050E);
        }
        int mo8867a = c2419b0.mo8867a();
        this.f8935c.mo7624c(c2419b0, mo8867a);
        this.f8935c.mo7625d(this.f8934b.mo8958d(), 1, mo8867a, 0, null);
    }
}
