package com.google.android.exoplayer2.source.dash.p319l;

import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.j */
/* loaded from: classes.dex */
public abstract class AbstractC4295j {

    /* renamed from: a */
    final C4290h f16112a;

    /* renamed from: b */
    final long f16113b;

    /* renamed from: c */
    final long f16114c;

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4296a extends AbstractC4295j {

        /* renamed from: d */
        final long f16115d;

        /* renamed from: e */
        final long f16116e;

        /* renamed from: f */
        final List<C4299d> f16117f;

        /* renamed from: g */
        private final long f16118g;

        /* renamed from: h */
        private final long f16119h;

        /* renamed from: i */
        final long f16120i;

        public AbstractC4296a(C4290h c4290h, long j, long j2, long j3, long j4, List<C4299d> list, long j5, long j6, long j7) {
            super(c4290h, j, j2);
            this.f16115d = j3;
            this.f16116e = j4;
            this.f16117f = list;
            this.f16120i = j5;
            this.f16118g = j6;
            this.f16119h = j7;
        }

        /* renamed from: c */
        public int m12045c(long j, long j2) {
            int mo12036g = mo12036g(j);
            return mo12036g != -1 ? mo12036g : (int) (m12040i((j2 - this.f16119h) + this.f16120i, j) - m12044d(j, j2));
        }

        /* renamed from: d */
        public long m12044d(long j, long j2) {
            if (mo12036g(j) == -1) {
                long j3 = this.f16118g;
                if (j3 != -9223372036854775807L) {
                    return Math.max(m12043e(), m12040i((j2 - this.f16119h) - j3, j));
                }
            }
            return m12043e();
        }

        /* renamed from: e */
        public long m12043e() {
            return this.f16115d;
        }

        /* renamed from: f */
        public long m12042f(long j, long j2) {
            if (this.f16117f != null) {
                return -9223372036854775807L;
            }
            long m12044d = m12044d(j, j2) + m12045c(j, j2);
            return (m12039j(m12044d) + m12041h(m12044d, j)) - this.f16120i;
        }

        /* renamed from: g */
        public abstract int mo12036g(long j);

        /* renamed from: h */
        public final long m12041h(long j, long j2) {
            List<C4299d> list = this.f16117f;
            if (list != null) {
                return (list.get((int) (j - this.f16115d)).f16126b * 1000000) / this.f16113b;
            }
            int mo12036g = mo12036g(j2);
            return (mo12036g == -1 || j != (m12043e() + ((long) mo12036g)) - 1) ? (this.f16116e * 1000000) / this.f16113b : j2 - m12039j(j);
        }

        /* renamed from: i */
        public long m12040i(long j, long j2) {
            long m12043e = m12043e();
            long mo12036g = mo12036g(j2);
            if (mo12036g == 0) {
                return m12043e;
            }
            if (this.f16117f == null) {
                long j3 = this.f16115d + (j / ((this.f16116e * 1000000) / this.f16113b));
                return j3 < m12043e ? m12043e : mo12036g == -1 ? j3 : Math.min(j3, (m12043e + mo12036g) - 1);
            }
            long j4 = (mo12036g + m12043e) - 1;
            long j5 = m12043e;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                int i = (m12039j(j6) > j ? 1 : (m12039j(j6) == j ? 0 : -1));
                if (i < 0) {
                    j5 = j6 + 1;
                } else if (i <= 0) {
                    return j6;
                } else {
                    j4 = j6 - 1;
                }
            }
            return j5 == m12043e ? j5 : j4;
        }

        /* renamed from: j */
        public final long m12039j(long j) {
            List<C4299d> list = this.f16117f;
            return C2476p0.m17438I0(list != null ? list.get((int) (j - this.f16115d)).f16125a - this.f16114c : (j - this.f16115d) * this.f16116e, 1000000L, this.f16113b);
        }

        /* renamed from: k */
        public abstract C4290h mo12035k(AbstractC4291i abstractC4291i, long j);

