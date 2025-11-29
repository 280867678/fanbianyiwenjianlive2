package com.google.android.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.ac */
/* loaded from: classes.dex */
public abstract class Timeline {

    /* renamed from: a */
    public static final Timeline f13286a = new Timeline() { // from class: com.google.android.exoplayer2.ac.1
        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo21567a(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo21559b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: c */
        public int mo21556c() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public C2080b mo21568a(int i, C2080b bVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public C2079a mo21569a(int i, C2079a aVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }
    };

    /* renamed from: a */
    public abstract int mo21567a(Object obj);

    /* renamed from: a */
    public abstract C2079a mo21569a(int i, C2079a aVar, boolean z);

    /* renamed from: a */
    public abstract C2080b mo21568a(int i, C2080b bVar, boolean z, long j);

    /* renamed from: b */
    public abstract int mo21559b();

    /* renamed from: c */
    public abstract int mo21556c();

    /* compiled from: Timeline.java */
    /* renamed from: com.google.android.exoplayer2.ac$b */
    /* loaded from: classes.dex */
    public static final class C2080b {
        @Nullable

        /* renamed from: a */
        public Object f13293a;

        /* renamed from: b */
        public long f13294b;

        /* renamed from: c */
        public long f13295c;

        /* renamed from: d */
        public boolean f13296d;

        /* renamed from: e */
        public boolean f13297e;

        /* renamed from: f */
        public int f13298f;

        /* renamed from: g */
        public int f13299g;

        /* renamed from: h */
        public long f13300h;

        /* renamed from: i */
        public long f13301i;

        /* renamed from: j */
        public long f13302j;

        /* renamed from: a */
        public C2080b m23639a(@Nullable Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i, int i2, long j5) {
            this.f13293a = obj;
            this.f13294b = j;
            this.f13295c = j2;
            this.f13296d = z;
            this.f13297e = z2;
            this.f13300h = j3;
            this.f13301i = j4;
            this.f13298f = i;
            this.f13299g = i2;
            this.f13302j = j5;
            return this;
        }

        /* renamed from: a */
        public long m23640a() {
            return C2061C.m23806a(this.f13300h);
        }

        /* renamed from: b */
        public long m23638b() {
            return this.f13300h;
        }

        /* renamed from: c */
        public long m23637c() {
            return C2061C.m23806a(this.f13301i);
        }

        /* renamed from: d */
        public long m23636d() {
            return this.f13301i;
        }

        /* renamed from: e */
        public long m23635e() {
            return C2061C.m23806a(this.f13302j);
        }

        /* renamed from: f */
        public long m23634f() {
            return this.f13302j;
        }
    }

    /* compiled from: Timeline.java */
    /* renamed from: com.google.android.exoplayer2.ac$a */
    /* loaded from: classes.dex */
    public static final class C2079a {

        /* renamed from: a */
        public Object f13287a;

        /* renamed from: b */
        public Object f13288b;

        /* renamed from: c */
        public int f13289c;

        /* renamed from: d */
        public long f13290d;

        /* renamed from: e */
        private long f13291e;

        /* renamed from: f */
        private AdPlaybackState f13292f;

        /* renamed from: a */
        public C2079a m23653a(Object obj, Object obj2, int i, long j, long j2) {
            return m23652a(obj, obj2, i, j, j2, AdPlaybackState.f15894f);
        }

        /* renamed from: a */
        public C2079a m23652a(Object obj, Object obj2, int i, long j, long j2, AdPlaybackState adPlaybackState) {
            this.f13287a = obj;
            this.f13288b = obj2;
            this.f13289c = i;
            this.f13290d = j;
            this.f13291e = j2;
            this.f13292f = adPlaybackState;
            return this;
        }

        /* renamed from: a */
        public long m23657a() {
            return C2061C.m23806a(this.f13290d);
        }

        /* renamed from: b */
        public long m23651b() {
            return this.f13290d;
        }

        /* renamed from: c */
        public long m23647c() {
            return C2061C.m23806a(this.f13291e);
        }

        /* renamed from: d */
        public long m23644d() {
            return this.f13291e;
        }

        /* renamed from: e */
        public int m23642e() {
            return this.f13292f.f15895g;
        }

        /* renamed from: a */
        public long m23656a(int i) {
            return this.f13292f.f15896h[i];
        }

        /* renamed from: b */
        public int m23650b(int i) {
            return this.f13292f.f15897i[i].m22134a();
        }

        /* renamed from: a */
        public int m23655a(int i, int i2) {
            return this.f13292f.f15897i[i].m22133a(i2);
        }

        /* renamed from: c */
        public boolean m23646c(int i) {
            return !this.f13292f.f15897i[i].m22127b();
        }

        /* renamed from: a */
        public int m23654a(long j) {
            return this.f13292f.m22142a(j);
        }

        /* renamed from: b */
        public int m23648b(long j) {
            return this.f13292f.m22139b(j);
        }

        /* renamed from: d */
        public int m23643d(int i) {
            return this.f13292f.f15897i[i].f15900a;
        }

        /* renamed from: b */
        public boolean m23649b(int i, int i2) {
            AdPlaybackState.C2283a aVar = this.f13292f.f15897i[i];
            return (aVar.f15900a == -1 || aVar.f15902c[i2] == 0) ? false : true;
        }

        /* renamed from: c */
        public long m23645c(int i, int i2) {
            AdPlaybackState.C2283a aVar = this.f13292f.f15897i[i];
            return aVar.f15900a != -1 ? aVar.f15903d[i2] : C2061C.f13111b;
        }

        /* renamed from: f */
        public long m23641f() {
            return this.f13292f.f15898j;
        }
    }

    /* renamed from: a */
    public final boolean m23665a() {
        return mo21559b() == 0;
    }

    /* renamed from: a */
    public int mo21562a(int i, int i2, boolean z) {
        switch (i2) {
            case 0:
                if (i == mo21566a(z)) {
                    return -1;
                }
                return i + 1;
            case 1:
                return i;
            case 2:
                return i == mo21566a(z) ? mo21565b(z) : i + 1;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    public int mo21561b(int i, int i2, boolean z) {
        switch (i2) {
            case 0:
                if (i == mo21565b(z)) {
                    return -1;
                }
                return i - 1;
            case 1:
                return i;
            case 2:
                return i == mo21565b(z) ? mo21566a(z) : i - 1;
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public int mo21566a(boolean z) {
        if (m23665a()) {
            return -1;
        }
        return mo21559b() - 1;
    }

    /* renamed from: b */
    public int mo21565b(boolean z) {
        return m23665a() ? -1 : 0;
    }

    /* renamed from: a */
    public final C2080b m23662a(int i, C2080b bVar) {
        return m23661a(i, bVar, false);
    }

    /* renamed from: a */
    public final C2080b m23661a(int i, C2080b bVar, boolean z) {
        return mo21568a(i, bVar, z, 0L);
    }

    /* renamed from: a */
    public final int m23663a(int i, C2079a aVar, C2080b bVar, int i2, boolean z) {
        int i3 = m23664a(i, aVar).f13289c;
        if (m23662a(i3, bVar).f13299g != i) {
            return i + 1;
        }
        int a = mo21562a(i3, i2, z);
        if (a == -1) {
            return -1;
        }
        return m23662a(a, bVar).f13298f;
    }

    /* renamed from: b */
    public final boolean m23658b(int i, C2079a aVar, C2080b bVar, int i2, boolean z) {
        return m23663a(i, aVar, bVar, i2, z) == -1;
    }

    /* renamed from: a */
    public final Pair<Integer, Long> m23660a(C2080b bVar, C2079a aVar, int i, long j) {
        return m23659a(bVar, aVar, i, j, 0L);
    }

    /* renamed from: a */
    public final Pair<Integer, Long> m23659a(C2080b bVar, C2079a aVar, int i, long j, long j2) {
        Assertions.m20407a(i, 0, mo21559b());
        mo21568a(i, bVar, false, j2);
        if (j == C2061C.f13111b) {
            j = bVar.m23638b();
            if (j == C2061C.f13111b) {
                return null;
            }
        }
        int i2 = bVar.f13298f;
        long f = bVar.m23634f() + j;
        long b = m23664a(i2, aVar).m23651b();
        while (b != C2061C.f13111b && f >= b && i2 < bVar.f13299g) {
            f -= b;
            i2++;
            b = m23664a(i2, aVar).m23651b();
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(f));
    }

    /* renamed from: a */
    public final C2079a m23664a(int i, C2079a aVar) {
        return mo21569a(i, aVar, false);
    }
}
