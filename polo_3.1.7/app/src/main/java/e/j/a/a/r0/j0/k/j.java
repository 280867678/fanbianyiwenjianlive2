package e.j.a.a.r0.j0.k;

import com.google.android.exoplayer2.Format;
import e.j.a.a.w0.i0;
import java.util.List;

/* compiled from: SegmentBase.java */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public final h f10108a;

    /* renamed from: b  reason: collision with root package name */
    public final long f10109b;

    /* renamed from: c  reason: collision with root package name */
    public final long f10110c;

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class b extends a {

        /* renamed from: g  reason: collision with root package name */
        public final List<h> f10114g;

        public b(h hVar, long j, long j2, long j3, long j4, List<d> list, List<h> list2) {
            super(hVar, j, j2, j3, j4, list);
            this.f10114g = list2;
        }

        @Override // e.j.a.a.r0.j0.k.j.a
        public h a(i iVar, long j) {
            return this.f10114g.get((int) (j - this.f10111d));
        }

        @Override // e.j.a.a.r0.j0.k.j.a
        public boolean c() {
            return true;
        }

        @Override // e.j.a.a.r0.j0.k.j.a
        public int a(long j) {
            return this.f10114g.size();
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final long f10117a;

        /* renamed from: b  reason: collision with root package name */
        public final long f10118b;

        public d(long j, long j2) {
            this.f10117a = j;
            this.f10118b = j2;
        }
    }

    public j(h hVar, long j, long j2) {
        this.f10108a = hVar;
        this.f10109b = j;
        this.f10110c = j2;
    }

    public h a(i iVar) {
        return this.f10108a;
    }

    public long a() {
        return i0.c(this.f10110c, 1000000L, this.f10109b);
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class e extends j {

        /* renamed from: d  reason: collision with root package name */
        public final long f10119d;

        /* renamed from: e  reason: collision with root package name */
        public final long f10120e;

        public e(h hVar, long j, long j2, long j3, long j4) {
            super(hVar, j, j2);
            this.f10119d = j3;
            this.f10120e = j4;
        }

        public h b() {
            long j = this.f10120e;
            if (j <= 0) {
                return null;
            }
            return new h(null, this.f10119d, j);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class c extends a {

        /* renamed from: g  reason: collision with root package name */
        public final l f10115g;

        /* renamed from: h  reason: collision with root package name */
        public final l f10116h;

        public c(h hVar, long j, long j2, long j3, long j4, List<d> list, l lVar, l lVar2) {
            super(hVar, j, j2, j3, j4, list);
            this.f10115g = lVar;
            this.f10116h = lVar2;
        }

        @Override // e.j.a.a.r0.j0.k.j
        public h a(i iVar) {
            l lVar = this.f10115g;
            if (lVar == null) {
                return j.super.a(iVar);
            }
            Format format = iVar.f10099a;
            return new h(lVar.a(format.f2373b, 0L, format.f2375d, 0L), 0L, -1L);
        }

        @Override // e.j.a.a.r0.j0.k.j.a
        public h a(i iVar, long j) {
            long j2;
            List<d> list = this.f10113f;
            if (list != null) {
                j2 = list.get((int) (j - this.f10111d)).f10117a;
            } else {
                j2 = (j - this.f10111d) * this.f10112e;
            }
            l lVar = this.f10116h;
            Format format = iVar.f10099a;
            return new h(lVar.a(format.f2373b, j, format.f2375d, j2), 0L, -1L);
        }

        @Override // e.j.a.a.r0.j0.k.j.a
        public int a(long j) {
            List<d> list = this.f10113f;
            if (list != null) {
                return list.size();
            }
            if (j != -9223372036854775807L) {
                return (int) i0.a(j, (this.f10112e * 1000000) / this.f10109b);
            }
            return -1;
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static abstract class a extends j {

        /* renamed from: d  reason: collision with root package name */
        public final long f10111d;

        /* renamed from: e  reason: collision with root package name */
        public final long f10112e;

        /* renamed from: f  reason: collision with root package name */
        public final List<d> f10113f;

        public a(h hVar, long j, long j2, long j3, long j4, List<d> list) {
            super(hVar, j, j2);
            this.f10111d = j3;
            this.f10112e = j4;
            this.f10113f = list;
        }

        public abstract int a(long j);

        public final long a(long j, long j2) {
            List<d> list = this.f10113f;
            if (list != null) {
                return (list.get((int) (j - this.f10111d)).f10118b * 1000000) / this.f10109b;
            }
            int a2 = a(j2);
            return (a2 == -1 || j != (b() + ((long) a2)) - 1) ? (this.f10112e * 1000000) / this.f10109b : j2 - b(j);
        }

        public abstract h a(i iVar, long j);

        public long b(long j, long j2) {
            long b2 = b();
            long a2 = a(j2);
            if (a2 == 0) {
                return b2;
            }
            if (this.f10113f == null) {
                long j3 = (j / ((this.f10112e * 1000000) / this.f10109b)) + this.f10111d;
                return j3 < b2 ? b2 : a2 == -1 ? j3 : Math.min(j3, (b2 + a2) - 1);
            }
            long j4 = (a2 + b2) - 1;
            long j5 = b2;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                long b3 = b(j6);
                if (b3 < j) {
                    j5 = j6 + 1;
                } else if (b3 <= j) {
                    return j6;
                } else {
                    j4 = j6 - 1;
                }
            }
            return j5 == b2 ? j5 : j4;
        }

        public boolean c() {
            return this.f10113f != null;
        }

        public final long b(long j) {
            long j2;
            List<d> list = this.f10113f;
            if (list != null) {
                j2 = list.get((int) (j - this.f10111d)).f10117a - this.f10110c;
            } else {
                j2 = (j - this.f10111d) * this.f10112e;
            }
            return i0.c(j2, 1000000L, this.f10109b);
        }

        public long b() {
            return this.f10111d;
        }
    }
}
