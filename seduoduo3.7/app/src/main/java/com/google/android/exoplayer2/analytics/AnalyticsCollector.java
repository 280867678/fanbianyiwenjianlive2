package com.google.android.exoplayer2.analytics;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.device.DeviceInfo;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaPeriodId;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.ExoFlags;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.p380ut.device.AidConstants;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import p013c.p017b.p018a.p019a.C0777V;
import p013c.p017b.p018a.p019a.p020a.C0836z;
import p013c.p017b.p018a.p019a.p057q.VideoListener;

/* loaded from: classes.dex */
public class AnalyticsCollector implements Player.Listener, AudioRendererEventListener, VideoRendererEventListener, MediaSourceEventListener, BandwidthMeter.EventListener, DrmSessionEventListener {

    /* renamed from: a */
    public final Clock f14367a;

    /* renamed from: b */
    public final Timeline.Period f14368b = new Timeline.Period();

    /* renamed from: c */
    public final Timeline.Window f14369c = new Timeline.Window();

    /* renamed from: d */
    public final MediaPeriodQueueTracker f14370d = new MediaPeriodQueueTracker(this.f14368b);

    /* renamed from: e */
    public final SparseArray<AnalyticsListener.EventTime> f14371e = new SparseArray<>();

    /* renamed from: f */
    public ListenerSet<AnalyticsListener> f14372f;

    /* renamed from: g */
    public Player f14373g;

