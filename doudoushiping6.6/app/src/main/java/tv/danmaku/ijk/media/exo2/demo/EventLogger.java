package tv.danmaku.ijk.media.exo2.demo;

import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AbstractC5982e;
import com.google.android.exoplayer2.drm.AbstractC6058c;
import com.google.android.exoplayer2.metadata.AbstractC6271d;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AbstractC6683d;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.video.AbstractC6863f;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* loaded from: classes.dex */
public final class EventLogger implements AbstractC5982e, AbstractC6058c, AbstractC6271d, AbstractC6568t, AbstractC6863f, AbstractC6873x.AbstractC6876c {
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final String TAG = "EventLogger";
    private static final NumberFormat TIME_FORMAT = NumberFormat.getInstance(Locale.US);
    private final AbstractC6683d trackSelector;
    private final AbstractC5959af.C5962b window = new AbstractC5959af.C5962b();
    private final AbstractC5959af.C5961a period = new AbstractC5959af.C5961a();
    private final long startTimeMs = SystemClock.elapsedRealtime();

    private static String getAdaptiveSupportString(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    private static String getDiscontinuityReasonString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 4 ? "?" : "INTERNAL" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
    }

    private static String getFormatSupportString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "YES" : "NO_EXCEEDS_CAPABILITIES" : "NO_UNSUPPORTED_DRM" : "NO_UNSUPPORTED_TYPE" : "NO";
    }

    private static String getRepeatModeString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    private static String getStateString(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "E" : "R" : "B" : "I";
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onDownstreamFormatChanged(int i, AbstractC6541s.C6542a aVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onLoadCanceled(int i, AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onLoadCompleted(int i, AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onLoadStarted(int i, AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onMediaPeriodCreated(int i, AbstractC6541s.C6542a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onMediaPeriodReleased(int i, AbstractC6541s.C6542a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onReadingStarted(int i, AbstractC6541s.C6542a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onUpstreamDiscarded(int i, AbstractC6541s.C6542a aVar, AbstractC6568t.C6581c cVar) {
    }

    static {
        TIME_FORMAT.setMinimumFractionDigits(2);
        TIME_FORMAT.setMaximumFractionDigits(2);
        TIME_FORMAT.setGroupingUsed(false);
    }

    public EventLogger(AbstractC6683d dVar) {
        this.trackSelector = dVar;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onLoadingChanged(boolean z) {
        Log.d(TAG, "loading [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlayerStateChanged(boolean z, int i) {
        Log.d(TAG, "state [" + getSessionTimeString() + ", " + z + ", " + getStateString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onRepeatModeChanged(int i) {
        Log.d(TAG, "repeatMode [" + getRepeatModeString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onShuffleModeEnabledChanged(boolean z) {
        Log.d(TAG, "shuffleModeEnabled [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPositionDiscontinuity(int i) {
        Log.d(TAG, "positionDiscontinuity [" + getDiscontinuityReasonString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlaybackParametersChanged(C6849v vVar) {
        Log.d(TAG, "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(vVar.f22667b), Float.valueOf(vVar.f22668c)));
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        Log.e(TAG, "playerFailed [" + getSessionTimeString() + "]", exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onTracksChanged(TrackGroupArray trackGroupArray, C6689g gVar) {
        String str;
        String str2;
        EventLogger eventLogger;
        EventLogger eventLogger2 = this;
        AbstractC6683d.C6684a d = eventLogger2.trackSelector.m48353d();
        if (d == null) {
            Log.d(TAG, "Tracks []");
            return;
        }
        Log.d(TAG, "Tracks [");
        int i = 0;
        while (true) {
            str = "  ]";
            str2 = " [";
            if (i >= d.f21829e) {
                break;
            }
            TrackGroupArray b = d.m48346b(i);
            AbstractC6687f a = gVar.m48320a(i);
            if (b.f19904b > 0) {
                Log.d(TAG, "  Renderer:" + i + str2);
                for (int i2 = 0; i2 < b.f19904b; i2++) {
                    TrackGroup a2 = b.m49634a(i2);
                    b = b;
                    str = str;
                    String adaptiveSupportString = getAdaptiveSupportString(a2.f19900a, d.m48349a(i, i2, false));
                    Log.d(TAG, "    Group:" + i2 + ", adaptive_supported=" + adaptiveSupportString + str2);
                    for (int i3 = 0; i3 < a2.f19900a; i3++) {
                        String trackStatusString = getTrackStatusString(a, a2, i3);
                        String formatSupportString = getFormatSupportString(d.m48350a(i, i2, i3));
                        str2 = str2;
                        Log.d(TAG, "      " + trackStatusString + " Track:" + i3 + ", " + Format.m51117c(a2.m49639a(i3)) + ", supported=" + formatSupportString);
                    }
                    Log.d(TAG, "    ]");
                }
                String str3 = str;
                if (a != null) {
                    for (int i4 = 0; i4 < a.mo48325g(); i4++) {
                        Metadata metadata = a.mo48337a(i4).f17197f;
                        if (metadata != null) {
                            Log.d(TAG, "    Metadata [");
                            eventLogger = this;
                            eventLogger.printMetadata(metadata, "      ");
                            Log.d(TAG, "    ]");
                            break;
                        }
                    }
                }
                eventLogger = this;
                Log.d(TAG, str3);
            } else {
                eventLogger = eventLogger2;
            }
            i++;
            eventLogger2 = eventLogger;
        }
        String str4 = str2;
        TrackGroupArray b2 = d.m48347b();
        if (b2.f19904b > 0) {
            Log.d(TAG, "  Renderer:None [");
            int i5 = 0;
            while (i5 < b2.f19904b) {
                StringBuilder sb = new StringBuilder();
                sb.append("    Group:");
                sb.append(i5);
                String str5 = str4;
                sb.append(str5);
                Log.d(TAG, sb.toString());
                TrackGroup a3 = b2.m49634a(i5);
                for (int i6 = 0; i6 < a3.f19900a; i6++) {
                    String trackStatusString2 = getTrackStatusString(false);
                    b2 = b2;
                    String formatSupportString2 = getFormatSupportString(0);
                    Log.d(TAG, "      " + trackStatusString2 + " Track:" + i6 + ", " + Format.m51117c(a3.m49639a(i6)) + ", supported=" + formatSupportString2);
                }
                Log.d(TAG, "    ]");
                i5++;
                str4 = str5;
            }
            Log.d(TAG, str);
        }
        Log.d(TAG, "]");
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onSeekProcessed() {
        Log.d(TAG, "seekProcessed");
    }

    @Override // com.google.android.exoplayer2.metadata.AbstractC6271d
    public void onMetadata(Metadata metadata) {
        Log.d(TAG, "onMetadata [");
        printMetadata(metadata, ConstantUtils.PLACEHOLDER_STR_TWO);
        Log.d(TAG, "]");
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public void onAudioEnabled(C6032d dVar) {
        Log.d(TAG, "audioEnabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public void onAudioSessionId(int i) {
        Log.d(TAG, "audioSessionId [" + i + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public void onAudioDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "audioDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public void onAudioInputFormatChanged(Format format) {
        Log.d(TAG, "audioFormatChanged [" + getSessionTimeString() + ", " + Format.m51117c(format) + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public void onAudioDisabled(C6032d dVar) {
        Log.d(TAG, "audioDisabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AbstractC5982e
    public void onAudioSinkUnderrun(int i, long j, long j2) {
        printInternalError("audioTrackUnderrun [" + i + ", " + j + ", " + j2 + "]", null);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public void onVideoEnabled(C6032d dVar) {
        Log.d(TAG, "videoEnabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public void onVideoDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "videoDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public void onVideoInputFormatChanged(Format format) {
        Log.d(TAG, "videoFormatChanged [" + getSessionTimeString() + ", " + Format.m51117c(format) + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public void onVideoDisabled(C6032d dVar) {
        Log.d(TAG, "videoDisabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public void onDroppedFrames(int i, long j) {
        Log.d(TAG, "droppedFrames [" + getSessionTimeString() + ", " + i + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        Log.d(TAG, "videoSizeChanged [" + i + ", " + i2 + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC6863f
    public void onRenderedFirstFrame(Surface surface) {
        Log.d(TAG, "renderedFirstFrame [" + surface + "]");
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6058c
    public void onDrmSessionManagerError(Exception exc) {
        printInternalError("drmSessionManagerError", exc);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6058c
    public void onDrmKeysRestored() {
        Log.d(TAG, "drmKeysRestored [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6058c
    public void onDrmKeysRemoved() {
        Log.d(TAG, "drmKeysRemoved [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6058c
    public void onDrmKeysLoaded() {
        Log.d(TAG, "drmKeysLoaded [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onTimelineChanged(AbstractC5959af afVar, Object obj, int i) {
        int c = afVar.mo48981c();
        int b = afVar.mo48984b();
        Log.d(TAG, "sourceInfo [periodCount=" + c + ", windowCount=" + b);
        for (int i2 = 0; i2 < Math.min(c, 3); i2++) {
            afVar.m51030a(i2, this.period);
            Log.d(TAG, "  period [" + getTimeString(this.period.m51023a()) + "]");
        }
        if (c > 3) {
            Log.d(TAG, "  ...");
        }
        for (int i3 = 0; i3 < Math.min(b, 3); i3++) {
            afVar.m51028a(i3, this.window);
            Log.d(TAG, "  window [" + getTimeString(this.window.m51003c()) + ", " + this.window.f17305d + ", " + this.window.f17306e + "]");
        }
        if (b > 3) {
            Log.d(TAG, "  ...");
        }
        Log.d(TAG, "]");
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6568t
    public void onLoadError(int i, AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
        printInternalError("loadError", iOException);
    }

    private void printInternalError(String str, Exception exc) {
        Log.e(TAG, "internalError [" + getSessionTimeString() + ", " + str + "]", exc);
    }

    private void printMetadata(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m49943a(); i++) {
            Metadata.Entry a = metadata.m49942a(i);
            if (a instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) a;
                Log.d(TAG, str + String.format("%s: value=%s", textInformationFrame.f19600g, textInformationFrame.f19609b));
            } else if (a instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) a;
                Log.d(TAG, str + String.format("%s: url=%s", urlLinkFrame.f19600g, urlLinkFrame.f19611b));
            } else if (a instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a;
                Log.d(TAG, str + String.format("%s: owner=%s", privFrame.f19600g, privFrame.f19606b));
            } else if (a instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) a;
                Log.d(TAG, str + String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.f19600g, geobFrame.f19596b, geobFrame.f19597c, geobFrame.f19598d));
            } else if (a instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) a;
                Log.d(TAG, str + String.format("%s: mimeType=%s, description=%s", apicFrame.f19600g, apicFrame.f19573b, apicFrame.f19574c));
            } else if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                Log.d(TAG, str + String.format("%s: language=%s, description=%s", commentFrame.f19600g, commentFrame.f19592b, commentFrame.f19593c));
            } else if (a instanceof Id3Frame) {
                Log.d(TAG, str + String.format("%s", ((Id3Frame) a).f19600g));
            } else if (a instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) a;
                Log.d(TAG, str + String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.f19563a, Long.valueOf(eventMessage.f19567e), eventMessage.f19564b));
            }
        }
    }

    private String getSessionTimeString() {
        return getTimeString(SystemClock.elapsedRealtime() - this.startTimeMs);
    }

    private static String getTimeString(long j) {
        return j == C6011c.f17743b ? "?" : TIME_FORMAT.format(((float) j) / 1000.0f);
    }

    private static String getTrackStatusString(AbstractC6687f fVar, TrackGroup trackGroup, int i) {
        return getTrackStatusString((fVar == null || fVar.mo48326f() != trackGroup || fVar.mo48329c(i) == -1) ? false : true);
    }
}
