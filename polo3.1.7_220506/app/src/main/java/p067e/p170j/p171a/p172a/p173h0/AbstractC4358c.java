package p067e.p170j.p171a.p172a.p173h0;

import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;

/* compiled from: AnalyticsListener.java */
/* renamed from: e.j.a.a.h0.c */
/* loaded from: classes.dex */
public interface AbstractC4358c {

    /* compiled from: AnalyticsListener.java */
    /* renamed from: e.j.a.a.h0.c$a */
    /* loaded from: classes.dex */
    public static final class C4359a {
        public C4359a(long j, Timeline g0Var, int i, @Nullable MediaSource.C4574a aVar, long j2, long j3, long j4) {
        }
    }

    /* renamed from: a */
    void mo15a(C4359a aVar);

    /* renamed from: a */
    void mo14a(C4359a aVar, float f);

    /* renamed from: a */
    void mo13a(C4359a aVar, int i, int i2);

    /* renamed from: b */
    void mo12b(C4359a aVar);

    void onAudioSessionId(C4359a aVar, int i);

    void onAudioUnderrun(C4359a aVar, int i, long j, long j2);

    void onBandwidthEstimate(C4359a aVar, int i, long j, long j2);

    void onDecoderDisabled(C4359a aVar, int i, DecoderCounters dVar);

    void onDecoderEnabled(C4359a aVar, int i, DecoderCounters dVar);

    void onDecoderInitialized(C4359a aVar, int i, String str, long j);

    void onDecoderInputFormatChanged(C4359a aVar, int i, Format format);

    void onDownstreamFormatChanged(C4359a aVar, MediaSourceEventListener.C4486c cVar);

    void onDrmKeysLoaded(C4359a aVar);

    void onDrmKeysRestored(C4359a aVar);

    void onDrmSessionManagerError(C4359a aVar, Exception exc);

    void onDroppedVideoFrames(C4359a aVar, int i, long j);

    void onLoadCanceled(C4359a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar);

    void onLoadCompleted(C4359a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar);

    void onLoadError(C4359a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar, IOException iOException, boolean z);

    void onLoadStarted(C4359a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar);

    void onLoadingChanged(C4359a aVar, boolean z);

    void onMediaPeriodCreated(C4359a aVar);

    void onMediaPeriodReleased(C4359a aVar);

    void onMetadata(C4359a aVar, Metadata metadata);

    void onPlaybackParametersChanged(C4359a aVar, PlaybackParameters uVar);

    void onPlayerError(C4359a aVar, ExoPlaybackException exoPlaybackException);

    void onPlayerStateChanged(C4359a aVar, boolean z, int i);

    void onPositionDiscontinuity(C4359a aVar, int i);

    void onReadingStarted(C4359a aVar);

    void onRenderedFirstFrame(C4359a aVar, @Nullable Surface surface);

    void onRepeatModeChanged(C4359a aVar, int i);

    void onSeekProcessed(C4359a aVar);

    void onSeekStarted(C4359a aVar);

    void onShuffleModeChanged(C4359a aVar, boolean z);

    void onTimelineChanged(C4359a aVar, int i);

    void onTracksChanged(C4359a aVar, TrackGroupArray trackGroupArray, TrackSelectionArray gVar);

    void onUpstreamDiscarded(C4359a aVar, MediaSourceEventListener.C4486c cVar);

    void onVideoSizeChanged(C4359a aVar, int i, int i2, int i3, float f);
}
