package com.google.android.exoplayer2.source.dash.p170a;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.j */
/* loaded from: classes.dex */
public abstract class SegmentBase {

    /* renamed from: a */
    final RangedUri f16053a;

    /* renamed from: b */
    final long f16054b;

    /* renamed from: c */
    final long f16055c;

    public SegmentBase(RangedUri gVar, long j, long j2) {
        this.f16053a = gVar;
        this.f16054b = j;
        this.f16055c = j2;
    }

    /* renamed from: a */
    public RangedUri mo21981a(Representation hVar) {
        return this.f16053a;
    }

    /* renamed from: a */
    public long m21987a() {
        return C2493ab.m20331d(this.f16055c, 1000000L, this.f16054b);
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$e */
    /* loaded from: classes.dex */
    public static class C2306e extends SegmentBase {

        /* renamed from: d */
        final long f16064d;

        /* renamed from: e */
        final long f16065e;

        public C2306e(RangedUri gVar, long j, long j2, long j3, long j4) {
            super(gVar, j, j2);
            this.f16064d = j3;
            this.f16065e = j4;
        }

        public C2306e() {
            this(null, 1L, 0L, 0L, 0L);
        }

        /* renamed from: b */
        public RangedUri m21978b() {
            long j = this.f16065e;
            if (j <= 0) {
                return null;
            }
            return new RangedUri(null, this.f16064d, j);
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2302a extends SegmentBase {

        /* renamed from: d */
        final long f16056d;

        /* renamed from: e */
        final long f16057e;

        /* renamed from: f */
        final List<C2305d> f16058f;

        /* renamed from: a */
        public abstract RangedUri mo21980a(Representation hVar, long j);

        /* renamed from: b */
        public abstract int mo21979b(long j);

        public AbstractC2302a(RangedUri gVar, long j, long j2, long j3, long j4, List<C2305d> list) {
            super(gVar, j, j2);
            this.f16056d = j3;
            this.f16057e = j4;
            this.f16058f = list;
        }

        /* renamed from: a */
        public long m21985a(long j, long j2) {
            long b = m21984b();
            long b2 = mo21979b(j2);
            if (b2 == 0) {
                return b;
            }
            if (this.f16058f == null) {
                long j3 = (j / ((this.f16057e * 1000000) / this.f16054b)) + this.f16056d;
                return j3 < b ? b : b2 == -1 ? j3 : Math.min(j3, (b + b2) - 1);
            }
            long j4 = (b2 + b) - 1;
            long j5 = b;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                int i = (m21986a(j6) > j ? 1 : (m21986a(j6) == j ? 0 : -1));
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
        public final long m21983b(long j, long j2) {
            List<C2305d> list = this.f16058f;
            if (list != null) {
                return (list.get((int) (j - this.f16056d)).f16063b * 1000000) / this.f16054b;
            }
            int b = mo21979b(j2);
            return (b == -1 || j != (m21984b() + ((long) b)) - 1) ? (this.f16057e * 1000000) / this.f16054b : j2 - m21986a(j);
        }

        /* renamed from: a */
        public final long m21986a(long j) {
            long j2;
            List<C2305d> list = this.f16058f;
            if (list != null) {
                j2 = list.get((int) (j - this.f16056d)).f16062a - this.f16055c;
            } else {
                j2 = (j - this.f16056d) * this.f16057e;
            }
            return C2493ab.m20331d(j2, 1000000L, this.f16054b);
        }

        /* renamed from: b */
        public long m21984b() {
            return this.f16056d;
        }

        /* renamed from: c */
        public boolean mo21982c() {
            return this.f16058f != null;
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$b */
    /* loaded from: classes.dex */
    public static class C2303b extends AbstractC2302a {

        /* renamed from: g */
        final List<RangedUri> f16059g;

        @Override // com.google.android.exoplayer2.source.dash.p170a.SegmentBase.AbstractC2302a
        /* renamed from: c */
        public boolean mo21982c() {
            return true;
        }

        public C2303b(RangedUri gVar, long j, long j2, long j3, long j4, List<C2305d> list, List<RangedUri> list2) {
            super(gVar, j, j2, j3, j4, list);
            this.f16059g = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.SegmentBase.AbstractC2302a
        /* renamed from: a */
        public RangedUri mo21980a(Representation hVar, long j) {
            return this.f16059g.get((int) (j - this.f16056d));
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.SegmentBase.AbstractC2302a
        /* renamed from: b */
        public int mo21979b(long j) {
            return this.f16059g.size();
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$c */
    /* loaded from: classes.dex */
    public static class C2304c extends AbstractC2302a {

        /* renamed from: g */
        final UrlTemplate f16060g;

        /* renamed from: h */
        final UrlTemplate f16061h;

        public C2304c(RangedUri gVar, long j, long j2, long j3, long j4, List<C2305d> list, UrlTemplate lVar, UrlTemplate lVar2) {
            super(gVar, j, j2, j3, j4, list);
            this.f16060g = lVar;
            this.f16061h = lVar2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.SegmentBase
        /* renamed from: a */
        public RangedUri mo21981a(Representation hVar) {
            UrlTemplate lVar = this.f16060g;
            if (lVar != null) {
                return new RangedUri(lVar.m21976a(hVar.f16039d.f13182c, 0L, hVar.f16039d.f13183d, 0L), 0L, -1L);
            }
            return super.mo21981a(hVar);
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.SegmentBase.AbstractC2302a
        /* renamed from: a */
        public RangedUri mo21980a(Representation hVar, long j) {
            return new RangedUri(this.f16061h.m21976a(hVar.f16039d.f13182c, j, hVar.f16039d.f13183d, this.f16058f != null ? this.f16058f.get((int) (j - this.f16056d)).f16062a : (j - this.f16056d) * this.f16057e), 0L, -1L);
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.SegmentBase.AbstractC2302a
        /* renamed from: b */
        public int mo21979b(long j) {
            if (this.f16058f != null) {
                return this.f16058f.size();
            }
            if (j != C2061C.f13111b) {
                return (int) C2493ab.m20387a(j, (this.f16057e * 1000000) / this.f16054b);
            }
            return -1;
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$d */
    /* loaded from: classes.dex */
    public static class C2305d {

        /* renamed from: a */
        final long f16062a;

        /* renamed from: b */
        final long f16063b;

        public C2305d(long j, long j2) {
            this.f16062a = j;
            this.f16063b = j2;
        }
    }
}
