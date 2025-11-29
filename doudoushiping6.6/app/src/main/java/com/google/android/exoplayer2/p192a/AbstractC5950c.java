package com.google.android.exoplayer2.p192a;

import android.net.NetworkInfo;
import android.view.Surface;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p192a.AbstractC5948b;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.C6689g;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.a.c */
/* loaded from: classes4.dex */
public abstract class AbstractC5950c implements AbstractC5948b {
    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onAudioSessionId(AbstractC5948b.C5949a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onAudioUnderrun(AbstractC5948b.C5949a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onBandwidthEstimate(AbstractC5948b.C5949a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderDisabled(AbstractC5948b.C5949a aVar, int i, C6032d dVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderEnabled(AbstractC5948b.C5949a aVar, int i, C6032d dVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderInitialized(AbstractC5948b.C5949a aVar, int i, String str, long j) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderInputFormatChanged(AbstractC5948b.C5949a aVar, int i, Format format) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDownstreamFormatChanged(AbstractC5948b.C5949a aVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysLoaded(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysRemoved(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysRestored(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmSessionManagerError(AbstractC5948b.C5949a aVar, Exception exc) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDroppedVideoFrames(AbstractC5948b.C5949a aVar, int i, long j) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadCanceled(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadCompleted(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadError(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadStarted(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadingChanged(AbstractC5948b.C5949a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMediaPeriodCreated(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMediaPeriodReleased(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMetadata(AbstractC5948b.C5949a aVar, Metadata metadata) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onNetworkTypeChanged(AbstractC5948b.C5949a aVar, NetworkInfo networkInfo) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlaybackParametersChanged(AbstractC5948b.C5949a aVar, C6849v vVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlayerError(AbstractC5948b.C5949a aVar, ExoPlaybackException exoPlaybackException) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlayerStateChanged(AbstractC5948b.C5949a aVar, boolean z, int i) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPositionDiscontinuity(AbstractC5948b.C5949a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onReadingStarted(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onRenderedFirstFrame(AbstractC5948b.C5949a aVar, Surface surface) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onRepeatModeChanged(AbstractC5948b.C5949a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onSeekProcessed(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onSeekStarted(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onShuffleModeChanged(AbstractC5948b.C5949a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onTimelineChanged(AbstractC5948b.C5949a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onTracksChanged(AbstractC5948b.C5949a aVar, TrackGroupArray trackGroupArray, C6689g gVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onUpstreamDiscarded(AbstractC5948b.C5949a aVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onVideoSizeChanged(AbstractC5948b.C5949a aVar, int i, int i2, int i3, float f) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onViewportSizeChange(AbstractC5948b.C5949a aVar, int i, int i2) {
    }
}
