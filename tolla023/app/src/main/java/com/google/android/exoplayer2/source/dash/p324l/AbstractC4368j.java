package com.google.android.exoplayer2.source.dash.p324l;

import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.j */
/* loaded from: classes.dex */
public abstract class AbstractC4368j {

    /* renamed from: a */
    final C4363h f16285a;

    /* renamed from: b */
    final long f16286b;

    /* renamed from: c */
    final long f16287c;

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4369a extends AbstractC4368j {

        /* renamed from: d */
        final long f16288d;

        /* renamed from: e */
        final long f16289e;

        /* renamed from: f */
        final List<C4372d> f16290f;

        /* renamed from: g */
        private final long f16291g;

        /* renamed from: h */
        private final long f16292h;

        /* renamed from: i */
        final long f16293i;

        public AbstractC4369a(C4363h c4363h, long j, long j2, long j3, long j4, List<C4372d> list, long j5, long j6, long j7) {
            super(c4363h, j, j2);
            this.f16288d = j3;
            this.f16289e = j4;
            this.f16290f = list;
            this.f16293i = j5;
            this.f16291g = j6;
            this.f16292h = j7;
        }

        /* renamed from: c */
        public int m12955c(long j, long j2) {
            int mo12946g = mo12946g(j);
            return mo12946g != -1 ? mo12946g : (int) (m12950i((j2 - this.f16292h) + this.f16293i, j) - m12954d(j, j2));
        }

        /* renamed from: d */
        public long m12954d(long j, long j2) {
            if (mo12946g(j) == -1) {
                long j3 = this.f16291g;
                if (j3 != -9223372036854775807L) {
                    return Math.max(m12953e(), m12950i((j2 - this.f16292h) - j3, j));
                }
            }
            return m12953e();
        }

        /* renamed from: e */
        public long m12953e() {
            return this.f16288d;
        }

        /* renamed from: f */
        public long m12952f(long j, long j2) {
            if (this.f16290f != null) {
                return -9223372036854775807L;
            }
            long m12954d = m12954d(j, j2) + m12955c(j, j2);
            return (m12949j(m12954d) + m12951h(m12954d, j)) - this.f16293i;
        }

        /* renamed from: g */
        public abstract int mo12946g(long j);

        /* renamed from: h */
        public final long m12951h(long j, long j2) {
            List<C4372d> list = this.f16290f;
            if (list != null) {
                return (list.get((int) (j - this.f16288d)).f16299b * 1000000) / this.f16286b;
            }
            int mo12946g = mo12946g(j2);
            return (mo12946g == -1 || j != (m12953e() + ((long) mo12946g)) - 1) ? (this.f16289e * 1000000) / this.f16286b : j2 - m12949j(j);
        }

        /* renamed from: i */
        public long m12950i(long j, long j2) {
            long m12953e = m12953e();
            long mo12946g = mo12946g(j2);
            if (mo12946g == 0) {
                return m12953e;
            }
            if (this.f16290f == null) {
                long j3 = this.f16288d + (j / ((this.f16289e * 1000000) / this.f16286b));
                return j3 < m12953e ? m12953e : mo12946g == -1 ? j3 : Math.min(j3, (m12953e + mo12946g) - 1);
            }
            long j4 = (mo12946g + m12953e) - 1;
            long j5 = m12953e;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                int i = (m12949j(j6) > j ? 1 : (m12949j(j6) == j ? 0 : -1));
                if (i < 0) {
                    j5 = j6 + 1;
                } else if (i <= 0) {
                    return j6;
                } else {
                    j4 = j6 - 1;
                }
            }
            return j5 == m12953e ? j5 : j4;
        }

        /* renamed from: j */
        public final long m12949j(long j) {
            List<C4372d> list = this.f16290f;
            return C2500p0.m18445I0(list != null ? list.get((int) (j - this.f16288d)).f16298a - this.f16287c : (j - this.f16288d) * this.f16289e, 1000000L, this.f16286b);
        }

        /* renamed from: k */
        public abstract C4363h mo12945k(AbstractC4364i abstractC4364i, long j);

