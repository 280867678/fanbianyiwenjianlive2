package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1860b;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.n0.z */
/* loaded from: classes.dex */
public final class C2035z extends AbstractC1860b {

    /* renamed from: c.i.a.a.i2.n0.z$b */
    /* loaded from: classes.dex */
    private static final class C2037b implements AbstractC1860b.AbstractC1866f {

        /* renamed from: a */
        private final C2467m0 f8954a;

        /* renamed from: b */
        private final C2437b0 f8955b;

        private C2037b(C2467m0 c2467m0) {
            this.f8954a = c2467m0;
            this.f8955b = new C2437b0();
        }

        /* renamed from: c */
        private AbstractC1860b.C1865e m18951c(C2437b0 c2437b0, long j, long j2) {
            int i = -1;
            long j3 = -9223372036854775807L;
            int i2 = -1;
            while (c2437b0.m17607a() >= 4) {
                if (C2035z.m18954k(c2437b0.m17604d(), c2437b0.m17603e()) != 442) {
                    c2437b0.m17608Q(1);
                } else {
                    c2437b0.m17608Q(4);
                    long m19123l = C1985a0.m19123l(c2437b0);
                    if (m19123l != -9223372036854775807L) {
                        long m17487b = this.f8954a.m17487b(m19123l);
                        if (m17487b > j) {
                            return j3 == -9223372036854775807L ? AbstractC1860b.C1865e.m19549d(m17487b, j2) : AbstractC1860b.C1865e.m19548e(j2 + i2);
                        } else if (100000 + m17487b > j) {
                            return AbstractC1860b.C1865e.m19548e(j2 + c2437b0.m17603e());
                        } else {
                            i2 = c2437b0.m17603e();
                            j3 = m17487b;
                        }
                    }
                    m18950d(c2437b0);
                    i = c2437b0.m17603e();
                }
            }
            return j3 != -9223372036854775807L ? AbstractC1860b.C1865e.m19547f(j3, j2 + i) : AbstractC1860b.C1865e.f7993a;
        }

        /* renamed from: d */
        private static void m18950d(C2437b0 c2437b0) {
            int m18954k;
            int m17602f = c2437b0.m17602f();
            if (c2437b0.m17607a() < 10) {
                c2437b0.m17609P(m17602f);
                return;
            }
            c2437b0.m17608Q(9);
            int m17621D = c2437b0.m17621D() & 7;
            if (c2437b0.m17607a() < m17621D) {
                c2437b0.m17609P(m17602f);
                return;
            }
            c2437b0.m17608Q(m17621D);
            if (c2437b0.m17607a() < 4) {
                c2437b0.m17609P(m17602f);
                return;
            }
            if (C2035z.m18954k(c2437b0.m17604d(), c2437b0.m17603e()) == 443) {
                c2437b0.m17608Q(4);
                int m17615J = c2437b0.m17615J();
                if (c2437b0.m17607a() < m17615J) {
                    c2437b0.m17609P(m17602f);
                    return;
                }
                c2437b0.m17608Q(m17615J);
            }
            while (c2437b0.m17607a() >= 4 && (m18954k = C2035z.m18954k(c2437b0.m17604d(), c2437b0.m17603e())) != 442 && m18954k != 441 && (m18954k >>> 8) == 1) {
                c2437b0.m17608Q(4);
                if (c2437b0.m17607a() < 2) {
                    c2437b0.m17609P(m17602f);
                    return;
                }
                c2437b0.m17609P(Math.min(c2437b0.m17602f(), c2437b0.m17603e() + c2437b0.m17615J()));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1860b.AbstractC1866f
        /* renamed from: a */
        public void mo18953a() {
            this.f8955b.m17612M(C2476p0.f10477f);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1860b.AbstractC1866f
        /* renamed from: b */
        public AbstractC1860b.C1865e mo18952b(AbstractC1928k abstractC1928k, long j) {
            long position = abstractC1928k.getPosition();
            int min = (int) Math.min(20000L, abstractC1928k.mo18899b() - position);
            this.f8955b.m17613L(min);
            abstractC1928k.mo18889o(this.f8955b.m17604d(), 0, min);
            return m18951c(this.f8955b, j, position);
        }
    }

    public C2035z(C2467m0 c2467m0, long j, long j2) {
        super(new AbstractC1860b.C1862b(), new C2037b(c2467m0), j, 0L, j + 1, 0L, j2, 188L, IjkMediaCodecInfo.RANK_MAX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static int m18954k(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
