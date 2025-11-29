package tv.danmaku.ijk.media.exo2.demo;

import android.os.SystemClock;
import android.support.annotation.Nullable;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.Player;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p176k0.AbstractC4390i;
import p067e.p170j.p171a.p172a.p176k0.DefaultDrmSessionEventListener;
import p067e.p170j.p171a.p172a.p190o0.MetadataOutput;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p214t0.MappingTrackSelector;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener;

/* loaded from: classes2.dex */
public final class EventLogger implements Player.AbstractC4632b, MetadataOutput, AudioRendererEventListener, VideoRendererEventListener, MediaSourceEventListener, AbstractC4390i {
    public static final int MAX_TIMELINE_ITEM_LINES = 3;
    public static final String TAG = "EventLogger";
    public static final NumberFormat TIME_FORMAT = NumberFormat.getInstance(Locale.US);
    public final MappingTrackSelector trackSelector;
    public final Timeline.C4353c window = new Timeline.C4353c();
    public final Timeline.C4352b period = new Timeline.C4352b();
    public final long startTimeMs = SystemClock.elapsedRealtime();

    static {
        TIME_FORMAT.setMinimumFractionDigits(2);
        TIME_FORMAT.setMaximumFractionDigits(2);
        TIME_FORMAT.setGroupingUsed(false);
    }

    public EventLogger(MappingTrackSelector dVar) {
        this.trackSelector = dVar;
    }

