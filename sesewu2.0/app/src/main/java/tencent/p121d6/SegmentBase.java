package tencent.p121d6;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import tencent.p124d9.BigIntegerMath;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d6.j */
/* loaded from: classes.dex */
public abstract class SegmentBase {

    /* renamed from: a */
    public final RangedUri f7374a;

    /* renamed from: b */
    public final long f7375b;

    /* renamed from: c */
    public final long f7376c;

    /* compiled from: SegmentBase.java */
    /* renamed from: tencent.d6.j$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1499a extends SegmentBase {

        /* renamed from: d */
        public final long f7377d;

        /* renamed from: e */
        public final long f7378e;

        /* renamed from: f */
        public final List<C1502d> f7379f;

        /* renamed from: g */
        public final long f7380g;

        /* renamed from: h */
        public final long f7381h;

        /* renamed from: i */
        public final long f7382i;

        public AbstractC1499a(RangedUri hVar, long j, long j2, long j3, long j4, List<C1502d> list, long j5, long j6, long j7) {
            super(hVar, j, j2);
            this.f7377d = j3;
            this.f7378e = j4;
            this.f7379f = list;
            this.f7382i = j5;
            this.f7380g = j6;
            this.f7381h = j7;
        }

        /* renamed from: b */
        public long m9174b(long j, long j2) {
            long d = mo9167d(j);
            return d != -1 ? d : (int) (m9171f((j2 - this.f7381h) + this.f7382i, j) - m9173c(j, j2));
        }

        /* renamed from: c */
        public long m9173c(long j, long j2) {
            if (mo9167d(j) == -1) {
                long j3 = this.f7380g;
                if (j3 != -9223372036854775807L) {
                    return Math.max(this.f7377d, m9171f((j2 - this.f7381h) - j3, j));
                }
            }
            return this.f7377d;
        }

        /* renamed from: d */
        public abstract long mo9167d(long j);

        /* renamed from: e */
        public final long m9172e(long j, long j2) {
            List<C1502d> list = this.f7379f;
            if (list != null) {
                return (list.get((int) (j - this.f7377d)).f7388b * 1000000) / this.f7375b;
            }
            long d = mo9167d(j2);
            if (d == -1 || j != (this.f7377d + d) - 1) {
                return (this.f7378e * 1000000) / this.f7375b;
            }
            return j2 - m9170g(j);
        }

        /* renamed from: f */
        public long m9171f(long j, long j2) {
            long j3 = this.f7377d;
            long d = mo9167d(j2);
            if (d == 0) {
                return j3;
            }
            if (this.f7379f == null) {
                long j4 = (j / ((this.f7378e * 1000000) / this.f7375b)) + this.f7377d;
                return j4 < j3 ? j3 : d == -1 ? j4 : Math.min(j4, (j3 + d) - 1);
            }
            long j5 = (d + j3) - 1;
            long j6 = j3;
            while (j6 <= j5) {
                long j7 = ((j5 - j6) / 2) + j6;
                int i = (m9170g(j7) > j ? 1 : (m9170g(j7) == j ? 0 : -1));
                if (i < 0) {
                    j6 = j7 + 1;
                } else if (i <= 0) {
                    return j7;
                } else {
                    j5 = j7 - 1;
                }
            }
            return j6 == j3 ? j6 : j5;
        }

        /* renamed from: g */
        public final long m9170g(long j) {
            long j2;
            List<C1502d> list = this.f7379f;
            if (list != null) {
                j2 = list.get((int) (j - this.f7377d)).f7387a - this.f7376c;
            } else {
                j2 = (j - this.f7377d) * this.f7378e;
            }
            return C6958m0.m637P(j2, 1000000L, this.f7375b);
        }

        /* renamed from: h */
        public abstract RangedUri mo9166h(Representation iVar, long j);

