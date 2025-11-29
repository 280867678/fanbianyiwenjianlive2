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
import e.j.a.a.g0;
import e.j.a.a.i0.l;
import e.j.a.a.k0.h;
import e.j.a.a.k0.i;
import e.j.a.a.o0.d;
import e.j.a.a.r0.a0;
import e.j.a.a.r0.z;
import e.j.a.a.t0.d;
import e.j.a.a.t0.f;
import e.j.a.a.t0.g;
import e.j.a.a.u;
import e.j.a.a.w;
import e.j.a.a.x0.o;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class EventLogger implements w.b, d, l, o, a0, i {
    public static final int MAX_TIMELINE_ITEM_LINES = 3;
    public static final String TAG = "EventLogger";
    public static final NumberFormat TIME_FORMAT = NumberFormat.getInstance(Locale.US);
    public final e.j.a.a.t0.d trackSelector;
    public final g0.c window = new g0.c();
    public final g0.b period = new g0.b();
    public final long startTimeMs = SystemClock.elapsedRealtime();

    static {
        TIME_FORMAT.setMinimumFractionDigits(2);
        TIME_FORMAT.setMaximumFractionDigits(2);
        TIME_FORMAT.setGroupingUsed(false);
    }

    public EventLogger(e.j.a.a.t0.d dVar) {
        this.trackSelector = dVar;
    }

    public static String getAdaptiveSupportString(int i2, int i3) {
        return i2 < 2 ? "N/A" : i3 != 0 ? i3 != 8 ? i3 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    public static String getDiscontinuityReasonString(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 4 ? "?" : "INTERNAL" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
    }

    public static String getFormatSupportString(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "?" : "YES" : "NO_EXCEEDS_CAPABILITIES" : "NO_UNSUPPORTED_DRM" : "NO_UNSUPPORTED_TYPE" : "NO";
    }

    public static String getRepeatModeString(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    private String getSessionTimeString() {
        return getTimeString(SystemClock.elapsedRealtime() - this.startTimeMs);
    }

    public static String getStateString(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "?" : "E" : "R" : "B" : "I";
    }

    public static String getTimeString(long j) {
        return j == -9223372036854775807L ? "?" : TIME_FORMAT.format(((float) j) / 1000.0f);
    }

    public static String getTrackStatusString(f fVar, TrackGroup trackGroup, int i2) {
        return getTrackStatusString((fVar == null || fVar.a() != trackGroup || fVar.c(i2) == -1) ? false : true);
    }

    public static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void printInternalError(String str, Exception exc) {
        Log.e("EventLogger", "internalError [" + getSessionTimeString() + ", " + str + "]", exc);
    }

    private void printMetadata(Metadata metadata, String str) {
        for (int i2 = 0; i2 < metadata.n(); i2++) {
            Metadata.Entry a2 = metadata.a(i2);
            if (a2 instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) a2;
                Log.d("EventLogger", str + String.format("%s: value=%s", textInformationFrame.f2465b, textInformationFrame.f2477d));
            } else if (a2 instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) a2;
                Log.d("EventLogger", str + String.format("%s: url=%s", urlLinkFrame.f2465b, urlLinkFrame.f2479d));
            } else if (a2 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a2;
                Log.d("EventLogger", str + String.format("%s: owner=%s", privFrame.f2465b, privFrame.f2474c));
            } else if (a2 instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) a2;
                Log.d("EventLogger", str + String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.f2465b, geobFrame.f2461c, geobFrame.f2462d, geobFrame.f2463e));
            } else if (a2 instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) a2;
                Log.d("EventLogger", str + String.format("%s: mimeType=%s, description=%s", apicFrame.f2465b, apicFrame.f2442c, apicFrame.f2443d));
            } else if (a2 instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a2;
                Log.d("EventLogger", str + String.format("%s: language=%s, description=%s", commentFrame.f2465b, commentFrame.f2458c, commentFrame.f2459d));
            } else if (a2 instanceof Id3Frame) {
                Log.d("EventLogger", str + String.format("%s", ((Id3Frame) a2).f2465b));
            } else if (a2 instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) a2;
                Log.d("EventLogger", str + String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.f2435b, Long.valueOf(eventMessage.f2439f), eventMessage.f2436c));
            }
        }
    }

    @Override // e.j.a.a.k0.i
    public /* synthetic */ void b() {
        h.b(this);
    }

    @Override // e.j.a.a.k0.i
    public /* synthetic */ void c() {
        h.a(this);
    }

    @Override // e.j.a.a.i0.l
    public void onAudioDecoderInitialized(String str, long j, long j2) {
        Log.d("EventLogger", "audioDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // e.j.a.a.i0.l
    public void onAudioDisabled(e.j.a.a.j0.d dVar) {
        Log.d("EventLogger", "audioDisabled [" + getSessionTimeString() + "]");
    }

    @Override // e.j.a.a.i0.l
    public void onAudioEnabled(e.j.a.a.j0.d dVar) {
        Log.d("EventLogger", "audioEnabled [" + getSessionTimeString() + "]");
    }

    @Override // e.j.a.a.i0.l
    public void onAudioInputFormatChanged(Format format) {
        Log.d("EventLogger", "audioFormatChanged [" + getSessionTimeString() + ", " + Format.c(format) + "]");
    }

    @Override // e.j.a.a.i0.l
    public void onAudioSessionId(int i2) {
        Log.d("EventLogger", "audioSessionId [" + i2 + "]");
    }

    @Override // e.j.a.a.i0.l
    public void onAudioSinkUnderrun(int i2, long j, long j2) {
        printInternalError("audioTrackUnderrun [" + i2 + ", " + j + ", " + j2 + "]", null);
    }

    @Override // e.j.a.a.r0.a0
    public void onDownstreamFormatChanged(int i2, @Nullable z.a aVar, a0.c cVar) {
    }

    @Override // e.j.a.a.k0.i
    public void onDrmKeysLoaded() {
        Log.d("EventLogger", "drmKeysLoaded [" + getSessionTimeString() + "]");
    }

    public void onDrmKeysRemoved() {
        Log.d("EventLogger", "drmKeysRemoved [" + getSessionTimeString() + "]");
    }

    @Override // e.j.a.a.k0.i
    public void onDrmKeysRestored() {
        Log.d("EventLogger", "drmKeysRestored [" + getSessionTimeString() + "]");
    }

    @Override // e.j.a.a.k0.i
    public void onDrmSessionManagerError(Exception exc) {
        printInternalError("drmSessionManagerError", exc);
    }

    @Override // e.j.a.a.x0.o
    public void onDroppedFrames(int i2, long j) {
        Log.d("EventLogger", "droppedFrames [" + getSessionTimeString() + ", " + i2 + "]");
    }

    @Override // e.j.a.a.r0.a0
    public void onLoadCanceled(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
    }

    @Override // e.j.a.a.r0.a0
    public void onLoadCompleted(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
    }

    @Override // e.j.a.a.r0.a0
    public void onLoadError(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar, IOException iOException, boolean z) {
        printInternalError("loadError", iOException);
    }

    @Override // e.j.a.a.r0.a0
    public void onLoadStarted(int i2, @Nullable z.a aVar, a0.b bVar, a0.c cVar) {
    }

    @Override // e.j.a.a.w.b
    public void onLoadingChanged(boolean z) {
        Log.d("EventLogger", "loading [" + z + "]");
    }

    @Override // e.j.a.a.r0.a0
    public void onMediaPeriodCreated(int i2, z.a aVar) {
    }

    @Override // e.j.a.a.r0.a0
    public void onMediaPeriodReleased(int i2, z.a aVar) {
    }

    @Override // e.j.a.a.o0.d
    public void onMetadata(Metadata metadata) {
        Log.d("EventLogger", "onMetadata [");
        printMetadata(metadata, "  ");
        Log.d("EventLogger", "]");
    }

    @Override // e.j.a.a.w.b
    public void onPlaybackParametersChanged(u uVar) {
        Log.d("EventLogger", "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(uVar.f10621a), Float.valueOf(uVar.f10622b)));
    }

    @Override // e.j.a.a.w.b
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        Log.e("EventLogger", "playerFailed [" + getSessionTimeString() + "]", exoPlaybackException);
    }

    @Override // e.j.a.a.w.b
    public void onPlayerStateChanged(boolean z, int i2) {
        Log.d("EventLogger", "state [" + getSessionTimeString() + ", " + z + ", " + getStateString(i2) + "]");
    }

    @Override // e.j.a.a.w.b
    public void onPositionDiscontinuity(int i2) {
        Log.d("EventLogger", "positionDiscontinuity [" + getDiscontinuityReasonString(i2) + "]");
    }

    @Override // e.j.a.a.r0.a0
    public void onReadingStarted(int i2, z.a aVar) {
    }

    @Override // e.j.a.a.x0.o
    public void onRenderedFirstFrame(Surface surface) {
        Log.d("EventLogger", "renderedFirstFrame [" + surface + "]");
    }

    @Override // e.j.a.a.w.b
    public void onRepeatModeChanged(int i2) {
        Log.d("EventLogger", "repeatMode [" + getRepeatModeString(i2) + "]");
    }

    @Override // e.j.a.a.w.b
    public void onSeekProcessed() {
        Log.d("EventLogger", "seekProcessed");
    }

    @Override // e.j.a.a.w.b
    public void onShuffleModeEnabledChanged(boolean z) {
        Log.d("EventLogger", "shuffleModeEnabled [" + z + "]");
    }

    @Override // e.j.a.a.w.b
    public void onTimelineChanged(g0 g0Var, Object obj, int i2) {
        int a2 = g0Var.a();
        int b2 = g0Var.b();
        Log.d("EventLogger", "sourceInfo [periodCount=" + a2 + ", windowCount=" + b2);
        for (int i3 = 0; i3 < Math.min(a2, 3); i3++) {
            g0Var.a(i3, this.period);
            Log.d("EventLogger", "  period [" + getTimeString(this.period.c()) + "]");
        }
        if (a2 > 3) {
            Log.d("EventLogger", "  ...");
        }
        for (int i4 = 0; i4 < Math.min(b2, 3); i4++) {
            g0Var.a(i4, this.window);
            Log.d("EventLogger", "  window [" + getTimeString(this.window.c()) + ", " + this.window.f8911a + ", " + this.window.f8912b + "]");
        }
        if (b2 > 3) {
            Log.d("EventLogger", "  ...");
        }
        Log.d("EventLogger", "]");
    }

    @Override // e.j.a.a.w.b
    public void onTracksChanged(TrackGroupArray trackGroupArray, g gVar) {
        String str;
        String str2;
        EventLogger eventLogger = this;
        d.a b2 = eventLogger.trackSelector.b();
        if (b2 == null) {
            Log.d("EventLogger", "Tracks []");
            return;
        }
        Log.d("EventLogger", "Tracks [");
        int i2 = 0;
        while (true) {
            str = "  ]";
            str2 = " [";
            if (i2 >= b2.f10605a) {
                break;
            }
            TrackGroupArray b3 = b2.b(i2);
            f a2 = gVar.a(i2);
            if (b3.f2522b > 0) {
                Log.d("EventLogger", "  Renderer:" + i2 + str2);
                int i3 = 0;
                while (i3 < b3.f2522b) {
                    TrackGroup a3 = b3.a(i3);
                    String adaptiveSupportString = getAdaptiveSupportString(a3.f2518b, b2.a(i2, i3, false));
                    Log.d("EventLogger", "    Group:" + i3 + ", adaptive_supported=" + adaptiveSupportString + str2);
                    int i4 = 0;
                    while (i4 < a3.f2518b) {
                        String trackStatusString = getTrackStatusString(a2, a3, i4);
                        String formatSupportString = getFormatSupportString(b2.a(i2, i3, i4));
                        Log.d("EventLogger", "      " + trackStatusString + " Track:" + i4 + ", " + Format.c(a3.a(i4)) + ", supported=" + formatSupportString);
                        i4++;
                        str2 = str2;
                    }
                    Log.d("EventLogger", "    ]");
                    i3++;
                    b3 = b3;
                    str = str;
                }
                if (a2 != null) {
                    for (int i5 = 0; i5 < a2.length(); i5++) {
                        Metadata metadata = a2.a(i5).f2377f;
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
            i2++;
        }
        String str3 = str2;
        TrackGroupArray b4 = b2.b();
        if (b4.f2522b > 0) {
            Log.d("EventLogger", "  Renderer:None [");
            int i6 = 0;
            while (i6 < b4.f2522b) {
                Log.d("EventLogger", "    Group:" + i6 + str3);
                TrackGroup a4 = b4.a(i6);
                int i7 = 0;
                while (i7 < a4.f2518b) {
                    String trackStatusString2 = getTrackStatusString(false);
                    String formatSupportString2 = getFormatSupportString(0);
                    Log.d("EventLogger", "      " + trackStatusString2 + " Track:" + i7 + ", " + Format.c(a4.a(i7)) + ", supported=" + formatSupportString2);
                    i7++;
                    b4 = b4;
                }
                Log.d("EventLogger", "    ]");
                i6++;
                str3 = str3;
            }
            Log.d("EventLogger", str);
        }
        Log.d("EventLogger", "]");
    }

    @Override // e.j.a.a.r0.a0
    public void onUpstreamDiscarded(int i2, z.a aVar, a0.c cVar) {
    }

    @Override // e.j.a.a.x0.o
    public void onVideoDecoderInitialized(String str, long j, long j2) {
        Log.d("EventLogger", "videoDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // e.j.a.a.x0.o
    public void onVideoDisabled(e.j.a.a.j0.d dVar) {
        Log.d("EventLogger", "videoDisabled [" + getSessionTimeString() + "]");
    }

    @Override // e.j.a.a.x0.o
    public void onVideoEnabled(e.j.a.a.j0.d dVar) {
        Log.d("EventLogger", "videoEnabled [" + getSessionTimeString() + "]");
    }

    @Override // e.j.a.a.x0.o
    public void onVideoInputFormatChanged(Format format) {
        Log.d("EventLogger", "videoFormatChanged [" + getSessionTimeString() + ", " + Format.c(format) + "]");
    }

    @Override // e.j.a.a.x0.o
    public void onVideoSizeChanged(int i2, int i3, int i4, float f2) {
        Log.d("EventLogger", "videoSizeChanged [" + i2 + ", " + i3 + "]");
    }
}