    public static String getAdaptiveSupportString(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    public static String getDiscontinuityReasonString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 4 ? "?" : "INTERNAL" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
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

    public static String getTrackStatusString(AbstractC4604f fVar, TrackGroup trackGroup, int i) {
        return getTrackStatusString((fVar == null || fVar.mo6654a() != trackGroup || fVar.mo6643c(i) == -1) ? false : true);
    }

    public static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void printInternalError(String str, Exception exc) {
        Log.e("EventLogger", "internalError [" + getSessionTimeString() + ", " + str + "]", exc);
    }

    private void printMetadata(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m19121n(); i++) {
            Metadata.Entry a = metadata.m19122a(i);
            if (a instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) a;
                Log.d("EventLogger", str + String.format("%s: value=%s", textInformationFrame.f3452b, textInformationFrame.f3464d));
            } else if (a instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) a;
                Log.d("EventLogger", str + String.format("%s: url=%s", urlLinkFrame.f3452b, urlLinkFrame.f3466d));
            } else if (a instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a;
                Log.d("EventLogger", str + String.format("%s: owner=%s", privFrame.f3452b, privFrame.f3461c));
            } else if (a instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) a;
                Log.d("EventLogger", str + String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.f3452b, geobFrame.f3448c, geobFrame.f3449d, geobFrame.f3450e));
            } else if (a instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) a;
                Log.d("EventLogger", str + String.format("%s: mimeType=%s, description=%s", apicFrame.f3452b, apicFrame.f3429c, apicFrame.f3430d));
            } else if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                Log.d("EventLogger", str + String.format("%s: language=%s, description=%s", commentFrame.f3452b, commentFrame.f3445c, commentFrame.f3446d));
            } else if (a instanceof Id3Frame) {
                Log.d("EventLogger", str + String.format("%s", ((Id3Frame) a).f3452b));
            } else if (a instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) a;
                Log.d("EventLogger", str + String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.f3422b, Long.valueOf(eventMessage.f3426f), eventMessage.f3423c));
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    /* renamed from: b */
    public /* synthetic */ void mo11b() {
        DefaultDrmSessionEventListener.m8460b(this);
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    /* renamed from: c */
    public /* synthetic */ void mo10c() {
        DefaultDrmSessionEventListener.m8461a(this);
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public void onAudioDecoderInitialized(String str, long j, long j2) {
        Log.d("EventLogger", "audioDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public void onAudioDisabled(DecoderCounters dVar) {
        Log.d("EventLogger", "audioDisabled [" + getSessionTimeString() + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public void onAudioEnabled(DecoderCounters dVar) {
        Log.d("EventLogger", "audioEnabled [" + getSessionTimeString() + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public void onAudioInputFormatChanged(Format format) {
        Log.d("EventLogger", "audioFormatChanged [" + getSessionTimeString() + ", " + Format.m19249c(format) + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public void onAudioSessionId(int i) {
        Log.d("EventLogger", "audioSessionId [" + i + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
    public void onAudioSinkUnderrun(int i, long j, long j2) {
        printInternalError("audioTrackUnderrun [" + i + ", " + j + ", " + j2 + "]", null);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onDownstreamFormatChanged(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    public void onDrmKeysLoaded() {
        Log.d("EventLogger", "drmKeysLoaded [" + getSessionTimeString() + "]");
    }

    public void onDrmKeysRemoved() {
        Log.d("EventLogger", "drmKeysRemoved [" + getSessionTimeString() + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    public void onDrmKeysRestored() {
        Log.d("EventLogger", "drmKeysRestored [" + getSessionTimeString() + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p176k0.AbstractC4390i
    public void onDrmSessionManagerError(Exception exc) {
        printInternalError("drmSessionManagerError", exc);
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public void onDroppedFrames(int i, long j) {
        Log.d("EventLogger", "droppedFrames [" + getSessionTimeString() + ", " + i + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onLoadCanceled(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onLoadCompleted(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onLoadError(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar, IOException iOException, boolean z) {
        printInternalError("loadError", iOException);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onLoadStarted(int i, @Nullable MediaSource.C4574a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onLoadingChanged(boolean z) {
        Log.d("EventLogger", "loading [" + z + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onMediaPeriodCreated(int i, MediaSource.C4574a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onMediaPeriodReleased(int i, MediaSource.C4574a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p190o0.MetadataOutput
    public void onMetadata(Metadata metadata) {
        Log.d("EventLogger", "onMetadata [");
        printMetadata(metadata, "  ");
        Log.d("EventLogger", "]");
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onPlaybackParametersChanged(PlaybackParameters uVar) {
        Log.d("EventLogger", "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(uVar.f16113a), Float.valueOf(uVar.f16114b)));
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        Log.e("EventLogger", "playerFailed [" + getSessionTimeString() + "]", exoPlaybackException);
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onPlayerStateChanged(boolean z, int i) {
        Log.d("EventLogger", "state [" + getSessionTimeString() + ", " + z + ", " + getStateString(i) + "]");
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onPositionDiscontinuity(int i) {
        Log.d("EventLogger", "positionDiscontinuity [" + getDiscontinuityReasonString(i) + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onReadingStarted(int i, MediaSource.C4574a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public void onRenderedFirstFrame(Surface surface) {
        Log.d("EventLogger", "renderedFirstFrame [" + surface + "]");
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onRepeatModeChanged(int i) {
        Log.d("EventLogger", "repeatMode [" + getRepeatModeString(i) + "]");
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onSeekProcessed() {
        Log.d("EventLogger", "seekProcessed");
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onShuffleModeEnabledChanged(boolean z) {
        Log.d("EventLogger", "shuffleModeEnabled [" + z + "]");
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onTimelineChanged(Timeline g0Var, Object obj, int i) {
        int a = g0Var.mo7037a();
        int b = g0Var.mo7036b();
        Log.d("EventLogger", "sourceInfo [periodCount=" + a + ", windowCount=" + b);
        for (int i2 = 0; i2 < Math.min(a, 3); i2++) {
            g0Var.m8764a(i2, this.period);
            Log.d("EventLogger", "  period [" + getTimeString(this.period.m8746c()) + "]");
        }
        if (a > 3) {
            Log.d("EventLogger", "  ...");
        }
        for (int i3 = 0; i3 < Math.min(b, 3); i3++) {
            g0Var.m8762a(i3, this.window);
            Log.d("EventLogger", "  window [" + getTimeString(this.window.m8736c()) + ", " + this.window.f13418a + ", " + this.window.f13419b + "]");
        }
        if (b > 3) {
            Log.d("EventLogger", "  ...");
        }
        Log.d("EventLogger", "]");
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        String str;
        String str2;
        EventLogger eventLogger = this;
        MappingTrackSelector.C4603a b = eventLogger.trackSelector.m6666b();
        if (b == null) {
            Log.d("EventLogger", "Tracks []");
            return;
        }
        Log.d("EventLogger", "Tracks [");
        int i = 0;
        while (true) {
            str = "  ]";
            str2 = " [";
            if (i >= b.f16097a) {
                break;
            }
            TrackGroupArray b2 = b.m6659b(i);
            AbstractC4604f a = gVar.m6635a(i);
            if (b2.f3518b > 0) {
                Log.d("EventLogger", "  Renderer:" + i + str2);
                int i2 = 0;
                while (i2 < b2.f3518b) {
                    TrackGroup a2 = b2.m19093a(i2);
                    String adaptiveSupportString = getAdaptiveSupportString(a2.f3514b, b.m6662a(i, i2, false));
                    Log.d("EventLogger", "    Group:" + i2 + ", adaptive_supported=" + adaptiveSupportString + str2);
                    int i3 = 0;
                    while (i3 < a2.f3514b) {
                        String trackStatusString = getTrackStatusString(a, a2, i3);
                        String formatSupportString = getFormatSupportString(b.m6663a(i, i2, i3));
                        Log.d("EventLogger", "      " + trackStatusString + " Track:" + i3 + ", " + Format.m19249c(a2.m19095a(i3)) + ", supported=" + formatSupportString);
                        i3++;
                        str2 = str2;
                    }
                    Log.d("EventLogger", "    ]");
                    i2++;
                    b2 = b2;
                    str = str;
                }
                if (a != null) {
                    for (int i4 = 0; i4 < a.length(); i4++) {
                        Metadata metadata = a.mo6652a(i4).f3248f;
                        if (metadata != null) {
                            Log.d("EventLogger", "    Metadata [");
                            eventLogger = this;
                            eventLogger.printMetadata(metadata, "      ");
                            Log.d("EventLogger", "    ]");
                            break;
                        }
                    }
                }
                eventLogger = this;
                Log.d("EventLogger", str);
            }
            i++;
        }
        String str3 = str2;
        TrackGroupArray b3 = b.m6660b();
        if (b3.f3518b > 0) {
            Log.d("EventLogger", "  Renderer:None [");
            int i5 = 0;
            while (i5 < b3.f3518b) {
                Log.d("EventLogger", "    Group:" + i5 + str3);
                TrackGroup a3 = b3.m19093a(i5);
                int i6 = 0;
                while (i6 < a3.f3514b) {
                    String trackStatusString2 = getTrackStatusString(false);
                    String formatSupportString2 = getFormatSupportString(0);
                    Log.d("EventLogger", "      " + trackStatusString2 + " Track:" + i6 + ", " + Format.m19249c(a3.m19095a(i6)) + ", supported=" + formatSupportString2);
                    i6++;
                    b3 = b3;
                }
                Log.d("EventLogger", "    ]");
                i5++;
                str3 = str3;
            }
            Log.d("EventLogger", str);
        }
        Log.d("EventLogger", "]");
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener
    public void onUpstreamDiscarded(int i, MediaSource.C4574a aVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public void onVideoDecoderInitialized(String str, long j, long j2) {
        Log.d("EventLogger", "videoDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public void onVideoDisabled(DecoderCounters dVar) {
        Log.d("EventLogger", "videoDisabled [" + getSessionTimeString() + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public void onVideoEnabled(DecoderCounters dVar) {
        Log.d("EventLogger", "videoEnabled [" + getSessionTimeString() + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public void onVideoInputFormatChanged(Format format) {
        Log.d("EventLogger", "videoFormatChanged [" + getSessionTimeString() + ", " + Format.m19249c(format) + "]");
    }

    @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        Log.d("EventLogger", "videoSizeChanged [" + i + ", " + i2 + "]");
    }
}
