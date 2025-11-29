package e.j.a.a;

import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.g0;
import e.j.a.a.r0.z;
import e.j.a.a.t0.i;

/* compiled from: PlaybackInfo.java */
/* loaded from: classes.dex */
public final class t {
    public static final z.a n = new z.a(new Object());

    /* renamed from: a  reason: collision with root package name */
    public final g0 f10576a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final Object f10577b;

    /* renamed from: c  reason: collision with root package name */
    public final z.a f10578c;

    /* renamed from: d  reason: collision with root package name */
    public final long f10579d;

    /* renamed from: e  reason: collision with root package name */
    public final long f10580e;

    /* renamed from: f  reason: collision with root package name */
    public final int f10581f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f10582g;

    /* renamed from: h  reason: collision with root package name */
    public final TrackGroupArray f10583h;

    /* renamed from: i  reason: collision with root package name */
    public final i f10584i;
    public final z.a j;
    public volatile long k;
    public volatile long l;
    public volatile long m;

    public t(g0 g0Var, @Nullable Object obj, z.a aVar, long j, long j2, int i2, boolean z, TrackGroupArray trackGroupArray, i iVar, z.a aVar2, long j3, long j4, long j5) {
        this.f10576a = g0Var;
        this.f10577b = obj;
        this.f10578c = aVar;
        this.f10579d = j;
        this.f10580e = j2;
        this.f10581f = i2;
        this.f10582g = z;
        this.f10583h = trackGroupArray;
        this.f10584i = iVar;
        this.j = aVar2;
        this.k = j3;
        this.l = j4;
        this.m = j5;
    }

    public static t a(long j, i iVar) {
        return new t(g0.f8905a, null, n, j, -9223372036854775807L, 1, false, TrackGroupArray.f2521e, iVar, n, j, 0L, j);
    }

    public z.a a(boolean z, g0.c cVar) {
        if (this.f10576a.c()) {
            return n;
        }
        g0 g0Var = this.f10576a;
        return new z.a(this.f10576a.a(g0Var.a(g0Var.a(z), cVar).f8913c));
    }

    @CheckResult
    public t a(z.a aVar, long j, long j2) {
        return new t(this.f10576a, this.f10577b, aVar, j, aVar.a() ? j2 : -9223372036854775807L, this.f10581f, this.f10582g, this.f10583h, this.f10584i, aVar, j, 0L, j);
    }

    @CheckResult
    public t a(z.a aVar, long j, long j2, long j3) {
        return new t(this.f10576a, this.f10577b, aVar, j, aVar.a() ? j2 : -9223372036854775807L, this.f10581f, this.f10582g, this.f10583h, this.f10584i, this.j, this.k, j3, j);
    }

    @CheckResult
    public t a(g0 g0Var, Object obj) {
        return new t(g0Var, obj, this.f10578c, this.f10579d, this.f10580e, this.f10581f, this.f10582g, this.f10583h, this.f10584i, this.j, this.k, this.l, this.m);
    }

    @CheckResult
    public t a(int i2) {
        return new t(this.f10576a, this.f10577b, this.f10578c, this.f10579d, this.f10580e, i2, this.f10582g, this.f10583h, this.f10584i, this.j, this.k, this.l, this.m);
    }

    @CheckResult
    public t a(boolean z) {
        return new t(this.f10576a, this.f10577b, this.f10578c, this.f10579d, this.f10580e, this.f10581f, z, this.f10583h, this.f10584i, this.j, this.k, this.l, this.m);
    }

    @CheckResult
    public t a(TrackGroupArray trackGroupArray, i iVar) {
        return new t(this.f10576a, this.f10577b, this.f10578c, this.f10579d, this.f10580e, this.f10581f, this.f10582g, trackGroupArray, iVar, this.j, this.k, this.l, this.m);
    }

    @CheckResult
    public t a(z.a aVar) {
        return new t(this.f10576a, this.f10577b, this.f10578c, this.f10579d, this.f10580e, this.f10581f, this.f10582g, this.f10583h, this.f10584i, aVar, this.k, this.l, this.m);
    }
}
