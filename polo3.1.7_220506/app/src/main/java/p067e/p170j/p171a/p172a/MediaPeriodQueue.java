package p067e.p170j.p171a.p172a;

import android.support.annotation.Nullable;
import android.util.Pair;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p214t0.TrackSelector;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.s */
/* loaded from: classes.dex */
public final class MediaPeriodQueue {

    /* renamed from: c */
    public long f15715c;

    /* renamed from: e */
    public int f15717e;

    /* renamed from: f */
    public boolean f15718f;
    @Nullable

    /* renamed from: g */
    public MediaPeriodHolder f15719g;
    @Nullable

    /* renamed from: h */
    public MediaPeriodHolder f15720h;
    @Nullable

    /* renamed from: i */
    public MediaPeriodHolder f15721i;

    /* renamed from: j */
    public int f15722j;
    @Nullable

    /* renamed from: k */
    public Object f15723k;

    /* renamed from: l */
    public long f15724l;

    /* renamed from: a */
    public final Timeline.C4352b f15713a = new Timeline.C4352b();

    /* renamed from: b */
    public final Timeline.C4353c f15714b = new Timeline.C4353c();

    /* renamed from: d */
    public Timeline f15716d = Timeline.f13412a;

    /* renamed from: a */
    public void m7001a(Timeline g0Var) {
        this.f15716d = g0Var;
    }

    /* renamed from: b */
    public boolean m6982b(boolean z) {
        this.f15718f = z;
        return m6975i();
    }

    /* renamed from: c */
    public MediaPeriodHolder m6981c() {
        return m6977g() ? this.f15719g : this.f15721i;
    }

    /* renamed from: d */
    public MediaPeriodHolder m6980d() {
        return this.f15721i;
    }

    /* renamed from: e */
    public MediaPeriodHolder m6979e() {
        return this.f15719g;
    }

    /* renamed from: f */
    public MediaPeriodHolder m6978f() {
        return this.f15720h;
    }

    /* renamed from: g */
    public boolean m6977g() {
        return this.f15719g != null;
    }

    /* renamed from: h */
    public boolean m6976h() {
        MediaPeriodHolder qVar = this.f15721i;
        return qVar == null || (!qVar.f14853g.f14868f && qVar.m7690e() && this.f15721i.f14853g.f14866d != -9223372036854775807L && this.f15722j < 100);
    }

    /* renamed from: i */
    public final boolean m6975i() {
        MediaPeriodHolder qVar;
        MediaPeriodHolder c = m6981c();
        if (c == null) {
            return true;
        }
        int a = this.f15716d.mo7047a(c.f14848b);
        while (true) {
            a = this.f15716d.m8763a(a, this.f15713a, this.f15714b, this.f15717e, this.f15718f);
            while (true) {
                MediaPeriodHolder qVar2 = c.f14854h;
                if (qVar2 == null || c.f14853g.f14867e) {
                    break;
                }
                c = qVar2;
            }
            if (a == -1 || (qVar = c.f14854h) == null || this.f15716d.mo7047a(qVar.f14848b) != a) {
                break;
            }
            c = c.f14854h;
        }
        boolean a2 = m7000a(c);
        c.f14853g = m6992a(c.f14853g);
        return !a2 || !m6977g();
    }

    /* renamed from: a */
    public boolean m7004a(int i) {
        this.f15717e = i;
        return m6975i();
    }

    /* renamed from: b */
    public MediaPeriodHolder m6984b() {
        MediaPeriodHolder qVar = this.f15720h;
        Assertions.m6341b((qVar == null || qVar.f14854h == null) ? false : true);
        this.f15720h = this.f15720h.f14854h;
        return this.f15720h;
    }

    /* renamed from: a */
    public boolean m6997a(MediaPeriod yVar) {
        MediaPeriodHolder qVar = this.f15721i;
        return qVar != null && qVar.f14847a == yVar;
    }

    /* renamed from: a */
    public void m7003a(long j) {
        MediaPeriodHolder qVar = this.f15721i;
        if (qVar != null) {
            qVar.m7698b(j);
        }
    }

    /* renamed from: b */
    public final MediaSource.C4574a m6983b(Object obj, long j, long j2) {
        this.f15716d.mo7122a(obj, this.f15713a);
        int b = this.f15713a.m8747b(j);
        if (b != -1) {
            return new MediaSource.C4574a(obj, b, this.f15713a.m8745c(b), j2);
        }
        int a = this.f15713a.m8753a(j);
        return new MediaSource.C4574a(obj, j2, a == -1 ? Long.MIN_VALUE : this.f15713a.m8749b(a));
    }

