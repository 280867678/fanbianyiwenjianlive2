package com.google.android.exoplayer2;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.p160a.AnalyticsCollector;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.util.Clock;

/* renamed from: com.google.android.exoplayer2.i */
/* loaded from: classes.dex */
public final class ExoPlayerFactory {
    private ExoPlayerFactory() {
    }

    @Deprecated
    /* renamed from: a */
    public static SimpleExoPlayer m22767a(Context context, TrackSelector hVar, LoadControl nVar) {
        return m22761a(new DefaultRenderersFactory(context), hVar, nVar);
    }

    @Deprecated
    /* renamed from: a */
    public static SimpleExoPlayer m22766a(Context context, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        return m22760a(new DefaultRenderersFactory(context), hVar, nVar, dVar);
    }

    @Deprecated
    /* renamed from: a */
    public static SimpleExoPlayer m22765a(Context context, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, int i) {
        return m22760a(new DefaultRenderersFactory(context, i), hVar, nVar, dVar);
    }

    @Deprecated
    /* renamed from: a */
    public static SimpleExoPlayer m22764a(Context context, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, int i, long j) {
        return m22760a(new DefaultRenderersFactory(context, i, j), hVar, nVar, dVar);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m22768a(Context context, TrackSelector hVar) {
        return m22763a(new DefaultRenderersFactory(context), hVar);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m22763a(RenderersFactory zVar, TrackSelector hVar) {
        return m22761a(zVar, hVar, new DefaultLoadControl());
    }

    /* renamed from: a */
    public static SimpleExoPlayer m22762a(RenderersFactory zVar, TrackSelector hVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        return m22760a(zVar, hVar, new DefaultLoadControl(), dVar);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m22761a(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar) {
        return new SimpleExoPlayer(zVar, hVar, nVar, null);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m22760a(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        return new SimpleExoPlayer(zVar, hVar, nVar, dVar);
    }

    /* renamed from: a */
    public static SimpleExoPlayer m22759a(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, AnalyticsCollector.C2071a aVar) {
        return new SimpleExoPlayer(zVar, hVar, nVar, dVar, aVar);
    }

    /* renamed from: a */
    public static ExoPlayer m22758a(Renderer[] rendererArr, TrackSelector hVar) {
        return m22757a(rendererArr, hVar, new DefaultLoadControl());
    }

    /* renamed from: a */
    public static ExoPlayer m22757a(Renderer[] rendererArr, TrackSelector hVar, LoadControl nVar) {
        return new ExoPlayerImpl(rendererArr, hVar, nVar, Clock.f18350a);
    }
}
