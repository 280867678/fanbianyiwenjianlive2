package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.trackselection.i;

/* renamed from: com.google.android.exoplayer2.r  reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class PlaybackInfo {

    /* renamed from: a  reason: collision with root package name */
    public final a0 f5037a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final Object f5038b;

    /* renamed from: c  reason: collision with root package name */
    public final s.a f5039c;

    /* renamed from: d  reason: collision with root package name */
    public final long f5040d;
    public final long e;
    public final int f;
    public final boolean g;
    public final TrackGroupArray h;
    public final i i;
    public volatile long j;
    public volatile long k;

    public PlaybackInfo(a0 a0Var, long j, TrackGroupArray trackGroupArray, i iVar) {
        this(a0Var, null, new s.a(0), j, C.f4435b, 1, false, trackGroupArray, iVar);
    }

    public PlaybackInfo a(s.a aVar, long j, long j2) {
        return new PlaybackInfo(this.f5037a, this.f5038b, aVar, j, aVar.a() ? j2 : C.f4435b, this.f, this.g, this.h, this.i);
    }

    public PlaybackInfo b(int i) {
        PlaybackInfo rVar = new PlaybackInfo(this.f5037a, this.f5038b, this.f5039c, this.f5040d, this.e, i, this.g, this.h, this.i);
        a(this, rVar);
        return rVar;
    }

    public PlaybackInfo(a0 a0Var, @Nullable Object obj, s.a aVar, long j, long j2, int i, boolean z, TrackGroupArray trackGroupArray, i iVar) {
        this.f5037a = a0Var;
        this.f5038b = obj;
        this.f5039c = aVar;
        this.f5040d = j;
        this.e = j2;
        this.j = j;
        this.k = j;
        this.f = i;
        this.g = z;
        this.h = trackGroupArray;
        this.i = iVar;
    }

    public PlaybackInfo a(int i) {
        PlaybackInfo rVar = new PlaybackInfo(this.f5037a, this.f5038b, this.f5039c.a(i), this.f5040d, this.e, this.f, this.g, this.h, this.i);
        a(this, rVar);
        return rVar;
    }

    public PlaybackInfo a(a0 a0Var, Object obj) {
        PlaybackInfo rVar = new PlaybackInfo(a0Var, obj, this.f5039c, this.f5040d, this.e, this.f, this.g, this.h, this.i);
        a(this, rVar);
        return rVar;
    }

    public PlaybackInfo a(boolean z) {
        PlaybackInfo rVar = new PlaybackInfo(this.f5037a, this.f5038b, this.f5039c, this.f5040d, this.e, this.f, z, this.h, this.i);
        a(this, rVar);
        return rVar;
    }

    public PlaybackInfo a(TrackGroupArray trackGroupArray, i iVar) {
        PlaybackInfo rVar = new PlaybackInfo(this.f5037a, this.f5038b, this.f5039c, this.f5040d, this.e, this.f, this.g, trackGroupArray, iVar);
        a(this, rVar);
        return rVar;
    }

    private static void a(PlaybackInfo rVar, PlaybackInfo rVar2) {
        rVar2.j = rVar.j;
        rVar2.k = rVar.k;
    }
}
