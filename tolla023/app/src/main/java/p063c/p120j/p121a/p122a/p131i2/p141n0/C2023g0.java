package p063c.p120j.p121a.p122a.p131i2.p141n0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.n0.g0 */
/* loaded from: classes.dex */
final class C2023g0 {

    /* renamed from: a */
    private final int f8678a;

    /* renamed from: d */
    private boolean f8681d;

    /* renamed from: e */
    private boolean f8682e;

    /* renamed from: f */
    private boolean f8683f;

    /* renamed from: b */
    private final C2491m0 f8679b = new C2491m0(0);

    /* renamed from: g */
    private long f8684g = -9223372036854775807L;

    /* renamed from: h */
    private long f8685h = -9223372036854775807L;

    /* renamed from: i */
    private long f8686i = -9223372036854775807L;

    /* renamed from: c */
    private final C2461b0 f8680c = new C2461b0();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2023g0(int i) {
        this.f8678a = i;
    }

    /* renamed from: a */
    private int m20115a(AbstractC1952k abstractC1952k) {
        this.f8680c.m18619M(C2500p0.f10505f);
        this.f8681d = true;
        abstractC1952k.mo19899k();
        return 0;
    }

    /* renamed from: f */
    private int m20110f(AbstractC1952k abstractC1952k, C2083x c2083x, int i) {
        int min = (int) Math.min(this.f8678a, abstractC1952k.mo19906b());
        long j = 0;
        if (abstractC1952k.getPosition() != j) {
            c2083x.f9055a = j;
            return 1;
        }
        this.f8680c.m18620L(min);
        abstractC1952k.mo19899k();
        abstractC1952k.mo19896o(this.f8680c.m18611d(), 0, min);
        this.f8684g = m20109g(this.f8680c, i);
        this.f8682e = true;
        return 0;
    }

    /* renamed from: g */
    private long m20109g(C2461b0 c2461b0, int i) {
        int m18609f = c2461b0.m18609f();
        for (int m18610e = c2461b0.m18610e(); m18610e < m18609f; m18610e++) {
            if (c2461b0.m18611d()[m18610e] == 71) {
                long m20069b = C2035j0.m20069b(c2461b0, m18610e, i);
                if (m20069b != -9223372036854775807L) {
                    return m20069b;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: h */
    private int m20108h(AbstractC1952k abstractC1952k, C2083x c2083x, int i) {
        long mo19906b = abstractC1952k.mo19906b();
        int min = (int) Math.min(this.f8678a, mo19906b);
        long j = mo19906b - min;
        if (abstractC1952k.getPosition() != j) {
            c2083x.f9055a = j;
            return 1;
        }
        this.f8680c.m18620L(min);
        abstractC1952k.mo19899k();
        abstractC1952k.mo19896o(this.f8680c.m18611d(), 0, min);
        this.f8685h = m20107i(this.f8680c, i);
        this.f8683f = true;
        return 0;
    }

    /* renamed from: i */
    private long m20107i(C2461b0 c2461b0, int i) {
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        while (true) {
            m18609f--;
            if (m18609f >= m18610e) {
                if (c2461b0.m18611d()[m18609f] == 71) {
                    long m20069b = C2035j0.m20069b(c2461b0, m18609f, i);
                    if (m20069b != -9223372036854775807L) {
                        return m20069b;
                    }
                }
            } else {
                return -9223372036854775807L;
            }
        }
    }

    /* renamed from: b */
    public long m20114b() {
        return this.f8686i;
    }

    /* renamed from: c */
    public C2491m0 m20113c() {
        return this.f8679b;
    }

    /* renamed from: d */
    public boolean m20112d() {
        return this.f8681d;
    }

    /* renamed from: e */
    public int m20111e(AbstractC1952k abstractC1952k, C2083x c2083x, int i) {
        if (i <= 0) {
            return m20115a(abstractC1952k);
        }
        if (!this.f8683f) {
            return m20108h(abstractC1952k, c2083x, i);
        }
        if (this.f8685h == -9223372036854775807L) {
            return m20115a(abstractC1952k);
        }
        if (!this.f8682e) {
            return m20110f(abstractC1952k, c2083x, i);
        }
        long j = this.f8684g;
        if (j == -9223372036854775807L) {
            return m20115a(abstractC1952k);
        }
        this.f8686i = this.f8679b.m18494b(this.f8685h) - this.f8679b.m18494b(j);
        return m20115a(abstractC1952k);
    }
}
