package p063c.p120j.p121a.p122a.p131i2.p141n0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1884b;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.n0.f0 */
/* loaded from: classes.dex */
final class C2020f0 extends AbstractC1884b {

    /* renamed from: c.j.a.a.i2.n0.f0$a */
    /* loaded from: classes.dex */
    private static final class C2021a implements AbstractC1884b.AbstractC1890f {

        /* renamed from: a */
        private final C2491m0 f8662a;

        /* renamed from: b */
        private final C2461b0 f8663b = new C2461b0();

        /* renamed from: c */
        private final int f8664c;

        /* renamed from: d */
        private final int f8665d;

        public C2021a(int i, C2491m0 c2491m0, int i2) {
            this.f8664c = i;
            this.f8662a = c2491m0;
            this.f8665d = i2;
        }

        /* renamed from: c */
        private AbstractC1884b.C1889e m20119c(C2461b0 c2461b0, long j, long j2) {
            int m20070a;
            int m20070a2;
            int m18609f = c2461b0.m18609f();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (c2461b0.m18614a() >= 188 && (m20070a2 = (m20070a = C2035j0.m20070a(c2461b0.m18611d(), c2461b0.m18610e(), m18609f)) + 188) <= m18609f) {
                long m20069b = C2035j0.m20069b(c2461b0, m20070a, this.f8664c);
                if (m20069b != -9223372036854775807L) {
                    long m18494b = this.f8662a.m18494b(m20069b);
                    if (m18494b > j) {
                        return j5 == -9223372036854775807L ? AbstractC1884b.C1889e.m20556d(m18494b, j2) : AbstractC1884b.C1889e.m20555e(j2 + j4);
                    } else if (100000 + m18494b > j) {
                        return AbstractC1884b.C1889e.m20555e(j2 + m20070a);
                    } else {
                        j4 = m20070a;
                        j5 = m18494b;
                    }
                }
                c2461b0.m18616P(m20070a2);
                j3 = m20070a2;
            }
            return j5 != -9223372036854775807L ? AbstractC1884b.C1889e.m20554f(j5, j2 + j3) : AbstractC1884b.C1889e.f8021a;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1884b.AbstractC1890f
        /* renamed from: a */
        public void mo19960a() {
            this.f8663b.m18619M(C2500p0.f10505f);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1884b.AbstractC1890f
        /* renamed from: b */
        public AbstractC1884b.C1889e mo19959b(AbstractC1952k abstractC1952k, long j) {
            long position = abstractC1952k.getPosition();
            int min = (int) Math.min(this.f8665d, abstractC1952k.mo19906b() - position);
            this.f8663b.m18620L(min);
            abstractC1952k.mo19896o(this.f8663b.m18611d(), 0, min);
            return m20119c(this.f8663b, j, position);
        }
    }

    public C2020f0(C2491m0 c2491m0, long j, long j2, int i, int i2) {
        super(new AbstractC1884b.C1886b(), new C2021a(i, c2491m0, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
