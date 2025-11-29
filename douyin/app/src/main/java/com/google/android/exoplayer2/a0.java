package com.google.android.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;

/* compiled from: Timeline.java */
/* loaded from: classes.dex */
public abstract class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f4443a = new a();

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    static class a extends a0 {
        a() {
        }

        @Override // com.google.android.exoplayer2.a0
        public int a() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.a0
        public int a(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.a0
        public c a(int i, c cVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.a0
        public int b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.a0
        public b a(int i, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public Object f4444a;

        /* renamed from: b  reason: collision with root package name */
        public Object f4445b;

        /* renamed from: c  reason: collision with root package name */
        public int f4446c;

        /* renamed from: d  reason: collision with root package name */
        public long f4447d;
        private long e;
        private AdPlaybackState f;

        public b a(Object obj, Object obj2, int i, long j, long j2) {
            return a(obj, obj2, i, j, j2, AdPlaybackState.k);
        }

        public long b(int i) {
            return this.f.f5068b[i];
        }

        public long c() {
            return C.b(this.f4447d);
        }

        public long d() {
            return this.f4447d;
        }

        public long e() {
            return C.b(this.e);
        }

        public long f() {
            return this.e;
        }

        public b a(Object obj, Object obj2, int i, long j, long j2, AdPlaybackState adPlaybackState) {
            this.f4444a = obj;
            this.f4445b = obj2;
            this.f4446c = i;
            this.f4447d = j;
            this.e = j2;
            this.f = adPlaybackState;
            return this;
        }

        public int b(int i, int i2) {
            return this.f.f5069c[i].a(i2);
        }

        public int c(int i) {
            return this.f.f5069c[i].a();
        }

        public boolean d(int i) {
            return !this.f.f5069c[i].b();
        }

        public int b(long j) {
            return this.f.b(j);
        }

        public boolean c(int i, int i2) {
            AdPlaybackState.a aVar = this.f.f5069c[i];
            return (aVar.f5071a == -1 || aVar.f5073c[i2] == 0) ? false : true;
        }

        public long b() {
            return this.f.f5070d;
        }

        public int a() {
            return this.f.f5067a;
        }

        public int a(long j) {
            return this.f.a(j);
        }

        public int a(int i) {
            return this.f.f5069c[i].f5071a;
        }

        public long a(int i, int i2) {
            AdPlaybackState.a aVar = this.f.f5069c[i];
            return aVar.f5071a != -1 ? aVar.f5074d[i2] : C.f4435b;
        }
    }

    public abstract int a();

    public int a(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == b(z)) {
                return a(z);
            } else {
                return i + 1;
            }
        } else if (i == b(z)) {
            return -1;
        } else {
            return i + 1;
        }
    }

    public abstract int a(Object obj);

    public abstract b a(int i, b bVar, boolean z);

    public abstract c a(int i, c cVar, boolean z, long j);

    public abstract int b();

    public int b(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == a(z)) {
                return b(z);
            } else {
                return i - 1;
            }
        } else if (i == a(z)) {
            return -1;
        } else {
            return i - 1;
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

    public final c a(int i, c cVar) {
        return a(i, cVar, false);
    }

    public final boolean b(int i, b bVar, c cVar, int i2, boolean z) {
        return a(i, bVar, cVar, i2, z) == -1;
    }

    public final c a(int i, c cVar, boolean z) {
        return a(i, cVar, z, 0L);
    }

    public final int a(int i, b bVar, c cVar, int i2, boolean z) {
        int i3 = a(i, bVar).f4446c;
        if (a(i3, cVar).g != i) {
            return i + 1;
        }
        int a2 = a(i3, i2, z);
        if (a2 == -1) {
            return -1;
        }
        return a(a2, cVar).f;
    }

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static final class c {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public Object f4448a;

        /* renamed from: b  reason: collision with root package name */
        public long f4449b;

        /* renamed from: c  reason: collision with root package name */
        public long f4450c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f4451d;
        public boolean e;
        public int f;
        public int g;
        public long h;
        public long i;
        public long j;

        public c a(@Nullable Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i, int i2, long j5) {
            this.f4448a = obj;
            this.f4449b = j;
            this.f4450c = j2;
            this.f4451d = z;
            this.e = z2;
            this.h = j3;
            this.i = j4;
            this.f = i;
            this.g = i2;
            this.j = j5;
            return this;
        }

        public long b() {
            return this.h;
        }

        public long c() {
            return C.b(this.i);
        }

        public long d() {
            return this.i;
        }

        public long e() {
            return C.b(this.j);
        }

        public long f() {
            return this.j;
        }

        public long a() {
            return C.b(this.h);
        }
    }

    public final Pair<Integer, Long> a(c cVar, b bVar, int i, long j) {
        return a(cVar, bVar, i, j, 0L);
    }

    public final Pair<Integer, Long> a(c cVar, b bVar, int i, long j, long j2) {
        com.google.android.exoplayer2.util.a.a(i, 0, b());
        a(i, cVar, false, j2);
        if (j == C.f4435b) {
            j = cVar.b();
            if (j == C.f4435b) {
                return null;
            }
        }
        int i2 = cVar.f;
        long f = cVar.f() + j;
        long d2 = a(i2, bVar).d();
        while (d2 != C.f4435b && f >= d2 && i2 < cVar.g) {
            f -= d2;
            i2++;
            d2 = a(i2, bVar).d();
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(f));
    }

    public final b a(int i, b bVar) {
        return a(i, bVar, false);
    }
}
