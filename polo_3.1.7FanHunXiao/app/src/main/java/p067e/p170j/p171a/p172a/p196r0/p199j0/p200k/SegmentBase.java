package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import com.google.android.exoplayer2.Format;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.j0.k.j */
/* loaded from: classes.dex */
public abstract class SegmentBase {

    /* renamed from: a */
    public final RangedUri f15249a;

    /* renamed from: b */
    public final long f15250b;

    /* renamed from: c */
    public final long f15251c;

    /* compiled from: SegmentBase.java */
    /* renamed from: e.j.a.a.r0.j0.k.j$b */
    /* loaded from: classes.dex */
    public static class C4532b extends AbstractC4531a {

        /* renamed from: g */
        public final List<RangedUri> f15255g;

        public C4532b(RangedUri hVar, long j, long j2, long j3, long j4, List<C4534d> list, List<RangedUri> list2) {
            super(hVar, j, j2, j3, j4, list);
            this.f15255g = list2;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase.AbstractC4531a
        /* renamed from: a */
        public RangedUri mo7339a(Representation iVar, long j) {
            return this.f15255g.get((int) (j - this.f15252d));
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase.AbstractC4531a
        /* renamed from: c */
        public boolean mo7342c() {
            return true;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase.AbstractC4531a
        /* renamed from: a */
        public int mo7341a(long j) {
            return this.f15255g.size();
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: e.j.a.a.r0.j0.k.j$d */
    /* loaded from: classes.dex */
    public static class C4534d {

        /* renamed from: a */
        public final long f15258a;

        /* renamed from: b */
        public final long f15259b;

        public C4534d(long j, long j2) {
            this.f15258a = j;
            this.f15259b = j2;
        }
    }

    public SegmentBase(RangedUri hVar, long j, long j2) {
        this.f15249a = hVar;
        this.f15250b = j;
        this.f15251c = j2;
    }

    /* renamed from: a */
    public RangedUri mo7340a(Representation iVar) {
        return this.f15249a;
    }

    /* renamed from: a */
    public long m7347a() {
        return C4643i0.m6232c(this.f15251c, 1000000L, this.f15250b);
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: e.j.a.a.r0.j0.k.j$e */
    /* loaded from: classes.dex */
    public static class C4535e extends SegmentBase {

        /* renamed from: d */
        public final long f15260d;

        /* renamed from: e */
        public final long f15261e;

        public C4535e(RangedUri hVar, long j, long j2, long j3, long j4) {
            super(hVar, j, j2);
            this.f15260d = j3;
            this.f15261e = j4;
        }

        /* renamed from: b */
        public RangedUri m7338b() {
            long j = this.f15261e;
            if (j <= 0) {
                return null;
            }
            return new RangedUri(null, this.f15260d, j);
        }

        public C4535e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: e.j.a.a.r0.j0.k.j$c */
    /* loaded from: classes.dex */
    public static class C4533c extends AbstractC4531a {

        /* renamed from: g */
        public final UrlTemplate f15256g;

        /* renamed from: h */
        public final UrlTemplate f15257h;

        public C4533c(RangedUri hVar, long j, long j2, long j3, long j4, List<C4534d> list, UrlTemplate lVar, UrlTemplate lVar2) {
            super(hVar, j, j2, j3, j4, list);
            this.f15256g = lVar;
            this.f15257h = lVar2;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase
        /* renamed from: a */
        public RangedUri mo7340a(Representation iVar) {
            UrlTemplate lVar = this.f15256g;
            if (lVar == null) {
                return SegmentBase.super.mo7340a(iVar);
            }
            Format format = iVar.f15240a;
            return new RangedUri(lVar.m7329a(format.f3244b, 0L, format.f3246d, 0L), 0L, -1L);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase.AbstractC4531a
        /* renamed from: a */
        public RangedUri mo7339a(Representation iVar, long j) {
            long j2;
            List<C4534d> list = this.f15254f;
            if (list != null) {
                j2 = list.get((int) (j - this.f15252d)).f15258a;
            } else {
                j2 = (j - this.f15252d) * this.f15253e;
            }
            UrlTemplate lVar = this.f15257h;
            Format format = iVar.f15240a;
            return new RangedUri(lVar.m7329a(format.f3244b, j, format.f3246d, j2), 0L, -1L);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase.AbstractC4531a
        /* renamed from: a */
        public int mo7341a(long j) {
            List<C4534d> list = this.f15254f;
            if (list != null) {
                return list.size();
            }
            if (j != -9223372036854775807L) {
                return (int) C4643i0.m6281a(j, (this.f15253e * 1000000) / this.f15250b);
            }
            return -1;
        }
    }

    /* compiled from: SegmentBase.java */
    /* renamed from: e.j.a.a.r0.j0.k.j$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4531a extends SegmentBase {

        /* renamed from: d */
        public final long f15252d;

        /* renamed from: e */
        public final long f15253e;

        /* renamed from: f */
        public final List<C4534d> f15254f;

        public AbstractC4531a(RangedUri hVar, long j, long j2, long j3, long j4, List<C4534d> list) {
            super(hVar, j, j2);
            this.f15252d = j3;
            this.f15253e = j4;
            this.f15254f = list;
        }

        /* renamed from: a */
        public abstract int mo7341a(long j);

        /* renamed from: a */
        public final long m7346a(long j, long j2) {
            List<C4534d> list = this.f15254f;
            if (list != null) {
                return (list.get((int) (j - this.f15252d)).f15259b * 1000000) / this.f15250b;
            }
            int a = mo7341a(j2);
            return (a == -1 || j != (m7345b() + ((long) a)) - 1) ? (this.f15253e * 1000000) / this.f15250b : j2 - m7344b(j);
        }

        /* renamed from: a */
        public abstract RangedUri mo7339a(Representation iVar, long j);

        /* renamed from: b */
        public long m7343b(long j, long j2) {
            long b = m7345b();
            long a = mo7341a(j2);
            if (a == 0) {
                return b;
            }
            if (this.f15254f == null) {
                long j3 = (j / ((this.f15253e * 1000000) / this.f15250b)) + this.f15252d;
                return j3 < b ? b : a == -1 ? j3 : Math.min(j3, (b + a) - 1);
            }
            long j4 = (a + b) - 1;
            long j5 = b;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                long b2 = m7344b(j6);
                if (b2 < j) {
                    j5 = j6 + 1;
                } else if (b2 <= j) {
                    return j6;
                } else {
                    j4 = j6 - 1;
                }
            }
            return j5 == b ? j5 : j4;
        }

        /* renamed from: c */
        public boolean mo7342c() {
            return this.f15254f != null;
        }

        /* renamed from: b */
        public final long m7344b(long j) {
            long j2;
            List<C4534d> list = this.f15254f;
            if (list != null) {
                j2 = list.get((int) (j - this.f15252d)).f15258a - this.f15251c;
            } else {
                j2 = (j - this.f15252d) * this.f15253e;
            }
            return C4643i0.m6232c(j2, 1000000L, this.f15250b);
        }

        /* renamed from: b */
        public long m7345b() {
            return this.f15252d;
        }
    }
}
