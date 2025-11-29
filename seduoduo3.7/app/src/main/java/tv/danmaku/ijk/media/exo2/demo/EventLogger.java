package tv.danmaku.ijk.media.exo2.demo;

import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.device.DeviceInfo;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import p013c.p017b.p018a.p019a.C0777V;
import p013c.p017b.p018a.p019a.p057q.VideoListener;

/* loaded from: classes3.dex */
public final class EventLogger implements Player.Listener, MetadataOutput, AudioRendererEventListener, VideoRendererEventListener, MediaSourceEventListener {
    public static final int MAX_TIMELINE_ITEM_LINES = 3;
    public static final String TAG = "EventLogger";
    public static final NumberFormat TIME_FORMAT = NumberFormat.getInstance(Locale.US);
    public final MappingTrackSelector trackSelector;
    public final Timeline.Window window = new Timeline.Window();
    public final Timeline.Period period = new Timeline.Period();
    public final long startTimeMs = SystemClock.elapsedRealtime();

    static {
        TIME_FORMAT.setMinimumFractionDigits(2);
        TIME_FORMAT.setMaximumFractionDigits(2);
        TIME_FORMAT.setGroupingUsed(false);
    }

    public EventLogger(MappingTrackSelector mappingTrackSelector) {
        this.trackSelector = mappingTrackSelector;
    }

    public static String getAdaptiveSupportString(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    public static String getDiscontinuityReasonString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 5 ? "?" : "INTERNAL" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
    }

