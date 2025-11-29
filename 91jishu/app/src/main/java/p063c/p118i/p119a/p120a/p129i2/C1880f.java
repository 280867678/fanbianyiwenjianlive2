package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.f */
/* loaded from: classes.dex */
public class C1880f implements AbstractC2060y {

    /* renamed from: a */
    private final long f8055a;

    /* renamed from: b */
    private final long f8056b;

    /* renamed from: c */
    private final int f8057c;

    /* renamed from: d */
    private final long f8058d;

    /* renamed from: e */
    private final int f8059e;

    /* renamed from: f */
    private final long f8060f;

    public C1880f(long j, long j2, int i, int i2) {
        long m19508e;
        this.f8055a = j;
        this.f8056b = j2;
        this.f8057c = i2 == -1 ? 1 : i2;
        this.f8059e = i;
        if (j == -1) {
            this.f8058d = -1L;
            m19508e = -9223372036854775807L;
        } else {
            this.f8058d = j - j2;
            m19508e = m19508e(j, j2, i);
        }
        this.f8060f = m19508e;
    }

    /* renamed from: b */
    private long m19510b(long j) {
        int i = this.f8057c;
        return this.f8056b + C2476p0.m17369r((((j * this.f8059e) / 8000000) / i) * i, 0L, this.f8058d - i);
    }

    /* renamed from: e */
    private static long m19508e(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / i;
    }

    /* renamed from: c */
    public long m19509c(long j) {
        return m19508e(j, this.f8056b, this.f8059e);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return this.f8058d != -1;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        if (this.f8058d == -1) {
            return new AbstractC2060y.C2061a(new C2063z(0L, this.f8056b));
        }
        long m19510b = m19510b(j);
        long m19509c = m19509c(m19510b);
        C2063z c2063z = new C2063z(m19509c, m19510b);
        if (m19509c < j) {
            int i = this.f8057c;
            if (i + m19510b < this.f8055a) {
                long j2 = m19510b + i;
                return new AbstractC2060y.C2061a(c2063z, new C2063z(m19509c(j2), j2));
            }
        }
        return new AbstractC2060y.C2061a(c2063z);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f8060f;
    }
}
