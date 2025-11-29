package p063c.p118i.p119a.p120a.p129i2.p140o0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2063z;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.o0.e */
/* loaded from: classes.dex */
final class C2047e implements AbstractC2060y {

    /* renamed from: a */
    private final C2044c f8995a;

    /* renamed from: b */
    private final int f8996b;

    /* renamed from: c */
    private final long f8997c;

    /* renamed from: d */
    private final long f8998d;

    /* renamed from: e */
    private final long f8999e;

    public C2047e(C2044c c2044c, int i, long j, long j2) {
        this.f8995a = c2044c;
        this.f8996b = i;
        this.f8997c = j;
        long j3 = (j2 - j) / c2044c.f8990e;
        this.f8998d = j3;
        this.f8999e = m18933b(j3);
    }

    /* renamed from: b */
    private long m18933b(long j) {
        return C2476p0.m17438I0(j * this.f8996b, 1000000L, this.f8995a.f8988c);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        long m17369r = C2476p0.m17369r((this.f8995a.f8988c * j) / (this.f8996b * 1000000), 0L, this.f8998d - 1);
        long j2 = this.f8997c + (this.f8995a.f8990e * m17369r);
        long m18933b = m18933b(m17369r);
        C2063z c2063z = new C2063z(m18933b, j2);
        if (m18933b >= j || m17369r == this.f8998d - 1) {
            return new AbstractC2060y.C2061a(c2063z);
        }
        long j3 = m17369r + 1;
        return new AbstractC2060y.C2061a(c2063z, new C2063z(m18933b(j3), this.f8997c + (this.f8995a.f8990e * j3)));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f8999e;
    }
}