    /* renamed from: h */
    public boolean f14374h;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MediaPeriodQueueTracker {

        /* renamed from: a */
        public final Timeline.Period f14375a;

        /* renamed from: b */
        public ImmutableList<MediaSource.MediaPeriodId> f14376b = ImmutableList.m18412o();

        /* renamed from: c */
        public ImmutableMap<MediaSource.MediaPeriodId, Timeline> f14377c = ImmutableMap.m18396j();
        @Nullable

        /* renamed from: d */
        public MediaSource.MediaPeriodId f14378d;

        /* renamed from: e */
        public MediaSource.MediaPeriodId f14379e;

        /* renamed from: f */
        public MediaSource.MediaPeriodId f14380f;

        public MediaPeriodQueueTracker(Timeline.Period period) {
            this.f14375a = period;
        }

        @Nullable
        /* renamed from: b */
        public MediaSource.MediaPeriodId m29971b() {
            if (this.f14376b.isEmpty()) {
                return null;
            }
            return (MediaSource.MediaPeriodId) Iterables.m18298b(this.f14376b);
        }

        @Nullable
        /* renamed from: c */
        public MediaSource.MediaPeriodId m29969c() {
            return this.f14379e;
        }

        @Nullable
        /* renamed from: d */
        public MediaSource.MediaPeriodId m29968d() {
            return this.f14380f;
        }

        @Nullable
        /* renamed from: a */
        public MediaSource.MediaPeriodId m29980a() {
            return this.f14378d;
        }

        /* renamed from: b */
        public void m29970b(Player player) {
            this.f14378d = m29978a(player, this.f14376b, this.f14379e, this.f14375a);
            m29977a(player.mo30147m());
        }

        @Nullable
        /* renamed from: a */
        public Timeline m29975a(MediaSource.MediaPeriodId mediaPeriodId) {
            return this.f14377c.get(mediaPeriodId);
        }

        /* renamed from: a */
        public void m29979a(Player player) {
            this.f14378d = m29978a(player, this.f14376b, this.f14379e, this.f14375a);
        }

        /* renamed from: a */
        public void m29972a(List<MediaSource.MediaPeriodId> list, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Player player) {
            this.f14376b = ImmutableList.m18421a((Collection) list);
            if (!list.isEmpty()) {
                this.f14379e = list.get(0);
                Assertions.m25717a(mediaPeriodId);
                this.f14380f = mediaPeriodId;
            }
            if (this.f14378d == null) {
                this.f14378d = m29978a(player, this.f14376b, this.f14379e, this.f14375a);
            }
            m29977a(player.mo30147m());
        }

        /* renamed from: a */
        public final void m29977a(Timeline timeline) {
            ImmutableMap.Builder<MediaSource.MediaPeriodId, Timeline> b = ImmutableMap.m18398b();
            if (this.f14376b.isEmpty()) {
                m29973a(b, this.f14379e, timeline);
                if (!Objects.m19052a(this.f14380f, this.f14379e)) {
                    m29973a(b, this.f14380f, timeline);
                }
                if (!Objects.m19052a(this.f14378d, this.f14379e) && !Objects.m19052a(this.f14378d, this.f14380f)) {
                    m29973a(b, this.f14378d, timeline);
                }
            } else {
                for (int i = 0; i < this.f14376b.size(); i++) {
                    m29973a(b, this.f14376b.get(i), timeline);
                }
                if (!this.f14376b.contains(this.f14378d)) {
                    m29973a(b, this.f14378d, timeline);
                }
            }
            this.f14377c = b.mo18338a();
        }

        /* renamed from: a */
        public final void m29973a(ImmutableMap.Builder<MediaSource.MediaPeriodId, Timeline> builder, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            if (mediaPeriodId != null) {
                if (timeline.mo27794a(mediaPeriodId.f16640a) != -1) {
                    builder.mo18335a(mediaPeriodId, timeline);
                    return;
                }
                Timeline timeline2 = this.f14377c.get(mediaPeriodId);
                if (timeline2 != null) {
                    builder.mo18335a(mediaPeriodId, timeline2);
                }
            }
        }

        @Nullable
        /* renamed from: a */
        public static MediaSource.MediaPeriodId m29978a(Player player, ImmutableList<MediaSource.MediaPeriodId> immutableList, @Nullable MediaSource.MediaPeriodId mediaPeriodId, Timeline.Period period) {
            Timeline m = player.mo30147m();
            int r = player.mo30138r();
            Object a = m.m30081c() ? null : m.mo27797a(r);
            int a2 = (player.mo30189b() || m.m30081c()) ? -1 : m.m30088a(r, period).m30077a(C2980C.m30775a(player.getCurrentPosition()) - period.m30064f());
            for (int i = 0; i < immutableList.size(); i++) {
                MediaSource.MediaPeriodId mediaPeriodId2 = immutableList.get(i);
                if (m29974a(mediaPeriodId2, a, player.mo30189b(), player.mo30153j(), player.mo30137s(), a2)) {
                    return mediaPeriodId2;
                }
            }
            if (immutableList.isEmpty() && mediaPeriodId != null) {
                if (m29974a(mediaPeriodId, a, player.mo30189b(), player.mo30153j(), player.mo30137s(), a2)) {
                    return mediaPeriodId;
                }
            }
            return null;
        }

        /* renamed from: a */
        public static boolean m29974a(MediaSource.MediaPeriodId mediaPeriodId, @Nullable Object obj, boolean z, int i, int i2, int i3) {
            if (!mediaPeriodId.f16640a.equals(obj)) {
                return false;
            }
            return (z && mediaPeriodId.f16641b == i && mediaPeriodId.f16642c == i2) || (!z && mediaPeriodId.f16641b == -1 && mediaPeriodId.f16644e == i3);
        }
    }

    public AnalyticsCollector(Clock clock) {
        Assertions.m25717a(clock);
        this.f14367a = clock;
        this.f14372f = new ListenerSet<>(Util.m25277d(), clock, C0836z.f6694a);
    }

    /* renamed from: a */
    public static /* synthetic */ void m30017a(AnalyticsListener analyticsListener, ExoFlags exoFlags) {
    }