        /* renamed from: l */
        public boolean mo12948l() {
            return this.f16290f != null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$b */
    /* loaded from: classes.dex */
    public static final class C4370b extends AbstractC4369a {

        /* renamed from: j */
        final List<C4363h> f16294j;

        public C4370b(C4363h c4363h, long j, long j2, long j3, long j4, List<C4372d> list, long j5, List<C4363h> list2, long j6, long j7) {
            super(c4363h, j, j2, j3, j4, list, j5, j6, j7);
            this.f16294j = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4368j.AbstractC4369a
        /* renamed from: g */
        public int mo12946g(long j) {
            return this.f16294j.size();
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4368j.AbstractC4369a
        /* renamed from: k */
        public C4363h mo12945k(AbstractC4364i abstractC4364i, long j) {
            return this.f16294j.get((int) (j - this.f16288d));
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4368j.AbstractC4369a
        /* renamed from: l */
        public boolean mo12948l() {
            return true;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$c */
    /* loaded from: classes.dex */
    public static final class C4371c extends AbstractC4369a {

        /* renamed from: j */
        final C4376m f16295j;

        /* renamed from: k */
        final C4376m f16296k;

        /* renamed from: l */
        final long f16297l;

        public C4371c(C4363h c4363h, long j, long j2, long j3, long j4, long j5, List<C4372d> list, long j6, C4376m c4376m, C4376m c4376m2, long j7, long j8) {
            super(c4363h, j, j2, j3, j5, list, j6, j7, j8);
            this.f16295j = c4376m;
            this.f16296k = c4376m2;
            this.f16297l = j4;
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4368j
        /* renamed from: a */
        public C4363h mo12947a(AbstractC4364i abstractC4364i) {
            C4376m c4376m = this.f16295j;
            if (c4376m != null) {
                C2545v0 c2545v0 = abstractC4364i.f16274b;
                return new C4363h(c4376m.m12933a(c2545v0.f10685a, 0L, c2545v0.f10692h, 0L), 0L, -1L);
            }
            return super.mo12947a(abstractC4364i);
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4368j.AbstractC4369a
        /* renamed from: g */
        public int mo12946g(long j) {
            List<C4372d> list = this.f16290f;
            if (list != null) {
                return list.size();
            }
            long j2 = this.f16297l;
            if (j2 != -1) {
                return (int) ((j2 - this.f16288d) + 1);
            }
            if (j == -9223372036854775807L) {
                return -1;
            }
            return (int) C2500p0.m18388l(j, (this.f16289e * 1000000) / this.f16286b);
        }

        @Override // com.google.android.exoplayer2.source.dash.p324l.AbstractC4368j.AbstractC4369a
        /* renamed from: k */
        public C4363h mo12945k(AbstractC4364i abstractC4364i, long j) {
            List<C4372d> list = this.f16290f;
            long j2 = list != null ? list.get((int) (j - this.f16288d)).f16298a : (j - this.f16288d) * this.f16289e;
            C4376m c4376m = this.f16296k;
            C2545v0 c2545v0 = abstractC4364i.f16274b;
            return new C4363h(c4376m.m12933a(c2545v0.f10685a, j, c2545v0.f10692h, j2), 0L, -1L);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$d */
    /* loaded from: classes.dex */
    public static final class C4372d {

        /* renamed from: a */
        final long f16298a;

        /* renamed from: b */
        final long f16299b;

        public C4372d(long j, long j2) {
            this.f16298a = j;
            this.f16299b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4372d.class != obj.getClass()) {
                return false;
            }
            C4372d c4372d = (C4372d) obj;
            return this.f16298a == c4372d.f16298a && this.f16299b == c4372d.f16299b;
        }

        public int hashCode() {
            return (((int) this.f16298a) * 31) + ((int) this.f16299b);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.l.j$e */
    /* loaded from: classes.dex */
    public static class C4373e extends AbstractC4368j {

        /* renamed from: d */
        final long f16300d;

        /* renamed from: e */
        final long f16301e;

        public C4373e() {
            this(null, 1L, 0L, 0L, 0L);
        }

        public C4373e(C4363h c4363h, long j, long j2, long j3, long j4) {
            super(c4363h, j, j2);
            this.f16300d = j3;
            this.f16301e = j4;
        }

        /* renamed from: c */
        public C4363h m12944c() {
            long j = this.f16301e;
            if (j <= 0) {
                return null;
            }
            return new C4363h(null, this.f16300d, j);
        }
    }

    public AbstractC4368j(C4363h c4363h, long j, long j2) {
        this.f16285a = c4363h;
        this.f16286b = j;
        this.f16287c = j2;
    }

    /* renamed from: a */
    public C4363h mo12947a(AbstractC4364i abstractC4364i) {
        return this.f16285a;
    }

    /* renamed from: b */
    public long m12956b() {
        return C2500p0.m18445I0(this.f16287c, 1000000L, this.f16286b);
    }
}
