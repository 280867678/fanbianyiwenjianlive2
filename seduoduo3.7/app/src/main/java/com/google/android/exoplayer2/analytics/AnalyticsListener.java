package com.google.android.exoplayer2.analytics;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ExoFlags;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Objects;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes.dex */
public interface AnalyticsListener {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface EventFlags {
    }

    /* loaded from: classes.dex */
    public static final class EventTime {

        /* renamed from: a */
        public final long f14381a;

        /* renamed from: b */
        public final Timeline f14382b;

        /* renamed from: c */
        public final int f14383c;
        @Nullable

        /* renamed from: d */
        public final MediaSource.MediaPeriodId f14384d;

        /* renamed from: e */
        public final long f14385e;

        /* renamed from: f */
        public final Timeline f14386f;

        /* renamed from: g */
        public final int f14387g;
        @Nullable

        /* renamed from: h */
        public final MediaSource.MediaPeriodId f14388h;

        /* renamed from: i */
        public final long f14389i;

        /* renamed from: j */
        public final long f14390j;

        public EventTime(long j, Timeline timeline, int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, long j2, Timeline timeline2, int i2, @Nullable MediaSource.MediaPeriodId mediaPeriodId2, long j3, long j4) {
            this.f14381a = j;
            this.f14382b = timeline;
            this.f14383c = i;
            this.f14384d = mediaPeriodId;
            this.f14385e = j2;
            this.f14386f = timeline2;
            this.f14387g = i2;
            this.f14388h = mediaPeriodId2;
            this.f14389i = j3;
            this.f14390j = j4;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || EventTime.class != obj.getClass()) {
                return false;
            }
            EventTime eventTime = (EventTime) obj;
            return this.f14381a == eventTime.f14381a && this.f14383c == eventTime.f14383c && this.f14385e == eventTime.f14385e && this.f14387g == eventTime.f14387g && this.f14389i == eventTime.f14389i && this.f14390j == eventTime.f14390j && Objects.m19052a(this.f14382b, eventTime.f14382b) && Objects.m19052a(this.f14384d, eventTime.f14384d) && Objects.m19052a(this.f14386f, eventTime.f14386f) && Objects.m19052a(this.f14388h, eventTime.f14388h);
        }

