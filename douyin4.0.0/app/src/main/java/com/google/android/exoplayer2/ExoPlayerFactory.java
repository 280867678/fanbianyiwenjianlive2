package com.google.android.exoplayer2;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.p180a.AnalyticsCollector;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.util.Clock;

/* renamed from: com.google.android.exoplayer2.i */
/* loaded from: classes.dex */
public final class ExoPlayerFactory {
    private ExoPlayerFactory() {
    }

    @Deprecated
    /* renamed from: a */
    public static SimpleExoPlayer m25352a(Context context, TrackSelector hVar, LoadControl nVar) {
        return m25346a(new DefaultRenderersFactory(context), hVar, nVar);
    }

    @Deprecated
    /* renamed from: a */
    public static SimpleExoPlayer m25351a(Context context, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        return m25345a(new DefaultRenderersFactory(context), hVar, nVar, dVar);
    }

    @Deprecated
    /* renamed from: a */
    public static SimpleExoPlayer m25350a(Context context, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, int i) {
        return m25345a(new DefaultRenderersFactory(context, i), hVar, nVar, dVar);
    }

    @Deprecated
    /* renamed from: a */
    public static SimpleExoPlayer m25349a(Context context, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, int i, long j) {
        return m25345a(new DefaultRenderersFactory(context, i, j), hVar, nVar, dVar);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m25353a(Context context, TrackSelector hVar) {
        return m25348a(new DefaultRenderersFactory(context), hVar);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m25348a(RenderersFactory zVar, TrackSelector hVar) {
        return m25346a(zVar, hVar, new DefaultLoadControl());
    }

    /* renamed from: a */
    public static SimpleExoPlayer m25347a(RenderersFactory zVar, TrackSelector hVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        return m25345a(zVar, hVar, new DefaultLoadControl(), dVar);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m25346a(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar) {
        return new SimpleExoPlayer(zVar, hVar, nVar, null);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m25345a(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        return new SimpleExoPlayer(zVar, hVar, nVar, dVar);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m25344a(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, AnalyticsCollector.C2433a aVar) {
        return new SimpleExoPlayer(zVar, hVar, nVar, dVar, aVar);
    }

    /* renamed from: a */
    public static ExoPlayer m25343a(Renderer[] rendererArr, TrackSelector hVar) {
        return m25342a(rendererArr, hVar, new DefaultLoadControl());
    }

    /* renamed from: a */
    public static ExoPlayer m25342a(Renderer[] rendererArr, TrackSelector hVar, LoadControl nVar) {
        return new ExoPlayerImpl(rendererArr, hVar, nVar, Clock.f20376a);
    }
}
