package p063c.p120j.p121a.p122a.p131i2.p135h0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.C2079t;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.h0.c */
/* loaded from: classes.dex */
final class C1923c extends C2079t {

    /* renamed from: c */
    private final long f8177c;

    public C1923c(AbstractC1952k abstractC1952k, long j) {
        super(abstractC1952k);
        C2469f.m18571a(abstractC1952k.getPosition() >= j);
        this.f8177c = j;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.C2079t, p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: b */
    public long mo19906b() {
        return super.mo19906b() - this.f8177c;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.C2079t, p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    /* renamed from: f */
    public long mo19903f() {
        return super.mo19903f() - this.f8177c;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.C2079t, p063c.p120j.p121a.p122a.p131i2.AbstractC1952k
    public long getPosition() {
        return super.getPosition() - this.f8177c;
    }
}
