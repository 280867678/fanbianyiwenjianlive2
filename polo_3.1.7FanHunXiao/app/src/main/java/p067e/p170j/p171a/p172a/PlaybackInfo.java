package p067e.p170j.p171a.p172a;

import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectorResult;

/* renamed from: e.j.a.a.t */
/* loaded from: classes.dex */
public final class PlaybackInfo {

    /* renamed from: n */
    public static final MediaSource.C4574a f16054n = new MediaSource.C4574a(new Object());

    /* renamed from: a */
    public final Timeline f16055a;
    @Nullable

    /* renamed from: b */
    public final Object f16056b;

    /* renamed from: c */
    public final MediaSource.C4574a f16057c;

    /* renamed from: d */
    public final long f16058d;

    /* renamed from: e */
    public final long f16059e;

    /* renamed from: f */
    public final int f16060f;

    /* renamed from: g */
    public final boolean f16061g;

    /* renamed from: h */
    public final TrackGroupArray f16062h;

    /* renamed from: i */
    public final TrackSelectorResult f16063i;

    /* renamed from: j */
    public final MediaSource.C4574a f16064j;

    /* renamed from: k */
    public volatile long f16065k;

    /* renamed from: l */
    public volatile long f16066l;

    /* renamed from: m */
    public volatile long f16067m;

    public PlaybackInfo(Timeline g0Var, @Nullable Object obj, MediaSource.C4574a aVar, long j, long j2, int i, boolean z, TrackGroupArray trackGroupArray, TrackSelectorResult iVar, MediaSource.C4574a aVar2, long j3, long j4, long j5) {
        this.f16055a = g0Var;
        this.f16056b = obj;
        this.f16057c = aVar;
        this.f16058d = j;
        this.f16059e = j2;
        this.f16060f = i;
        this.f16061g = z;
        this.f16062h = trackGroupArray;
        this.f16063i = iVar;
        this.f16064j = aVar2;
        this.f16065k = j3;
        this.f16066l = j4;
        this.f16067m = j5;
    }

    /* renamed from: a */
    public static PlaybackInfo m6682a(long j, TrackSelectorResult iVar) {
        return new PlaybackInfo(Timeline.f13412a, null, f16054n, j, -9223372036854775807L, 1, false, TrackGroupArray.f3517e, iVar, f16054n, j, 0L, j);
    }

    /* renamed from: a */
    public MediaSource.C4574a m6675a(boolean z, Timeline.C4353c cVar) {
        if (this.f16055a.m8757c()) {
            return f16054n;
        }
        Timeline g0Var = this.f16055a;
        return new MediaSource.C4574a(this.f16055a.mo7050a(g0Var.m8762a(g0Var.mo7046a(z), cVar).f13420c));
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m6678a(MediaSource.C4574a aVar, long j, long j2) {
        return new PlaybackInfo(this.f16055a, this.f16056b, aVar, j, aVar.m7008a() ? j2 : -9223372036854775807L, this.f16060f, this.f16061g, this.f16062h, this.f16063i, aVar, j, 0L, j);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m6677a(MediaSource.C4574a aVar, long j, long j2, long j3) {
        return new PlaybackInfo(this.f16055a, this.f16056b, aVar, j, aVar.m7008a() ? j2 : -9223372036854775807L, this.f16060f, this.f16061g, this.f16062h, this.f16063i, this.f16064j, this.f16065k, j3, j);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m6680a(Timeline g0Var, Object obj) {
        return new PlaybackInfo(g0Var, obj, this.f16057c, this.f16058d, this.f16059e, this.f16060f, this.f16061g, this.f16062h, this.f16063i, this.f16064j, this.f16065k, this.f16066l, this.f16067m);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m6683a(int i) {
        return new PlaybackInfo(this.f16055a, this.f16056b, this.f16057c, this.f16058d, this.f16059e, i, this.f16061g, this.f16062h, this.f16063i, this.f16064j, this.f16065k, this.f16066l, this.f16067m);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m6676a(boolean z) {
        return new PlaybackInfo(this.f16055a, this.f16056b, this.f16057c, this.f16058d, this.f16059e, this.f16060f, z, this.f16062h, this.f16063i, this.f16064j, this.f16065k, this.f16066l, this.f16067m);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m6681a(TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        return new PlaybackInfo(this.f16055a, this.f16056b, this.f16057c, this.f16058d, this.f16059e, this.f16060f, this.f16061g, trackGroupArray, iVar, this.f16064j, this.f16065k, this.f16066l, this.f16067m);
    }

    @CheckResult
    /* renamed from: a */
    public PlaybackInfo m6679a(MediaSource.C4574a aVar) {
        return new PlaybackInfo(this.f16055a, this.f16056b, this.f16057c, this.f16058d, this.f16059e, this.f16060f, this.f16061g, this.f16062h, this.f16063i, aVar, this.f16065k, this.f16066l, this.f16067m);
    }
}
