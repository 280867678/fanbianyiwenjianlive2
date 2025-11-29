package p063c.p118i.p119a.p120a.p129i2.p133h0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2063z;

/* renamed from: c.i.a.a.i2.h0.d */
/* loaded from: classes.dex */
public final class C1900d implements AbstractC1962l {

    /* renamed from: a */
    private final long f8150a;

    /* renamed from: b */
    private final AbstractC1962l f8151b;

    /* renamed from: c.i.a.a.i2.h0.d$a */
    /* loaded from: classes.dex */
    class C1901a implements AbstractC2060y {

        /* renamed from: a */
        final /* synthetic */ AbstractC2060y f8152a;

        C1901a(AbstractC2060y abstractC2060y) {
            this.f8152a = abstractC2060y;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: f */
        public boolean mo18883f() {
            return this.f8152a.mo18883f();
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: h */
        public AbstractC2060y.C2061a mo18882h(long j) {
            AbstractC2060y.C2061a mo18882h = this.f8152a.mo18882h(j);
            C2063z c2063z = mo18882h.f9028a;
            C2063z c2063z2 = new C2063z(c2063z.f9033b, c2063z.f9034c + C1900d.this.f8150a);
            C2063z c2063z3 = mo18882h.f9029b;
            return new AbstractC2060y.C2061a(c2063z2, new C2063z(c2063z3.f9033b, c2063z3.f9034c + C1900d.this.f8150a));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
        /* renamed from: i */
        public long mo18881i() {
            return this.f8152a.mo18881i();
        }
    }

    public C1900d(long j, AbstractC1962l abstractC1962l) {
        this.f8150a = j;
        this.f8151b = abstractC1962l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: f */
    public AbstractC1867b0 mo11906f(int i, int i2) {
        return this.f8151b.mo11906f(i, i2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: i */
    public void mo11902i(AbstractC2060y abstractC2060y) {
        this.f8151b.mo11902i(new C1901a(abstractC2060y));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: o */
    public void mo11894o() {
        this.f8151b.mo11894o();
    }
}
