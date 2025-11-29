package com.google.android.exoplayer2.util;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoSize;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class EventLogger implements AnalyticsListener {

    /* renamed from: a */
    public static final NumberFormat f19459a = NumberFormat.getInstance(Locale.US);
    @Nullable

    /* renamed from: b */
    public final MappingTrackSelector f19460b;

    /* renamed from: c */
    public final String f19461c;

    /* renamed from: d */
    public final Timeline.Window f19462d = new Timeline.Window();

    /* renamed from: e */
    public final Timeline.Period f19463e = new Timeline.Period();

    /* renamed from: f */
    public final long f19464f = SystemClock.elapsedRealtime();

    static {
        f19459a.setMinimumFractionDigits(2);
        f19459a.setMaximumFractionDigits(2);
        f19459a.setGroupingUsed(false);
    }

    public EventLogger(@Nullable MappingTrackSelector mappingTrackSelector, String str) {
        this.f19460b = mappingTrackSelector;
        this.f19461c = str;
    }

    /* renamed from: a */
    public static String m25663a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "?" : "INTERNAL" : "REMOVE" : "SKIP" : "SEEK_ADJUSTMENT" : "SEEK" : "AUTO_TRANSITION";
    }

    /* renamed from: a */
    public static String m25653a(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    /* renamed from: b */
    public static String m25652b(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "?" : "PLAYLIST_CHANGED" : "SEEK" : "AUTO" : "REPEAT";
    }

    /* renamed from: c */
    public static String m25649c(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "?" : "END_OF_MEDIA_ITEM" : "REMOTE" : "AUDIO_BECOMING_NOISY" : "AUDIO_FOCUS_LOSS" : "USER_REQUEST";
    }

    /* renamed from: d */
    public static String m25647d(int i) {
        return i != 0 ? i != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS" : NetInfoModule.CONNECTION_TYPE_NONE;
    }

    /* renamed from: e */
    public static String m25646e(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    /* renamed from: f */
    public static String m25645f(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE";
    }

    /* renamed from: g */
    public static String m25643g(int i) {
        return i != 0 ? i != 1 ? "?" : "SOURCE_UPDATE" : "PLAYLIST_CHANGED";
    }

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
    public /* synthetic */ void mo91a(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36033a(this, eventTime, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo90a(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("reason=");
        sb.append(m25663a(i));
        sb.append(", PositionInfo:old [");
        sb.append("window=");
        sb.append(positionInfo.f14200c);
        sb.append(", period=");
        sb.append(positionInfo.f14202e);
        sb.append(", pos=");
        sb.append(positionInfo.f14203f);
        if (positionInfo.f14205h != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo.f14204g);
            sb.append(", adGroup=");
            sb.append(positionInfo.f14205h);
            sb.append(", ad=");
            sb.append(positionInfo.f14206i);
        }
        sb.append("], PositionInfo:new [");
        sb.append("window=");
        sb.append(positionInfo2.f14200c);
        sb.append(", period=");
        sb.append(positionInfo2.f14202e);
        sb.append(", pos=");
        sb.append(positionInfo2.f14203f);
        if (positionInfo2.f14205h != -1) {
            sb.append(", contentPos=");
            sb.append(positionInfo2.f14204g);
            sb.append(", adGroup=");
            sb.append(positionInfo2.f14205h);
            sb.append(", ad=");
            sb.append(positionInfo2.f14206i);
        }
        sb.append("]");
        m25659a(eventTime, "positionDiscontinuity", sb.toString());
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo88a(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo85a(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36006b(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo82a(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36003b(this, eventTime, str, j, j2);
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

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo78b(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35994d(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public void mo77b(AnalyticsListener.EventTime eventTime, int i) {
        m25659a(eventTime, "playbackSuppressionReason", m25647d(i));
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
    public void mo72b(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo70b(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35991d(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo67b(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36019a(this, eventTime, str, j, j2);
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
        m25659a(eventTime, "state", m25645f(i));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public void mo62c(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo61c(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36023a(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: d */
    public void mo59d(AnalyticsListener.EventTime eventTime) {
        m25648c(eventTime, "drmSessionReleased");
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

    /* renamed from: f */
    public final String m25644f(AnalyticsListener.EventTime eventTime) {
        int i = eventTime.f14383c;
        StringBuilder sb = new StringBuilder(18);
        sb.append("window=");
        sb.append(i);
        String sb2 = sb.toString();
        if (eventTime.f14384d != null) {
            String valueOf = String.valueOf(sb2);
            int a = eventTime.f14382b.mo27794a(eventTime.f14384d.f16640a);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb3.append(valueOf);
            sb3.append(", period=");
            sb3.append(a);
            sb2 = sb3.toString();
            if (eventTime.f14384d.m28177a()) {
                String valueOf2 = String.valueOf(sb2);
                int i2 = eventTime.f14384d.f16641b;
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 21);
                sb4.append(valueOf2);
                sb4.append(", adGroup=");
                sb4.append(i2);
                String valueOf3 = String.valueOf(sb4.toString());
                int i3 = eventTime.f14384d.f16642c;
                StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf3).length() + 16);
                sb5.append(valueOf3);
                sb5.append(", ad=");
                sb5.append(i3);
                sb2 = sb5.toString();
            }
        }
        String a2 = m25661a(eventTime.f14381a - this.f19464f);
        String a3 = m25661a(eventTime.f14385e);
        StringBuilder sb6 = new StringBuilder(String.valueOf(a2).length() + 23 + String.valueOf(a3).length() + String.valueOf(sb2).length());
        sb6.append("eventTime=");
        sb6.append(a2);
        sb6.append(", mediaPos=");
        sb6.append(a3);
        sb6.append(", ");
        sb6.append(sb2);
        return sb6.toString();
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onAudioDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m25648c(eventTime, "audioDisabled");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onAudioUnderrun(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder(55);
        sb.append(i);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        m25651b(eventTime, "audioTrackUnderrun", sb.toString(), (Throwable) null);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysLoaded(AnalyticsListener.EventTime eventTime) {
        m25648c(eventTime, "drmKeysLoaded");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysRemoved(AnalyticsListener.EventTime eventTime) {
        m25648c(eventTime, "drmKeysRemoved");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysRestored(AnalyticsListener.EventTime eventTime) {
        m25648c(eventTime, "drmKeysRestored");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmSessionManagerError(AnalyticsListener.EventTime eventTime, Exception exc) {
        m25660a(eventTime, "drmSessionManagerError", exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int i, long j) {
        m25659a(eventTime, "droppedFrames", Integer.toString(i));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onIsLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        m25659a(eventTime, "loading", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onMetadata(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        String valueOf = String.valueOf(m25644f(eventTime));
        m25654a(valueOf.length() != 0 ? "metadata [".concat(valueOf) : new String("metadata ["));
        m25656a(metadata, "  ");
        m25654a("]");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlayWhenReadyChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        String c = m25649c(i);
        StringBuilder sb = new StringBuilder(String.valueOf(c).length() + 7);
        sb.append(z);
        sb.append(", ");
        sb.append(c);
        m25659a(eventTime, "playWhenReady", sb.toString());
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlaybackParametersChanged(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        m25659a(eventTime, "playbackParameters", playbackParameters.toString());
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlayerError(AnalyticsListener.EventTime eventTime, ExoPlaybackException exoPlaybackException) {
        m25657a(eventTime, "playerFailed", (Throwable) exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, Object obj, long j) {
        m25659a(eventTime, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onRepeatModeChanged(AnalyticsListener.EventTime eventTime, int i) {
        m25659a(eventTime, "repeatMode", m25646e(i));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onShuffleModeChanged(AnalyticsListener.EventTime eventTime, boolean z) {
        m25659a(eventTime, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onTimelineChanged(AnalyticsListener.EventTime eventTime, int i) {
        int a = eventTime.f14382b.mo27798a();
        int b = eventTime.f14382b.mo27793b();
        String f = m25644f(eventTime);
        String g = m25643g(i);
        StringBuilder sb = new StringBuilder(String.valueOf(f).length() + 69 + String.valueOf(g).length());
        sb.append("timeline [");
        sb.append(f);
        sb.append(", periodCount=");
        sb.append(a);
        sb.append(", windowCount=");
        sb.append(b);
        sb.append(", reason=");
        sb.append(g);
        m25654a(sb.toString());
        for (int i2 = 0; i2 < Math.min(a, 3); i2++) {
            eventTime.f14382b.m30088a(i2, this.f19463e);
            String a2 = m25661a(this.f19463e.m30069c());
            StringBuilder sb2 = new StringBuilder(String.valueOf(a2).length() + 11);
            sb2.append("  period [");
            sb2.append(a2);
            sb2.append("]");
            m25654a(sb2.toString());
        }
        if (a > 3) {
            m25654a("  ...");
        }
        for (int i3 = 0; i3 < Math.min(b, 3); i3++) {
            eventTime.f14382b.m30086a(i3, this.f19462d);
            String a3 = m25661a(this.f19462d.m30059d());
            Timeline.Window window = this.f19462d;
            boolean z = window.f14349l;
            boolean z2 = window.f14350m;
            StringBuilder sb3 = new StringBuilder(String.valueOf(a3).length() + 42);
            sb3.append("  window [");
            sb3.append(a3);
            sb3.append(", seekable=");
            sb3.append(z);
            sb3.append(", dynamic=");
            sb3.append(z2);
            sb3.append("]");
            m25654a(sb3.toString());
        }
        if (b > 3) {
            m25654a("  ...");
        }
        m25654a("]");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onTracksChanged(AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        String str;
        String str2;
        MappingTrackSelector mappingTrackSelector = this.f19460b;
        MappingTrackSelector.MappedTrackInfo c = mappingTrackSelector != null ? mappingTrackSelector.m26527c() : null;
        if (c == null) {
            m25659a(eventTime, "tracks", "[]");
            return;
        }
        String valueOf = String.valueOf(m25644f(eventTime));
        m25654a(valueOf.length() != 0 ? "tracks [".concat(valueOf) : new String("tracks ["));
        int a = c.m26526a();
        int i = 0;
        while (true) {
            str = "    Group:";
            str2 = " [";
            if (i >= a) {
                break;
            }
            TrackGroupArray c2 = c.m26519c(i);
            TrackSelection a2 = trackSelectionArray.m26506a(i);
            a = a;
            if (c2.f16881b == 0) {
                String a3 = c.m26525a(i);
                StringBuilder sb = new StringBuilder(String.valueOf(a3).length() + 5);
                sb.append("  ");
                sb.append(a3);
                sb.append(" []");
                m25654a(sb.toString());
            } else {
                String a4 = c.m26525a(i);
                StringBuilder sb2 = new StringBuilder(String.valueOf(a4).length() + 4);
                sb2.append("  ");
                sb2.append(a4);
                sb2.append(str2);
                m25654a(sb2.toString());
                for (int i2 = 0; i2 < c2.f16881b; i2++) {
                    TrackGroup a5 = c2.m27960a(i2);
                    c2 = c2;
                    String a6 = m25662a(a5.f16877a, c.m26523a(i, i2, false));
                    StringBuilder sb3 = new StringBuilder(String.valueOf(a6).length() + 44);
                    sb3.append(str);
                    sb3.append(i2);
                    sb3.append(", adaptive_supported=");
                    sb3.append(a6);
                    sb3.append(str2);
                    m25654a(sb3.toString());
                    for (int i3 = 0; i3 < a5.f16877a; i3++) {
                        String a7 = m25655a(a2, a5, i3);
                        String a8 = C2980C.m30776a(c.m26524a(i, i2, i3));
                        Format a9 = a5.m27966a(i3);
                        a5 = a5;
                        String b = Format.m30537b(a9);
                        str2 = str2;
                        str = str;
                        StringBuilder sb4 = new StringBuilder(String.valueOf(a7).length() + 38 + String.valueOf(b).length() + String.valueOf(a8).length());
                        sb4.append("      ");
                        sb4.append(a7);
                        sb4.append(" Track:");
                        sb4.append(i3);
                        sb4.append(", ");
                        sb4.append(b);
                        sb4.append(", supported=");
                        sb4.append(a8);
                        m25654a(sb4.toString());
                    }
                    m25654a("    ]");
                }
                if (a2 != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= a2.length()) {
                            break;
                        }
                        Metadata metadata = a2.mo26512a(i4).f13930j;
                        if (metadata != null) {
                            m25654a("    Metadata [");
                            m25656a(metadata, "      ");
                            m25654a("    ]");
                            break;
                        }
                        i4++;
                    }
                }
                m25654a("  ]");
            }
            i++;
        }
        String str3 = str;
        String str4 = str2;
        TrackGroupArray b2 = c.m26521b();
        if (b2.f16881b > 0) {
            m25654a("  Unmapped [");
            int i5 = 0;
            while (i5 < b2.f16881b) {
                StringBuilder sb5 = new StringBuilder(23);
                String str5 = str3;
                sb5.append(str5);
                sb5.append(i5);
                String str6 = str4;
                sb5.append(str6);
                m25654a(sb5.toString());
                TrackGroup a10 = b2.m27960a(i5);
                for (int i6 = 0; i6 < a10.f16877a; i6++) {
                    String a11 = m25653a(false);
                    String a12 = C2980C.m30776a(0);
                    String b3 = Format.m30537b(a10.m27966a(i6));
                    b2 = b2;
                    str5 = str5;
                    StringBuilder sb6 = new StringBuilder(String.valueOf(a11).length() + 38 + String.valueOf(b3).length() + String.valueOf(a12).length());
                    sb6.append("      ");
                    sb6.append(a11);
                    sb6.append(" Track:");
                    sb6.append(i6);
                    sb6.append(", ");
                    sb6.append(b3);
                    sb6.append(", supported=");
                    sb6.append(a12);
                    m25654a(sb6.toString());
                }
                str3 = str5;
                m25654a("    ]");
                i5++;
                str4 = str6;
            }
            m25654a("  ]");
        }
        m25654a("]");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        int i = videoSize.f19765c;
        int i2 = videoSize.f19766d;
        StringBuilder sb = new StringBuilder(24);
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        m25659a(eventTime, "videoSize", sb.toString());
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public void mo60c(AnalyticsListener.EventTime eventTime, boolean z) {
        m25659a(eventTime, "isPlaying", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public void mo74b(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
        m25659a(eventTime, "audioInputFormat", Format.m30537b(format));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public void mo63c(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m25648c(eventTime, "videoEnabled");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public void mo69b(AnalyticsListener.EventTime eventTime, String str) {
        m25659a(eventTime, "audioDecoderReleased", str);
    }

    /* renamed from: c */
    public final void m25648c(AnalyticsListener.EventTime eventTime, String str) {
        m25654a(m25658a(eventTime, str, (String) null, (Throwable) null));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public void mo66b(AnalyticsListener.EventTime eventTime, boolean z) {
        m25659a(eventTime, "skipSilenceEnabled", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public void mo68b(AnalyticsListener.EventTime eventTime, String str, long j) {
        m25659a(eventTime, "videoDecoderInitialized", str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public void mo73b(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m25648c(eventTime, "videoDisabled");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public void mo71b(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        m25659a(eventTime, "upstreamDiscarded", Format.m30537b(mediaLoadData.f16630c));
    }

    /* renamed from: b */
    public void m25650b(String str) {
        Log.m25596b(this.f19461c, str);
    }

    /* renamed from: b */
    public final void m25651b(AnalyticsListener.EventTime eventTime, String str, String str2, @Nullable Throwable th) {
        m25650b(m25658a(eventTime, str, str2, th));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo92a(AnalyticsListener.EventTime eventTime, @Nullable MediaItem mediaItem, int i) {
        String f = m25644f(eventTime);
        String b = m25652b(i);
        StringBuilder sb = new StringBuilder(String.valueOf(f).length() + 21 + String.valueOf(b).length());
        sb.append("mediaItem [");
        sb.append(f);
        sb.append(", reason=");
        sb.append(b);
        sb.append("]");
        m25654a(sb.toString());
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo81a(AnalyticsListener.EventTime eventTime, List<Metadata> list) {
        String valueOf = String.valueOf(m25644f(eventTime));
        m25654a(valueOf.length() != 0 ? "staticMetadata [".concat(valueOf) : new String("staticMetadata ["));
        for (int i = 0; i < list.size(); i++) {
            Metadata metadata = list.get(i);
            if (metadata.m28504a() != 0) {
                StringBuilder sb = new StringBuilder(24);
                sb.append("  Metadata:");
                sb.append(i);
                sb.append(" [");
                m25654a(sb.toString());
                m25656a(metadata, "    ");
                m25654a("  ]");
            }
        }
        m25654a("]");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo89a(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        m25648c(eventTime, "audioEnabled");
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo83a(AnalyticsListener.EventTime eventTime, String str, long j) {
        m25659a(eventTime, "audioDecoderInitialized", str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo103a(AnalyticsListener.EventTime eventTime, float f) {
        m25659a(eventTime, "volume", Float.toString(f));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo93a(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
        m25659a(eventTime, "videoInputFormat", Format.m30537b(format));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo84a(AnalyticsListener.EventTime eventTime, String str) {
        m25659a(eventTime, "videoDecoderReleased", str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo87a(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        m25660a(eventTime, "loadError", (Exception) iOException);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo101a(AnalyticsListener.EventTime eventTime, int i, int i2) {
        StringBuilder sb = new StringBuilder(24);
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        m25659a(eventTime, "surfaceSize", sb.toString());
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo86a(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        m25659a(eventTime, "downstreamFormat", Format.m30537b(mediaLoadData.f16630c));
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public void mo102a(AnalyticsListener.EventTime eventTime, int i) {
        StringBuilder sb = new StringBuilder(17);
        sb.append("state=");
        sb.append(i);
        m25659a(eventTime, "drmSessionAcquired", sb.toString());
    }

    /* renamed from: a */
    public void m25654a(String str) {
        Log.m25600a(this.f19461c, str);
    }

    /* renamed from: a */
    public final void m25659a(AnalyticsListener.EventTime eventTime, String str, String str2) {
        m25654a(m25658a(eventTime, str, str2, (Throwable) null));
    }

    /* renamed from: a */
    public final void m25657a(AnalyticsListener.EventTime eventTime, String str, @Nullable Throwable th) {
        m25650b(m25658a(eventTime, str, (String) null, th));
    }

    /* renamed from: a */
    public final void m25660a(AnalyticsListener.EventTime eventTime, String str, Exception exc) {
        m25651b(eventTime, "internalError", str, exc);
    }

    /* renamed from: a */
    public final void m25656a(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m28504a(); i++) {
            String valueOf = String.valueOf(metadata.m28503a(i));
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(valueOf).length());
            sb.append(str);
            sb.append(valueOf);
            m25654a(sb.toString());
        }
    }

    /* renamed from: a */
    public final String m25658a(AnalyticsListener.EventTime eventTime, String str, @Nullable String str2, @Nullable Throwable th) {
        String f = m25644f(eventTime);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(f).length());
        sb.append(str);
        sb.append(" [");
        sb.append(f);
        String sb2 = sb.toString();
        if (str2 != null) {
            String valueOf = String.valueOf(sb2);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 2 + String.valueOf(str2).length());
            sb3.append(valueOf);
            sb3.append(", ");
            sb3.append(str2);
            sb2 = sb3.toString();
        }
        String a = Log.m25597a(th);
        if (!TextUtils.isEmpty(a)) {
            String valueOf2 = String.valueOf(sb2);
            String replace = a.replace("\n", "\n  ");
            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 4 + String.valueOf(replace).length());
            sb4.append(valueOf2);
            sb4.append("\n  ");
            sb4.append(replace);
            sb4.append('\n');
            sb2 = sb4.toString();
        }
        return String.valueOf(sb2).concat("]");
    }

    /* renamed from: a */
    public static String m25661a(long j) {
        return j == -9223372036854775807L ? "?" : f19459a.format(((float) j) / 1000.0f);
    }

    /* renamed from: a */
    public static String m25662a(int i, int i2) {
        if (i < 2) {
            return "N/A";
        }
        if (i2 == 0) {
            return "NO";
        }
        if (i2 == 8) {
            return "YES_NOT_SEAMLESS";
        }
        if (i2 == 16) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public static String m25655a(@Nullable TrackSelection trackSelection, TrackGroup trackGroup, int i) {
        return m25653a((trackSelection == null || trackSelection.mo26508e() != trackGroup || trackSelection.mo26509c(i) == -1) ? false : true);
    }
}
