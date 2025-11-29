package com.google.android.exoplayer2.transformer;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RenderersFactory;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.transformer.FrameworkMuxer;
import com.google.android.exoplayer2.transformer.Muxer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes.dex */
public final class Transformer {

    /* renamed from: a */
    public final Looper f18630a;

    /* renamed from: b */
    public Listener f18631b;
    @Nullable

    /* renamed from: c */
    public MuxerWrapper f18632c;
    @Nullable

    /* renamed from: d */
    public SimpleExoPlayer f18633d;

    /* renamed from: e */
    public int f18634e;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public Muxer.Factory f18635a = new FrameworkMuxer.Factory();

        /* renamed from: b */
        public String f18636b = "video/mp4";

        /* renamed from: c */
        public Listener f18637c = new Listener(this) { // from class: com.google.android.exoplayer2.transformer.Transformer.Builder.1
            @Override // com.google.android.exoplayer2.transformer.Transformer.Listener
            /* renamed from: a */
            public /* synthetic */ void mo26444a(MediaItem mediaItem) {
                p013c.p017b.p018a.p019a.p052m.Transformer.m35935a(this, mediaItem);
            }

            @Override // com.google.android.exoplayer2.transformer.Transformer.Listener
            /* renamed from: a */
            public /* synthetic */ void mo26443a(MediaItem mediaItem, Exception exc) {
                p013c.p017b.p018a.p019a.p052m.Transformer.m35934a(this, mediaItem, exc);
            }
        };

        /* renamed from: d */
        public Looper f18638d = Util.m25277d();

