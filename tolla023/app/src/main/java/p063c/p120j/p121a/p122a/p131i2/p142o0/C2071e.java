package p063c.p120j.p121a.p122a.p131i2.p142o0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2087z;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.o0.e */
/* loaded from: classes.dex */
final class C2071e implements AbstractC2084y {

    /* renamed from: a */
    private final C2068c f9023a;

    /* renamed from: b */
    private final int f9024b;

    /* renamed from: c */
    private final long f9025c;

    /* renamed from: d */
    private final long f9026d;

    /* renamed from: e */
    private final long f9027e;

    public C2071e(C2068c c2068c, int i, long j, long j2) {
        this.f9023a = c2068c;
        this.f9024b = i;
        this.f9025c = j;
        long j3 = (j2 - j) / c2068c.f9018e;
        this.f9026d = j3;
        this.f9027e = m19940b(j3);
    }

    /* renamed from: b */
    private long m19940b(long j) {
        return C2500p0.m18445I0(j * this.f9024b, 1000000L, this.f9023a.f9016c);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        long m18376r = C2500p0.m18376r((this.f9023a.f9016c * j) / (this.f9024b * 1000000), 0L, this.f9026d - 1);
        long j2 = this.f9025c + (this.f9023a.f9018e * m18376r);
        long m19940b = m19940b(m18376r);
        C2087z c2087z = new C2087z(m19940b, j2);
        if (m19940b >= j || m18376r == this.f9026d - 1) {
            return new AbstractC2084y.C2085a(c2087z);
        }
        long j3 = m18376r + 1;
        return new AbstractC2084y.C2085a(c2087z, new C2087z(m19940b(j3), this.f9025c + (this.f9023a.f9018e * j3)));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f9027e;
    }
}
