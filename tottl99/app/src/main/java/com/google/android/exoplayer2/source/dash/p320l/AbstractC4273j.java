package com.google.android.exoplayer2.source.dash.p320l;

import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.j */
/* loaded from: classes.dex */
public abstract class AbstractC4273j {

    /* renamed from: a */
    final C4268h f16099a;

    /* renamed from: b */
    final long f16100b;

    /* renamed from: c */
    final long f16101c;

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4274a extends AbstractC4273j {

        /* renamed from: d */
        final long f16102d;

        /* renamed from: e */
        final long f16103e;

        /* renamed from: f */
        final List<C4277d> f16104f;

        /* renamed from: g */
        private final long f16105g;

        /* renamed from: h */
        private final long f16106h;

        /* renamed from: i */
        final long f16107i;

        public AbstractC4274a(C4268h c4268h, long j, long j2, long j3, long j4, List<C4277d> list, long j5, long j6, long j7) {
            super(c4268h, j, j2);
            this.f16102d = j3;
            this.f16103e = j4;
            this.f16104f = list;
            this.f16107i = j5;
            this.f16105g = j6;
            this.f16106h = j7;
        }

        /* renamed from: c */
        public int mo15160c(long j, long j2) {
            int mo15164g = mo15164g(j);
            return mo15164g != -1 ? mo15164g : (int) (mo15166i((j2 - this.f16106h) + this.f16107i, j) - mo15161d(j, j2));
        }

        /* renamed from: d */
        public long mo15161d(long j, long j2) {
            if (mo15164g(j) == -1) {
                long j3 = this.f16105g;
                if (j3 != -9223372036854775807L) {
                    return Math.max(mo15162e(), mo15166i((j2 - this.f16106h) - j3, j));
                }
            }
            return mo15162e();
        }

        /* renamed from: e */
        public long mo15162e() {
            return this.f16102d;
        }

        /* renamed from: f */
        public long mo15163f(long j, long j2) {
            if (this.f16104f != null) {
                return -9223372036854775807L;
            }
            long mo15161d = mo15161d(j, j2) + mo15160c(j, j2);
            return (mo15167j(mo15161d) + mo15165h(mo15161d, j)) - this.f16107i;
        }

        /* renamed from: g */
        public abstract int mo15164g(long j);

        /* renamed from: h */
        public final long mo15165h(long j, long j2) {
            List<C4277d> list = this.f16104f;
            if (list != null) {
                return (list.get((int) (j - this.f16102d)).f16113b * 1000000) / this.f16100b;
            }
            int mo15164g = mo15164g(j2);
            return (mo15164g == -1 || j != (mo15162e() + ((long) mo15164g)) - 1) ? (this.f16103e * 1000000) / this.f16100b : j2 - mo15167j(j);
        }

        /* renamed from: i */
        public long mo15166i(long j, long j2) {
            long mo15162e = mo15162e();
            long mo15164g = mo15164g(j2);
            if (mo15164g == 0) {
                return mo15162e;
            }
            if (this.f16104f == null) {
                long j3 = this.f16102d + (j / ((this.f16103e * 1000000) / this.f16100b));
                return j3 < mo15162e ? mo15162e : mo15164g == -1 ? j3 : Math.min(j3, (mo15162e + mo15164g) - 1);
            }
            long j4 = (mo15164g + mo15162e) - 1;
            long j5 = mo15162e;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                int i = (mo15167j(j6) > j ? 1 : (mo15167j(j6) == j ? 0 : -1));
                if (i < 0) {
                    j5 = j6 + 1;
                } else if (i <= 0) {
                    return j6;
                } else {
                    j4 = j6 - 1;
                }
            }
            return j5 == mo15162e ? j5 : j4;
        }

        /* renamed from: j */
        public final long mo15167j(long j) {
            List<C4277d> list = this.f16104f;
            return C2458p0.m11911I0(list != null ? list.get((int) (j - this.f16102d)).f16112a - this.f16101c : (j - this.f16102d) * this.f16103e, 1000000L, this.f16100b);
        }

        /* renamed from: k */
        public abstract C4268h mo15168k(AbstractC4269i abstractC4269i, long j);

