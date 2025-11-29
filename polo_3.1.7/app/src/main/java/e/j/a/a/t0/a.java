package e.j.a.a.t0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import e.j.a.a.r0.i0.l;
import e.j.a.a.r0.i0.m;
import e.j.a.a.t0.f;
import e.j.a.a.v0.e;
import e.j.a.a.w0.g;
import e.j.a.a.w0.i0;
import java.util.List;

/* compiled from: AdaptiveTrackSelection.java */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: g  reason: collision with root package name */
    public final e f10585g;

    /* renamed from: h  reason: collision with root package name */
    public final long f10586h;

    /* renamed from: i  reason: collision with root package name */
    public final long f10587i;
    public final long j;
    public final float k;
    public final float l;
    public final long m;
    public final g n;
    public float o = 1.0f;
    public int q = 1;
    public long r = -9223372036854775807L;
    public int p = a(Long.MIN_VALUE);

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: e.j.a.a.t0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0108a implements f.a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final e f10588a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10589b;

        /* renamed from: c  reason: collision with root package name */
        public final int f10590c;

        /* renamed from: d  reason: collision with root package name */
        public final int f10591d;

        /* renamed from: e  reason: collision with root package name */
        public final float f10592e;

        /* renamed from: f  reason: collision with root package name */
        public final float f10593f;

        /* renamed from: g  reason: collision with root package name */
        public final long f10594g;

        /* renamed from: h  reason: collision with root package name */
        public final g f10595h;

        public C0108a() {
            this(10000, 25000, 25000, 0.75f, 0.75f, 2000L, g.f10852a);
        }

        public C0108a(int i2, int i3, int i4, float f2, float f3, long j, g gVar) {
            this(null, i2, i3, i4, f2, f3, j, gVar);
        }

        @Override // e.j.a.a.t0.f.a
        public a a(TrackGroup trackGroup, e eVar, int... iArr) {
            e eVar2 = this.f10588a;
            return new a(trackGroup, iArr, eVar2 != null ? eVar2 : eVar, this.f10589b, this.f10590c, this.f10591d, this.f10592e, this.f10593f, this.f10594g, this.f10595h);
        }

        @Deprecated
        public C0108a(@Nullable e eVar, int i2, int i3, int i4, float f2, float f3, long j, g gVar) {
            this.f10588a = eVar;
            this.f10589b = i2;
            this.f10590c = i3;
            this.f10591d = i4;
            this.f10592e = f2;
            this.f10593f = f3;
            this.f10594g = j;
            this.f10595h = gVar;
        }
    }

    public a(TrackGroup trackGroup, int[] iArr, e eVar, long j, long j2, long j3, float f2, float f3, long j4, g gVar) {
        super(trackGroup, iArr);
        this.f10585g = eVar;
        this.f10586h = j * 1000;
        this.f10587i = j2 * 1000;
        this.j = j3 * 1000;
        this.k = f2;
        this.l = f3;
        this.m = j4;
        this.n = gVar;
    }

    @Override // e.j.a.a.t0.b, e.j.a.a.t0.f
    public void a(float f2) {
        this.o = f2;
    }

    @Override // e.j.a.a.t0.f
    public int b() {
        return this.p;
    }

    @Override // e.j.a.a.t0.b, e.j.a.a.t0.f
    public void d() {
        this.r = -9223372036854775807L;
    }

    @Override // e.j.a.a.t0.f
    public int g() {
        return this.q;
    }

    @Override // e.j.a.a.t0.f
    @Nullable
    public Object h() {
        return null;
    }

    @Override // e.j.a.a.t0.b, e.j.a.a.t0.f
    public void a(long j, long j2, long j3, List<? extends l> list, m[] mVarArr) {
        long b2 = this.n.b();
        int i2 = this.p;
        this.p = a(b2);
        if (this.p != i2) {
            if (!b(i2, b2)) {
                Format a2 = a(i2);
                Format a3 = a(this.p);
                if (a3.f2375d > a2.f2375d && j2 < b(j3)) {
                    this.p = i2;
                } else if (a3.f2375d < a2.f2375d && j2 >= this.f10587i) {
                    this.p = i2;
                }
            }
            if (this.p != i2) {
                this.q = 3;
            }
        }
    }

    public final long b(long j) {
        return (j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1)) != 0 && (j > this.f10586h ? 1 : (j == this.f10586h ? 0 : -1)) <= 0 ? ((float) j) * this.l : this.f10586h;
    }

    @Override // e.j.a.a.t0.b, e.j.a.a.t0.f
    public int a(long j, List<? extends l> list) {
        int i2;
        int i3;
        long b2 = this.n.b();
        long j2 = this.r;
        if (j2 != -9223372036854775807L && b2 - j2 < this.m) {
            return list.size();
        }
        this.r = b2;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        if (i0.b(((l) list.get(size - 1)).f9927f - j, this.o) < this.j) {
            return size;
        }
        Format a2 = a(a(b2));
        for (int i4 = 0; i4 < size; i4++) {
            l lVar = (l) list.get(i4);
            Format format = lVar.f9924c;
            if (i0.b(lVar.f9927f - j, this.o) >= this.j && format.f2375d < a2.f2375d && (i2 = format.n) != -1 && i2 < 720 && (i3 = format.m) != -1 && i3 < 1280 && i2 < a2.n) {
                return i4;
            }
        }
        return size;
    }

    public final int a(long j) {
        long b2 = ((float) this.f10585g.b()) * this.k;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f10597b; i3++) {
            if (j == Long.MIN_VALUE || !b(i3, j)) {
                if (Math.round(a(i3).f2375d * this.o) <= b2) {
                    return i3;
                }
                i2 = i3;
            }
        }
        return i2;
    }
}
