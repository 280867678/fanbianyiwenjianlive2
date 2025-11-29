package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1842b;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.n0.z */
/* loaded from: classes.dex */
public final class C2017z extends AbstractC1842b {

    /* renamed from: c.i.a.a.i2.n0.z$b */
    /* loaded from: classes.dex */
    private static final class C2019b implements AbstractC1842b.AbstractC1848f {

        /* renamed from: a */
        private final C2449m0 f8948a;

        /* renamed from: b */
        private final C2419b0 f8949b;

        private C2019b(C2449m0 c2449m0) {
            this.f8948a = c2449m0;
            this.f8949b = new C2419b0();
        }

        /* renamed from: c */
        private AbstractC1842b.C1847e m9768c(C2419b0 c2419b0, long j, long j2) {
            int i = -1;
            long j3 = -9223372036854775807L;
            int i2 = -1;
            while (c2419b0.mo8867a() >= 4) {
                if (C2017z.m9767k(c2419b0.mo8870d(), c2419b0.mo8871e()) != 442) {
                    c2419b0.mo8866Q(1);
                } else {
                    c2419b0.mo8866Q(4);
                    long m9490l = C1967a0.m9490l(c2419b0);
                    if (m9490l != -9223372036854775807L) {
                        long mo8956b = this.f8948a.mo8956b(m9490l);
                        if (mo8956b > j) {
                            return j3 == -9223372036854775807L ? AbstractC1842b.C1847e.m8874d(mo8956b, j2) : AbstractC1842b.C1847e.m8875e(j2 + i2);
                        } else if (100000 + mo8956b > j) {
                            return AbstractC1842b.C1847e.m8875e(j2 + c2419b0.mo8871e());
                        } else {
                            i2 = c2419b0.mo8871e();
                            j3 = mo8956b;
                        }
                    }
                    m9769d(c2419b0);
                    i = c2419b0.mo8871e();
                }
            }
            return j3 != -9223372036854775807L ? AbstractC1842b.C1847e.m8876f(j3, j2 + i) : AbstractC1842b.C1847e.f7987a;
        }

        /* renamed from: d */
        private static void m9769d(C2419b0 c2419b0) {
            int m9767k;
            int mo8872f = c2419b0.mo8872f();
            if (c2419b0.mo8867a() < 10) {
                c2419b0.mo8865P(mo8872f);
                return;
            }
            c2419b0.mo8866Q(9);
            int mo8853D = c2419b0.mo8853D() & 7;
            if (c2419b0.mo8867a() < mo8853D) {
                c2419b0.mo8865P(mo8872f);
                return;
            }
            c2419b0.mo8866Q(mo8853D);
            if (c2419b0.mo8867a() < 4) {
                c2419b0.mo8865P(mo8872f);
                return;
            }
            if (C2017z.m9767k(c2419b0.mo8870d(), c2419b0.mo8871e()) == 443) {
                c2419b0.mo8866Q(4);
                int mo8859J = c2419b0.mo8859J();
                if (c2419b0.mo8867a() < mo8859J) {
                    c2419b0.mo8865P(mo8872f);
                    return;
                }
                c2419b0.mo8866Q(mo8859J);
            }
            while (c2419b0.mo8867a() >= 4 && (m9767k = C2017z.m9767k(c2419b0.mo8870d(), c2419b0.mo8871e())) != 442 && m9767k != 441 && (m9767k >>> 8) == 1) {
                c2419b0.mo8866Q(4);
                if (c2419b0.mo8867a() < 2) {
                    c2419b0.mo8865P(mo8872f);
                    return;
                }
                c2419b0.mo8865P(Math.min(c2419b0.mo8872f(), c2419b0.mo8871e() + c2419b0.mo8859J()));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1842b.AbstractC1848f
        /* renamed from: a */
        public void mo7620a() {
            this.f8949b.mo8862M(C2458p0.f10471f);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1842b.AbstractC1848f
        /* renamed from: b */
        public AbstractC1842b.C1847e mo7621b(AbstractC1910k abstractC1910k, long j) {
            long position = abstractC1910k.getPosition();
            int min = (int) Math.min(20000L, abstractC1910k.mo7642b() - position);
            this.f8949b.mo8861L(min);
            abstractC1910k.mo7653o(this.f8949b.mo8870d(), 0, min);
            return m9768c(this.f8949b, j, position);
        }
    }

    public C2017z(C2449m0 c2449m0, long j, long j2) {
        super(new AbstractC1842b.C1844b(), new C2019b(c2449m0), j, 0L, j + 1, 0L, j2, 188L, IjkMediaCodecInfo.RANK_MAX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static int m9767k(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