    @Nullable
    /* renamed from: a */
    public MediaPeriodInfo m7002a(long j, PlaybackInfo tVar) {
        MediaPeriodHolder qVar = this.f15721i;
        if (qVar == null) {
            return m6991a(tVar);
        }
        return m6999a(qVar, j);
    }

    /* renamed from: a */
    public MediaPeriod m6985a(RendererCapabilities[] b0VarArr, TrackSelector hVar, Allocator dVar, MediaSource zVar, MediaPeriodInfo rVar) {
        MediaPeriodHolder qVar = this.f15721i;
        MediaPeriodHolder qVar2 = new MediaPeriodHolder(b0VarArr, qVar == null ? rVar.f14864b : qVar.m7695c() + this.f15721i.f14853g.f14866d, hVar, dVar, zVar, rVar);
        if (this.f15721i != null) {
            Assertions.m6341b(m6977g());
            this.f15721i.f14854h = qVar2;
        }
        this.f15723k = null;
        this.f15721i = qVar2;
        this.f15722j++;
        return qVar2.f14847a;
    }

    /* renamed from: a */
    public MediaPeriodHolder m7005a() {
        MediaPeriodHolder qVar = this.f15719g;
        if (qVar != null) {
            if (qVar == this.f15720h) {
                this.f15720h = qVar.f14854h;
            }
            this.f15719g.m7689f();
            this.f15722j--;
            if (this.f15722j == 0) {
                this.f15721i = null;
                MediaPeriodHolder qVar2 = this.f15719g;
                this.f15723k = qVar2.f14848b;
                this.f15724l = qVar2.f14853g.f14863a.f15711d;
            }
            this.f15719g = this.f15719g.f14854h;
        } else {
            MediaPeriodHolder qVar3 = this.f15721i;
            this.f15719g = qVar3;
            this.f15720h = qVar3;
        }
        return this.f15719g;
    }

    /* renamed from: a */
    public boolean m7000a(MediaPeriodHolder qVar) {
        boolean z = false;
        Assertions.m6341b(qVar != null);
        this.f15721i = qVar;
        while (true) {
            qVar = qVar.f14854h;
            if (qVar != null) {
                if (qVar == this.f15720h) {
                    this.f15720h = this.f15719g;
                    z = true;
                }
                qVar.m7689f();
                this.f15722j--;
            } else {
                this.f15721i.f14854h = null;
                return z;
            }
        }
    }

    /* renamed from: a */
    public void m6986a(boolean z) {
        MediaPeriodHolder c = m6981c();
        if (c != null) {
            this.f15723k = z ? c.f14848b : null;
            this.f15724l = c.f14853g.f14863a.f15711d;
            c.m7689f();
            m7000a(c);
        } else if (!z) {
            this.f15723k = null;
        }
        this.f15719g = null;
        this.f15721i = null;
        this.f15720h = null;
        this.f15722j = 0;
    }

    /* renamed from: a */
    public boolean m6995a(MediaSource.C4574a aVar, long j) {
        int a = this.f15716d.mo7047a(aVar.f15708a);
        MediaPeriodHolder qVar = null;
        MediaPeriodHolder c = m6981c();
        while (c != null) {
            if (qVar == null) {
                c.f14853g = m6992a(c.f14853g);
            } else if (a == -1 || !c.f14848b.equals(this.f15716d.mo7050a(a))) {
                return !m7000a(qVar);
            } else {
                MediaPeriodInfo a2 = m6999a(qVar, j);
                if (a2 == null) {
                    return !m7000a(qVar);
                }
                c.f14853g = m6992a(c.f14853g);
                if (!m6998a(c, a2)) {
                    return !m7000a(qVar);
                }
            }
            if (c.f14853g.f14867e) {
                a = this.f15716d.m8763a(a, this.f15713a, this.f15714b, this.f15717e, this.f15718f);
            }
            c = c.f14854h;
            qVar = c;
        }
        return true;
    }

    /* renamed from: a */
    public MediaPeriodInfo m6992a(MediaPeriodInfo rVar) {
        long j;
        boolean a = m6996a(rVar.f14863a);
        boolean a2 = m6993a(rVar.f14863a, a);
        this.f15716d.mo7122a(rVar.f14863a.f15708a, this.f15713a);
        if (rVar.f14863a.m7008a()) {
            Timeline.C4352b bVar = this.f15713a;
            MediaSource.C4574a aVar = rVar.f14863a;
            j = bVar.m8754a(aVar.f15709b, aVar.f15710c);
        } else {
            j = rVar.f14863a.f15712e;
            if (j == Long.MIN_VALUE) {
                j = this.f15713a.m8743d();
            }
        }
        return new MediaPeriodInfo(rVar.f14863a, rVar.f14864b, rVar.f14865c, j, a, a2);
    }

