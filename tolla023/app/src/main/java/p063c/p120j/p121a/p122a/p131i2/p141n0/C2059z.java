package p063c.p120j.p121a.p122a.p131i2.p141n0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1884b;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.n0.z */
/* loaded from: classes.dex */
public final class C2059z extends AbstractC1884b {

    /* renamed from: c.j.a.a.i2.n0.z$b */
    /* loaded from: classes.dex */
    private static final class C2061b implements AbstractC1884b.AbstractC1890f {

        /* renamed from: a */
        private final C2491m0 f8982a;

        /* renamed from: b */
        private final C2461b0 f8983b;

        private C2061b(C2491m0 c2491m0) {
            this.f8982a = c2491m0;
            this.f8983b = new C2461b0();
        }

        /* renamed from: c */
        private AbstractC1884b.C1889e m19958c(C2461b0 c2461b0, long j, long j2) {
            int i = -1;
            long j3 = -9223372036854775807L;
            int i2 = -1;
            while (c2461b0.m18614a() >= 4) {
                if (C2059z.m19961k(c2461b0.m18611d(), c2461b0.m18610e()) != 442) {
                    c2461b0.m18615Q(1);
                } else {
                    c2461b0.m18615Q(4);
                    long m20130l = C2009a0.m20130l(c2461b0);
                    if (m20130l != -9223372036854775807L) {
                        long m18494b = this.f8982a.m18494b(m20130l);
                        if (m18494b > j) {
                            return j3 == -9223372036854775807L ? AbstractC1884b.C1889e.m20556d(m18494b, j2) : AbstractC1884b.C1889e.m20555e(j2 + i2);
                        } else if (100000 + m18494b > j) {
                            return AbstractC1884b.C1889e.m20555e(j2 + c2461b0.m18610e());
                        } else {
                            i2 = c2461b0.m18610e();
                            j3 = m18494b;
                        }
                    }
                    m19957d(c2461b0);
                    i = c2461b0.m18610e();
                }
            }
            return j3 != -9223372036854775807L ? AbstractC1884b.C1889e.m20554f(j3, j2 + i) : AbstractC1884b.C1889e.f8021a;
        }

        /* renamed from: d */
        private static void m19957d(C2461b0 c2461b0) {
            int m19961k;
            int m18609f = c2461b0.m18609f();
            if (c2461b0.m18614a() < 10) {
                c2461b0.m18616P(m18609f);
                return;
            }
            c2461b0.m18615Q(9);
            int m18628D = c2461b0.m18628D() & 7;
            if (c2461b0.m18614a() < m18628D) {
                c2461b0.m18616P(m18609f);
                return;
            }
            c2461b0.m18615Q(m18628D);
            if (c2461b0.m18614a() < 4) {
                c2461b0.m18616P(m18609f);
                return;
            }
            if (C2059z.m19961k(c2461b0.m18611d(), c2461b0.m18610e()) == 443) {
                c2461b0.m18615Q(4);
                int m18622J = c2461b0.m18622J();
                if (c2461b0.m18614a() < m18622J) {
                    c2461b0.m18616P(m18609f);
                    return;
                }
                c2461b0.m18615Q(m18622J);
            }
            while (c2461b0.m18614a() >= 4 && (m19961k = C2059z.m19961k(c2461b0.m18611d(), c2461b0.m18610e())) != 442 && m19961k != 441 && (m19961k >>> 8) == 1) {
                c2461b0.m18615Q(4);
                if (c2461b0.m18614a() < 2) {
                    c2461b0.m18616P(m18609f);
                    return;
                }
                c2461b0.m18616P(Math.min(c2461b0.m18609f(), c2461b0.m18610e() + c2461b0.m18622J()));
            }
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1884b.AbstractC1890f
        /* renamed from: a */
        public void mo19960a() {
            this.f8983b.m18619M(C2500p0.f10505f);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1884b.AbstractC1890f
        /* renamed from: b */
        public AbstractC1884b.C1889e mo19959b(AbstractC1952k abstractC1952k, long j) {
            long position = abstractC1952k.getPosition();
            int min = (int) Math.min(20000L, abstractC1952k.mo19906b() - position);
            this.f8983b.m18620L(min);
            abstractC1952k.mo19896o(this.f8983b.m18611d(), 0, min);
            return m19958c(this.f8983b, j, position);
        }
    }

    public C2059z(C2491m0 c2491m0, long j, long j2) {
        super(new AbstractC1884b.C1886b(), new C2061b(c2491m0), j, 0L, j + 1, 0L, j2, 188L, IjkMediaCodecInfo.RANK_MAX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static int m19961k(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
