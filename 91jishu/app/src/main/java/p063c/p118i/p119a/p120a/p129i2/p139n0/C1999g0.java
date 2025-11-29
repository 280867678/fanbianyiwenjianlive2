package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.n0.g0 */
/* loaded from: classes.dex */
final class C1999g0 {

    /* renamed from: a */
    private final int f8650a;

    /* renamed from: d */
    private boolean f8653d;

    /* renamed from: e */
    private boolean f8654e;

    /* renamed from: f */
    private boolean f8655f;

    /* renamed from: b */
    private final C2467m0 f8651b = new C2467m0(0);

    /* renamed from: g */
    private long f8656g = -9223372036854775807L;

    /* renamed from: h */
    private long f8657h = -9223372036854775807L;

    /* renamed from: i */
    private long f8658i = -9223372036854775807L;

    /* renamed from: c */
    private final C2437b0 f8652c = new C2437b0();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1999g0(int i) {
        this.f8650a = i;
    }

    /* renamed from: a */
    private int m19108a(AbstractC1928k abstractC1928k) {
        this.f8652c.m17612M(C2476p0.f10477f);
        this.f8653d = true;
        abstractC1928k.mo18892k();
        return 0;
    }

    /* renamed from: f */
    private int m19103f(AbstractC1928k abstractC1928k, C2059x c2059x, int i) {
        int min = (int) Math.min(this.f8650a, abstractC1928k.mo18899b());
        long j = 0;
        if (abstractC1928k.getPosition() != j) {
            c2059x.f9027a = j;
            return 1;
        }
        this.f8652c.m17613L(min);
        abstractC1928k.mo18892k();
        abstractC1928k.mo18889o(this.f8652c.m17604d(), 0, min);
        this.f8656g = m19102g(this.f8652c, i);
        this.f8654e = true;
        return 0;
    }

    /* renamed from: g */
    private long m19102g(C2437b0 c2437b0, int i) {
        int m17602f = c2437b0.m17602f();
        for (int m17603e = c2437b0.m17603e(); m17603e < m17602f; m17603e++) {
            if (c2437b0.m17604d()[m17603e] == 71) {
                long m19062b = C2011j0.m19062b(c2437b0, m17603e, i);
                if (m19062b != -9223372036854775807L) {
                    return m19062b;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: h */
    private int m19101h(AbstractC1928k abstractC1928k, C2059x c2059x, int i) {
        long mo18899b = abstractC1928k.mo18899b();
        int min = (int) Math.min(this.f8650a, mo18899b);
        long j = mo18899b - min;
        if (abstractC1928k.getPosition() != j) {
            c2059x.f9027a = j;
            return 1;
        }
        this.f8652c.m17613L(min);
        abstractC1928k.mo18892k();
        abstractC1928k.mo18889o(this.f8652c.m17604d(), 0, min);
        this.f8657h = m19100i(this.f8652c, i);
        this.f8655f = true;
        return 0;
    }

    /* renamed from: i */
    private long m19100i(C2437b0 c2437b0, int i) {
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        while (true) {
            m17602f--;
            if (m17602f >= m17603e) {
                if (c2437b0.m17604d()[m17602f] == 71) {
                    long m19062b = C2011j0.m19062b(c2437b0, m17602f, i);
                    if (m19062b != -9223372036854775807L) {
                        return m19062b;
                    }
                }
            } else {
                return -9223372036854775807L;
            }
        }
    }

    /* renamed from: b */
    public long m19107b() {
        return this.f8658i;
    }

    /* renamed from: c */
    public C2467m0 m19106c() {
        return this.f8651b;
    }

    /* renamed from: d */
    public boolean m19105d() {
        return this.f8653d;
    }

    /* renamed from: e */
    public int m19104e(AbstractC1928k abstractC1928k, C2059x c2059x, int i) {
        if (i <= 0) {
            return m19108a(abstractC1928k);
        }
        if (!this.f8655f) {
            return m19101h(abstractC1928k, c2059x, i);
        }
        if (this.f8657h == -9223372036854775807L) {
            return m19108a(abstractC1928k);
        }
        if (!this.f8654e) {
            return m19103f(abstractC1928k, c2059x, i);
        }
        long j = this.f8656g;
        if (j == -9223372036854775807L) {
            return m19108a(abstractC1928k);
        }
        this.f8658i = this.f8651b.m17487b(this.f8657h) - this.f8651b.m17487b(j);
        return m19108a(abstractC1928k);
    }
}
