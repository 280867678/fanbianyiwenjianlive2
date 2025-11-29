package p063c.p118i.p119a.p120a.p129i2.p133h0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.C2037t;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.h0.c */
/* loaded from: classes.dex */
final class C1881c extends C2037t {

    /* renamed from: c */
    private final long f8143c;

    public C1881c(AbstractC1910k abstractC1910k, long j) {
        super(abstractC1910k);
        C2427f.m11762a(abstractC1910k.getPosition() >= j);
        this.f8143c = j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.C2037t, p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: b */
    public long mo7642b() {
        return super.mo7642b() - this.f8143c;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.C2037t, p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    /* renamed from: f */
    public long mo7645f() {
        return super.mo7645f() - this.f8143c;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.C2037t, p063c.p118i.p119a.p120a.p129i2.AbstractC1910k
    public long getPosition() {
        return super.getPosition() - this.f8143c;
    }
}
