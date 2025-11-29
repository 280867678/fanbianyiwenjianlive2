package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1860b;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.n0.f0 */
/* loaded from: classes.dex */
final class C1996f0 extends AbstractC1860b {

    /* renamed from: c.i.a.a.i2.n0.f0$a */
    /* loaded from: classes.dex */
    private static final class C1997a implements AbstractC1860b.AbstractC1866f {

        /* renamed from: a */
        private final C2467m0 f8634a;

        /* renamed from: b */
        private final C2437b0 f8635b = new C2437b0();

        /* renamed from: c */
        private final int f8636c;

        /* renamed from: d */
        private final int f8637d;

        public C1997a(int i, C2467m0 c2467m0, int i2) {
            this.f8636c = i;
            this.f8634a = c2467m0;
            this.f8637d = i2;
        }

        /* renamed from: c */
        private AbstractC1860b.C1865e m19112c(C2437b0 c2437b0, long j, long j2) {
            int m19063a;
            int m19063a2;
            int m17602f = c2437b0.m17602f();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (c2437b0.m17607a() >= 188 && (m19063a2 = (m19063a = C2011j0.m19063a(c2437b0.m17604d(), c2437b0.m17603e(), m17602f)) + 188) <= m17602f) {
                long m19062b = C2011j0.m19062b(c2437b0, m19063a, this.f8636c);
                if (m19062b != -9223372036854775807L) {
                    long m17487b = this.f8634a.m17487b(m19062b);
                    if (m17487b > j) {
                        return j5 == -9223372036854775807L ? AbstractC1860b.C1865e.m19549d(m17487b, j2) : AbstractC1860b.C1865e.m19548e(j2 + j4);
                    } else if (100000 + m17487b > j) {
                        return AbstractC1860b.C1865e.m19548e(j2 + m19063a);
                    } else {
                        j4 = m19063a;
                        j5 = m17487b;
                    }
                }
                c2437b0.m17609P(m19063a2);
                j3 = m19063a2;
            }
            return j5 != -9223372036854775807L ? AbstractC1860b.C1865e.m19547f(j5, j2 + j3) : AbstractC1860b.C1865e.f7993a;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1860b.AbstractC1866f
        /* renamed from: a */
        public void mo18953a() {
            this.f8635b.m17612M(C2476p0.f10477f);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1860b.AbstractC1866f
        /* renamed from: b */
        public AbstractC1860b.C1865e mo18952b(AbstractC1928k abstractC1928k, long j) {
            long position = abstractC1928k.getPosition();
            int min = (int) Math.min(this.f8637d, abstractC1928k.mo18899b() - position);
            this.f8635b.m17613L(min);
            abstractC1928k.mo18889o(this.f8635b.m17604d(), 0, min);
            return m19112c(this.f8635b, j, position);
        }
    }

    public C1996f0(C2467m0 c2467m0, long j, long j2, int i, int i2) {
        super(new AbstractC1860b.C1862b(), new C1997a(i, c2467m0, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