    public static String getFormatSupportString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "YES" : "NO_EXCEEDS_CAPABILITIES" : "NO_UNSUPPORTED_DRM" : "NO_UNSUPPORTED_TYPE" : "NO";
    }

    public static String getRepeatModeString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    private String getSessionTimeString() {
        return getTimeString(SystemClock.elapsedRealtime() - this.startTimeMs);
    }

    public static String getStateString(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "E" : "R" : "B" : "I";
    }

    public static String getTimeString(long j) {
        return j == -9223372036854775807L ? "?" : TIME_FORMAT.format(((float) j) / 1000.0f);
    }

    public static String getTrackStatusString(TrackSelection trackSelection, TrackGroup trackGroup, int i) {
        return getTrackStatusString((trackSelection == null || trackSelection.mo26508e() != trackGroup || trackSelection.mo26509c(i) == -1) ? false : true);
    }

    public static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void printMetadata(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m28504a(); i++) {
            Metadata.Entry a = metadata.m28503a(i);
            if (a instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) a;
                Log.d(TAG, str + String.format("%s: value=%s", textInformationFrame.f16272a, textInformationFrame.f16284c));
            } else if (a instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) a;
                Log.d(TAG, str + String.format("%s: url=%s", urlLinkFrame.f16272a, urlLinkFrame.f16286c));
            } else if (a instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a;
                Log.d(TAG, str + String.format("%s: owner=%s", privFrame.f16272a, privFrame.f16281b));
            } else if (a instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) a;
                Log.d(TAG, str + String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.f16272a, geobFrame.f16263b, geobFrame.f16264c, geobFrame.f16265d));
            } else if (a instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) a;
                Log.d(TAG, str + String.format("%s: mimeType=%s, description=%s", apicFrame.f16272a, apicFrame.f16244b, apicFrame.f16245c));
            } else if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                Log.d(TAG, str + String.format("%s: language=%s, description=%s", commentFrame.f16272a, commentFrame.f16260b, commentFrame.f16261c));
            } else if (a instanceof Id3Frame) {
                Log.d(TAG, str + String.format("%s", ((Id3Frame) a).f16272a));
            } else if (a instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) a;
                Log.d(TAG, str + String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.f16214c, Long.valueOf(eventMessage.f16217f), eventMessage.f16215d));
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo22a() {
        p013c.p017b.p018a.p019a.Player.m36103a(this);
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener
    /* renamed from: a */
    public /* synthetic */ void mo21a(float f) {
        C0777V.m36080a(this, f);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo20a(int i) {
        C0777V.m36079a((Player.Listener) this, i);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    /* renamed from: a */
    public /* synthetic */ void mo19a(int i, int i2) {
        C0777V.m36078a(this, i, i2);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo18a(int i, int i2, int i3, float f) {
        VideoListener.m35926a(this, i, i2, i3, f);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public /* synthetic */ void mo56a(int i, long j, long j2) {
        p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35982a(this, i, j, j2);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public /* synthetic */ void mo55a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p040j.MediaSourceEventListener.m35945a(this, i, mediaPeriodId, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public /* synthetic */ void mo54a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        p013c.p017b.p018a.p019a.p040j.MediaSourceEventListener.m35944a(this, i, mediaPeriodId, loadEventInfo, mediaLoadData, iOException, z);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public /* synthetic */ void mo53a(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p040j.MediaSourceEventListener.m35943a(this, i, mediaPeriodId, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.device.DeviceListener
    /* renamed from: a */
    public /* synthetic */ void mo17a(int i, boolean z) {
        C0777V.m36077a(this, i, z);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public /* synthetic */ void mo52a(long j) {
        p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35981a(this, j);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public /* synthetic */ void mo51a(long j, int i) {
        p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35924a(this, j, i);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo50a(Format format) {
        p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35923a(this, format);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo16a(@Nullable MediaItem mediaItem, int i) {
        C0777V.m36075a(this, mediaItem, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo15a(MediaMetadata mediaMetadata) {
        C0777V.m36074a(this, mediaMetadata);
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
    /* renamed from: a */
    public /* synthetic */ void mo12a(Timeline timeline, int i) {
        C0777V.m36069a(this, timeline, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
        p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
    }

    @Override // com.google.android.exoplayer2.device.DeviceListener
    /* renamed from: a */
    public /* synthetic */ void mo10a(DeviceInfo deviceInfo) {
        C0777V.m36068a(this, deviceInfo);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public /* synthetic */ void mo49a(Exception exc) {
        p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35972b(this, exc);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public /* synthetic */ void mo48a(String str) {
        p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35917a(this, str);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo9a(List<Metadata> list) {
        C0777V.m36060b(this, list);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo8a(boolean z) {
        p013c.p017b.p018a.p019a.Player.m36084c(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo7a(boolean z, int i) {
        p013c.p017b.p018a.p019a.Player.m36086b(this, z, i);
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

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public /* synthetic */ void mo47b(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p040j.MediaSourceEventListener.m35940c(this, i, mediaPeriodId, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public /* synthetic */ void mo46b(int i, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p040j.MediaSourceEventListener.m35941b(this, i, mediaPeriodId, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo45b(Format format) {
        p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35980a(this, format);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: b */
    public /* synthetic */ void mo44b(Exception exc) {
        p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35919a(this, exc);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public /* synthetic */ void mo43b(String str) {
        p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35976a(this, str);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: b */
    public /* synthetic */ void mo4b(boolean z) {
        C0777V.m36059b(this, z);
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public /* synthetic */ void mo42c(int i, @Nullable MediaSource.MediaPeriodId mediaPeriodId, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p040j.MediaSourceEventListener.m35942b(this, i, mediaPeriodId, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: c */
    public /* synthetic */ void mo41c(Exception exc) {
        p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35977a(this, exc);
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "audioDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioDisabled(DecoderCounters decoderCounters) {
        Log.d(TAG, "audioDisabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioEnabled(DecoderCounters decoderCounters) {
        Log.d(TAG, "audioEnabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onAudioInputFormatChanged(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        Log.d(TAG, "audioFormatChanged [" + getSessionTimeString() + ", " + Format.m30537b(format) + "]");
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    public void onCues(List<Cue> list) {
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onDroppedFrames(int i, long j) {
        Log.d(TAG, "droppedFrames [" + getSessionTimeString() + ", " + i + "]");
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onIsLoadingChanged(boolean z) {
        Log.d(TAG, "loading [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    public void onMetadata(Metadata metadata) {
        Log.d(TAG, "onMetadata [");
        printMetadata(metadata, "  ");
        Log.d(TAG, "]");
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayWhenReadyChanged(boolean z, int i) {
        Log.d(TAG, "state [" + getSessionTimeString() + ", " + z + ", " + getStateString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        Log.d(TAG, "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(playbackParameters.f14191c), Float.valueOf(playbackParameters.f14192d)));
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackStateChanged(int i) {
        Log.d(TAG, "state [" + getSessionTimeString() + ", " + getStateString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        Log.e(TAG, "playerFailed [" + getSessionTimeString() + "]", exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        Log.d(TAG, "positionDiscontinuity [" + getDiscontinuityReasonString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onRenderedFirstFrame(Object obj, long j) {
        Log.d(TAG, "renderedFirstFrame [" + obj + "]");
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onRepeatModeChanged(int i) {
        Log.d(TAG, "repeatMode [" + getRepeatModeString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onShuffleModeEnabledChanged(boolean z) {
        Log.d(TAG, "shuffleModeEnabled [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener, com.google.android.exoplayer2.audio.AudioRendererEventListener
    public void onSkipSilenceEnabledChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        MappingTrackSelector.MappedTrackInfo c = this.trackSelector.m26527c();
        if (c == null) {
            Log.d(TAG, "Tracks []");
            return;
        }
        Log.d(TAG, "Tracks [");
        boolean z = false;
        int i = 0;
        while (i < c.m26526a()) {
            TrackGroupArray c2 = c.m26519c(i);
            TrackSelection a = trackSelectionArray.m26506a(i);
            if (c2.f16881b > 0) {
                Log.d(TAG, "  Renderer:" + i + " [");
                int i2 = 0;
                while (i2 < c2.f16881b) {
                    TrackGroup a2 = c2.m27960a(i2);
                    c2 = c2;
                    String adaptiveSupportString = getAdaptiveSupportString(a2.f16877a, c.m26523a(i, i2, z));
                    Log.d(TAG, "    Group:" + i2 + ", adaptive_supported=" + adaptiveSupportString + " [");
                    for (int i3 = 0; i3 < a2.f16877a; i3++) {
                        getTrackStatusString(a, a2, i3);
                    }
                    Log.d(TAG, "    ]");
                    i2++;
                    z = false;
                }
                if (a != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= a.length()) {
                            break;
                        }
                        Metadata metadata = a.mo26512a(i4).f13930j;
                        if (metadata != null) {
                            Log.d(TAG, "    Metadata [");
                            printMetadata(metadata, "      ");
                            Log.d(TAG, "    ]");
                            break;
                        }
                        i4++;
                    }
                }
                Log.d(TAG, "  ]");
            }
            i++;
            z = false;
        }
        TrackGroupArray b = c.m26521b();
        if (b.f16881b > 0) {
            Log.d(TAG, "  Renderer:None [");
            for (int i5 = 0; i5 < b.f16881b; i5++) {
                Log.d(TAG, "    Group:" + i5 + " [");
                TrackGroup a3 = b.m27960a(i5);
                for (int i6 = 0; i6 < a3.f16877a; i6++) {
                    String trackStatusString = getTrackStatusString(false);
                    String formatSupportString = getFormatSupportString(0);
                    Log.d(TAG, "      " + trackStatusString + " Track:" + i6 + ", " + Format.m30537b(a3.m27966a(i6)) + ", supported=" + formatSupportString);
                }
                Log.d(TAG, "    ]");
            }
            Log.d(TAG, "  ]");
        }
        Log.d(TAG, "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "videoDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoDisabled(DecoderCounters decoderCounters) {
        Log.d(TAG, "videoDisabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoEnabled(DecoderCounters decoderCounters) {
        Log.d(TAG, "videoEnabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoInputFormatChanged(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        Log.d(TAG, "videoFormatChanged [" + getSessionTimeString() + ", " + Format.m30537b(format) + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoListener, com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoSizeChanged(VideoSize videoSize) {
        Log.d(TAG, "videoSizeChanged [" + videoSize.f19765c + ", " + videoSize.f19766d + "]");
    }
}
