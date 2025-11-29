package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.f */
/* loaded from: classes.dex */
public class C1862f implements AbstractC2042y {

    /* renamed from: a */
    private final long f8049a;

    /* renamed from: b */
    private final long f8050b;

    /* renamed from: c */
    private final int f8051c;

    /* renamed from: d */
    private final long f8052d;

    /* renamed from: e */
    private final int f8053e;

    /* renamed from: f */
    private final long f8054f;

    public C1862f(long j, long j2, int i, int i2) {
        long m8931e;
        this.f8049a = j;
        this.f8050b = j2;
        this.f8051c = i2 == -1 ? 1 : i2;
        this.f8053e = i;
        if (j == -1) {
            this.f8052d = -1L;
            m8931e = -9223372036854775807L;
        } else {
            this.f8052d = j - j2;
            m8931e = m8931e(j, j2, i);
        }
        this.f8054f = m8931e;
    }

    /* renamed from: b */
    private long m8930b(long j) {
        int i = this.f8051c;
        return this.f8050b + C2458p0.m11980r((((j * this.f8053e) / 8000000) / i) * i, 0L, this.f8052d - i);
    }

    /* renamed from: e */
    private static long m8931e(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / i;
    }

    /* renamed from: c */
    public long mo7641c(long j) {
        return m8931e(j, this.f8050b, this.f8053e);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return this.f8052d != -1;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        if (this.f8052d == -1) {
            return new AbstractC2042y.C2043a(new C2045z(0L, this.f8050b));
        }
        long m8930b = m8930b(j);
        long mo7641c = mo7641c(m8930b);
        C2045z c2045z = new C2045z(mo7641c, m8930b);
        if (mo7641c < j) {
            int i = this.f8051c;
            if (i + m8930b < this.f8049a) {
                long j2 = m8930b + i;
                return new AbstractC2042y.C2043a(c2045z, new C2045z(mo7641c(j2), j2));
            }
        }
        return new AbstractC2042y.C2043a(c2045z);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8054f;
    }
}
