package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.n0.a0 */
/* loaded from: classes.dex */
final class C1985a0 {

    /* renamed from: c */
    private boolean f8592c;

    /* renamed from: d */
    private boolean f8593d;

    /* renamed from: e */
    private boolean f8594e;

    /* renamed from: a */
    private final C2467m0 f8590a = new C2467m0(0);

    /* renamed from: f */
    private long f8595f = -9223372036854775807L;

    /* renamed from: g */
    private long f8596g = -9223372036854775807L;

    /* renamed from: h */
    private long f8597h = -9223372036854775807L;

    /* renamed from: b */
    private final C2437b0 f8591b = new C2437b0();

    /* renamed from: a */
    private static boolean m19134a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* renamed from: b */
    private int m19133b(AbstractC1928k abstractC1928k) {
        this.f8591b.m17612M(C2476p0.f10477f);
        this.f8592c = true;
        abstractC1928k.mo18892k();
        return 0;
    }

    /* renamed from: f */
    private int m19129f(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: h */
    private int m19127h(AbstractC1928k abstractC1928k, C2059x c2059x) {
        int min = (int) Math.min(20000L, abstractC1928k.mo18899b());
        long j = 0;
        if (abstractC1928k.getPosition() != j) {
            c2059x.f9027a = j;
            return 1;
        }
        this.f8591b.m17613L(min);
        abstractC1928k.mo18892k();
        abstractC1928k.mo18889o(this.f8591b.m17604d(), 0, min);
        this.f8595f = m19126i(this.f8591b);
        this.f8593d = true;
        return 0;
    }

    /* renamed from: i */
    private long m19126i(C2437b0 c2437b0) {
        int m17602f = c2437b0.m17602f();
        for (int m17603e = c2437b0.m17603e(); m17603e < m17602f - 3; m17603e++) {
            if (m19129f(c2437b0.m17604d(), m17603e) == 442) {
                c2437b0.m17609P(m17603e + 4);
                long m19123l = m19123l(c2437b0);
                if (m19123l != -9223372036854775807L) {
                    return m19123l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: j */
    private int m19125j(AbstractC1928k abstractC1928k, C2059x c2059x) {
        long mo18899b = abstractC1928k.mo18899b();
        int min = (int) Math.min(20000L, mo18899b);
        long j = mo18899b - min;
        if (abstractC1928k.getPosition() != j) {
            c2059x.f9027a = j;
            return 1;
        }
        this.f8591b.m17613L(min);
        abstractC1928k.mo18892k();
        abstractC1928k.mo18889o(this.f8591b.m17604d(), 0, min);
        this.f8596g = m19124k(this.f8591b);
        this.f8594e = true;
        return 0;
    }

    /* renamed from: k */
    private long m19124k(C2437b0 c2437b0) {
        int m17603e = c2437b0.m17603e();
        for (int m17602f = c2437b0.m17602f() - 4; m17602f >= m17603e; m17602f--) {
            if (m19129f(c2437b0.m17604d(), m17602f) == 442) {
                c2437b0.m17609P(m17602f + 4);
                long m19123l = m19123l(c2437b0);
                if (m19123l != -9223372036854775807L) {
                    return m19123l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: l */
    public static long m19123l(C2437b0 c2437b0) {
        int m17603e = c2437b0.m17603e();
        if (c2437b0.m17607a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c2437b0.m17598j(bArr, 0, 9);
        c2437b0.m17609P(m17603e);
        if (m19134a(bArr)) {
            return m19122m(bArr);
        }
        return -9223372036854775807L;
    }

    /* renamed from: m */
    private static long m19122m(byte[] bArr) {
        return (((bArr[0] & 56) >> 3) << 30) | ((bArr[0] & 3) << 28) | ((bArr[1] & 255) << 20) | (((bArr[2] & 248) >> 3) << 15) | ((bArr[2] & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    /* renamed from: c */
    public long m19132c() {
        return this.f8597h;
    }

    /* renamed from: d */
    public C2467m0 m19131d() {
        return this.f8590a;
    }

    /* renamed from: e */
    public boolean m19130e() {
        return this.f8592c;
    }

    /* renamed from: g */
    public int m19128g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        if (!this.f8594e) {
            return m19125j(abstractC1928k, c2059x);
        }
        if (this.f8596g == -9223372036854775807L) {
            return m19133b(abstractC1928k);
        }
        if (!this.f8593d) {
            return m19127h(abstractC1928k, c2059x);
        }
        long j = this.f8595f;
        if (j == -9223372036854775807L) {
            return m19133b(abstractC1928k);
        }
        this.f8597h = this.f8590a.m17487b(this.f8596g) - this.f8590a.m17487b(j);
        return m19133b(abstractC1928k);
    }
}