    /* renamed from: b */
    public static /* synthetic */ void m30010b(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters, AnalyticsListener analyticsListener) {
        analyticsListener.mo89a(eventTime, decoderCounters);
        analyticsListener.mo98a(eventTime, 1, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo18a(int i, int i2, int i3, float f) {
        VideoListener.m35926a(this, i, i2, i3, f);
    }

    @Override // com.google.android.exoplayer2.device.DeviceListener
    /* renamed from: a */
    public /* synthetic */ void mo17a(int i, boolean z) {
        C0777V.m36077a(this, i, z);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo50a(Format format) {
        p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35923a(this, format);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo14a(Player.Commands commands) {
        C0777V.m36072a(this, commands);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo13a(Player player, Player.Events events) {
        C0777V.m36070a(this, player, events);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
        p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
    }

    @CallSuper
    /* renamed from: a */
    public void m30018a(AnalyticsListener analyticsListener) {
        Assertions.m25717a(analyticsListener);
        this.f14372f.m25611a((ListenerSet<AnalyticsListener>) analyticsListener);
    }

    @Override // com.google.android.exoplayer2.device.DeviceListener
    /* renamed from: a */
    public /* synthetic */ void mo10a(DeviceInfo deviceInfo) {
        C0777V.m36068a(this, deviceInfo);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo8a(boolean z) {
        p013c.p017b.p018a.p019a.Player.m36084c(this, z);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    /* renamed from: b */
    public /* synthetic */ void mo6b() {
        C0777V.m36081a(this);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo5b(int i) {
        p013c.p017b.p018a.p019a.Player.m36085c(this, i);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo28248b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        p013c.p017b.p018a.p019a.p023d.DrmSessionEventListener.m35968a(this, i, mediaPeriodId);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo45b(Format format) {
        p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35980a(this, format);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: c */
    public final void mo41c(final Exception exc) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1037, new ListenerSet.Event() { // from class: c.b.a.a.a.da
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo61c(AnalyticsListener.EventTime.this, exc);
            }
        });
    }

    @CallSuper
    /* renamed from: h */
    public void m29981h() {
        final AnalyticsListener.EventTime c = m30002c();
        this.f14371e.put(1036, c);
        this.f14372f.m25614a(1036, new ListenerSet.Event() { // from class: c.b.a.a.a.F
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo57e(AnalyticsListener.EventTime.this);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioDecoderInitialized(final String str, final long j, final long j2) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1009, new ListenerSet.Event() { // from class: c.b.a.a.a.k
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30023a(AnalyticsListener.EventTime.this, str, j2, j, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioDisabled(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime e = m29989e();
        m30041a(e, 1014, new ListenerSet.Event() { // from class: c.b.a.a.a.d
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30032a(AnalyticsListener.EventTime.this, decoderCounters, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioEnabled(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1008, new ListenerSet.Event() { // from class: c.b.a.a.a.Z
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30010b(AnalyticsListener.EventTime.this, decoderCounters, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onAudioInputFormatChanged(final Format format, @Nullable final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1010, new ListenerSet.Event() { // from class: c.b.a.a.a.C
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30037a(AnalyticsListener.EventTime.this, format, decoderReuseEvaluation, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    public /* synthetic */ void onCues(List<Cue> list) {
        C0777V.m36064a(this, list);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onDroppedFrames(final int i, final long j) {
        final AnalyticsListener.EventTime e = m29989e();
        m30041a(e, 1023, new ListenerSet.Event() { // from class: c.b.a.a.a.x
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onDroppedVideoFrames(AnalyticsListener.EventTime.this, i, j);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onIsLoadingChanged(final boolean z) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 4, new ListenerSet.Event() { // from class: c.b.a.a.a.S
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30019a(AnalyticsListener.EventTime.this, z, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    public final void onMetadata(final Metadata metadata) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 1007, new ListenerSet.Event() { // from class: c.b.a.a.a.ea
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onMetadata(AnalyticsListener.EventTime.this, metadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 6, new ListenerSet.Event() { // from class: c.b.a.a.a.s
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onPlayWhenReadyChanged(AnalyticsListener.EventTime.this, z, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlaybackParametersChanged(final PlaybackParameters playbackParameters) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 13, new ListenerSet.Event() { // from class: c.b.a.a.a.W
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onPlaybackParametersChanged(AnalyticsListener.EventTime.this, playbackParameters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlaybackStateChanged(final int i) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 5, new ListenerSet.Event() { // from class: c.b.a.a.a.Q
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo64c(AnalyticsListener.EventTime.this, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlayerError(final ExoPlaybackException exoPlaybackException) {
        final AnalyticsListener.EventTime eventTime;
        MediaPeriodId mediaPeriodId = exoPlaybackException.f13805h;
        if (mediaPeriodId != null) {
            eventTime = m30016a(new MediaSource.MediaPeriodId(mediaPeriodId));
        } else {
            eventTime = m30002c();
        }
        m30041a(eventTime, 11, new ListenerSet.Event() { // from class: c.b.a.a.a.y
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onPlayerError(AnalyticsListener.EventTime.this, exoPlaybackException);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPositionDiscontinuity(final Player.PositionInfo positionInfo, final Player.PositionInfo positionInfo2, final int i) {
        if (i == 1) {
            this.f14374h = false;
        }
        MediaPeriodQueueTracker mediaPeriodQueueTracker = this.f14370d;
        Player player = this.f14373g;
        Assertions.m25717a(player);
        mediaPeriodQueueTracker.m29979a(player);
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 12, new ListenerSet.Event() { // from class: c.b.a.a.a.aa
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30043a(AnalyticsListener.EventTime.this, i, positionInfo, positionInfo2, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onRenderedFirstFrame(final Object obj, final long j) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1027, new ListenerSet.Event() { // from class: c.b.a.a.a.a
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj2) {
                ((AnalyticsListener) obj2).onRenderedFirstFrame(AnalyticsListener.EventTime.this, obj, j);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onRepeatModeChanged(final int i) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 9, new ListenerSet.Event() { // from class: c.b.a.a.a.Y
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onRepeatModeChanged(AnalyticsListener.EventTime.this, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 10, new ListenerSet.Event() { // from class: c.b.a.a.a.m
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onShuffleModeChanged(AnalyticsListener.EventTime.this, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener, com.google.android.exoplayer2.audio.AudioRendererEventListener
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1017, new ListenerSet.Event() { // from class: c.b.a.a.a.n
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo66b(AnalyticsListener.EventTime.this, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onTracksChanged(final TrackGroupArray trackGroupArray, final TrackSelectionArray trackSelectionArray) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 2, new ListenerSet.Event() { // from class: c.b.a.a.a.e
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onTracksChanged(AnalyticsListener.EventTime.this, trackGroupArray, trackSelectionArray);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoDecoderInitialized(final String str, final long j, final long j2) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1021, new ListenerSet.Event() { // from class: c.b.a.a.a.ca
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30006b(AnalyticsListener.EventTime.this, str, j2, j, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoDisabled(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime e = m29989e();
        m30041a(e, 1025, new ListenerSet.Event() { // from class: c.b.a.a.a.b
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m29999c(AnalyticsListener.EventTime.this, decoderCounters, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoEnabled(final DecoderCounters decoderCounters) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1020, new ListenerSet.Event() { // from class: c.b.a.a.a.J
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m29992d(AnalyticsListener.EventTime.this, decoderCounters, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoInputFormatChanged(final Format format, @Nullable final DecoderReuseEvaluation decoderReuseEvaluation) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1022, new ListenerSet.Event() { // from class: c.b.a.a.a.H
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30012b(AnalyticsListener.EventTime.this, format, decoderReuseEvaluation, (AnalyticsListener) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.VideoListener, com.google.android.exoplayer2.video.VideoRendererEventListener
    public final void onVideoSizeChanged(final VideoSize videoSize) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1028, new ListenerSet.Event() { // from class: c.b.a.a.a.f
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30026a(AnalyticsListener.EventTime.this, videoSize, (AnalyticsListener) obj);
            }
        });
    }

    /* renamed from: d */
    public static /* synthetic */ void m29992d(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters, AnalyticsListener analyticsListener) {
        analyticsListener.mo63c(eventTime, decoderCounters);
        analyticsListener.mo98a(eventTime, 2, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* renamed from: e */
    public final void mo28245e(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1033, new ListenerSet.Event() { // from class: c.b.a.a.a.w
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onDrmKeysRestored(AnalyticsListener.EventTime.this);
            }
        });
    }

    /* renamed from: f */
    public final AnalyticsListener.EventTime m29986f() {
        return m30016a(this.f14370d.m29968d());
    }

    /* renamed from: g */
    public final void m29983g() {
        if (!this.f14374h) {
            final AnalyticsListener.EventTime c = m30002c();
            this.f14374h = true;
            m30041a(c, -1, new ListenerSet.Event() { // from class: c.b.a.a.a.D
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((AnalyticsListener) obj).mo104a(AnalyticsListener.EventTime.this);
                }
            });
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m29999c(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters, AnalyticsListener analyticsListener) {
        analyticsListener.mo73b(eventTime, decoderCounters);
        analyticsListener.mo76b(eventTime, 2, decoderCounters);
    }

    @CallSuper
    /* renamed from: a */
    public void m30050a(final Player player, Looper looper) {
        Assertions.m25710b(this.f14373g == null || this.f14370d.f14376b.isEmpty());
        Assertions.m25717a(player);
        this.f14373g = player;
        this.f14372f = this.f14372f.m25613a(looper, new ListenerSet.IterationFinishedEvent() { // from class: c.b.a.a.a.L
            @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
            /* renamed from: a */
            public final void mo25604a(Object obj, ExoFlags exoFlags) {
                AnalyticsCollector.this.m30049a(player, (AnalyticsListener) obj, exoFlags);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public final void mo43b(final String str) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1013, new ListenerSet.Event() { // from class: c.b.a.a.a.V
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo69b(AnalyticsListener.EventTime.this, str);
            }
        });
    }

    /* renamed from: f */
    public final AnalyticsListener.EventTime m29985f(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m25717a(this.f14373g);
        boolean z = true;
        if (mediaPeriodId != null) {
            if (this.f14370d.m29975a(mediaPeriodId) == null) {
                z = false;
            }
            if (z) {
                return m30016a(mediaPeriodId);
            }
            return m30048a(Timeline.f14324a, i, mediaPeriodId);
        }
        Timeline m = this.f14373g.mo30147m();
        if (i >= m.mo27793b()) {
            z = false;
        }
        if (!z) {
            m = Timeline.f14324a;
        }
        return m30048a(m, i, (MediaSource.MediaPeriodId) null);
    }

    /* renamed from: e */
    public final AnalyticsListener.EventTime m29989e() {
        return m30016a(this.f14370d.m29969c());
    }

    /* renamed from: b */
    public static /* synthetic */ void m30006b(AnalyticsListener.EventTime eventTime, String str, long j, long j2, AnalyticsListener analyticsListener) {
        analyticsListener.mo68b(eventTime, str, j);
        analyticsListener.mo82a(eventTime, str, j2, j);
        analyticsListener.mo97a(eventTime, 2, str, j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public final void mo42c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1001, new ListenerSet.Event() { // from class: c.b.a.a.a.o
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo62c(AnalyticsListener.EventTime.this, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* renamed from: d */
    public final void mo28246d(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1035, new ListenerSet.Event() { // from class: c.b.a.a.a.t
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo59d(AnalyticsListener.EventTime.this);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ void m30012b(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, AnalyticsListener analyticsListener) {
        analyticsListener.mo94a(eventTime, format);
        analyticsListener.mo93a(eventTime, format, decoderReuseEvaluation);
        analyticsListener.mo99a(eventTime, 2, format);
    }

    /* renamed from: a */
    public /* synthetic */ void m30049a(Player player, AnalyticsListener analyticsListener, ExoFlags exoFlags) {
        analyticsListener.mo105a(player, new AnalyticsListener.Events(exoFlags, this.f14371e));
    }

    /* renamed from: d */
    public final AnalyticsListener.EventTime m29995d() {
        return m30016a(this.f14370d.m29971b());
    }

    /* renamed from: a */
    public final void m30015a(List<MediaSource.MediaPeriodId> list, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        MediaPeriodQueueTracker mediaPeriodQueueTracker = this.f14370d;
        Player player = this.f14373g;
        Assertions.m25717a(player);
        mediaPeriodQueueTracker.m29972a(list, mediaPeriodId, player);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* renamed from: c */
    public final void mo28247c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1031, new ListenerSet.Event() { // from class: c.b.a.a.a.g
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onDrmKeysLoaded(AnalyticsListener.EventTime.this);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m30023a(AnalyticsListener.EventTime eventTime, String str, long j, long j2, AnalyticsListener analyticsListener) {
        analyticsListener.mo83a(eventTime, str, j);
        analyticsListener.mo67b(eventTime, str, j2, j);
        analyticsListener.mo97a(eventTime, 1, str, j);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: b */
    public final void mo44b(final Exception exc) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1038, new ListenerSet.Event() { // from class: c.b.a.a.a.l
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo70b(AnalyticsListener.EventTime.this, exc);
            }
        });
    }

    /* renamed from: c */
    public final AnalyticsListener.EventTime m30002c() {
        return m30016a(this.f14370d.m29980a());
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public final void mo47b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1000, new ListenerSet.Event() { // from class: c.b.a.a.a.K
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo88a(AnalyticsListener.EventTime.this, loadEventInfo, mediaLoadData);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m30037a(AnalyticsListener.EventTime eventTime, Format format, DecoderReuseEvaluation decoderReuseEvaluation, AnalyticsListener analyticsListener) {
        analyticsListener.mo75b(eventTime, format);
        analyticsListener.mo74b(eventTime, format, decoderReuseEvaluation);
        analyticsListener.mo99a(eventTime, 1, format);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public final void mo46b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1005, new ListenerSet.Event() { // from class: c.b.a.a.a.I
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo71b(AnalyticsListener.EventTime.this, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public final void mo52a(final long j) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1011, new ListenerSet.Event() { // from class: c.b.a.a.a.fa
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo96a(AnalyticsListener.EventTime.this, j);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public final void mo56a(final int i, final long j, final long j2) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1012, new ListenerSet.Event() { // from class: c.b.a.a.a.X
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onAudioUnderrun(AnalyticsListener.EventTime.this, i, j, j2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: b */
    public void mo4b(final boolean z) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 8, new ListenerSet.Event() { // from class: c.b.a.a.a.T
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo60c(AnalyticsListener.EventTime.this, z);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m30032a(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters, AnalyticsListener analyticsListener) {
        analyticsListener.onAudioDisabled(eventTime, decoderCounters);
        analyticsListener.mo76b(eventTime, 1, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener
    /* renamed from: b */
    public final void mo26027b(final int i, final long j, final long j2) {
        final AnalyticsListener.EventTime d = m29995d();
        m30041a(d, 1006, new ListenerSet.Event() { // from class: c.b.a.a.a.A
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onBandwidthEstimate(AnalyticsListener.EventTime.this, i, j, j2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public final void mo49a(final Exception exc) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1018, new ListenerSet.Event() { // from class: c.b.a.a.a.c
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo85a(AnalyticsListener.EventTime.this, exc);
            }
        });
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener
    /* renamed from: a */
    public final void mo21a(final float f) {
        final AnalyticsListener.EventTime f2 = m29986f();
        m30041a(f2, 1019, new ListenerSet.Event() { // from class: c.b.a.a.a.u
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo103a(AnalyticsListener.EventTime.this, f);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo48a(final String str) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1024, new ListenerSet.Event() { // from class: c.b.a.a.a.M
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo84a(AnalyticsListener.EventTime.this, str);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m30026a(AnalyticsListener.EventTime eventTime, VideoSize videoSize, AnalyticsListener analyticsListener) {
        analyticsListener.onVideoSizeChanged(eventTime, videoSize);
        analyticsListener.mo100a(eventTime, videoSize.f19765c, videoSize.f19766d, videoSize.f19767e, videoSize.f19768f);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public final void mo51a(final long j, final int i) {
        final AnalyticsListener.EventTime e = m29989e();
        m30041a(e, 1026, new ListenerSet.Event() { // from class: c.b.a.a.a.h
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo95a(AnalyticsListener.EventTime.this, j, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    /* renamed from: a */
    public void mo19a(final int i, final int i2) {
        final AnalyticsListener.EventTime f = m29986f();
        m30041a(f, 1029, new ListenerSet.Event() { // from class: c.b.a.a.a.N
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo101a(AnalyticsListener.EventTime.this, i, i2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo55a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, AidConstants.EVENT_REQUEST_FAILED, new ListenerSet.Event() { // from class: c.b.a.a.a.U
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo72b(AnalyticsListener.EventTime.this, loadEventInfo, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo54a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, final LoadEventInfo loadEventInfo, final MediaLoadData mediaLoadData, final IOException iOException, final boolean z) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, AidConstants.EVENT_NETWORK_ERROR, new ListenerSet.Event() { // from class: c.b.a.a.a.ba
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo87a(AnalyticsListener.EventTime.this, loadEventInfo, mediaLoadData, iOException, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public final void mo53a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, final MediaLoadData mediaLoadData) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1004, new ListenerSet.Event() { // from class: c.b.a.a.a.O
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo86a(AnalyticsListener.EventTime.this, mediaLoadData);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public final void mo12a(Timeline timeline, final int i) {
        MediaPeriodQueueTracker mediaPeriodQueueTracker = this.f14370d;
        Player player = this.f14373g;
        Assertions.m25717a(player);
        mediaPeriodQueueTracker.m29970b(player);
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 0, new ListenerSet.Event() { // from class: c.b.a.a.a.v
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onTimelineChanged(AnalyticsListener.EventTime.this, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public final void mo16a(@Nullable final MediaItem mediaItem, final int i) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 1, new ListenerSet.Event() { // from class: c.b.a.a.a.G
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo92a(AnalyticsListener.EventTime.this, mediaItem, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public final void mo9a(final List<Metadata> list) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 3, new ListenerSet.Event() { // from class: c.b.a.a.a.j
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo81a(AnalyticsListener.EventTime.this, list);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m30019a(AnalyticsListener.EventTime eventTime, boolean z, AnalyticsListener analyticsListener) {
        analyticsListener.mo80a(eventTime, z);
        analyticsListener.onIsLoadingChanged(eventTime, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public final void mo7a(final boolean z, final int i) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, -1, new ListenerSet.Event() { // from class: c.b.a.a.a.p
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo79a(AnalyticsListener.EventTime.this, z, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public final void mo20a(final int i) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 7, new ListenerSet.Event() { // from class: c.b.a.a.a.r
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo77b(AnalyticsListener.EventTime.this, i);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m30043a(AnalyticsListener.EventTime eventTime, int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, AnalyticsListener analyticsListener) {
        analyticsListener.mo58d(eventTime, i);
        analyticsListener.mo90a(eventTime, positionInfo, positionInfo2, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public void mo15a(final MediaMetadata mediaMetadata) {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, 15, new ListenerSet.Event() { // from class: c.b.a.a.a.B
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo91a(AnalyticsListener.EventTime.this, mediaMetadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public final void mo22a() {
        final AnalyticsListener.EventTime c = m30002c();
        m30041a(c, -1, new ListenerSet.Event() { // from class: c.b.a.a.a.q
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).mo65c(AnalyticsListener.EventTime.this);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* renamed from: a */
    public final void mo28251a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, final int i2) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1030, new ListenerSet.Event() { // from class: c.b.a.a.a.i
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                AnalyticsCollector.m30042a(AnalyticsListener.EventTime.this, i2, (AnalyticsListener) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m30042a(AnalyticsListener.EventTime eventTime, int i, AnalyticsListener analyticsListener) {
        analyticsListener.mo78b(eventTime);
        analyticsListener.mo102a(eventTime, i);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* renamed from: a */
    public final void mo28250a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, final Exception exc) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1032, new ListenerSet.Event() { // from class: c.b.a.a.a.E
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onDrmSessionManagerError(AnalyticsListener.EventTime.this, exc);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.DrmSessionEventListener
    /* renamed from: a */
    public final void mo28252a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        final AnalyticsListener.EventTime f = m29985f(i, mediaPeriodId);
        m30041a(f, 1034, new ListenerSet.Event() { // from class: c.b.a.a.a.P
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            /* renamed from: a */
            public final void mo25605a(Object obj) {
                ((AnalyticsListener) obj).onDrmKeysRemoved(AnalyticsListener.EventTime.this);
            }
        });
    }

    /* renamed from: a */
    public final void m30041a(AnalyticsListener.EventTime eventTime, int i, ListenerSet.Event<AnalyticsListener> event) {
        this.f14371e.put(i, eventTime);
        this.f14372f.m25606c(i, event);
    }

    /* renamed from: a */
    public final AnalyticsListener.EventTime m30048a(Timeline timeline, int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        long j;
        MediaSource.MediaPeriodId mediaPeriodId2 = timeline.m30081c() ? null : mediaPeriodId;
        long a = this.f14367a.mo25418a();
        boolean z = true;
        boolean z2 = timeline.equals(this.f14373g.mo30147m()) && i == this.f14373g.mo30159g();
        long j2 = 0;
        if (mediaPeriodId2 != null && mediaPeriodId2.m28177a()) {
            if (!(z2 && this.f14373g.mo30153j() == mediaPeriodId2.f16641b && this.f14373g.mo30137s() == mediaPeriodId2.f16642c)) {
                z = false;
            }
            if (z) {
                j2 = this.f14373g.getCurrentPosition();
            }
        } else if (z2) {
            j = this.f14373g.mo30136t();
            return new AnalyticsListener.EventTime(a, timeline, i, mediaPeriodId2, j, this.f14373g.mo30147m(), this.f14373g.mo30159g(), this.f14370d.m29980a(), this.f14373g.getCurrentPosition(), this.f14373g.mo30169c());
        } else if (!timeline.m30081c()) {
            j2 = timeline.m30086a(i, this.f14369c).m30061b();
        }
        j = j2;
        return new AnalyticsListener.EventTime(a, timeline, i, mediaPeriodId2, j, this.f14373g.mo30147m(), this.f14373g.mo30159g(), this.f14370d.m29980a(), this.f14373g.getCurrentPosition(), this.f14373g.mo30169c());
    }

    /* renamed from: a */
    public final AnalyticsListener.EventTime m30016a(@Nullable MediaSource.MediaPeriodId mediaPeriodId) {
        Assertions.m25717a(this.f14373g);
        Timeline a = mediaPeriodId == null ? null : this.f14370d.m29975a(mediaPeriodId);
        if (mediaPeriodId != null && a != null) {
            return m30048a(a, a.mo30083a(mediaPeriodId.f16640a, this.f14368b).f14329d, mediaPeriodId);
        }
        int g = this.f14373g.mo30159g();
        Timeline m = this.f14373g.mo30147m();
        if (!(g < m.mo27793b())) {
            m = Timeline.f14324a;
        }
        return m30048a(m, g, (MediaSource.MediaPeriodId) null);
    }
}
