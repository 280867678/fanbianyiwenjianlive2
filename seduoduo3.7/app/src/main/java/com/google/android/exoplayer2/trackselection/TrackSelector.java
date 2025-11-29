package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public abstract class TrackSelector {
    @Nullable

    /* renamed from: a */
    public InvalidationListener f18579a;
    @Nullable

    /* renamed from: b */
    public BandwidthMeter f18580b;

    /* loaded from: classes.dex */
    public interface InvalidationListener {
        /* renamed from: a */
        void mo26494a();
    }

    /* renamed from: a */
    public abstract TrackSelectorResult mo26496a(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) throws ExoPlaybackException;

    /* renamed from: a */
    public final void m26498a(InvalidationListener invalidationListener, BandwidthMeter bandwidthMeter) {
        this.f18579a = invalidationListener;
        this.f18580b = bandwidthMeter;
    }

    /* renamed from: a */
    public abstract void mo26497a(@Nullable Object obj);

    /* renamed from: b */
    public final void m26495b() {
        InvalidationListener invalidationListener = this.f18579a;
        if (invalidationListener != null) {
            invalidationListener.mo26494a();
        }
    }

    /* renamed from: a */
    public final BandwidthMeter m26499a() {
        BandwidthMeter bandwidthMeter = this.f18580b;
        Assertions.m25717a(bandwidthMeter);
        return bandwidthMeter;
    }
}
