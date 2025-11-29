package p063c.p120j.p121a.p122a.p131i2.p141n0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.n0.a0 */
/* loaded from: classes.dex */
final class C2009a0 {

    /* renamed from: c */
    private boolean f8620c;

    /* renamed from: d */
    private boolean f8621d;

    /* renamed from: e */
    private boolean f8622e;

    /* renamed from: a */
    private final C2491m0 f8618a = new C2491m0(0);

    /* renamed from: f */
    private long f8623f = -9223372036854775807L;

    /* renamed from: g */
    private long f8624g = -9223372036854775807L;

    /* renamed from: h */
    private long f8625h = -9223372036854775807L;

    /* renamed from: b */
    private final C2461b0 f8619b = new C2461b0();

    /* renamed from: a */
    private static boolean m20141a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* renamed from: b */
    private int m20140b(AbstractC1952k abstractC1952k) {
        this.f8619b.m18619M(C2500p0.f10505f);
        this.f8620c = true;
        abstractC1952k.mo19899k();
        return 0;
    }

    /* renamed from: f */
    private int m20136f(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: h */
    private int m20134h(AbstractC1952k abstractC1952k, C2083x c2083x) {
        int min = (int) Math.min(20000L, abstractC1952k.mo19906b());
        long j = 0;
        if (abstractC1952k.getPosition() != j) {
            c2083x.f9055a = j;
            return 1;
        }
        this.f8619b.m18620L(min);
        abstractC1952k.mo19899k();
        abstractC1952k.mo19896o(this.f8619b.m18611d(), 0, min);
        this.f8623f = m20133i(this.f8619b);
        this.f8621d = true;
        return 0;
    }

    /* renamed from: i */
    private long m20133i(C2461b0 c2461b0) {
        int m18609f = c2461b0.m18609f();
        for (int m18610e = c2461b0.m18610e(); m18610e < m18609f - 3; m18610e++) {
            if (m20136f(c2461b0.m18611d(), m18610e) == 442) {
                c2461b0.m18616P(m18610e + 4);
                long m20130l = m20130l(c2461b0);
                if (m20130l != -9223372036854775807L) {
                    return m20130l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: j */
    private int m20132j(AbstractC1952k abstractC1952k, C2083x c2083x) {
        long mo19906b = abstractC1952k.mo19906b();
        int min = (int) Math.min(20000L, mo19906b);
        long j = mo19906b - min;
        if (abstractC1952k.getPosition() != j) {
            c2083x.f9055a = j;
            return 1;
        }
        this.f8619b.m18620L(min);
        abstractC1952k.mo19899k();
        abstractC1952k.mo19896o(this.f8619b.m18611d(), 0, min);
        this.f8624g = m20131k(this.f8619b);
        this.f8622e = true;
        return 0;
    }

    /* renamed from: k */
    private long m20131k(C2461b0 c2461b0) {
        int m18610e = c2461b0.m18610e();
        for (int m18609f = c2461b0.m18609f() - 4; m18609f >= m18610e; m18609f--) {
            if (m20136f(c2461b0.m18611d(), m18609f) == 442) {
                c2461b0.m18616P(m18609f + 4);
                long m20130l = m20130l(c2461b0);
                if (m20130l != -9223372036854775807L) {
                    return m20130l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: l */
    public static long m20130l(C2461b0 c2461b0) {
        int m18610e = c2461b0.m18610e();
        if (c2461b0.m18614a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c2461b0.m18605j(bArr, 0, 9);
        c2461b0.m18616P(m18610e);
        if (m20141a(bArr)) {
            return m20129m(bArr);
        }
        return -9223372036854775807L;
    }

    /* renamed from: m */
    private static long m20129m(byte[] bArr) {
        return (((bArr[0] & 56) >> 3) << 30) | ((bArr[0] & 3) << 28) | ((bArr[1] & 255) << 20) | (((bArr[2] & 248) >> 3) << 15) | ((bArr[2] & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    /* renamed from: c */
    public long m20139c() {
        return this.f8625h;
    }

    /* renamed from: d */
    public C2491m0 m20138d() {
        return this.f8618a;
    }

    /* renamed from: e */
    public boolean m20137e() {
        return this.f8620c;
    }

    /* renamed from: g */
    public int m20135g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        if (!this.f8622e) {
            return m20132j(abstractC1952k, c2083x);
        }
        if (this.f8624g == -9223372036854775807L) {
            return m20140b(abstractC1952k);
        }
        if (!this.f8621d) {
            return m20134h(abstractC1952k, c2083x);
        }
        long j = this.f8623f;
        if (j == -9223372036854775807L) {
            return m20140b(abstractC1952k);
        }
        this.f8625h = this.f8618a.m18494b(this.f8624g) - this.f8618a.m18494b(j);
        return m20140b(abstractC1952k);
    }
}
