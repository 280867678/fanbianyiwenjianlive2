package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1842b;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.n0.f0 */
/* loaded from: classes.dex */
final class C1978f0 extends AbstractC1842b {

    /* renamed from: c.i.a.a.i2.n0.f0$a */
    /* loaded from: classes.dex */
    private static final class C1979a implements AbstractC1842b.AbstractC1848f {

        /* renamed from: a */
        private final C2449m0 f8628a;

        /* renamed from: b */
        private final C2419b0 f8629b = new C2419b0();

        /* renamed from: c */
        private final int f8630c;

        /* renamed from: d */
        private final int f8631d;

        public C1979a(int i, C2449m0 c2449m0, int i2) {
            this.f8630c = i;
            this.f8628a = c2449m0;
            this.f8631d = i2;
        }

        /* renamed from: c */
        private AbstractC1842b.C1847e m9526c(C2419b0 c2419b0, long j, long j2) {
            int m9608a;
            int m9608a2;
            int mo8872f = c2419b0.mo8872f();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (c2419b0.mo8867a() >= 188 && (m9608a2 = (m9608a = C1993j0.m9608a(c2419b0.mo8870d(), c2419b0.mo8871e(), mo8872f)) + 188) <= mo8872f) {
                long m9609b = C1993j0.m9609b(c2419b0, m9608a, this.f8630c);
                if (m9609b != -9223372036854775807L) {
                    long mo8956b = this.f8628a.mo8956b(m9609b);
                    if (mo8956b > j) {
                        return j5 == -9223372036854775807L ? AbstractC1842b.C1847e.m8874d(mo8956b, j2) : AbstractC1842b.C1847e.m8875e(j2 + j4);
                    } else if (100000 + mo8956b > j) {
                        return AbstractC1842b.C1847e.m8875e(j2 + m9608a);
                    } else {
                        j4 = m9608a;
                        j5 = mo8956b;
                    }
                }
                c2419b0.mo8865P(m9608a2);
                j3 = m9608a2;
            }
            return j5 != -9223372036854775807L ? AbstractC1842b.C1847e.m8876f(j5, j2 + j3) : AbstractC1842b.C1847e.f7987a;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1842b.AbstractC1848f
        /* renamed from: a */
        public void mo7620a() {
            this.f8629b.mo8862M(C2458p0.f10471f);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1842b.AbstractC1848f
        /* renamed from: b */
        public AbstractC1842b.C1847e mo7621b(AbstractC1910k abstractC1910k, long j) {
            long position = abstractC1910k.getPosition();
            int min = (int) Math.min(this.f8631d, abstractC1910k.mo7642b() - position);
            this.f8629b.mo8861L(min);
            abstractC1910k.mo7653o(this.f8629b.mo8870d(), 0, min);
            return m9526c(this.f8629b, j, position);
        }
    }

    public C1978f0(C2449m0 c2449m0, long j, long j2, int i, int i2) {
        super(new AbstractC1842b.C1844b(), new C1979a(i, c2449m0, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
