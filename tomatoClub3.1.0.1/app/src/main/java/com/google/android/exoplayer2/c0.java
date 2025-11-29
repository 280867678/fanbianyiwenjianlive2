package com.google.android.exoplayer2;

import android.support.annotation.Nullable;
import android.util.Pair;
import defpackage.rd;

/* compiled from: Timeline.java */
/* loaded from: classes.dex */
public abstract class c0 {
    public static final c0 a = new a();

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    static class a extends c0 {
        a() {
        }

        @Override // com.google.android.exoplayer2.c0
        public int a() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.c0
        public int a(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.c0
        public c a(int i, c cVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.c0
        public int b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.c0
        public b a(int i, b bVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static final class b {
        public Object a;
        public int b;
        public long c;
        private long d;
        private rd e;

        public b a(Object obj, Object obj2, int i, long j, long j2) {
            a(obj, obj2, i, j, j2, rd.e);
            return this;
        }

        public long b(int i) {
            return this.e.b[i];
        }

        public long c() {
            return com.google.android.exoplayer2.b.b(this.c);
        }

        public long d() {
            return this.c;
        }

        public long e() {
            return com.google.android.exoplayer2.b.b(this.d);
        }

        public long f() {
            return this.d;
        }

        public b a(Object obj, Object obj2, int i, long j, long j2, rd rdVar) {
            this.a = obj2;
            this.b = i;
            this.c = j;
            this.d = j2;
            this.e = rdVar;
            return this;
        }

        public int b(int i, int i2) {
            return this.e.c[i].a(i2);
        }

        public int c(int i) {
            return this.e.c[i].a();
        }

        public boolean d(int i) {
            return !this.e.c[i].b();
        }

        public int b(long j) {
            return this.e.b(j);
        }

        public boolean c(int i, int i2) {
            rd.a aVar = this.e.c[i];
            return (aVar.a == -1 || aVar.b[i2] == 0) ? false : true;
        }

        public long b() {
            return this.e.d;
        }

        public int a() {
            return this.e.a;
        }

        public int a(long j) {
            return this.e.a(j);
        }

        public int a(int i) {
            return this.e.c[i].a;
        }

        public long a(int i, int i2) {
            rd.a aVar = this.e.c[i];
            if (aVar.a != -1) {
                return aVar.c[i2];
            }
            return -9223372036854775807L;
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

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static final class c {
        public boolean a;
        public boolean b;
        public int c;
        public int d;
        public long e;
        public long f;
        public long g;

        public c a(@Nullable Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i, int i2, long j5) {
            this.a = z;
            this.b = z2;
            this.e = j3;
            this.f = j4;
            this.c = i;
            this.d = i2;
            this.g = j5;
            return this;
        }

        public long b() {
            return this.e;
        }

        public long c() {
            return com.google.android.exoplayer2.b.b(this.f);
        }

        public long d() {
            return this.g;
        }

        public long a() {
            return com.google.android.exoplayer2.b.b(this.e);
        }
    }

    public final c a(int i, c cVar, boolean z) {
        return a(i, cVar, z, 0L);
    }

    public final int a(int i, b bVar, c cVar, int i2, boolean z) {
        int i3 = a(i, bVar).b;
        if (a(i3, cVar).d != i) {
            return i + 1;
        }
        int a2 = a(i3, i2, z);
        if (a2 == -1) {
            return -1;
        }
        return a(a2, cVar).c;
    }

    public final Pair<Integer, Long> a(c cVar, b bVar, int i, long j) {
        return a(cVar, bVar, i, j, 0L);
    }

    public final Pair<Integer, Long> a(c cVar, b bVar, int i, long j, long j2) {
        com.google.android.exoplayer2.util.a.a(i, 0, b());
        a(i, cVar, false, j2);
        if (j == -9223372036854775807L) {
            j = cVar.b();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = cVar.c;
        long d = cVar.d() + j;
        long d2 = a(i2, bVar).d();
        while (d2 != -9223372036854775807L && d >= d2 && i2 < cVar.d) {
            d -= d2;
            i2++;
            d2 = a(i2, bVar).d();
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(d));
    }

    public final b a(int i, b bVar) {
        return a(i, bVar, false);
    }
}