        public int hashCode() {
            return Objects.m19051a(Long.valueOf(this.f14381a), this.f14382b, Integer.valueOf(this.f14383c), this.f14384d, Long.valueOf(this.f14385e), this.f14386f, Integer.valueOf(this.f14387g), this.f14388h, Long.valueOf(this.f14389i), Long.valueOf(this.f14390j));
        }
    }

    /* loaded from: classes.dex */
    public static final class Events {

        /* renamed from: a */
        public final ExoFlags f14391a;

        /* renamed from: b */
        public final SparseArray<EventTime> f14392b;

        public Events(ExoFlags exoFlags, SparseArray<EventTime> sparseArray) {
            this.f14391a = exoFlags;
            SparseArray<EventTime> sparseArray2 = new SparseArray<>(exoFlags.m25642a());
            for (int i = 0; i < exoFlags.m25642a(); i++) {
                int b = exoFlags.m25639b(i);
                EventTime eventTime = sparseArray.get(b);
                Assertions.m25717a(eventTime);
                sparseArray2.append(b, eventTime);
            }
            this.f14392b = sparseArray2;
        }

        /* renamed from: a */
        public boolean m29966a(int i) {
            return this.f14391a.m25641a(i);
        }

        /* renamed from: b */
        public int m29965b(int i) {
            return this.f14391a.m25639b(i);
        }

        /* renamed from: c */
        public EventTime m29964c(int i) {
            EventTime eventTime = this.f14392b.get(i);
            Assertions.m25717a(eventTime);
            return eventTime;
        }

        /* renamed from: a */
        public int m29967a() {
            return this.f14391a.m25642a();
        }
    }

    /* renamed from: a */
    void mo105a(Player player, Events events);

    @Deprecated
    /* renamed from: a */
    void mo104a(EventTime eventTime);

    /* renamed from: a */
    void mo103a(EventTime eventTime, float f);

    /* renamed from: a */
    void mo102a(EventTime eventTime, int i);

    /* renamed from: a */
    void mo101a(EventTime eventTime, int i, int i2);

    @Deprecated
    /* renamed from: a */
    void mo100a(EventTime eventTime, int i, int i2, int i3, float f);

    @Deprecated
    /* renamed from: a */
    void mo99a(EventTime eventTime, int i, Format format);

    @Deprecated
    /* renamed from: a */
    void mo98a(EventTime eventTime, int i, DecoderCounters decoderCounters);

    @Deprecated
    /* renamed from: a */
    void mo97a(EventTime eventTime, int i, String str, long j);

    /* renamed from: a */
    void mo96a(EventTime eventTime, long j);

    /* renamed from: a */
    void mo95a(EventTime eventTime, long j, int i);

    @Deprecated
    /* renamed from: a */
    void mo94a(EventTime eventTime, Format format);

    /* renamed from: a */
    void mo93a(EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation);

    /* renamed from: a */
    void mo92a(EventTime eventTime, @Nullable MediaItem mediaItem, int i);

    /* renamed from: a */
    void mo91a(EventTime eventTime, MediaMetadata mediaMetadata);

    /* renamed from: a */
    void mo90a(EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i);

    /* renamed from: a */
    void mo89a(EventTime eventTime, DecoderCounters decoderCounters);

    /* renamed from: a */
    void mo88a(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* renamed from: a */
    void mo87a(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z);

    /* renamed from: a */
    void mo86a(EventTime eventTime, MediaLoadData mediaLoadData);

    /* renamed from: a */
    void mo85a(EventTime eventTime, Exception exc);

    /* renamed from: a */
    void mo84a(EventTime eventTime, String str);

    @Deprecated
    /* renamed from: a */
    void mo83a(EventTime eventTime, String str, long j);

    /* renamed from: a */
    void mo82a(EventTime eventTime, String str, long j, long j2);

    /* renamed from: a */
    void mo81a(EventTime eventTime, List<Metadata> list);

    @Deprecated
    /* renamed from: a */
    void mo80a(EventTime eventTime, boolean z);

    @Deprecated
    /* renamed from: a */
    void mo79a(EventTime eventTime, boolean z, int i);

    @Deprecated
    /* renamed from: b */
    void mo78b(EventTime eventTime);

    /* renamed from: b */
    void mo77b(EventTime eventTime, int i);

    @Deprecated
    /* renamed from: b */
    void mo76b(EventTime eventTime, int i, DecoderCounters decoderCounters);

    @Deprecated
    /* renamed from: b */
    void mo75b(EventTime eventTime, Format format);

    /* renamed from: b */
    void mo74b(EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation);

    /* renamed from: b */
    void mo73b(EventTime eventTime, DecoderCounters decoderCounters);

    /* renamed from: b */
    void mo72b(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* renamed from: b */
    void mo71b(EventTime eventTime, MediaLoadData mediaLoadData);

    /* renamed from: b */
    void mo70b(EventTime eventTime, Exception exc);

    /* renamed from: b */
    void mo69b(EventTime eventTime, String str);

    @Deprecated
    /* renamed from: b */
    void mo68b(EventTime eventTime, String str, long j);

    /* renamed from: b */
    void mo67b(EventTime eventTime, String str, long j, long j2);

    /* renamed from: b */
    void mo66b(EventTime eventTime, boolean z);

    @Deprecated
    /* renamed from: c */
    void mo65c(EventTime eventTime);

    /* renamed from: c */
    void mo64c(EventTime eventTime, int i);

    /* renamed from: c */
    void mo63c(EventTime eventTime, DecoderCounters decoderCounters);

    /* renamed from: c */
    void mo62c(EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData);

    /* renamed from: c */
    void mo61c(EventTime eventTime, Exception exc);

    /* renamed from: c */
    void mo60c(EventTime eventTime, boolean z);

    /* renamed from: d */
    void mo59d(EventTime eventTime);

    @Deprecated
    /* renamed from: d */
    void mo58d(EventTime eventTime, int i);

    /* renamed from: e */
    void mo57e(EventTime eventTime);

    void onAudioDisabled(EventTime eventTime, DecoderCounters decoderCounters);

    void onAudioUnderrun(EventTime eventTime, int i, long j, long j2);

    void onBandwidthEstimate(EventTime eventTime, int i, long j, long j2);

    void onDrmKeysLoaded(EventTime eventTime);

    void onDrmKeysRemoved(EventTime eventTime);

    void onDrmKeysRestored(EventTime eventTime);

    void onDrmSessionManagerError(EventTime eventTime, Exception exc);

    void onDroppedVideoFrames(EventTime eventTime, int i, long j);

    void onIsLoadingChanged(EventTime eventTime, boolean z);

    void onMetadata(EventTime eventTime, Metadata metadata);

    void onPlayWhenReadyChanged(EventTime eventTime, boolean z, int i);

    void onPlaybackParametersChanged(EventTime eventTime, PlaybackParameters playbackParameters);

    void onPlayerError(EventTime eventTime, ExoPlaybackException exoPlaybackException);

    void onRenderedFirstFrame(EventTime eventTime, Object obj, long j);

    void onRepeatModeChanged(EventTime eventTime, int i);

    void onShuffleModeChanged(EventTime eventTime, boolean z);

    void onTimelineChanged(EventTime eventTime, int i);

    void onTracksChanged(EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray);

    void onVideoSizeChanged(EventTime eventTime, VideoSize videoSize);
}
