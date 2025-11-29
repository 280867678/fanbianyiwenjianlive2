package com.google.android.exoplayer2.source.dash.p190a;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.j */
/* loaded from: classes.dex */
public abstract class SegmentBase {

    /* renamed from: a */
    final RangedUri f18079a;

    /* renamed from: b */
    final long f18080b;

    /* renamed from: c */
    final long f18081c;

    public SegmentBase(RangedUri gVar, long j, long j2) {
        this.f18079a = gVar;
        this.f18080b = j;
        this.f18081c = j2;
    }

    /* renamed from: a */
    public RangedUri mo24566a(Representation hVar) {
        return this.f18079a;
    }

    /* renamed from: a */
    public long m24572a() {
        return C2855ab.m22916d(this.f18081c, 1000000L, this.f18080b);
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$e */
    /* loaded from: classes.dex */
    public static class C2668e extends SegmentBase {

        /* renamed from: d */
        final long f18090d;

        /* renamed from: e */
        final long f18091e;

        public C2668e(RangedUri gVar, long j, long j2, long j3, long j4) {
            super(gVar, j, j2);
            this.f18090d = j3;
            this.f18091e = j4;
        }

        public C2668e() {
            this(null, 1L, 0L, 0L, 0L);
        }

        /* renamed from: b */
        public RangedUri m24563b() {
            long j = this.f18091e;
            if (j <= 0) {
                return null;
            }
            return new RangedUri(null, this.f18090d, j);
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2664a extends SegmentBase {

        /* renamed from: d */
        final long f18082d;

        /* renamed from: e */
        final long f18083e;

        /* renamed from: f */
        final List<C2667d> f18084f;

        /* renamed from: a */
        public abstract RangedUri mo24565a(Representation hVar, long j);

        /* renamed from: b */
        public abstract int mo24564b(long j);

        public AbstractC2664a(RangedUri gVar, long j, long j2, long j3, long j4, List<C2667d> list) {
            super(gVar, j, j2);
            this.f18082d = j3;
            this.f18083e = j4;
            this.f18084f = list;
        }

        /* renamed from: a */
        public long m24570a(long j, long j2) {
            long b = m24569b();
            long b2 = mo24564b(j2);
            if (b2 == 0) {
                return b;
            }
            if (this.f18084f == null) {
                long j3 = (j / ((this.f18083e * 1000000) / this.f18080b)) + this.f18082d;
                return j3 < b ? b : b2 == -1 ? j3 : Math.min(j3, (b + b2) - 1);
            }
            long j4 = (b2 + b) - 1;
            long j5 = b;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                int i = (m24571a(j6) > j ? 1 : (m24571a(j6) == j ? 0 : -1));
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
        public final long m24568b(long j, long j2) {
            List<C2667d> list = this.f18084f;
            if (list != null) {
                return (list.get((int) (j - this.f18082d)).f18089b * 1000000) / this.f18080b;
            }
            int b = mo24564b(j2);
            return (b == -1 || j != (m24569b() + ((long) b)) - 1) ? (this.f18083e * 1000000) / this.f18080b : j2 - m24571a(j);
        }

        /* renamed from: a */
        public final long m24571a(long j) {
            long j2;
            List<C2667d> list = this.f18084f;
            if (list != null) {
                j2 = list.get((int) (j - this.f18082d)).f18088a - this.f18081c;
            } else {
                j2 = (j - this.f18082d) * this.f18083e;
            }
            return C2855ab.m22916d(j2, 1000000L, this.f18080b);
        }

        /* renamed from: b */
        public long m24569b() {
            return this.f18082d;
        }

        /* renamed from: c */
        public boolean mo24567c() {
            return this.f18084f != null;
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$b */
    /* loaded from: classes.dex */
    public static class C2665b extends AbstractC2664a {

        /* renamed from: g */
        final List<RangedUri> f18085g;

        @Override // com.google.android.exoplayer2.source.dash.p190a.SegmentBase.AbstractC2664a
        /* renamed from: c */
        public boolean mo24567c() {
            return true;
        }

        public C2665b(RangedUri gVar, long j, long j2, long j3, long j4, List<C2667d> list, List<RangedUri> list2) {
            super(gVar, j, j2, j3, j4, list);
            this.f18085g = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.SegmentBase.AbstractC2664a
        /* renamed from: a */
        public RangedUri mo24565a(Representation hVar, long j) {
            return this.f18085g.get((int) (j - this.f18082d));
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.SegmentBase.AbstractC2664a
        /* renamed from: b */
        public int mo24564b(long j) {
            return this.f18085g.size();
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$c */
    /* loaded from: classes.dex */
    public static class C2666c extends AbstractC2664a {

        /* renamed from: g */
        final UrlTemplate f18086g;

        /* renamed from: h */
        final UrlTemplate f18087h;

        public C2666c(RangedUri gVar, long j, long j2, long j3, long j4, List<C2667d> list, UrlTemplate lVar, UrlTemplate lVar2) {
            super(gVar, j, j2, j3, j4, list);
            this.f18086g = lVar;
            this.f18087h = lVar2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.SegmentBase
        /* renamed from: a */
        public RangedUri mo24566a(Representation hVar) {
            UrlTemplate lVar = this.f18086g;
            if (lVar != null) {
                return new RangedUri(lVar.m24561a(hVar.f18065d.f15208c, 0L, hVar.f18065d.f15209d, 0L), 0L, -1L);
            }
            return super.mo24566a(hVar);
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.SegmentBase.AbstractC2664a
        /* renamed from: a */
        public RangedUri mo24565a(Representation hVar, long j) {
            return new RangedUri(this.f18087h.m24561a(hVar.f18065d.f15208c, j, hVar.f18065d.f15209d, this.f18084f != null ? this.f18084f.get((int) (j - this.f18082d)).f18088a : (j - this.f18082d) * this.f18083e), 0L, -1L);
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.SegmentBase.AbstractC2664a
        /* renamed from: b */
        public int mo24564b(long j) {
            if (this.f18084f != null) {
                return this.f18084f.size();
            }
            if (j != C2423C.f15137b) {
                return (int) C2855ab.m22972a(j, (this.f18083e * 1000000) / this.f18080b);
            }
            return -1;
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$d */
    /* loaded from: classes.dex */
    public static class C2667d {

        /* renamed from: a */
        final long f18088a;

        /* renamed from: b */
        final long f18089b;

        public C2667d(long j, long j2) {
            this.f18088a = j;
            this.f18089b = j2;
        }
    }
}
