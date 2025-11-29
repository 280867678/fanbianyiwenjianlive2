package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import androidx.work.s;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.d0.l;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.b0;
import java.util.List;

/* compiled from: AdaptiveTrackSelection.java */
/* loaded from: classes.dex */
public class a extends b {
    public static final int s = 10000;
    public static final int t = 25000;
    public static final int u = 25000;
    public static final float v = 0.75f;
    public static final float w = 0.75f;
    public static final long x = 2000;
    private final c g;
    private final long h;
    private final long i;
    private final long j;
    private final float k;
    private final float l;
    private final long m;
    private final com.google.android.exoplayer2.util.c n;
    private float o;
    private int p;
    private int q;
    private long r;

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0208a implements f.a {

        /* renamed from: a  reason: collision with root package name */
        private final c f5448a;

        /* renamed from: b  reason: collision with root package name */
        private final int f5449b;

        /* renamed from: c  reason: collision with root package name */
        private final int f5450c;

        /* renamed from: d  reason: collision with root package name */
        private final int f5451d;
        private final float e;
        private final float f;
        private final long g;
        private final com.google.android.exoplayer2.util.c h;

        public C0208a(c cVar) {
            this(cVar, 10000, 25000, 25000, 0.75f, 0.75f, a.x, com.google.android.exoplayer2.util.c.f5641a);
        }

        public C0208a(c cVar, int i, int i2, int i3, float f) {
            this(cVar, i, i2, i3, f, 0.75f, a.x, com.google.android.exoplayer2.util.c.f5641a);
        }

        @Override // com.google.android.exoplayer2.trackselection.f.a
        public a a(TrackGroup trackGroup, int... iArr) {
            return new a(trackGroup, iArr, this.f5448a, this.f5449b, this.f5450c, this.f5451d, this.e, this.f, this.g, this.h);
        }

        public C0208a(c cVar, int i, int i2, int i3, float f, float f2, long j, com.google.android.exoplayer2.util.c cVar2) {
            this.f5448a = cVar;
            this.f5449b = i;
            this.f5450c = i2;
            this.f5451d = i3;
            this.e = f;
            this.f = f2;
            this.g = j;
            this.h = cVar2;
        }
    }

    public a(TrackGroup trackGroup, int[] iArr, c cVar) {
        this(trackGroup, iArr, cVar, s.f, 25000L, 25000L, 0.75f, 0.75f, x, com.google.android.exoplayer2.util.c.f5641a);
    }

    @Override // com.google.android.exoplayer2.trackselection.b, com.google.android.exoplayer2.trackselection.f
    public void a(float f) {
        this.o = f;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public int b() {
        return this.p;
    }

    @Override // com.google.android.exoplayer2.trackselection.b, com.google.android.exoplayer2.trackselection.f
    public void c() {
        this.r = C.f4435b;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public int g() {
        return this.q;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    @Nullable
    public Object h() {
        return null;
    }

    public a(TrackGroup trackGroup, int[] iArr, c cVar, long j, long j2, long j3, float f, float f2, long j4, com.google.android.exoplayer2.util.c cVar2) {
        super(trackGroup, iArr);
        this.g = cVar;
        this.h = j * 1000;
        this.i = j2 * 1000;
        this.j = j3 * 1000;
        this.k = f;
        this.l = f2;
        this.m = j4;
        this.n = cVar2;
        this.o = 1.0f;
        this.q = 1;
        this.r = C.f4435b;
        this.p = a(Long.MIN_VALUE);
    }

    private long b(long j) {
        return (j > C.f4435b ? 1 : (j == C.f4435b ? 0 : -1)) != 0 && (j > this.h ? 1 : (j == this.h ? 0 : -1)) <= 0 ? ((float) j) * this.l : this.h;
    }

    @Override // com.google.android.exoplayer2.trackselection.f
    public void a(long j, long j2, long j3) {
        long a2 = this.n.a();
        int i = this.p;
        this.p = a(a2);
        if (this.p != i) {
            if (!b(i, a2)) {
                Format a3 = a(i);
                Format a4 = a(this.p);
                if (a4.p0 > a3.p0 && j2 < b(j3)) {
                    this.p = i;
                } else if (a4.p0 < a3.p0 && j2 >= this.i) {
                    this.p = i;
                }
            }
            if (this.p != i) {
                this.q = 3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.b, com.google.android.exoplayer2.trackselection.f
    public int a(long j, List<? extends l> list) {
        int i;
        int i2;
        long a2 = this.n.a();
        long j2 = this.r;
        if (j2 != C.f4435b && a2 - j2 < this.m) {
            return list.size();
        }
        this.r = a2;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        if (b0.b(((l) list.get(size - 1)).f - j, this.o) < this.j) {
            return size;
        }
        Format a3 = a(a(a2));
        for (int i3 = 0; i3 < size; i3++) {
            l lVar = (l) list.get(i3);
            Format format = lVar.f5096c;
            if (b0.b(lVar.f - j, this.o) >= this.j && format.p0 < a3.p0 && (i = format.z0) != -1 && i < 720 && (i2 = format.y0) != -1 && i2 < 1280 && i < a3.z0) {
                return i3;
            }
        }
        return size;
    }

    private int a(long j) {
        long a2 = ((float) this.g.a()) * this.k;
        int i = 0;
        for (int i2 = 0; i2 < this.f5453b; i2++) {
            if (j == Long.MIN_VALUE || !b(i2, j)) {
                if (Math.round(a(i2).p0 * this.o) <= a2) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }
}
