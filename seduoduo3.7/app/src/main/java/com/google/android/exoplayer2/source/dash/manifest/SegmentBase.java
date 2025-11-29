package com.google.android.exoplayer2.source.dash.manifest;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Util;
import com.google.common.math.BigIntegerMath;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* loaded from: classes.dex */
public abstract class SegmentBase {
    @Nullable

    /* renamed from: a */
    public final RangedUri f17212a;

    /* renamed from: b */
    public final long f17213b;

    /* renamed from: c */
    public final long f17214c;

    /* loaded from: classes.dex */
    public static final class SegmentList extends MultiSegmentBase {
        @Nullable

        /* renamed from: j */
        public final List<RangedUri> f17221j;

        public SegmentList(RangedUri rangedUri, long j, long j2, long j3, long j4, @Nullable List<SegmentTimelineElement> list, long j5, @Nullable List<RangedUri> list2, long j6, long j7) {
            super(rangedUri, j, j2, j3, j4, list, j5, j6, j7);
            this.f17221j = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* renamed from: a */
        public RangedUri mo27635a(Representation representation, long j) {
            return this.f17221j.get((int) (j - this.f17215d));
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* renamed from: c */
        public boolean mo27638c() {
            return true;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* renamed from: a */
        public long mo27637a(long j) {
            return this.f17221j.size();
        }
    }

    /* loaded from: classes.dex */
    public static final class SegmentTimelineElement {

        /* renamed from: a */
        public final long f17225a;

        /* renamed from: b */
        public final long f17226b;

        public SegmentTimelineElement(long j, long j2) {
            this.f17225a = j;
            this.f17226b = j2;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SegmentTimelineElement.class != obj.getClass()) {
                return false;
            }
            SegmentTimelineElement segmentTimelineElement = (SegmentTimelineElement) obj;
            return this.f17225a == segmentTimelineElement.f17225a && this.f17226b == segmentTimelineElement.f17226b;
        }

        public int hashCode() {
            return (((int) this.f17225a) * 31) + ((int) this.f17226b);
        }
    }

    public SegmentBase(@Nullable RangedUri rangedUri, long j, long j2) {
        this.f17212a = rangedUri;
        this.f17213b = j;
        this.f17214c = j2;
    }

    @Nullable
    /* renamed from: a */
    public RangedUri mo27636a(Representation representation) {
        return this.f17212a;
    }

    /* renamed from: a */
    public long m27646a() {
        return Util.m25282c(this.f17214c, 1000000L, this.f17213b);
    }

    /* loaded from: classes.dex */
    public static class SingleSegmentBase extends SegmentBase {

        /* renamed from: d */
        public final long f17227d;

        /* renamed from: e */
        public final long f17228e;

        public SingleSegmentBase(@Nullable RangedUri rangedUri, long j, long j2, long j3, long j4) {
            super(rangedUri, j, j2);
            this.f17227d = j3;
            this.f17228e = j4;
        }

        @Nullable
        /* renamed from: b */
        public RangedUri m27634b() {
            long j = this.f17228e;
            if (j <= 0) {
                return null;
            }
            return new RangedUri(null, this.f17227d, j);
        }

        public SingleSegmentBase() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }

    /* loaded from: classes.dex */
    public static final class SegmentTemplate extends MultiSegmentBase {
        @Nullable

        /* renamed from: j */
        public final UrlTemplate f17222j;
        @Nullable

        /* renamed from: k */
        public final UrlTemplate f17223k;

        /* renamed from: l */
        public final long f17224l;

        public SegmentTemplate(RangedUri rangedUri, long j, long j2, long j3, long j4, long j5, @Nullable List<SegmentTimelineElement> list, long j6, @Nullable UrlTemplate urlTemplate, @Nullable UrlTemplate urlTemplate2, long j7, long j8) {
            super(rangedUri, j, j2, j3, j5, list, j6, j7, j8);
            this.f17222j = urlTemplate;
            this.f17223k = urlTemplate2;
            this.f17224l = j4;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase
        @Nullable
        /* renamed from: a */
        public RangedUri mo27636a(Representation representation) {
            UrlTemplate urlTemplate = this.f17222j;
            if (urlTemplate == null) {
                return SegmentBase.super.mo27636a(representation);
            }
            Format format = representation.f17201b;
            return new RangedUri(urlTemplate.m27622a(format.f13921a, 0L, format.f13928h, 0L), 0L, -1L);
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* renamed from: a */
        public RangedUri mo27635a(Representation representation, long j) {
            long j2;
            List<SegmentTimelineElement> list = this.f17217f;
            if (list != null) {
                j2 = list.get((int) (j - this.f17215d)).f17225a;
            } else {
                j2 = (j - this.f17215d) * this.f17216e;
            }
            long j3 = j2;
            UrlTemplate urlTemplate = this.f17223k;
            Format format = representation.f17201b;
            return new RangedUri(urlTemplate.m27622a(format.f13921a, j, format.f13928h, j3), 0L, -1L);
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.SegmentBase.MultiSegmentBase
        /* renamed from: a */
        public long mo27637a(long j) {
            List<SegmentTimelineElement> list = this.f17217f;
            if (list != null) {
                return list.size();
            }
            long j2 = this.f17224l;
            if (j2 != -1) {
                return (j2 - this.f17215d) + 1;
            }
            if (j != -9223372036854775807L) {
                return BigIntegerMath.m17245a(BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.f17213b)), BigInteger.valueOf(this.f17216e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class MultiSegmentBase extends SegmentBase {

        /* renamed from: d */
        public final long f17215d;

        /* renamed from: e */
        public final long f17216e;
        @Nullable

        /* renamed from: f */
        public final List<SegmentTimelineElement> f17217f;

        /* renamed from: g */
        public final long f17218g;

        /* renamed from: h */
        public final long f17219h;
        @VisibleForTesting

        /* renamed from: i */
        public final long f17220i;

        public MultiSegmentBase(@Nullable RangedUri rangedUri, long j, long j2, long j3, long j4, @Nullable List<SegmentTimelineElement> list, long j5, long j6, long j7) {
            super(rangedUri, j, j2);
            this.f17215d = j3;
            this.f17216e = j4;
            this.f17217f = list;
            this.f17220i = j5;
            this.f17218g = j6;
            this.f17219h = j7;
        }

        /* renamed from: a */
        public abstract long mo27637a(long j);

        /* renamed from: a */
        public long m27645a(long j, long j2) {
            long a = mo27637a(j);
            return a != -1 ? a : (int) (m27639e((j2 - this.f17219h) + this.f17220i, j) - m27642b(j, j2));
        }

        /* renamed from: a */
        public abstract RangedUri mo27635a(Representation representation, long j);

        /* renamed from: b */
        public final long m27643b(long j) {
            long j2;
            List<SegmentTimelineElement> list = this.f17217f;
            if (list != null) {
                j2 = list.get((int) (j - this.f17215d)).f17225a - this.f17214c;
            } else {
                j2 = (j - this.f17215d) * this.f17216e;
            }
            return Util.m25282c(j2, 1000000L, this.f17213b);
        }

        /* renamed from: c */
        public long m27641c(long j, long j2) {
            if (this.f17217f != null) {
                return -9223372036854775807L;
            }
            long b = m27642b(j, j2) + m27645a(j, j2);
            return (m27643b(b) + m27640d(b, j)) - this.f17220i;
        }

        /* renamed from: d */
        public final long m27640d(long j, long j2) {
            List<SegmentTimelineElement> list = this.f17217f;
            if (list != null) {
                return (list.get((int) (j - this.f17215d)).f17226b * 1000000) / this.f17213b;
            }
            long a = mo27637a(j2);
            if (a == -1 || j != (m27644b() + a) - 1) {
                return (this.f17216e * 1000000) / this.f17213b;
            }
            return j2 - m27643b(j);
        }

        /* renamed from: e */
        public long m27639e(long j, long j2) {
            long b = m27644b();
            long a = mo27637a(j2);
            if (a == 0) {
                return b;
            }
            if (this.f17217f == null) {
                long j3 = (j / ((this.f17216e * 1000000) / this.f17213b)) + this.f17215d;
                return j3 < b ? b : a == -1 ? j3 : Math.min(j3, (b + a) - 1);
            }
            long j4 = (a + b) - 1;
            long j5 = b;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                int i = (m27643b(j6) > j ? 1 : (m27643b(j6) == j ? 0 : -1));
                if (i < 0) {
                    j5 = j6 + 1;
                } else if (i <= 0) {
                    return j6;
                } else {
                    j4 = j6 - 1;
                }
            }
            return j5 == b ? j5 : j4;
        }

        /* renamed from: b */
        public long m27644b() {
            return this.f17215d;
        }

        /* renamed from: c */
        public boolean mo27638c() {
            return this.f17217f != null;
        }

        /* renamed from: b */
        public long m27642b(long j, long j2) {
            if (mo27637a(j) == -1) {
                long j3 = this.f17218g;
                if (j3 != -9223372036854775807L) {
                    return Math.max(m27644b(), m27639e((j2 - this.f17219h) - j3, j));
                }
            }
            return m27644b();
        }
    }
}
