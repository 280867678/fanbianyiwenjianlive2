package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;

/* renamed from: com.google.android.exoplayer2.t */
/* loaded from: classes.dex */
final class PlaybackInfo {

    /* renamed from: a */
    public final Timeline f16940a;
    @Nullable

    /* renamed from: b */
    public final Object f16941b;

    /* renamed from: c */
    public final MediaSource.C2367a f16942c;

    /* renamed from: d */
    public final long f16943d;

    /* renamed from: e */
    public final long f16944e;

    /* renamed from: f */
    public final int f16945f;

    /* renamed from: g */
    public final boolean f16946g;

    /* renamed from: h */
    public final TrackGroupArray f16947h;

    /* renamed from: i */
    public final TrackSelectorResult f16948i;

    /* renamed from: j */
    public volatile long f16949j;

    /* renamed from: k */
    public volatile long f16950k;

    public PlaybackInfo(Timeline acVar, long j, TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        this(acVar, null, new MediaSource.C2367a(0), j, C2061C.f13111b, 1, false, trackGroupArray, iVar);
    }

    public PlaybackInfo(Timeline acVar, @Nullable Object obj, MediaSource.C2367a aVar, long j, long j2, int i, boolean z, TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        this.f16940a = acVar;
        this.f16941b = obj;
        this.f16942c = aVar;
        this.f16943d = j;
        this.f16944e = j2;
        this.f16949j = j;
        this.f16950k = j;
        this.f16945f = i;
        this.f16946g = z;
        this.f16947h = trackGroupArray;
        this.f16948i = iVar;
    }

    /* renamed from: a */
    public PlaybackInfo m21329a(MediaSource.C2367a aVar, long j, long j2) {
        return new PlaybackInfo(this.f16940a, this.f16941b, aVar, j, aVar.m21547a() ? j2 : C2061C.f13111b, this.f16945f, this.f16946g, this.f16947h, this.f16948i);
    }

    /* renamed from: a */
    public PlaybackInfo m21332a(int i) {
        PlaybackInfo tVar = new PlaybackInfo(this.f16940a, this.f16941b, this.f16942c.m21546a(i), this.f16943d, this.f16944e, this.f16945f, this.f16946g, this.f16947h, this.f16948i);
        m21328a(this, tVar);
        return tVar;
    }

    /* renamed from: a */
    public PlaybackInfo m21331a(Timeline acVar, Object obj) {
        PlaybackInfo tVar = new PlaybackInfo(acVar, obj, this.f16942c, this.f16943d, this.f16944e, this.f16945f, this.f16946g, this.f16947h, this.f16948i);
        m21328a(this, tVar);
        return tVar;
    }

    /* renamed from: b */
    public PlaybackInfo m21326b(int i) {
        PlaybackInfo tVar = new PlaybackInfo(this.f16940a, this.f16941b, this.f16942c, this.f16943d, this.f16944e, i, this.f16946g, this.f16947h, this.f16948i);
        m21328a(this, tVar);
        return tVar;
    }

    /* renamed from: a */
    public PlaybackInfo m21327a(boolean z) {
        PlaybackInfo tVar = new PlaybackInfo(this.f16940a, this.f16941b, this.f16942c, this.f16943d, this.f16944e, this.f16945f, z, this.f16947h, this.f16948i);
        m21328a(this, tVar);
        return tVar;
    }

    /* renamed from: a */
    public PlaybackInfo m21330a(TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        PlaybackInfo tVar = new PlaybackInfo(this.f16940a, this.f16941b, this.f16942c, this.f16943d, this.f16944e, this.f16945f, this.f16946g, trackGroupArray, iVar);
        m21328a(this, tVar);
        return tVar;
    }

    /* renamed from: a */
    private static void m21328a(PlaybackInfo tVar, PlaybackInfo tVar2) {
        tVar2.f16949j = tVar.f16949j;
        tVar2.f16950k = tVar.f16950k;
    }
}
