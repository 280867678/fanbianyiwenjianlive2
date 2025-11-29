package p063c.p118i.p119a.p120a.p129i2.p133h0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2045z;

/* renamed from: c.i.a.a.i2.h0.d */
/* loaded from: classes.dex */
public final class C1882d implements AbstractC1944l {

    /* renamed from: a */
    private final long f8144a;

    /* renamed from: b */
    private final AbstractC1944l f8145b;

    /* renamed from: c.i.a.a.i2.h0.d$a */
    /* loaded from: classes.dex */
    class C1883a implements AbstractC2042y {

        /* renamed from: a */
        final /* synthetic */ AbstractC2042y f8146a;

        C1883a(AbstractC2042y abstractC2042y) {
            this.f8146a = abstractC2042y;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: f */
        public boolean mo7615f() {
            return this.f8146a.mo7615f();
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: h */
        public AbstractC2042y.C2043a mo7616h(long j) {
            AbstractC2042y.C2043a mo7616h = this.f8146a.mo7616h(j);
            C2045z c2045z = mo7616h.f9022a;
            C2045z c2045z2 = new C2045z(c2045z.f9027b, c2045z.f9028c + C1882d.this.f8144a);
            C2045z c2045z3 = mo7616h.f9023b;
            return new AbstractC2042y.C2043a(c2045z2, new C2045z(c2045z3.f9027b, c2045z3.f9028c + C1882d.this.f8144a));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
        /* renamed from: i */
        public long mo7617i() {
            return this.f8146a.mo7617i();
        }
    }

    public C1882d(long j, AbstractC1944l abstractC1944l) {
        this.f8144a = j;
        this.f8145b = abstractC1944l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: f */
    public AbstractC1849b0 mo7663f(int i, int i2) {
        return this.f8145b.mo7663f(i, i2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: i */
    public void mo7664i(AbstractC2042y abstractC2042y) {
        this.f8145b.mo7664i(new C1883a(abstractC2042y));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: o */
    public void mo7665o() {
        this.f8145b.mo7665o();
    }
}
