package p067e.p170j.p171a.p172a;

import android.support.annotation.Nullable;
import android.util.Pair;
import p067e.p170j.p171a.p172a.p196r0.p197h0.AdPlaybackState;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.g0 */
/* loaded from: classes.dex */
public abstract class Timeline {

    /* renamed from: a */
    public static final Timeline f13412a = new C4351a();

    /* compiled from: Timeline.java */
    /* renamed from: e.j.a.a.g0$a */
    /* loaded from: classes.dex */
    public static class C4351a extends Timeline {
        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public int mo7037a() {
            return 0;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public int mo7047a(Object obj) {
            return -1;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public C4353c mo7048a(int i, C4353c cVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: b */
        public int mo7036b() {
            return 0;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public C4352b mo7049a(int i, C4352b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public Object mo7050a(int i) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* compiled from: Timeline.java */
    /* renamed from: e.j.a.a.g0$b */
    /* loaded from: classes.dex */
    public static final class C4352b {

        /* renamed from: a */
        public Object f13413a;

        /* renamed from: b */
        public int f13414b;

        /* renamed from: c */
        public long f13415c;

        /* renamed from: d */
        public long f13416d;

        /* renamed from: e */
        public AdPlaybackState f13417e;

        /* renamed from: a */
        public C4352b m8752a(Object obj, Object obj2, int i, long j, long j2) {
            m8751a(obj, obj2, i, j, j2, AdPlaybackState.f14961f);
            return this;
        }

        /* renamed from: b */
        public long m8749b(int i) {
            return this.f13417e.f14963b[i];
        }

        /* renamed from: c */
        public long m8746c() {
            return C.m8806b(this.f13415c);
        }

        /* renamed from: d */
        public long m8743d() {
            return this.f13415c;
        }

        /* renamed from: e */
        public long m8741e() {
            return C.m8806b(this.f13416d);
        }

        /* renamed from: f */
        public long m8740f() {
            return this.f13416d;
        }

        /* renamed from: a */
        public C4352b m8751a(Object obj, Object obj2, int i, long j, long j2, AdPlaybackState aVar) {
            this.f13413a = obj2;
            this.f13414b = i;
            this.f13415c = j;
            this.f13416d = j2;
            this.f13417e = aVar;
            return this;
        }

        /* renamed from: b */
        public int m8748b(int i, int i2) {
            return this.f13417e.f14964c[i].m7572a(i2);
        }

        /* renamed from: c */
        public int m8745c(int i) {
            return this.f13417e.f14964c[i].m7573a();
        }

        /* renamed from: d */
        public boolean m8742d(int i) {
            return !this.f13417e.f14964c[i].m7571b();
        }

        /* renamed from: b */
        public int m8747b(long j) {
            return this.f13417e.m7574b(j);
        }

        /* renamed from: c */
        public boolean m8744c(int i, int i2) {
            AdPlaybackState.C4499a aVar = this.f13417e.f14964c[i];
            return (aVar.f14967a == -1 || aVar.f14969c[i2] == 0) ? false : true;
        }

        /* renamed from: b */
        public long m8750b() {
            return this.f13417e.f14965d;
        }

        /* renamed from: a */
        public int m8756a() {
            return this.f13417e.f14962a;
        }

        /* renamed from: a */
        public int m8753a(long j) {
            return this.f13417e.m7576a(j);
        }

        /* renamed from: a */
        public int m8755a(int i) {
            return this.f13417e.f14964c[i].f14967a;
        }

        /* renamed from: a */
        public long m8754a(int i, int i2) {
            AdPlaybackState.C4499a aVar = this.f13417e.f14964c[i];
            if (aVar.f14967a != -1) {
                return aVar.f14970d[i2];
            }
            return -9223372036854775807L;
        }
    }

    /* renamed from: a */
    public abstract int mo7037a();

    /* renamed from: a */
    public int mo7039a(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == mo7045b(z)) {
                return mo7046a(z);
            } else {
                return i + 1;
            }
        } else if (i == mo7045b(z)) {
            return -1;
        } else {
            return i + 1;
        }
    }

    /* renamed from: a */
    public abstract int mo7047a(Object obj);

    /* renamed from: a */
    public abstract C4352b mo7049a(int i, C4352b bVar, boolean z);

    /* renamed from: a */
    public abstract C4353c mo7048a(int i, C4353c cVar, boolean z, long j);

    /* renamed from: a */
    public abstract Object mo7050a(int i);

    /* renamed from: b */
    public abstract int mo7036b();

    /* renamed from: b */
    public int mo7038b(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == mo7046a(z)) {
                return mo7045b(z);
            } else {
                return i - 1;
            }
        } else if (i == mo7046a(z)) {
            return -1;
        } else {
            return i - 1;
        }
    }

    /* renamed from: c */
    public final boolean m8757c() {
        return mo7036b() == 0;
    }

    /* renamed from: a */
    public int mo7046a(boolean z) {
        return m8757c() ? -1 : 0;
    }

    /* renamed from: b */
    public int mo7045b(boolean z) {
        if (m8757c()) {
            return -1;
        }
        return mo7036b() - 1;
    }

    /* renamed from: a */
    public final C4353c m8762a(int i, C4353c cVar) {
        return m8761a(i, cVar, false);
    }

    /* renamed from: b */
    public final boolean m8758b(int i, C4352b bVar, C4353c cVar, int i2, boolean z) {
        return m8763a(i, bVar, cVar, i2, z) == -1;
    }

    /* compiled from: Timeline.java */
    /* renamed from: e.j.a.a.g0$c */
    /* loaded from: classes.dex */
    public static final class C4353c {

        /* renamed from: a */
        public boolean f13418a;

        /* renamed from: b */
        public boolean f13419b;

        /* renamed from: c */
        public int f13420c;

        /* renamed from: d */
        public int f13421d;

        /* renamed from: e */
        public long f13422e;

        /* renamed from: f */
        public long f13423f;

        /* renamed from: g */
        public long f13424g;

        /* renamed from: a */
        public C4353c m8738a(@Nullable Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i, int i2, long j5) {
            this.f13418a = z;
            this.f13419b = z2;
            this.f13422e = j3;
            this.f13423f = j4;
            this.f13420c = i;
            this.f13421d = i2;
            this.f13424g = j5;
            return this;
        }

        /* renamed from: b */
        public long m8737b() {
            return this.f13422e;
        }

        /* renamed from: c */
        public long m8736c() {
            return C.m8806b(this.f13423f);
        }

        /* renamed from: d */
        public long m8735d() {
            return this.f13424g;
        }

        /* renamed from: a */
        public long m8739a() {
            return C.m8806b(this.f13422e);
        }
    }

    /* renamed from: a */
    public final C4353c m8761a(int i, C4353c cVar, boolean z) {
        return mo7048a(i, cVar, z, 0L);
    }

    /* renamed from: a */
    public final int m8763a(int i, C4352b bVar, C4353c cVar, int i2, boolean z) {
        int i3 = m8764a(i, bVar).f13414b;
        if (m8762a(i3, cVar).f13421d != i) {
            return i + 1;
        }
        int a = mo7039a(i3, i2, z);
        if (a == -1) {
            return -1;
        }
        return m8762a(a, cVar).f13420c;
    }

    /* renamed from: a */
    public final Pair<Object, Long> m8760a(C4353c cVar, C4352b bVar, int i, long j) {
        return m8759a(cVar, bVar, i, j, 0L);
    }

    /* renamed from: a */
    public final Pair<Object, Long> m8759a(C4353c cVar, C4352b bVar, int i, long j, long j2) {
        Assertions.m6346a(i, 0, mo7036b());
        mo7048a(i, cVar, false, j2);
        if (j == -9223372036854775807L) {
            j = cVar.m8737b();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = cVar.f13420c;
        long d = cVar.m8735d() + j;
        long d2 = mo7049a(i2, bVar, true).m8743d();
        while (d2 != -9223372036854775807L && d >= d2 && i2 < cVar.f13421d) {
            d -= d2;
            i2++;
            d2 = mo7049a(i2, bVar, true).m8743d();
        }
        return Pair.create(bVar.f13413a, Long.valueOf(d));
    }

    /* renamed from: a */
    public C4352b mo7122a(Object obj, C4352b bVar) {
        return mo7049a(mo7047a(obj), bVar, true);
    }

    /* renamed from: a */
    public final C4352b m8764a(int i, C4352b bVar) {
        return mo7049a(i, bVar, false);
    }
}
