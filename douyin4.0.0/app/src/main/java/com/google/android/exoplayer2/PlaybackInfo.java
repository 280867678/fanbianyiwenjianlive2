package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;

/* renamed from: com.google.android.exoplayer2.t */
/* loaded from: classes.dex */
final class PlaybackInfo {

    /* renamed from: a */
    public final Timeline f18966a;
    @Nullable

    /* renamed from: b */
    public final Object f18967b;

    /* renamed from: c */
    public final MediaSource.C2729a f18968c;

    /* renamed from: d */
    public final long f18969d;

    /* renamed from: e */
    public final long f18970e;

    /* renamed from: f */
    public final int f18971f;

    /* renamed from: g */
    public final boolean f18972g;

    /* renamed from: h */
    public final TrackGroupArray f18973h;

    /* renamed from: i */
    public final TrackSelectorResult f18974i;

    /* renamed from: j */
    public volatile long f18975j;

    /* renamed from: k */
    public volatile long f18976k;

    public PlaybackInfo(Timeline acVar, long j, TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        this(acVar, null, new MediaSource.C2729a(0), j, C2423C.f15137b, 1, false, trackGroupArray, iVar);
    }

    public PlaybackInfo(Timeline acVar, @Nullable Object obj, MediaSource.C2729a aVar, long j, long j2, int i, boolean z, TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        this.f18966a = acVar;
        this.f18967b = obj;
        this.f18968c = aVar;
        this.f18969d = j;
        this.f18970e = j2;
        this.f18975j = j;
        this.f18976k = j;
        this.f18971f = i;
        this.f18972g = z;
        this.f18973h = trackGroupArray;
        this.f18974i = iVar;
    }

    /* renamed from: a */
    public PlaybackInfo m23914a(MediaSource.C2729a aVar, long j, long j2) {
        return new PlaybackInfo(this.f18966a, this.f18967b, aVar, j, aVar.m24132a() ? j2 : C2423C.f15137b, this.f18971f, this.f18972g, this.f18973h, this.f18974i);
    }

    /* renamed from: a */
    public PlaybackInfo m23917a(int i) {
        PlaybackInfo tVar = new PlaybackInfo(this.f18966a, this.f18967b, this.f18968c.m24131a(i), this.f18969d, this.f18970e, this.f18971f, this.f18972g, this.f18973h, this.f18974i);
        m23913a(this, tVar);
        return tVar;
    }

    /* renamed from: a */
    public PlaybackInfo m23916a(Timeline acVar, Object obj) {
        PlaybackInfo tVar = new PlaybackInfo(acVar, obj, this.f18968c, this.f18969d, this.f18970e, this.f18971f, this.f18972g, this.f18973h, this.f18974i);
        m23913a(this, tVar);
        return tVar;
    }

    /* renamed from: b */
    public PlaybackInfo m23911b(int i) {
        PlaybackInfo tVar = new PlaybackInfo(this.f18966a, this.f18967b, this.f18968c, this.f18969d, this.f18970e, i, this.f18972g, this.f18973h, this.f18974i);
        m23913a(this, tVar);
        return tVar;
    }

    /* renamed from: a */
    public PlaybackInfo m23912a(boolean z) {
        PlaybackInfo tVar = new PlaybackInfo(this.f18966a, this.f18967b, this.f18968c, this.f18969d, this.f18970e, this.f18971f, z, this.f18973h, this.f18974i);
        m23913a(this, tVar);
        return tVar;
    }

    /* renamed from: a */
    public PlaybackInfo m23915a(TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        PlaybackInfo tVar = new PlaybackInfo(this.f18966a, this.f18967b, this.f18968c, this.f18969d, this.f18970e, this.f18971f, this.f18972g, trackGroupArray, iVar);
        m23913a(this, tVar);
        return tVar;
    }

    /* renamed from: a */
    private static void m23913a(PlaybackInfo tVar, PlaybackInfo tVar2) {
        tVar2.f18975j = tVar.f18975j;
        tVar2.f18976k = tVar.f18976k;
    }
}
