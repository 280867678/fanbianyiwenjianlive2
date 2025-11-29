package com.google.android.exoplayer2.source.dash.p205a;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.j */
/* loaded from: classes4.dex */
public abstract class AbstractC6419j {

    /* renamed from: a */
    final C6413g f20172a;

    /* renamed from: b */
    final long f20173b;

    /* renamed from: c */
    final long f20174c;

    public AbstractC6419j(C6413g gVar, long j, long j2) {
        this.f20172a = gVar;
        this.f20173b = j;
        this.f20174c = j2;
    }

    /* renamed from: a */
    public C6413g mo49428a(AbstractC6414h hVar) {
        return this.f20172a;
    }

    /* renamed from: a */
    public long m49434a() {
        return C6812ad.m47739d(this.f20174c, 1000000L, this.f20173b);
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$e */
    /* loaded from: classes4.dex */
    public static class C6424e extends AbstractC6419j {

        /* renamed from: d */
        final long f20183d;

        /* renamed from: e */
        final long f20184e;

        public C6424e(C6413g gVar, long j, long j2, long j3, long j4) {
            super(gVar, j, j2);
            this.f20183d = j3;
            this.f20184e = j4;
        }

        public C6424e() {
            this(null, 1L, 0L, 0L, 0L);
        }

        /* renamed from: b */
        public C6413g m49425b() {
            long j = this.f20184e;
            if (j <= 0) {
                return null;
            }
            return new C6413g(null, this.f20183d, j);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC6420a extends AbstractC6419j {

        /* renamed from: d */
        final long f20175d;

        /* renamed from: e */
        final long f20176e;

        /* renamed from: f */
        final List<C6423d> f20177f;

        /* renamed from: a */
        public abstract C6413g mo49427a(AbstractC6414h hVar, long j);

        /* renamed from: b */
        public abstract int mo49426b(long j);

        public AbstractC6420a(C6413g gVar, long j, long j2, long j3, long j4, List<C6423d> list) {
            super(gVar, j, j2);
            this.f20175d = j3;
            this.f20176e = j4;
            this.f20177f = list;
        }

        /* renamed from: a */
        public long m49432a(long j, long j2) {
            long b = m49431b();
            long b2 = mo49426b(j2);
            if (b2 == 0) {
                return b;
            }
            if (this.f20177f == null) {
                long j3 = (j / ((this.f20176e * 1000000) / this.f20173b)) + this.f20175d;
                return j3 < b ? b : b2 == -1 ? j3 : Math.min(j3, (b + b2) - 1);
            }
            long j4 = (b2 + b) - 1;
            long j5 = b;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                long a = m49433a(j6);
                if (a < j) {
                    j5 = j6 + 1;
                } else if (a <= j) {
                    return j6;
                } else {
                    j4 = j6 - 1;
                }
            }
            return j5 == b ? j5 : j4;
        }

        /* renamed from: b */
        public final long m49430b(long j, long j2) {
            List<C6423d> list = this.f20177f;
            if (list != null) {
                return (list.get((int) (j - this.f20175d)).f20182b * 1000000) / this.f20173b;
            }
            int b = mo49426b(j2);
            return (b == -1 || j != (m49431b() + ((long) b)) - 1) ? (this.f20176e * 1000000) / this.f20173b : j2 - m49433a(j);
        }

        /* renamed from: a */
        public final long m49433a(long j) {
            long j2;
            List<C6423d> list = this.f20177f;
            if (list != null) {
                j2 = list.get((int) (j - this.f20175d)).f20181a - this.f20174c;
            } else {
                j2 = (j - this.f20175d) * this.f20176e;
            }
            return C6812ad.m47739d(j2, 1000000L, this.f20173b);
        }

        /* renamed from: b */
        public long m49431b() {
            return this.f20175d;
        }

        /* renamed from: c */
        public boolean mo49429c() {
            return this.f20177f != null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$b */
    /* loaded from: classes4.dex */
    public static class C6421b extends AbstractC6420a {

        /* renamed from: g */
        final List<C6413g> f20178g;

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j.AbstractC6420a
        /* renamed from: c */
        public boolean mo49429c() {
            return true;
        }

        public C6421b(C6413g gVar, long j, long j2, long j3, long j4, List<C6423d> list, List<C6413g> list2) {
            super(gVar, j, j2, j3, j4, list);
            this.f20178g = list2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j.AbstractC6420a
        /* renamed from: a */
        public C6413g mo49427a(AbstractC6414h hVar, long j) {
            return this.f20178g.get((int) (j - this.f20175d));
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j.AbstractC6420a
        /* renamed from: b */
        public int mo49426b(long j) {
            return this.f20178g.size();
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$c */
    /* loaded from: classes4.dex */
    public static class C6422c extends AbstractC6420a {

        /* renamed from: g */
        final C6426l f20179g;

        /* renamed from: h */
        final C6426l f20180h;

        public C6422c(C6413g gVar, long j, long j2, long j3, long j4, List<C6423d> list, C6426l lVar, C6426l lVar2) {
            super(gVar, j, j2, j3, j4, list);
            this.f20179g = lVar;
            this.f20180h = lVar2;
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j
        /* renamed from: a */
        public C6413g mo49428a(AbstractC6414h hVar) {
            C6426l lVar = this.f20179g;
            if (lVar != null) {
                return new C6413g(lVar.m49423a(hVar.f20158d.f17194c, 0L, hVar.f20158d.f17195d, 0L), 0L, -1L);
            }
            return super.mo49428a(hVar);
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j.AbstractC6420a
        /* renamed from: a */
        public C6413g mo49427a(AbstractC6414h hVar, long j) {
            return new C6413g(this.f20180h.m49423a(hVar.f20158d.f17194c, j, hVar.f20158d.f17195d, this.f20177f != null ? this.f20177f.get((int) (j - this.f20175d)).f20181a : (j - this.f20175d) * this.f20176e), 0L, -1L);
        }

        @Override // com.google.android.exoplayer2.source.dash.p205a.AbstractC6419j.AbstractC6420a
        /* renamed from: b */
        public int mo49426b(long j) {
            if (this.f20177f != null) {
                return this.f20177f.size();
            }
            if (j != C6011c.f17743b) {
                return (int) C6812ad.m47795a(j, (this.f20176e * 1000000) / this.f20173b);
            }
            return -1;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.a.j$d */
    /* loaded from: classes4.dex */
    public static class C6423d {

        /* renamed from: a */
        final long f20181a;

        /* renamed from: b */
        final long f20182b;

        public C6423d(long j, long j2) {
            this.f20181a = j;
            this.f20182b = j2;
        }
    }
}