    /* renamed from: a */
    public MediaSource.C4574a m6988a(Object obj, long j) {
        return m6983b(obj, j, m6990a(obj));
    }

    /* renamed from: a */
    public final long m6990a(Object obj) {
        int a;
        int i = this.f15716d.mo7122a(obj, this.f15713a).f13414b;
        Object obj2 = this.f15723k;
        if (!(obj2 == null || (a = this.f15716d.mo7047a(obj2)) == -1 || this.f15716d.m8764a(a, this.f15713a).f13414b != i)) {
            return this.f15724l;
        }
        for (MediaPeriodHolder c = m6981c(); c != null; c = c.f14854h) {
            if (c.f14848b.equals(obj)) {
                return c.f14853g.f14863a.f15711d;
            }
        }
        for (MediaPeriodHolder c2 = m6981c(); c2 != null; c2 = c2.f14854h) {
            int a2 = this.f15716d.mo7047a(c2.f14848b);
            if (a2 != -1 && this.f15716d.m8764a(a2, this.f15713a).f13414b == i) {
                return c2.f14853g.f14863a.f15711d;
            }
        }
        long j = this.f15715c;
        this.f15715c = 1 + j;
        return j;
    }

    /* renamed from: a */
    public final boolean m6998a(MediaPeriodHolder qVar, MediaPeriodInfo rVar) {
        MediaPeriodInfo rVar2 = qVar.f14853g;
        return rVar2.f14864b == rVar.f14864b && rVar2.f14863a.equals(rVar.f14863a);
    }

    /* renamed from: a */
    public final MediaPeriodInfo m6991a(PlaybackInfo tVar) {
        return m6994a(tVar.f16057c, tVar.f16059e, tVar.f16058d);
    }

    @Nullable
    /* renamed from: a */
    public final MediaPeriodInfo m6999a(MediaPeriodHolder qVar, long j) {
        long j2;
        MediaPeriodInfo rVar = qVar.f14853g;
        long c = (qVar.m7695c() + rVar.f14866d) - j;
        long j3 = 0;
        if (rVar.f14867e) {
            int a = this.f15716d.m8763a(this.f15716d.mo7047a(rVar.f14863a.f15708a), this.f15713a, this.f15714b, this.f15717e, this.f15718f);
            if (a == -1) {
                return null;
            }
            int i = this.f15716d.mo7049a(a, this.f15713a, true).f13414b;
            Object obj = this.f15713a.f13413a;
            long j4 = rVar.f14863a.f15711d;
            if (this.f15716d.m8762a(i, this.f15714b).f13420c == a) {
                Pair<Object, Long> a2 = this.f15716d.m8759a(this.f15714b, this.f15713a, i, -9223372036854775807L, Math.max(0L, c));
                if (a2 == null) {
                    return null;
                }
                Object obj2 = a2.first;
                j3 = ((Long) a2.second).longValue();
                MediaPeriodHolder qVar2 = qVar.f14854h;
                if (qVar2 == null || !qVar2.f14848b.equals(obj2)) {
                    j4 = this.f15715c;
                    this.f15715c = 1 + j4;
                } else {
                    j4 = qVar.f14854h.f14853g.f14863a.f15711d;
                }
                obj = obj2;
            }
            return m6994a(m6983b(obj, j3, j4), j3, j3);
        }
        MediaSource.C4574a aVar = rVar.f14863a;
        this.f15716d.mo7122a(aVar.f15708a, this.f15713a);
        if (aVar.m7008a()) {
            int i2 = aVar.f15709b;
            int a3 = this.f15713a.m8755a(i2);
            if (a3 == -1) {
                return null;
            }
            int b = this.f15713a.m8748b(i2, aVar.f15710c);
            if (b >= a3) {
                long j5 = rVar.f14865c;
                if (this.f15713a.m8756a() == 1 && this.f15713a.m8749b(0) == 0) {
                    Timeline g0Var = this.f15716d;
                    Timeline.C4353c cVar = this.f15714b;
                    Timeline.C4352b bVar = this.f15713a;
                    Pair<Object, Long> a4 = g0Var.m8759a(cVar, bVar, bVar.f13414b, -9223372036854775807L, Math.max(0L, c));
                    if (a4 == null) {
                        return null;
                    }
                    j2 = ((Long) a4.second).longValue();
                } else {
                    j2 = j5;
                }
                return m6987a(aVar.f15708a, j2, aVar.f15711d);
            } else if (!this.f15713a.m8744c(i2, b)) {
                return null;
            } else {
                return m6989a(aVar.f15708a, i2, b, rVar.f14865c, aVar.f15711d);
            }
        } else {
            long j6 = rVar.f14863a.f15712e;
            if (j6 != Long.MIN_VALUE) {
                int b2 = this.f15713a.m8747b(j6);
                if (b2 == -1) {
                    return m6987a(aVar.f15708a, rVar.f14863a.f15712e, aVar.f15711d);
                }
                int c2 = this.f15713a.m8745c(b2);
                if (!this.f15713a.m8744c(b2, c2)) {
                    return null;
                }
                return m6989a(aVar.f15708a, b2, c2, rVar.f14863a.f15712e, aVar.f15711d);
            }
            int a5 = this.f15713a.m8756a();
            if (a5 == 0) {
                return null;
            }
            int i3 = a5 - 1;
            if (this.f15713a.m8749b(i3) != Long.MIN_VALUE || this.f15713a.m8742d(i3)) {
                return null;
            }
            int c3 = this.f15713a.m8745c(i3);
            if (!this.f15713a.m8744c(i3, c3)) {
                return null;
            }
            return m6989a(aVar.f15708a, i3, c3, this.f15713a.m8743d(), aVar.f15711d);
        }
    }