        /* renamed from: e */
        public Clock f18639e = Clock.f19436a;
    }

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo26444a(MediaItem mediaItem);

        /* renamed from: a */
        void mo26443a(MediaItem mediaItem, Exception exc);
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ProgressState {
    }

    /* loaded from: classes.dex */
    private final class TransformerAnalyticsListener implements AnalyticsListener {

        /* renamed from: a */
        public final MediaItem f18640a;

        /* renamed from: b */
        public final MuxerWrapper f18641b;
        public final /* synthetic */ Transformer this$0;

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo105a(Player player, AnalyticsListener.Events events) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36050a(this, player, events);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo104a(AnalyticsListener.EventTime eventTime) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35983h(this, eventTime);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo103a(AnalyticsListener.EventTime eventTime, float f) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36048a((AnalyticsListener) this, eventTime, f);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo102a(AnalyticsListener.EventTime eventTime, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36047a((AnalyticsListener) this, eventTime, i);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo101a(AnalyticsListener.EventTime eventTime, int i, int i2) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36046a((AnalyticsListener) this, eventTime, i, i2);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo100a(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36045a(this, eventTime, i, i2, i3, f);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo99a(AnalyticsListener.EventTime eventTime, int i, Format format) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36042a(this, eventTime, i, format);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo98a(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36012b(this, eventTime, i, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo97a(AnalyticsListener.EventTime eventTime, int i, String str, long j) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36040a(this, eventTime, i, str, j);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo96a(AnalyticsListener.EventTime eventTime, long j) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36039a(this, eventTime, j);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo95a(AnalyticsListener.EventTime eventTime, long j, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36038a(this, eventTime, j, i);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo94a(AnalyticsListener.EventTime eventTime, Format format) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36011b(this, eventTime, format);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo93a(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36010b(this, eventTime, format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo92a(AnalyticsListener.EventTime eventTime, @Nullable MediaItem mediaItem, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36034a((AnalyticsListener) this, eventTime, mediaItem, i);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo91a(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36033a(this, eventTime, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo90a(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36031a(this, eventTime, positionInfo, positionInfo2, i);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo89a(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36009b(this, eventTime, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo88a(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35997c(this, eventTime, loadEventInfo, mediaLoadData);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo87a(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36027a(this, eventTime, loadEventInfo, mediaLoadData, iOException, z);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo86a(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36026a(this, eventTime, mediaLoadData);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo85a(AnalyticsListener.EventTime eventTime, Exception exc) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36006b(this, eventTime, exc);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo84a(AnalyticsListener.EventTime eventTime, String str) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36005b(this, eventTime, str);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo83a(AnalyticsListener.EventTime eventTime, String str, long j) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36020a((AnalyticsListener) this, eventTime, str, j);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo82a(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36003b(this, eventTime, str, j, j2);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: a */
        public /* synthetic */ void mo81a(AnalyticsListener.EventTime eventTime, List<Metadata> list) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36018a(this, eventTime, list);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo80a(AnalyticsListener.EventTime eventTime, boolean z) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35995c(this, eventTime, z);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo79a(AnalyticsListener.EventTime eventTime, boolean z, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36001b(this, eventTime, z, i);
        }

        /* renamed from: a */
        public final void m26442a(@Nullable Exception e) {
            try {
                this.this$0.m26447a(false);
            } catch (IllegalStateException e2) {
                e = e2;
                if (e == null) {
                }
            }
            if (e == null) {
                this.this$0.f18631b.mo26444a(this.f18640a);
            } else {
                this.this$0.f18631b.mo26443a(this.f18640a, e);
            }
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo78b(AnalyticsListener.EventTime eventTime) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35994d(this, eventTime);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo77b(AnalyticsListener.EventTime eventTime, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35999c(this, eventTime, i);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo76b(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36041a(this, eventTime, i, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo75b(AnalyticsListener.EventTime eventTime, Format format) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36036a(this, eventTime, format);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo74b(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36035a(this, eventTime, format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo73b(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35998c(this, eventTime, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo72b(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36028a(this, eventTime, loadEventInfo, mediaLoadData);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo71b(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36007b(this, eventTime, mediaLoadData);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo70b(AnalyticsListener.EventTime eventTime, Exception exc) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35991d(this, eventTime, exc);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo69b(AnalyticsListener.EventTime eventTime, String str) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36021a(this, eventTime, str);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo68b(AnalyticsListener.EventTime eventTime, String str, long j) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36004b(this, eventTime, str, j);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo67b(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36019a(this, eventTime, str, j, j2);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: b */
        public /* synthetic */ void mo66b(AnalyticsListener.EventTime eventTime, boolean z) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35987e(this, eventTime, z);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: c */
        public /* synthetic */ void mo65c(AnalyticsListener.EventTime eventTime) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35984g(this, eventTime);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: c */
        public void mo64c(AnalyticsListener.EventTime eventTime, int i) {
            if (i == 4) {
                m26442a((Exception) null);
            }
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: c */
        public /* synthetic */ void mo63c(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35992d(this, eventTime, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: c */
        public /* synthetic */ void mo62c(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36008b(this, eventTime, loadEventInfo, mediaLoadData);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: c */
        public /* synthetic */ void mo61c(AnalyticsListener.EventTime eventTime, Exception exc) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36023a(this, eventTime, exc);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: c */
        public /* synthetic */ void mo60c(AnalyticsListener.EventTime eventTime, boolean z) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36002b(this, eventTime, z);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: d */
        public /* synthetic */ void mo59d(AnalyticsListener.EventTime eventTime) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35989e(this, eventTime);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        @Deprecated
        /* renamed from: d */
        public /* synthetic */ void mo58d(AnalyticsListener.EventTime eventTime, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35993d(this, eventTime, i);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        /* renamed from: e */
        public /* synthetic */ void mo57e(AnalyticsListener.EventTime eventTime) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35986f(this, eventTime);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onAudioDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36030a(this, eventTime, decoderCounters);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onAudioUnderrun(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36043a(this, eventTime, i, j, j2);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36013b(this, eventTime, i, j, j2);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onDrmKeysLoaded(AnalyticsListener.EventTime eventTime) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36049a(this, eventTime);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onDrmKeysRemoved(AnalyticsListener.EventTime eventTime) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36015b(this, eventTime);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onDrmKeysRestored(AnalyticsListener.EventTime eventTime) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36000c(this, eventTime);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onDrmSessionManagerError(AnalyticsListener.EventTime eventTime, Exception exc) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35996c(this, eventTime, exc);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int i, long j) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36044a(this, eventTime, i, j);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onIsLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36017a(this, eventTime, z);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onMetadata(AnalyticsListener.EventTime eventTime, Metadata metadata) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36029a(this, eventTime, metadata);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onPlayWhenReadyChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36016a(this, eventTime, z, i);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onPlaybackParametersChanged(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36032a(this, eventTime, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public void onPlayerError(AnalyticsListener.EventTime eventTime, ExoPlaybackException exoPlaybackException) {
            m26442a(exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, Object obj, long j) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36022a(this, eventTime, obj, j);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onRepeatModeChanged(AnalyticsListener.EventTime eventTime, int i) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35988e(this, eventTime, i);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onShuffleModeChanged(AnalyticsListener.EventTime eventTime, boolean z) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35990d(this, eventTime, z);
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public void onTimelineChanged(AnalyticsListener.EventTime eventTime, int i) {
            if (this.this$0.f18634e == 0) {
                Timeline.Window window = new Timeline.Window();
                eventTime.f14382b.m30086a(0, window);
                if (!window.f14353p) {
                    long j = window.f14355r;
                    this.this$0.f18634e = (j <= 0 || j == -9223372036854775807L) ? 2 : 1;
                    SimpleExoPlayer simpleExoPlayer = this.this$0.f18633d;
                    Assertions.m25717a(simpleExoPlayer);
                    simpleExoPlayer.m30790F();
                }
            }
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public void onTracksChanged(AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            if (this.f18641b.m26472a() == 0) {
                m26442a(new IllegalStateException("The output does not contain any tracks. Check that at least one of the input sample formats is supported."));
            }
        }

        @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
        public /* synthetic */ void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
            p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36024a(this, eventTime, videoSize);
        }
    }

    /* loaded from: classes.dex */
    private static final class TransformerRenderersFactory implements RenderersFactory {

        /* renamed from: a */
        public final MuxerWrapper f18642a;

        /* renamed from: b */
        public final TransformerMediaClock f18643b;

        /* renamed from: c */
        public final Transformation f18644c;

        @Override // com.google.android.exoplayer2.RenderersFactory
        /* renamed from: a */
        public Renderer[] mo26441a(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput) {
            Transformation transformation = this.f18644c;
            Renderer[] rendererArr = new Renderer[(transformation.f18627a || transformation.f18628b) ? 1 : 2];
            char c = 0;
            Transformation transformation2 = this.f18644c;
            if (!transformation2.f18627a) {
                rendererArr[0] = new TransformerAudioRenderer(this.f18642a, this.f18643b, transformation2);
                c = 1;
            }
            Transformation transformation3 = this.f18644c;
            if (!transformation3.f18628b) {
                rendererArr[c] = new TransformerVideoRenderer(this.f18642a, this.f18643b, transformation3);
            }
            return rendererArr;
        }
    }

    /* renamed from: a */
    public final void m26447a(boolean z) {
        m26451a();
        SimpleExoPlayer simpleExoPlayer = this.f18633d;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30231P();
            this.f18633d = null;
        }
        MuxerWrapper muxerWrapper = this.f18632c;
        if (muxerWrapper != null) {
            muxerWrapper.m26467a(z);
            this.f18632c = null;
        }
        this.f18634e = 4;
    }

    /* renamed from: a */
    public final void m26451a() {
        if (Looper.myLooper() != this.f18630a) {
            throw new IllegalStateException("Transformer is accessed on the wrong thread.");
        }
    }
}
