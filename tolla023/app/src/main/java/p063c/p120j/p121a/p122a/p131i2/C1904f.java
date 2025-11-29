package p063c.p120j.p121a.p122a.p131i2;

import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.f */
/* loaded from: classes.dex */
public class C1904f implements AbstractC2084y {

    /* renamed from: a */
    private final long f8083a;

    /* renamed from: b */
    private final long f8084b;

    /* renamed from: c */
    private final int f8085c;

    /* renamed from: d */
    private final long f8086d;

    /* renamed from: e */
    private final int f8087e;

    /* renamed from: f */
    private final long f8088f;

    public C1904f(long j, long j2, int i, int i2) {
        long m20515e;
        this.f8083a = j;
        this.f8084b = j2;
        this.f8085c = i2 == -1 ? 1 : i2;
        this.f8087e = i;
        if (j == -1) {
            this.f8086d = -1L;
            m20515e = -9223372036854775807L;
        } else {
            this.f8086d = j - j2;
            m20515e = m20515e(j, j2, i);
        }
        this.f8088f = m20515e;
    }

    /* renamed from: b */
    private long m20517b(long j) {
        int i = this.f8085c;
        return this.f8084b + C2500p0.m18376r((((j * this.f8087e) / 8000000) / i) * i, 0L, this.f8086d - i);
    }

    /* renamed from: e */
    private static long m20515e(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / i;
    }

    /* renamed from: c */
    public long m20516c(long j) {
        return m20515e(j, this.f8084b, this.f8087e);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return this.f8086d != -1;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        if (this.f8086d == -1) {
            return new AbstractC2084y.C2085a(new C2087z(0L, this.f8084b));
        }
        long m20517b = m20517b(j);
        long m20516c = m20516c(m20517b);
        C2087z c2087z = new C2087z(m20516c, m20517b);
        if (m20516c < j) {
            int i = this.f8085c;
            if (i + m20517b < this.f8083a) {
                long j2 = m20517b + i;
                return new AbstractC2084y.C2085a(c2087z, new C2087z(m20516c(j2), j2));
            }
        }
        return new AbstractC2084y.C2085a(c2087z);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f8088f;
    }
}
