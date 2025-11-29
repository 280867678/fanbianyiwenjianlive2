package tencent.p710w4;

import android.util.SparseArray;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import tencent.p525q5.Metadata;
import tencent.p650u6.TrackSelectionArray;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.Format;
import tencent.p679v4.MediaItem;
import tencent.p679v4.MediaMetadata;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.Player;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p774y6.ExoFlags;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderReuseEvaluation;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaLoadData;
import tencent.p804z5.TrackGroupArray;
import tencent.p805z6.VideoSize;

/* renamed from: tencent.w4.g1 */
/* loaded from: classes.dex */
public interface AnalyticsListener {

    /* compiled from: AnalyticsListener.java */
    /* renamed from: tencent.w4.g1$a */
    /* loaded from: classes.dex */
    public static final class C6072a {

        /* renamed from: a */
        public final long f23303a;

        /* renamed from: b */
        public final Timeline f23304b;

        /* renamed from: c */
        public final int f23305c;

        /* renamed from: d */
        public final AbstractC7134d0.C7135a f23306d;

        /* renamed from: e */
        public final long f23307e;

        /* renamed from: f */
        public final Timeline f23308f;

        /* renamed from: g */
        public final int f23309g;

        /* renamed from: h */
        public final AbstractC7134d0.C7135a f23310h;

        /* renamed from: i */
        public final long f23311i;

        /* renamed from: j */
        public final long f23312j;

