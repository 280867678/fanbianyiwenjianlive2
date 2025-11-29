package p063c.p118i.p119a.p120a.p129i2.p140o0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2045z;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.o0.e */
/* loaded from: classes.dex */
final class C2029e implements AbstractC2042y {

    /* renamed from: a */
    private final C2026c f8989a;

    /* renamed from: b */
    private final int f8990b;

    /* renamed from: c */
    private final long f8991c;

    /* renamed from: d */
    private final long f8992d;

    /* renamed from: e */
    private final long f8993e;

    public C2029e(C2026c c2026c, int i, long j, long j2) {
        this.f8989a = c2026c;
        this.f8990b = i;
        this.f8991c = j;
        long j3 = (j2 - j) / c2026c.f8984e;
        this.f8992d = j3;
        this.f8993e = m9800b(j3);
    }

    /* renamed from: b */
    private long m9800b(long j) {
        return C2458p0.m11911I0(j * this.f8990b, 1000000L, this.f8989a.f8982c);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        long m11980r = C2458p0.m11980r((this.f8989a.f8982c * j) / (this.f8990b * 1000000), 0L, this.f8992d - 1);
        long j2 = this.f8991c + (this.f8989a.f8984e * m11980r);
        long m9800b = m9800b(m11980r);
        C2045z c2045z = new C2045z(m9800b, j2);
        if (m9800b >= j || m11980r == this.f8992d - 1) {
            return new AbstractC2042y.C2043a(c2045z);
        }
        long j3 = m11980r + 1;
        return new AbstractC2042y.C2043a(c2045z, new C2045z(m9800b(j3), this.f8991c + (this.f8989a.f8984e * j3)));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8993e;
    }
}
