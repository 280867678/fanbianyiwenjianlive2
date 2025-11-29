package e.j.a.a.h0;

import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.g0;
import e.j.a.a.j0.d;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.z;
import e.j.a.a.t0.g;
import e.j.a.a.u;
import java.io.IOException;

/* compiled from: AnalyticsListener.java */
/* loaded from: classes.dex */
public interface c {

    /* compiled from: AnalyticsListener.java */
    /* loaded from: classes.dex */
    public static final class a {
        public a(long j, g0 g0Var, int i2, @Nullable z.a aVar, long j2, long j3, long j4) {
        }
    }

    void a(a aVar);

    void a(a aVar, float f2);

    void a(a aVar, int i2, int i3);

    void b(a aVar);

    void onAudioSessionId(a aVar, int i2);

    void onAudioUnderrun(a aVar, int i2, long j, long j2);

    void onBandwidthEstimate(a aVar, int i2, long j, long j2);

    void onDecoderDisabled(a aVar, int i2, d dVar);

    void onDecoderEnabled(a aVar, int i2, d dVar);

    void onDecoderInitialized(a aVar, int i2, String str, long j);

    void onDecoderInputFormatChanged(a aVar, int i2, Format format);

    void onDownstreamFormatChanged(a aVar, a0.c cVar);

    void onDrmKeysLoaded(a aVar);

    void onDrmKeysRestored(a aVar);

    void onDrmSessionManagerError(a aVar, Exception exc);

    void onDroppedVideoFrames(a aVar, int i2, long j);

    void onLoadCanceled(a aVar, a0.b bVar, a0.c cVar);

    void onLoadCompleted(a aVar, a0.b bVar, a0.c cVar);

    void onLoadError(a aVar, a0.b bVar, a0.c cVar, IOException iOException, boolean z);

    void onLoadStarted(a aVar, a0.b bVar, a0.c cVar);

    void onLoadingChanged(a aVar, boolean z);

    void onMediaPeriodCreated(a aVar);

    void onMediaPeriodReleased(a aVar);

    void onMetadata(a aVar, Metadata metadata);

    void onPlaybackParametersChanged(a aVar, u uVar);

    void onPlayerError(a aVar, ExoPlaybackException exoPlaybackException);

    void onPlayerStateChanged(a aVar, boolean z, int i2);

    void onPositionDiscontinuity(a aVar, int i2);

    void onReadingStarted(a aVar);

    void onRenderedFirstFrame(a aVar, @Nullable Surface surface);

    void onRepeatModeChanged(a aVar, int i2);

    void onSeekProcessed(a aVar);

    void onSeekStarted(a aVar);

    void onShuffleModeChanged(a aVar, boolean z);

    void onTimelineChanged(a aVar, int i2);

    void onTracksChanged(a aVar, TrackGroupArray trackGroupArray, g gVar);

    void onUpstreamDiscarded(a aVar, a0.c cVar);

    void onVideoSizeChanged(a aVar, int i2, int i3, int i4, float f2);
}