        /* renamed from: l */
        public boolean mo12038l() {
            return this.f16117f != null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$b */
    /* loaded from: classes.dex */
    public static final class C4297b extends AbstractC4296a {

        /* renamed from: j */
        final List<C4290h> f16121j;

        public C4297b(C4290h c4290h, long j, long j2, long j3, long j4, List<C4299d> list, long j5, List<C4290h> list2, long j6, long j7) {
            super(c4290h, j, j2, j3, j4, list, j5, j6, j7);
            this.f16121j = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4295j.AbstractC4296a
        /* renamed from: g */
        public int mo12036g(long j) {
            return this.f16121j.size();
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4295j.AbstractC4296a
        /* renamed from: k */
        public C4290h mo12035k(AbstractC4291i abstractC4291i, long j) {
            return this.f16121j.get((int) (j - this.f16115d));
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4295j.AbstractC4296a
        /* renamed from: l */
        public boolean mo12038l() {
            return true;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$c */
    /* loaded from: classes.dex */
    public static final class C4298c extends AbstractC4296a {

        /* renamed from: j */
        final C4303m f16122j;

        /* renamed from: k */
        final C4303m f16123k;

        /* renamed from: l */
        final long f16124l;

        public C4298c(C4290h c4290h, long j, long j2, long j3, long j4, long j5, List<C4299d> list, long j6, C4303m c4303m, C4303m c4303m2, long j7, long j8) {
            super(c4290h, j, j2, j3, j5, list, j6, j7, j8);
            this.f16122j = c4303m;
            this.f16123k = c4303m2;
            this.f16124l = j4;
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4295j
        /* renamed from: a */
        public C4290h mo12037a(AbstractC4291i abstractC4291i) {
            C4303m c4303m = this.f16122j;
            if (c4303m != null) {
                C2521v0 c2521v0 = abstractC4291i.f16101b;
                return new C4290h(c4303m.m12023a(c2521v0.f10657a, 0L, c2521v0.f10664h, 0L), 0L, -1L);
            }
            return super.mo12037a(abstractC4291i);
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4295j.AbstractC4296a
        /* renamed from: g */
        public int mo12036g(long j) {
            List<C4299d> list = this.f16117f;
            if (list != null) {
                return list.size();
            }
            long j2 = this.f16124l;
            if (j2 != -1) {
                return (int) ((j2 - this.f16115d) + 1);
            }
            if (j == -9223372036854775807L) {
                return -1;
            }
            return (int) C2476p0.m17381l(j, (this.f16116e * 1000000) / this.f16113b);
        }

        @Override // com.google.android.exoplayer2.source.dash.p319l.AbstractC4295j.AbstractC4296a
        /* renamed from: k */
        public C4290h mo12035k(AbstractC4291i abstractC4291i, long j) {
            List<C4299d> list = this.f16117f;
            long j2 = list != null ? list.get((int) (j - this.f16115d)).f16125a : (j - this.f16115d) * this.f16116e;
            C4303m c4303m = this.f16123k;
            C2521v0 c2521v0 = abstractC4291i.f16101b;
            return new C4290h(c4303m.m12023a(c2521v0.f10657a, j, c2521v0.f10664h, j2), 0L, -1L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$d */
    /* loaded from: classes.dex */
    public static final class C4299d {

        /* renamed from: a */
        final long f16125a;

        /* renamed from: b */
        final long f16126b;

        public C4299d(long j, long j2) {
            this.f16125a = j;
            this.f16126b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4299d.class != obj.getClass()) {
                return false;
            }
            C4299d c4299d = (C4299d) obj;
            return this.f16125a == c4299d.f16125a && this.f16126b == c4299d.f16126b;
        }

        public int hashCode() {
            return (((int) this.f16125a) * 31) + ((int) this.f16126b);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$e */
    /* loaded from: classes.dex */
    public static class C4300e extends AbstractC4295j {

        /* renamed from: d */
        final long f16127d;

        /* renamed from: e */
        final long f16128e;

        public C4300e() {
            this(null, 1L, 0L, 0L, 0L);
        }

        public C4300e(C4290h c4290h, long j, long j2, long j3, long j4) {
            super(c4290h, j, j2);
            this.f16127d = j3;
            this.f16128e = j4;
        }

        /* renamed from: c */
        public C4290h m12034c() {
            long j = this.f16128e;
            if (j <= 0) {
                return null;
            }
            return new C4290h(null, this.f16127d, j);
        }
    }

    public AbstractC4295j(C4290h c4290h, long j, long j2) {
        this.f16112a = c4290h;
        this.f16113b = j;
        this.f16114c = j2;
    }

    /* renamed from: a */
    public C4290h mo12037a(AbstractC4291i abstractC4291i) {
        return this.f16112a;
    }

    /* renamed from: b */
    public long m12046b() {
        return C2476p0.m17438I0(this.f16114c, 1000000L, this.f16113b);
    }
}
