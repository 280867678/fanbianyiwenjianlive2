package com.google.android.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.ac */
/* loaded from: classes.dex */
public abstract class Timeline {

    /* renamed from: a */
    public static final Timeline f15312a = new Timeline() { // from class: com.google.android.exoplayer2.ac.1
        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo24152a(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo24144b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo24141c() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public C2442b mo24153a(int i, C2442b bVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public C2441a mo24154a(int i, C2441a aVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }
    };

    /* renamed from: a */
    public abstract int mo24152a(Object obj);

    /* renamed from: a */
    public abstract C2441a mo24154a(int i, C2441a aVar, boolean z);

    /* renamed from: a */
    public abstract C2442b mo24153a(int i, C2442b bVar, boolean z, long j);

    /* renamed from: b */
    public abstract int mo24144b();

    /* renamed from: c */
    public abstract int mo24141c();

    /* compiled from: Timeline.java */
    /* renamed from: com.google.android.exoplayer2.ac$b */
    /* loaded from: classes.dex */
    public static final class C2442b {
        @Nullable

        /* renamed from: a */
        public Object f15319a;

        /* renamed from: b */
        public long f15320b;

        /* renamed from: c */
        public long f15321c;

        /* renamed from: d */
        public boolean f15322d;

        /* renamed from: e */
        public boolean f15323e;

        /* renamed from: f */
        public int f15324f;

        /* renamed from: g */
        public int f15325g;

        /* renamed from: h */
        public long f15326h;

        /* renamed from: i */
        public long f15327i;

        /* renamed from: j */
        public long f15328j;

        /* renamed from: a */
        public C2442b m26224a(@Nullable Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i, int i2, long j5) {
            this.f15319a = obj;
            this.f15320b = j;
            this.f15321c = j2;
            this.f15322d = z;
            this.f15323e = z2;
            this.f15326h = j3;
            this.f15327i = j4;
            this.f15324f = i;
            this.f15325g = i2;
            this.f15328j = j5;
            return this;
        }

        /* renamed from: a */
        public long m26225a() {
            return C2423C.m26391a(this.f15326h);
        }

        /* renamed from: b */
        public long m26223b() {
            return this.f15326h;
        }

        /* renamed from: c */
        public long m26222c() {
            return C2423C.m26391a(this.f15327i);
        }

        /* renamed from: d */
        public long m26221d() {
            return this.f15327i;
        }

        /* renamed from: e */
        public long m26220e() {
            return C2423C.m26391a(this.f15328j);
        }

        /* renamed from: f */
        public long m26219f() {
            return this.f15328j;
        }
    }

    /* compiled from: Timeline.java */
    /* renamed from: com.google.android.exoplayer2.ac$a */
    /* loaded from: classes.dex */
    public static final class C2441a {

        /* renamed from: a */
        public Object f15313a;

        /* renamed from: b */
        public Object f15314b;

        /* renamed from: c */
        public int f15315c;

        /* renamed from: d */
        public long f15316d;

        /* renamed from: e */
        private long f15317e;

        /* renamed from: f */
        private AdPlaybackState f15318f;

        /* renamed from: a */
        public C2441a m26238a(Object obj, Object obj2, int i, long j, long j2) {
            return m26237a(obj, obj2, i, j, j2, AdPlaybackState.f17920f);
        }

        /* renamed from: a */
        public C2441a m26237a(Object obj, Object obj2, int i, long j, long j2, AdPlaybackState adPlaybackState) {
            this.f15313a = obj;
            this.f15314b = obj2;
            this.f15315c = i;
            this.f15316d = j;
            this.f15317e = j2;
            this.f15318f = adPlaybackState;
            return this;
        }

        /* renamed from: a */
        public long m26242a() {
            return C2423C.m26391a(this.f15316d);
        }

        /* renamed from: b */
        public long m26236b() {
            return this.f15316d;
        }

        /* renamed from: c */
        public long m26232c() {
            return C2423C.m26391a(this.f15317e);
        }

        /* renamed from: d */
        public long m26229d() {
            return this.f15317e;
        }

        /* renamed from: e */
        public int m26227e() {
            return this.f15318f.f17921g;
        }

        /* renamed from: a */
        public long m26241a(int i) {
            return this.f15318f.f17922h[i];
        }

        /* renamed from: b */
        public int m26235b(int i) {
            return this.f15318f.f17923i[i].m24719a();
        }

        /* renamed from: a */
        public int m26240a(int i, int i2) {
            return this.f15318f.f17923i[i].m24718a(i2);
        }

        /* renamed from: c */
        public boolean m26231c(int i) {
            return !this.f15318f.f17923i[i].m24712b();
        }

        /* renamed from: a */
        public int m26239a(long j) {
            return this.f15318f.m24727a(j);
        }

        /* renamed from: b */
        public int m26233b(long j) {
            return this.f15318f.m24724b(j);
        }

        /* renamed from: d */
        public int m26228d(int i) {
            return this.f15318f.f17923i[i].f17926a;
        }

        /* renamed from: b */
        public boolean m26234b(int i, int i2) {
            AdPlaybackState.C2645a aVar = this.f15318f.f17923i[i];
            return (aVar.f17926a == -1 || aVar.f17928c[i2] == 0) ? false : true;
        }

        /* renamed from: c */
        public long m26230c(int i, int i2) {
            AdPlaybackState.C2645a aVar = this.f15318f.f17923i[i];
            return aVar.f17926a != -1 ? aVar.f17929d[i2] : C2423C.f15137b;
        }

        /* renamed from: f */
        public long m26226f() {
            return this.f15318f.f17924j;
        }
    }

    /* renamed from: a */
    public final boolean m26250a() {
        return mo24144b() == 0;
    }

    /* renamed from: a */
    public int mo24147a(int i, int i2, boolean z) {
        switch (i2) {
            case 0:
                if (i == mo24151a(z)) {
                    return -1;
                }
                return i + 1;
            case 1:
                return i;
            case 2:
                return i == mo24151a(z) ? mo24150b(z) : i + 1;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    public int mo24146b(int i, int i2, boolean z) {
        switch (i2) {
            case 0:
                if (i == mo24150b(z)) {
                    return -1;
                }
                return i - 1;
            case 1:
                return i;
            case 2:
                return i == mo24150b(z) ? mo24151a(z) : i - 1;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public int mo24151a(boolean z) {
        if (m26250a()) {
            return -1;
        }
        return mo24144b() - 1;
    }

    /* renamed from: b */
    public int mo24150b(boolean z) {
        return m26250a() ? -1 : 0;
    }

    /* renamed from: a */
    public final C2442b m26247a(int i, C2442b bVar) {
        return m26246a(i, bVar, false);
    }

    /* renamed from: a */
    public final C2442b m26246a(int i, C2442b bVar, boolean z) {
        return mo24153a(i, bVar, z, 0L);
    }

    /* renamed from: a */
    public final int m26248a(int i, C2441a aVar, C2442b bVar, int i2, boolean z) {
        int i3 = m26249a(i, aVar).f15315c;
        if (m26247a(i3, bVar).f15325g != i) {
            return i + 1;
        }
        int a = mo24147a(i3, i2, z);
        if (a == -1) {
            return -1;
        }
        return m26247a(a, bVar).f15324f;
    }

    /* renamed from: b */
    public final boolean m26243b(int i, C2441a aVar, C2442b bVar, int i2, boolean z) {
        return m26248a(i, aVar, bVar, i2, z) == -1;
    }

    /* renamed from: a */
    public final Pair<Integer, Long> m26245a(C2442b bVar, C2441a aVar, int i, long j) {
        return m26244a(bVar, aVar, i, j, 0L);
    }

    /* renamed from: a */
    public final Pair<Integer, Long> m26244a(C2442b bVar, C2441a aVar, int i, long j, long j2) {
        Assertions.m22992a(i, 0, mo24144b());
        mo24153a(i, bVar, false, j2);
        if (j == C2423C.f15137b) {
            j = bVar.m26223b();
            if (j == C2423C.f15137b) {
                return null;
            }
        }
        int i2 = bVar.f15324f;
        long f = bVar.m26219f() + j;
        long b = m26249a(i2, aVar).m26236b();
        while (b != C2423C.f15137b && f >= b && i2 < bVar.f15325g) {
            f -= b;
            i2++;
            b = m26249a(i2, aVar).m26236b();
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(f));
    }

    /* renamed from: a */
    public final C2441a m26249a(int i, C2441a aVar) {
        return mo24154a(i, aVar, false);
    }
}