        /* renamed from: l */
        public boolean mo15169l() {
            return this.f16104f != null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$b */
    /* loaded from: classes.dex */
    public static final class C4275b extends AbstractC4274a {

        /* renamed from: j */
        final List<C4268h> f16108j;

        public C4275b(C4268h c4268h, long j, long j2, long j3, long j4, List<C4277d> list, long j5, List<C4268h> list2, long j6, long j7) {
            super(c4268h, j, j2, j3, j4, list, j5, j6, j7);
            this.f16108j = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4273j.AbstractC4274a
        /* renamed from: g */
        public int mo15164g(long j) {
            return this.f16108j.size();
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4273j.AbstractC4274a
        /* renamed from: k */
        public C4268h mo15168k(AbstractC4269i abstractC4269i, long j) {
            return this.f16108j.get((int) (j - this.f16102d));
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4273j.AbstractC4274a
        /* renamed from: l */
        public boolean mo15169l() {
            return true;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$c */
    /* loaded from: classes.dex */
    public static final class C4276c extends AbstractC4274a {

        /* renamed from: j */
        final C4281m f16109j;

        /* renamed from: k */
        final C4281m f16110k;

        /* renamed from: l */
        final long f16111l;

        public C4276c(C4268h c4268h, long j, long j2, long j3, long j4, long j5, List<C4277d> list, long j6, C4281m c4281m, C4281m c4281m2, long j7, long j8) {
            super(c4268h, j, j2, j3, j5, list, j6, j7, j8);
            this.f16109j = c4281m;
            this.f16110k = c4281m2;
            this.f16111l = j4;
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4273j
        /* renamed from: a */
        public C4268h mo15158a(AbstractC4269i abstractC4269i) {
            C4281m c4281m = this.f16109j;
            if (c4281m != null) {
                C2503v0 c2503v0 = abstractC4269i.f16088b;
                return new C4268h(c4281m.mo15173a(c2503v0.f10651a, 0L, c2503v0.f10658h, 0L), 0L, -1L);
            }
            return super.mo15158a(abstractC4269i);
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4273j.AbstractC4274a
        /* renamed from: g */
        public int mo15164g(long j) {
            List<C4277d> list = this.f16104f;
            if (list != null) {
                return list.size();
            }
            long j2 = this.f16111l;
            if (j2 != -1) {
                return (int) ((j2 - this.f16102d) + 1);
            }
            if (j == -9223372036854775807L) {
                return -1;
            }
            return (int) C2458p0.m11968l(j, (this.f16103e * 1000000) / this.f16100b);
        }

        @Override // com.google.android.exoplayer2.source.dash.p320l.AbstractC4273j.AbstractC4274a
        /* renamed from: k */
        public C4268h mo15168k(AbstractC4269i abstractC4269i, long j) {
            List<C4277d> list = this.f16104f;
            long j2 = list != null ? list.get((int) (j - this.f16102d)).f16112a : (j - this.f16102d) * this.f16103e;
            C4281m c4281m = this.f16110k;
            C2503v0 c2503v0 = abstractC4269i.f16088b;
            return new C4268h(c4281m.mo15173a(c2503v0.f10651a, j, c2503v0.f10658h, j2), 0L, -1L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$d */
    /* loaded from: classes.dex */
    public static final class C4277d {

        /* renamed from: a */
        final long f16112a;

        /* renamed from: b */
        final long f16113b;

        public C4277d(long j, long j2) {
            this.f16112a = j;
            this.f16113b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4277d.class != obj.getClass()) {
                return false;
            }
            C4277d c4277d = (C4277d) obj;
            return this.f16112a == c4277d.f16112a && this.f16113b == c4277d.f16113b;
        }

        public int hashCode() {
            return (((int) this.f16112a) * 31) + ((int) this.f16113b);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$e */
    /* loaded from: classes.dex */
    public static class C4278e extends AbstractC4273j {

        /* renamed from: d */
        final long f16114d;

        /* renamed from: e */
        final long f16115e;

        public C4278e() {
            this(null, 1L, 0L, 0L, 0L);
        }

        public C4278e(C4268h c4268h, long j, long j2, long j3, long j4) {
            super(c4268h, j, j2);
            this.f16114d = j3;
            this.f16115e = j4;
        }

        /* renamed from: c */
        public C4268h mo15172c() {
            long j = this.f16115e;
            if (j <= 0) {
                return null;
            }
            return new C4268h(null, this.f16114d, j);
        }
    }

    public AbstractC4273j(C4268h c4268h, long j, long j2) {
        this.f16099a = c4268h;
        this.f16100b = j;
        this.f16101c = j2;
    }

    /* renamed from: a */
    public C4268h mo15158a(AbstractC4269i abstractC4269i) {
        return this.f16099a;
    }

    /* renamed from: b */
    public long mo15159b() {
        return C2458p0.m11911I0(this.f16101c, 1000000L, this.f16100b);
    }
}