        public C6072a(long j, Timeline z1Var, int i, AbstractC7134d0.C7135a aVar, long j2, Timeline z1Var2, int i2, AbstractC7134d0.C7135a aVar2, long j3, long j4) {
            this.f23303a = j;
            this.f23304b = z1Var;
            this.f23305c = i;
            this.f23306d = aVar;
            this.f23307e = j2;
            this.f23308f = z1Var2;
            this.f23309g = i2;
            this.f23310h = aVar2;
            this.f23311i = j3;
            this.f23312j = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C6072a.class != obj.getClass()) {
                return false;
            }
            C6072a aVar = (C6072a) obj;
            return this.f23303a == aVar.f23303a && this.f23305c == aVar.f23305c && this.f23307e == aVar.f23307e && this.f23309g == aVar.f23309g && this.f23311i == aVar.f23311i && this.f23312j == aVar.f23312j && AnimatorSetCompat.m2379B(this.f23304b, aVar.f23304b) && AnimatorSetCompat.m2379B(this.f23306d, aVar.f23306d) && AnimatorSetCompat.m2379B(this.f23308f, aVar.f23308f) && AnimatorSetCompat.m2379B(this.f23310h, aVar.f23310h);
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.f23303a), this.f23304b, Integer.valueOf(this.f23305c), this.f23306d, Long.valueOf(this.f23307e), this.f23308f, Integer.valueOf(this.f23309g), this.f23310h, Long.valueOf(this.f23311i), Long.valueOf(this.f23312j)});
        }
    }

    /* compiled from: AnalyticsListener.java */
    /* renamed from: tencent.w4.g1$b */
    /* loaded from: classes.dex */
    public static final class C6073b {
        public C6073b(ExoFlags qVar, SparseArray<C6072a> sparseArray) {
            SparseArray sparseArray2 = new SparseArray(qVar.m596b());
            for (int i = 0; i < qVar.m596b(); i++) {
                C5817h0.m2445k(i, 0, qVar.m596b());
                int keyAt = qVar.f26372a.keyAt(i);
                C6072a aVar = sparseArray.get(keyAt);
                Objects.requireNonNull(aVar);
                sparseArray2.append(keyAt, aVar);
            }
        }
    }

    default void onAudioCodecError(C6072a aVar, Exception exc) {
    }

    @Deprecated
    default void onAudioDecoderInitialized(C6072a aVar, String str, long j) {
    }

    default void onAudioDecoderInitialized(C6072a aVar, String str, long j, long j2) {
    }

    default void onAudioDecoderReleased(C6072a aVar, String str) {
    }

    default void onAudioDisabled(C6072a aVar, DecoderCounters dVar) {
    }

    default void onAudioEnabled(C6072a aVar, DecoderCounters dVar) {
    }

    @Deprecated
    default void onAudioInputFormatChanged(C6072a aVar, Format y0Var) {
    }

    default void onAudioInputFormatChanged(C6072a aVar, Format y0Var, DecoderReuseEvaluation gVar) {
    }

    default void onAudioPositionAdvancing(C6072a aVar, long j) {
    }

    default void onAudioSinkError(C6072a aVar, Exception exc) {
    }

    default void onAudioUnderrun(C6072a aVar, int i, long j, long j2) {
    }

    default void onBandwidthEstimate(C6072a aVar, int i, long j, long j2) {
    }

    @Deprecated
    default void onDecoderDisabled(C6072a aVar, int i, DecoderCounters dVar) {
    }

    @Deprecated
    default void onDecoderEnabled(C6072a aVar, int i, DecoderCounters dVar) {
    }

    @Deprecated
    default void onDecoderInitialized(C6072a aVar, int i, String str, long j) {
    }

    @Deprecated
    default void onDecoderInputFormatChanged(C6072a aVar, int i, Format y0Var) {
    }

    default void onDownstreamFormatChanged(C6072a aVar, MediaLoadData a0Var) {
    }

    default void onDrmKeysLoaded(C6072a aVar) {
    }

    default void onDrmKeysRemoved(C6072a aVar) {
    }

    default void onDrmKeysRestored(C6072a aVar) {
    }

    @Deprecated
    default void onDrmSessionAcquired(C6072a aVar) {
    }

    default void onDrmSessionAcquired(C6072a aVar, int i) {
    }

    default void onDrmSessionManagerError(C6072a aVar, Exception exc) {
    }

    default void onDrmSessionReleased(C6072a aVar) {
    }

    default void onDroppedVideoFrames(C6072a aVar, int i, long j) {
    }

    default void onEvents(Player o1Var, C6073b bVar) {
    }

    default void onIsLoadingChanged(C6072a aVar, boolean z) {
    }

    default void onIsPlayingChanged(C6072a aVar, boolean z) {
    }

    default void onLoadCanceled(C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    default void onLoadCompleted(C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    default void onLoadError(C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var, IOException iOException, boolean z) {
    }

    default void onLoadStarted(C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Deprecated
    default void onLoadingChanged(C6072a aVar, boolean z) {
    }

    default void onMediaItemTransition(C6072a aVar, MediaItem d1Var, int i) {
    }

    default void onMediaMetadataChanged(C6072a aVar, MediaMetadata e1Var) {
    }

    default void onMetadata(C6072a aVar, Metadata aVar2) {
    }

    default void onPlayWhenReadyChanged(C6072a aVar, boolean z, int i) {
    }

    default void onPlaybackParametersChanged(C6072a aVar, PlaybackParameters m1Var) {
    }

    default void onPlaybackStateChanged(C6072a aVar, int i) {
    }

    default void onPlaybackSuppressionReasonChanged(C6072a aVar, int i) {
    }

    default void onPlayerError(C6072a aVar, ExoPlaybackException r0Var) {
    }

    default void onPlayerReleased(C6072a aVar) {
    }

    @Deprecated
    default void onPlayerStateChanged(C6072a aVar, boolean z, int i) {
    }

    @Deprecated
    default void onPositionDiscontinuity(C6072a aVar, int i) {
    }

    default void onPositionDiscontinuity(C6072a aVar, Player.C5754f fVar, Player.C5754f fVar2, int i) {
    }

    default void onRenderedFirstFrame(C6072a aVar, Object obj, long j) {
    }

    default void onRepeatModeChanged(C6072a aVar, int i) {
    }

    @Deprecated
    default void onSeekProcessed(C6072a aVar) {
    }

    @Deprecated
    default void onSeekStarted(C6072a aVar) {
    }

    default void onShuffleModeChanged(C6072a aVar, boolean z) {
    }

    default void onSkipSilenceEnabledChanged(C6072a aVar, boolean z) {
    }

    default void onStaticMetadataChanged(C6072a aVar, List<Metadata> list) {
    }

    default void onSurfaceSizeChanged(C6072a aVar, int i, int i2) {
    }

    default void onTimelineChanged(C6072a aVar, int i) {
    }

    default void onTracksChanged(C6072a aVar, TrackGroupArray r0Var, TrackSelectionArray kVar) {
    }

    default void onUpstreamDiscarded(C6072a aVar, MediaLoadData a0Var) {
    }

    default void onVideoCodecError(C6072a aVar, Exception exc) {
    }

    @Deprecated
    default void onVideoDecoderInitialized(C6072a aVar, String str, long j) {
    }

    default void onVideoDecoderInitialized(C6072a aVar, String str, long j, long j2) {
    }

    default void onVideoDecoderReleased(C6072a aVar, String str) {
    }

    default void onVideoDisabled(C6072a aVar, DecoderCounters dVar) {
    }

    default void onVideoEnabled(C6072a aVar, DecoderCounters dVar) {
    }

    default void onVideoFrameProcessingOffset(C6072a aVar, long j, int i) {
    }

    @Deprecated
    default void onVideoInputFormatChanged(C6072a aVar, Format y0Var) {
    }

    default void onVideoInputFormatChanged(C6072a aVar, Format y0Var, DecoderReuseEvaluation gVar) {
    }

    @Deprecated
    default void onVideoSizeChanged(C6072a aVar, int i, int i2, int i3, float f) {
    }

    default void onVideoSizeChanged(C6072a aVar, VideoSize zVar) {
    }

    default void onVolumeChanged(C6072a aVar, float f) {
    }
}
