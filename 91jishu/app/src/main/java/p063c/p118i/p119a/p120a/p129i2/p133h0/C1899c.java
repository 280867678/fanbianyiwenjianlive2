package p063c.p118i.p119a.p120a.p129i2.p133h0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.C2055t;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.h0.c */
/* loaded from: classes.dex */
final class C1899c extends C2055t {

    /* renamed from: c */
    private final long f8149c;

    public C1899c(AbstractC1928k abstractC1928k, long j) {
        super(abstractC1928k);
        C2445f.m17564a(abstractC1928k.getPosition() >= j);
        this.f8149c = j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.C2055t, p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: b */
    public long mo18899b() {
        return super.mo18899b() - this.f8149c;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.C2055t, p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    /* renamed from: f */
    public long mo18896f() {
        return super.mo18896f() - this.f8149c;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.C2055t, p063c.p118i.p119a.p120a.p129i2.AbstractC1928k
    public long getPosition() {
        return super.getPosition() - this.f8149c;
    }
}
