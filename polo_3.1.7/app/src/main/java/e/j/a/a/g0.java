package e.j.a.a;

import android.support.annotation.Nullable;
import android.util.Pair;
import e.j.a.a.r0.h0.a;
import e.j.a.a.w0.e;

/* compiled from: Timeline.java */
/* loaded from: classes.dex */
public abstract class g0 {

    /* renamed from: a  reason: collision with root package name */
    public static final g0 f8905a = new a();

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static class a extends g0 {
        @Override // e.j.a.a.g0
        public int a() {
            return 0;
        }

        @Override // e.j.a.a.g0
        public int a(Object obj) {
            return -1;
        }

        @Override // e.j.a.a.g0
        public c a(int i2, c cVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // e.j.a.a.g0
        public int b() {
            return 0;
        }

        @Override // e.j.a.a.g0
        public b a(int i2, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // e.j.a.a.g0
        public Object a(int i2) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public Object f8906a;

        /* renamed from: b  reason: collision with root package name */
        public int f8907b;

        /* renamed from: c  reason: collision with root package name */
        public long f8908c;

        /* renamed from: d  reason: collision with root package name */
        public long f8909d;

        /* renamed from: e  reason: collision with root package name */
        public e.j.a.a.r0.h0.a f8910e;

        public b a(Object obj, Object obj2, int i2, long j, long j2) {
            a(obj, obj2, i2, j, j2, e.j.a.a.r0.h0.a.f9907f);
            return this;
        }

        public long b(int i2) {
            return this.f8910e.f9909b[i2];
        }

        public long c() {
            return d.b(this.f8908c);
        }

        public long d() {
            return this.f8908c;
        }

        public long e() {
            return d.b(this.f8909d);
        }

        public long f() {
            return this.f8909d;
        }

        public b a(Object obj, Object obj2, int i2, long j, long j2, e.j.a.a.r0.h0.a aVar) {
            this.f8906a = obj2;
            this.f8907b = i2;
            this.f8908c = j;
            this.f8909d = j2;
            this.f8910e = aVar;
            return this;
        }

        public int b(int i2, int i3) {
            return this.f8910e.f9910c[i2].a(i3);
        }

        public int c(int i2) {
            return this.f8910e.f9910c[i2].a();
        }

        public boolean d(int i2) {
            return !this.f8910e.f9910c[i2].b();
        }

        public int b(long j) {
            return this.f8910e.b(j);
        }

        public boolean c(int i2, int i3) {
            a.C0099a aVar = this.f8910e.f9910c[i2];
            return (aVar.f9913a == -1 || aVar.f9915c[i3] == 0) ? false : true;
        }

        public long b() {
            return this.f8910e.f9911d;
        }

        public int a() {
            return this.f8910e.f9908a;
        }

        public int a(long j) {
            return this.f8910e.a(j);
        }

        public int a(int i2) {
            return this.f8910e.f9910c[i2].f9913a;
        }

        public long a(int i2, int i3) {
            a.C0099a aVar = this.f8910e.f9910c[i2];
            if (aVar.f9913a != -1) {
                return aVar.f9916d[i3];
            }
            return -9223372036854775807L;
        }
    }

    public abstract int a();

    public int a(int i2, int i3, boolean z) {
        if (i3 != 0) {
            if (i3 == 1) {
                return i2;
            }
            if (i3 != 2) {
                throw new IllegalStateException();
            } else if (i2 == b(z)) {
                return a(z);
            } else {
                return i2 + 1;
            }
        } else if (i2 == b(z)) {
            return -1;
        } else {
            return i2 + 1;
        }
    }

    public abstract int a(Object obj);

    public abstract b a(int i2, b bVar, boolean z);

    public abstract c a(int i2, c cVar, boolean z, long j);

    public abstract Object a(int i2);

    public abstract int b();

    public int b(int i2, int i3, boolean z) {
        if (i3 != 0) {
            if (i3 == 1) {
                return i2;
            }
            if (i3 != 2) {
                throw new IllegalStateException();
            } else if (i2 == a(z)) {
                return b(z);
            } else {
                return i2 - 1;
            }
        } else if (i2 == a(z)) {
            return -1;
        } else {
            return i2 - 1;
        }
    }

    public final boolean c() {
        return b() == 0;
    }

    public int a(boolean z) {
        return c() ? -1 : 0;
    }

    public int b(boolean z) {
        if (c()) {
            return -1;
        }
        return b() - 1;
    }

    public final c a(int i2, c cVar) {
        return a(i2, cVar, false);
    }

    public final boolean b(int i2, b bVar, c cVar, int i3, boolean z) {
        return a(i2, bVar, cVar, i3, z) == -1;
    }

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f8911a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f8912b;

        /* renamed from: c  reason: collision with root package name */
        public int f8913c;

        /* renamed from: d  reason: collision with root package name */
        public int f8914d;

        /* renamed from: e  reason: collision with root package name */
        public long f8915e;

        /* renamed from: f  reason: collision with root package name */
        public long f8916f;

        /* renamed from: g  reason: collision with root package name */
        public long f8917g;

        public c a(@Nullable Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i2, int i3, long j5) {
            this.f8911a = z;
            this.f8912b = z2;
            this.f8915e = j3;
            this.f8916f = j4;
            this.f8913c = i2;
            this.f8914d = i3;
            this.f8917g = j5;
            return this;
        }

        public long b() {
            return this.f8915e;
        }

        public long c() {
            return d.b(this.f8916f);
        }

        public long d() {
            return this.f8917g;
        }

        public long a() {
            return d.b(this.f8915e);
        }
    }

    public final c a(int i2, c cVar, boolean z) {
        return a(i2, cVar, z, 0L);
    }

    public final int a(int i2, b bVar, c cVar, int i3, boolean z) {
        int i4 = a(i2, bVar).f8907b;
        if (a(i4, cVar).f8914d != i2) {
            return i2 + 1;
        }
        int a2 = a(i4, i3, z);
        if (a2 == -1) {
            return -1;
        }
        return a(a2, cVar).f8913c;
    }

    public final Pair<Object, Long> a(c cVar, b bVar, int i2, long j) {
        return a(cVar, bVar, i2, j, 0L);
    }

    public final Pair<Object, Long> a(c cVar, b bVar, int i2, long j, long j2) {
        e.a(i2, 0, b());
        a(i2, cVar, false, j2);
        if (j == -9223372036854775807L) {
            j = cVar.b();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i3 = cVar.f8913c;
        long d2 = cVar.d() + j;
        long d3 = a(i3, bVar, true).d();
        while (d3 != -9223372036854775807L && d2 >= d3 && i3 < cVar.f8914d) {
            d2 -= d3;
            i3++;
            d3 = a(i3, bVar, true).d();
        }
        return Pair.create(bVar.f8906a, Long.valueOf(d2));
    }

    public b a(Object obj, b bVar) {
        return a(a(obj), bVar, true);
    }

    public final b a(int i2, b bVar) {
        return a(i2, bVar, false);
    }
}
