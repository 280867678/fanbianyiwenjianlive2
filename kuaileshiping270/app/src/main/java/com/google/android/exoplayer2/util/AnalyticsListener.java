package com.google.android.exoplayer2.util;

import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.util.mi */
/* loaded from: classes6.dex */
public final /* synthetic */ class AnalyticsListener {
    public static void $default$onAudioAttributesChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
    }

    public static void $default$onAudioSessionId(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void $default$onAudioUnderrun(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    public static void $default$onBandwidthEstimate(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    public static void $default$onDecoderDisabled(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
    }

    public static void $default$onDecoderEnabled(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
    }

    public static void $default$onDecoderInitialized(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, String str, long j) {
    }

    public static void $default$onDecoderInputFormatChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, Format format) {
    }

    public static void $default$onDownstreamFormatChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaSourceEventListener.MediaLoadData mediaLoadData) {
    }

    public static void $default$onDrmKeysLoaded(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onDrmKeysRemoved(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onDrmKeysRestored(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onDrmSessionAcquired(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onDrmSessionManagerError(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    public static void $default$onDrmSessionReleased(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onDroppedVideoFrames(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, long j) {
    }

    public static void $default$onIsPlayingChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    public static void $default$onLoadCanceled(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData) {
    }

    public static void $default$onLoadCompleted(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData) {
    }

    public static void $default$onLoadError(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData, IOException iOException, boolean z) {
    }

    public static void $default$onLoadStarted(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaSourceEventListener.LoadEventInfo loadEventInfo, MediaSourceEventListener.MediaLoadData mediaLoadData) {
    }

    public static void $default$onLoadingChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    public static void $default$onMediaPeriodCreated(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onMediaPeriodReleased(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onMetadata(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, Metadata metadata) {
    }

    public static void $default$onPlaybackParametersChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
    }

    public static void $default$onPlaybackSuppressionReasonChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void $default$onPlayerError(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, ExoPlaybackException exoPlaybackException) {
    }

    public static void $default$onPlayerStateChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z, int i) {
    }

    public static void $default$onPositionDiscontinuity(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void $default$onReadingStarted(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onRenderedFirstFrame(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, @Nullable AnalyticsListener.EventTime eventTime, Surface surface) {
    }

    public static void $default$onRepeatModeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void $default$onSeekProcessed(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onSeekStarted(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime) {
    }

    public static void $default$onShuffleModeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, boolean z) {
    }

    public static void $default$onSurfaceSizeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, int i2) {
    }

    public static void $default$onTimelineChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i) {
    }

    public static void $default$onTracksChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    public static void $default$onUpstreamDiscarded(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, MediaSourceEventListener.MediaLoadData mediaLoadData) {
    }

    public static void $default$onVideoSizeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
    }

    public static void $default$onVolumeChanged(com.google.android.exoplayer2.analytics.AnalyticsListener analyticsListener, AnalyticsListener.EventTime eventTime, float f) {
    }
}