        /* renamed from: i */
        public boolean mo9169i() {
            return this.f7379f != null;
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: tencent.d6.j$b */
    /* loaded from: classes.dex */
    public static final class C1500b extends AbstractC1499a {

        /* renamed from: j */
        public final List<RangedUri> f7383j;

        public C1500b(RangedUri hVar, long j, long j2, long j3, long j4, List<C1502d> list, long j5, List<RangedUri> list2, long j6, long j7) {
            super(hVar, j, j2, j3, j4, list, j5, j6, j7);
            this.f7383j = list2;
        }

        @Override // tencent.p121d6.SegmentBase.AbstractC1499a
        /* renamed from: d */
        public long mo9167d(long j) {
            return this.f7383j.size();
        }

        @Override // tencent.p121d6.SegmentBase.AbstractC1499a
        /* renamed from: h */
        public RangedUri mo9166h(Representation iVar, long j) {
            return this.f7383j.get((int) (j - this.f7377d));
        }

        @Override // tencent.p121d6.SegmentBase.AbstractC1499a
        /* renamed from: i */
        public boolean mo9169i() {
            return true;
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: tencent.d6.j$c */
    /* loaded from: classes.dex */
    public static final class C1501c extends AbstractC1499a {

        /* renamed from: j */
        public final UrlTemplate f7384j;

        /* renamed from: k */
        public final UrlTemplate f7385k;

        /* renamed from: l */
        public final long f7386l;

        public C1501c(RangedUri hVar, long j, long j2, long j3, long j4, long j5, List<C1502d> list, long j6, UrlTemplate mVar, UrlTemplate mVar2, long j7, long j8) {
            super(hVar, j, j2, j3, j5, list, j6, j7, j8);
            this.f7384j = mVar;
            this.f7385k = mVar2;
            this.f7386l = j4;
        }

        @Override // tencent.p121d6.SegmentBase
        /* renamed from: a */
        public RangedUri mo9168a(Representation iVar) {
            UrlTemplate mVar = this.f7384j;
            if (mVar == null) {
                return this.f7374a;
            }
            Format y0Var = iVar.f7365a;
            return new RangedUri(mVar.m9155a(y0Var.f22194a, 0L, y0Var.f22201h, 0L), 0L, -1L);
        }

        @Override // tencent.p121d6.SegmentBase.AbstractC1499a
        /* renamed from: d */
        public long mo9167d(long j) {
            List<C1502d> list = this.f7379f;
            if (list != null) {
                return list.size();
            }
            long j2 = this.f7386l;
            if (j2 != -1) {
                return (j2 - this.f7377d) + 1;
            }
            if (j == -9223372036854775807L) {
                return -1L;
            }
            BigInteger multiply = BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.f7375b));
            BigInteger multiply2 = BigInteger.valueOf(this.f7378e).multiply(BigInteger.valueOf(1000000L));
            RoundingMode roundingMode = RoundingMode.CEILING;
            int i = BigIntegerMath.f7471a;
            return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
        }

        @Override // tencent.p121d6.SegmentBase.AbstractC1499a
        /* renamed from: h */
        public RangedUri mo9166h(Representation iVar, long j) {
            long j2;
            List<C1502d> list = this.f7379f;
            if (list != null) {
                j2 = list.get((int) (j - this.f7377d)).f7387a;
            } else {
                j2 = (j - this.f7377d) * this.f7378e;
            }
            long j3 = j2;
            UrlTemplate mVar = this.f7385k;
            Format y0Var = iVar.f7365a;
            return new RangedUri(mVar.m9155a(y0Var.f22194a, j, y0Var.f22201h, j3), 0L, -1L);
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: tencent.d6.j$d */
    /* loaded from: classes.dex */
    public static final class C1502d {

        /* renamed from: a */
        public final long f7387a;

        /* renamed from: b */
        public final long f7388b;

        public C1502d(long j, long j2) {
            this.f7387a = j;
            this.f7388b = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1502d.class != obj.getClass()) {
                return false;
            }
            C1502d dVar = (C1502d) obj;
            return this.f7387a == dVar.f7387a && this.f7388b == dVar.f7388b;
        }

        public int hashCode() {
            return (((int) this.f7387a) * 31) + ((int) this.f7388b);
        }
    }

    public SegmentBase(RangedUri hVar, long j, long j2) {
        this.f7374a = hVar;
        this.f7375b = j;
        this.f7376c = j2;
    }

    /* renamed from: a */
    public RangedUri mo9168a(Representation iVar) {
        return this.f7374a;
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: tencent.d6.j$e */
    /* loaded from: classes.dex */
    public static class C1503e extends SegmentBase {

        /* renamed from: d */
        public final long f7389d;

        /* renamed from: e */
        public final long f7390e;

        public C1503e() {
            super(null, 1L, 0L);
            this.f7389d = 0L;
            this.f7390e = 0L;
        }

        public C1503e(RangedUri hVar, long j, long j2, long j3, long j4) {
            super(hVar, j, j2);
            this.f7389d = j3;
            this.f7390e = j4;
        }
    }
}
