package com.google.android.exoplayer2.source.dash.k;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.b0;
import java.util.List;

/* compiled from: SegmentBase.java */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    final g f5180a;

    /* renamed from: b  reason: collision with root package name */
    final long f5181b;

    /* renamed from: c  reason: collision with root package name */
    final long f5182c;

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class b extends a {
        final List<g> g;

        public b(g gVar, long j, long j2, long j3, long j4, List<d> list, List<g> list2) {
            super(gVar, j, j2, j3, j4, list);
            this.g = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.k.j.a
        public g a(h hVar, long j) {
            return this.g.get((int) (j - this.f5183d));
        }

        @Override // com.google.android.exoplayer2.source.dash.k.j.a
        public boolean c() {
            return true;
        }

        @Override // com.google.android.exoplayer2.source.dash.k.j.a
        public int a(long j) {
            return this.g.size();
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final long f5184a;

        /* renamed from: b  reason: collision with root package name */
        final long f5185b;

        public d(long j, long j2) {
            this.f5184a = j;
            this.f5185b = j2;
        }
    }

    public j(g gVar, long j, long j2) {
        this.f5180a = gVar;
        this.f5181b = j;
        this.f5182c = j2;
    }

    public g a(h hVar) {
        return this.f5180a;
    }

    public long a() {
        return b0.c(this.f5182c, 1000000L, this.f5181b);
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class e extends j {

        /* renamed from: d  reason: collision with root package name */
        final long f5186d;
        final long e;

        public e(g gVar, long j, long j2, long j3, long j4) {
            super(gVar, j, j2);
            this.f5186d = j3;
            this.e = j4;
        }

        public g b() {
            long j = this.e;
            if (j <= 0) {
                return null;
            }
            return new g(null, this.f5186d, j);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class c extends a {
        final l g;
        final l h;

        public c(g gVar, long j, long j2, long j3, long j4, List<d> list, l lVar, l lVar2) {
            super(gVar, j, j2, j3, j4, list);
            this.g = lVar;
            this.h = lVar2;
        }

        @Override // com.google.android.exoplayer2.source.dash.k.j
        public g a(h hVar) {
            l lVar = this.g;
            if (lVar == null) {
                return j.super.a(hVar);
            }
            Format format = hVar.f5179d;
            return new g(lVar.a(format.o0, 0L, format.p0, 0L), 0L, -1L);
        }

        @Override // com.google.android.exoplayer2.source.dash.k.j.a
        public g a(h hVar, long j) {
            long j2;
            List<d> list = this.f;
            if (list != null) {
                j2 = list.get((int) (j - this.f5183d)).f5184a;
            } else {
                j2 = (j - this.f5183d) * this.e;
            }
            l lVar = this.h;
            Format format = hVar.f5179d;
            return new g(lVar.a(format.o0, j, format.p0, j2), 0L, -1L);
        }

        @Override // com.google.android.exoplayer2.source.dash.k.j.a
        public int a(long j) {
            List<d> list = this.f;
            if (list != null) {
                return list.size();
            }
            if (j != C.f4435b) {
                return (int) b0.a(j, (this.e * 1000000) / this.f5181b);
            }
            return -1;
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static abstract class a extends j {

        /* renamed from: d  reason: collision with root package name */
        final long f5183d;
        final long e;
        final List<d> f;

        public a(g gVar, long j, long j2, long j3, long j4, List<d> list) {
            super(gVar, j, j2);
            this.f5183d = j3;
            this.e = j4;
            this.f = list;
        }

        public abstract int a(long j);

        public final long a(long j, long j2) {
            List<d> list = this.f;
            if (list != null) {
                return (list.get((int) (j - this.f5183d)).f5185b * 1000000) / this.f5181b;
            }
            int a2 = a(j2);
            return (a2 == -1 || j != (b() + ((long) a2)) - 1) ? (this.e * 1000000) / this.f5181b : j2 - b(j);
        }

        public abstract g a(h hVar, long j);

        public long b(long j, long j2) {
            long b2 = b();
            long a2 = a(j2);
            if (a2 == 0) {
                return b2;
            }
            if (this.f == null) {
                long j3 = (j / ((this.e * 1000000) / this.f5181b)) + this.f5183d;
                return j3 < b2 ? b2 : a2 == -1 ? j3 : Math.min(j3, (b2 + a2) - 1);
            }
            long j4 = (a2 + b2) - 1;
            long j5 = b2;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                int i = (b(j6) > j ? 1 : (b(j6) == j ? 0 : -1));
                if (i < 0) {
                    j5 = j6 + 1;
                } else if (i <= 0) {
                    return j6;
                } else {
                    j4 = j6 - 1;
                }
            }
            return j5 == b2 ? j5 : j4;
        }

        public boolean c() {
            return this.f != null;
        }

        public final long b(long j) {
            long j2;
            List<d> list = this.f;
            if (list != null) {
                j2 = list.get((int) (j - this.f5183d)).f5184a - this.f5182c;
            } else {
                j2 = (j - this.f5183d) * this.e;
            }
            return b0.c(j2, 1000000L, this.f5181b);
        }

        public long b() {
            return this.f5183d;
        }
    }
}