    /* renamed from: a */
    public final MediaPeriodInfo m6994a(MediaSource.C4574a aVar, long j, long j2) {
        this.f15716d.mo7122a(aVar.f15708a, this.f15713a);
        if (!aVar.m7008a()) {
            return m6987a(aVar.f15708a, j2, aVar.f15711d);
        }
        if (!this.f15713a.m8744c(aVar.f15709b, aVar.f15710c)) {
            return null;
        }
        return m6989a(aVar.f15708a, aVar.f15709b, aVar.f15710c, j, aVar.f15711d);
    }

    /* renamed from: a */
    public final MediaPeriodInfo m6989a(Object obj, int i, int i2, long j, long j2) {
        MediaSource.C4574a aVar = new MediaSource.C4574a(obj, i, i2, j2);
        boolean a = m6996a(aVar);
        boolean a2 = m6993a(aVar, a);
        return new MediaPeriodInfo(aVar, i2 == this.f15713a.m8745c(i) ? this.f15713a.m8750b() : 0L, j, this.f15716d.mo7122a(aVar.f15708a, this.f15713a).m8754a(aVar.f15709b, aVar.f15710c), a, a2);
    }

    /* renamed from: a */
    public final MediaPeriodInfo m6987a(Object obj, long j, long j2) {
        int a = this.f15713a.m8753a(j);
        long b = a == -1 ? Long.MIN_VALUE : this.f15713a.m8749b(a);
        MediaSource.C4574a aVar = new MediaSource.C4574a(obj, j2, b);
        this.f15716d.mo7122a(aVar.f15708a, this.f15713a);
        boolean a2 = m6996a(aVar);
        return new MediaPeriodInfo(aVar, j, -9223372036854775807L, b == Long.MIN_VALUE ? this.f15713a.m8743d() : b, a2, m6993a(aVar, a2));
    }

    /* renamed from: a */
    public final boolean m6996a(MediaSource.C4574a aVar) {
        int a = this.f15716d.mo7122a(aVar.f15708a, this.f15713a).m8756a();
        if (a == 0) {
            return true;
        }
        int i = a - 1;
        boolean a2 = aVar.m7008a();
        if (this.f15713a.m8749b(i) != Long.MIN_VALUE) {
            return !a2 && aVar.f15712e == Long.MIN_VALUE;
        }
        int a3 = this.f15713a.m8755a(i);
        if (a3 == -1) {
            return false;
        }
        if (!(a2 && aVar.f15709b == i && aVar.f15710c == a3 + (-1))) {
            return !a2 && this.f15713a.m8745c(i) == a3;
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m6993a(MediaSource.C4574a aVar, boolean z) {
        int a = this.f15716d.mo7047a(aVar.f15708a);
        return !this.f15716d.m8762a(this.f15716d.m8764a(a, this.f15713a).f13414b, this.f15714b).f13419b && this.f15716d.m8758b(a, this.f15713a, this.f15714b, this.f15717e, this.f15718f) && z;
    }
}
