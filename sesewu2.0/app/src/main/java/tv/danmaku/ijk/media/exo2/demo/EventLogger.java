package tv.danmaku.ijk.media.exo2.demo;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import tencent.p025a5.DeviceInfo;
import tencent.p340k6.Cue;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataOutput;
import tencent.p583s1.outline;
import tencent.p587s5.EventMessage;
import tencent.p650u6.MappingTrackSelector;
import tencent.p650u6.TrackSelection;
import tencent.p650u6.TrackSelectionArray;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.Format;
import tencent.p679v4.MediaItem;
import tencent.p679v4.MediaMetadata;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.Player;
import tencent.p679v4.Timeline;
import tencent.p680v5.ApicFrame;
import tencent.p680v5.CommentFrame;
import tencent.p680v5.GeobFrame;
import tencent.p680v5.Id3Frame;
import tencent.p680v5.PrivFrame;
import tencent.p680v5.TextInformationFrame;
import tencent.p680v5.UrlLinkFrame;
import tencent.p741x4.AudioAttributes;
import tencent.p741x4.AudioRendererEventListener;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderReuseEvaluation;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaLoadData;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;
import tencent.p805z6.VideoRendererEventListener;
import tencent.p805z6.VideoSize;

/* loaded from: classes.dex */
public final class EventLogger implements Player.AbstractC5753e, MetadataOutput, AudioRendererEventListener, VideoRendererEventListener, MediaSourceEventListener {
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final String TAG = "EventLogger";
    private static final NumberFormat TIME_FORMAT;
    private final MappingTrackSelector trackSelector;
    private final Timeline.C5791c window = new Timeline.C5791c();
    private final Timeline.C5790b period = new Timeline.C5790b();
    private final long startTimeMs = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        TIME_FORMAT = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public EventLogger(MappingTrackSelector iVar) {
        this.trackSelector = iVar;
    }

    private static String getAdaptiveSupportString(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    private static String getDiscontinuityReasonString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 5 ? "?" : "INTERNAL" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
    }

    private static String getFormatSupportString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "YES" : "NO_EXCEEDS_CAPABILITIES" : "NO_UNSUPPORTED_DRM" : "NO_UNSUPPORTED_TYPE" : "NO";
    }

    private static String getRepeatModeString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    private String getSessionTimeString() {
        return getTimeString(SystemClock.elapsedRealtime() - this.startTimeMs);
    }

    private static String getStateString(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "E" : "R" : "B" : "I";
    }

    private static String getTimeString(long j) {
        return j == -9223372036854775807L ? "?" : TIME_FORMAT.format(((float) j) / 1000.0f);
    }

    private static String getTrackStatusString(TrackSelection jVar, TrackGroup q0Var, int i) {
        return getTrackStatusString((jVar == null || jVar.mo3084l() != q0Var || jVar.mo3083t(i) == -1) ? false : true);
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void printMetadata(Metadata aVar, String str) {
        int i = 0;
        while (true) {
            Metadata.AbstractC4477b[] bVarArr = aVar.f17734a;
            if (i < bVarArr.length) {
                Metadata.AbstractC4477b bVar = bVarArr[i];
                if (bVar instanceof TextInformationFrame) {
                    TextInformationFrame mVar = (TextInformationFrame) bVar;
                    StringBuilder T = outline.m3646T(str);
                    T.append(String.format("%s: value=%s", mVar.f22319a, mVar.f22331c));
                    Log.d(TAG, T.toString());
                } else if (bVar instanceof UrlLinkFrame) {
                    UrlLinkFrame nVar = (UrlLinkFrame) bVar;
                    StringBuilder T2 = outline.m3646T(str);
                    T2.append(String.format("%s: url=%s", nVar.f22319a, nVar.f22333c));
                    Log.d(TAG, T2.toString());
                } else if (bVar instanceof PrivFrame) {
                    PrivFrame lVar = (PrivFrame) bVar;
                    StringBuilder T3 = outline.m3646T(str);
                    T3.append(String.format("%s: owner=%s", lVar.f22319a, lVar.f22328b));
                    Log.d(TAG, T3.toString());
                } else if (bVar instanceof GeobFrame) {
                    GeobFrame gVar = (GeobFrame) bVar;
                    StringBuilder T4 = outline.m3646T(str);
                    T4.append(String.format("%s: mimeType=%s, filename=%s, description=%s", gVar.f22319a, gVar.f22310b, gVar.f22311c, gVar.f22312d));
                    Log.d(TAG, T4.toString());
                } else if (bVar instanceof ApicFrame) {
                    ApicFrame bVar2 = (ApicFrame) bVar;
                    StringBuilder T5 = outline.m3646T(str);
                    T5.append(String.format("%s: mimeType=%s, description=%s", bVar2.f22319a, bVar2.f22291b, bVar2.f22292c));
                    Log.d(TAG, T5.toString());
                } else if (bVar instanceof CommentFrame) {
                    CommentFrame fVar = (CommentFrame) bVar;
                    StringBuilder T6 = outline.m3646T(str);
                    T6.append(String.format("%s: language=%s, description=%s", fVar.f22319a, fVar.f22307b, fVar.f22308c));
                    Log.d(TAG, T6.toString());
                } else if (bVar instanceof Id3Frame) {
                    StringBuilder T7 = outline.m3646T(str);
                    T7.append(String.format("%s", ((Id3Frame) bVar).f22319a));
                    Log.d(TAG, T7.toString());
                } else if (bVar instanceof EventMessage) {
                    EventMessage aVar2 = (EventMessage) bVar;
                    StringBuilder T8 = outline.m3646T(str);
                    T8.append(String.format("EMSG: scheme=%s, id=%d, value=%s", aVar2.f20113a, Long.valueOf(aVar2.f20116d), aVar2.f20114b));
                    Log.d(TAG, T8.toString());
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void onAudioAttributesChanged(AudioAttributes oVar) {
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioCodecError(Exception exc) {
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioDecoderInitialized(String str, long j, long j2) {
        StringBuilder T = outline.m3646T("audioDecoderInitialized [");
        T.append(getSessionTimeString());
        T.append(", ");
        T.append(str);
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioDecoderReleased(String str) {
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioDisabled(DecoderCounters dVar) {
        StringBuilder T = outline.m3646T("audioDisabled [");
        T.append(getSessionTimeString());
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioEnabled(DecoderCounters dVar) {
        StringBuilder T = outline.m3646T("audioEnabled [");
        T.append(getSessionTimeString());
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    @Deprecated
    public void onAudioInputFormatChanged(Format y0Var) {
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioInputFormatChanged(Format y0Var, DecoderReuseEvaluation gVar) {
        StringBuilder T = outline.m3646T("audioFormatChanged [");
        T.append(getSessionTimeString());
        T.append(", ");
        T.append(Format.m2581d(y0Var));
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioPositionAdvancing(long j) {
    }

    public void onAudioSessionIdChanged(int i) {
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioSinkError(Exception exc) {
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public void onAudioUnderrun(int i, long j, long j2) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onAvailableCommandsChanged(Player.C5749b bVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p340k6.TextOutput
    public void onCues(List<Cue> list) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p025a5.DeviceListener
    public void onDeviceInfoChanged(DeviceInfo aVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p025a5.DeviceListener
    public void onDeviceVolumeChanged(int i, boolean z) {
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public void onDownstreamFormatChanged(int i, AbstractC7134d0.C7135a aVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onDroppedFrames(int i, long j) {
        StringBuilder T = outline.m3646T("droppedFrames [");
        T.append(getSessionTimeString());
        T.append(", ");
        T.append(i);
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onEvents(Player o1Var, Player.C5752d dVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onIsLoadingChanged(boolean z) {
        Log.d(TAG, "loading [" + z + "]");
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onIsPlayingChanged(boolean z) {
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public void onLoadCanceled(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public void onLoadCompleted(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public void onLoadError(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var, IOException iOException, boolean z) {
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public void onLoadStarted(int i, AbstractC7134d0.C7135a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onLoadingChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onMediaItemTransition(MediaItem d1Var, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onMediaMetadataChanged(MediaMetadata e1Var) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p525q5.MetadataOutput
    public void onMetadata(Metadata aVar) {
        Log.d(TAG, "onMetadata [");
        printMetadata(aVar, "  ");
        Log.d(TAG, "]");
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onPlayWhenReadyChanged(boolean z, int i) {
        StringBuilder T = outline.m3646T("state [");
        T.append(getSessionTimeString());
        T.append(", ");
        T.append(z);
        T.append(", ");
        T.append(getStateString(i));
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackParametersChanged(PlaybackParameters m1Var) {
        StringBuilder T = outline.m3646T("playbackParameters ");
        T.append(String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(m1Var.f21943a), Float.valueOf(m1Var.f21944b)));
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackStateChanged(int i) {
        StringBuilder T = outline.m3646T("state [");
        T.append(getSessionTimeString());
        T.append(", ");
        T.append(getStateString(i));
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackSuppressionReasonChanged(int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlayerError(ExoPlaybackException r0Var) {
        StringBuilder T = outline.m3646T("playerFailed [");
        T.append(getSessionTimeString());
        T.append("]");
        Log.e(TAG, T.toString(), r0Var);
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onPlayerStateChanged(boolean z, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onPositionDiscontinuity(int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onPositionDiscontinuity(Player.C5754f fVar, Player.C5754f fVar2, int i) {
        StringBuilder T = outline.m3646T("positionDiscontinuity [");
        T.append(getDiscontinuityReasonString(i));
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onRenderedFirstFrame() {
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onRenderedFirstFrame(Object obj, long j) {
        Log.d(TAG, "renderedFirstFrame [" + obj + "]");
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onRepeatModeChanged(int i) {
        StringBuilder T = outline.m3646T("repeatMode [");
        T.append(getRepeatModeString(i));
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onSeekProcessed() {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onShuffleModeEnabledChanged(boolean z) {
        Log.d(TAG, "shuffleModeEnabled [" + z + "]");
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p741x4.AudioListener
    public void onSkipSilenceEnabledChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onStaticMetadataChanged(List<Metadata> list) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onSurfaceSizeChanged(int i, int i2) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onTimelineChanged(Timeline z1Var, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onTimelineChanged(Timeline z1Var, Object obj, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onTracksChanged(TrackGroupArray r0Var, TrackSelectionArray kVar) {
        MappingTrackSelector.C5578a aVar = this.trackSelector.f21181c;
        if (aVar == null) {
            Log.d(TAG, "Tracks []");
            return;
        }
        Log.d(TAG, "Tracks [");
        boolean z = false;
        int i = 0;
        while (i < aVar.f21182a) {
            TrackGroupArray r0Var2 = aVar.f21185d[i];
            TrackSelection jVar = kVar.f21190b[i];
            if (r0Var2.f27210a > 0) {
                Log.d(TAG, "  Renderer:" + i + " [");
                int i2 = z;
                while (i2 < r0Var2.f27210a) {
                    TrackGroup q0Var = r0Var2.f27211b[i2];
                    r0Var2 = r0Var2;
                    Log.d(TAG, "    Group:" + i2 + ", adaptive_supported=" + getAdaptiveSupportString(q0Var.f27205a, aVar.m3089a(i, i2, z)) + " [");
                    for (int i3 = 0; i3 < q0Var.f27205a; i3++) {
                        getTrackStatusString(jVar, q0Var, i3);
                    }
                    Log.d(TAG, "    ]");
                    i2++;
                    z = false;
                }
                if (jVar != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= jVar.length()) {
                            break;
                        }
                        Metadata aVar2 = jVar.mo3087d(i4).f22203j;
                        if (aVar2 != null) {
                            Log.d(TAG, "    Metadata [");
                            printMetadata(aVar2, "      ");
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
        TrackGroupArray r0Var3 = aVar.f21188g;
        if (r0Var3.f27210a > 0) {
            Log.d(TAG, "  Renderer:None [");
            for (int i5 = 0; i5 < r0Var3.f27210a; i5++) {
                Log.d(TAG, "    Group:" + i5 + " [");
                TrackGroup q0Var2 = r0Var3.f27211b[i5];
                for (int i6 = 0; i6 < q0Var2.f27205a; i6++) {
                    Log.d(TAG, "      " + getTrackStatusString(false) + " Track:" + i6 + ", " + Format.m2581d(q0Var2.f27206b[i6]) + ", supported=" + getFormatSupportString(0));
                }
                Log.d(TAG, "    ]");
            }
            Log.d(TAG, "  ]");
        }
        Log.d(TAG, "]");
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public void onUpstreamDiscarded(int i, AbstractC7134d0.C7135a aVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onVideoCodecError(Exception exc) {
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onVideoDecoderInitialized(String str, long j, long j2) {
        StringBuilder T = outline.m3646T("videoDecoderInitialized [");
        T.append(getSessionTimeString());
        T.append(", ");
        T.append(str);
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onVideoDecoderReleased(String str) {
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onVideoDisabled(DecoderCounters dVar) {
        StringBuilder T = outline.m3646T("videoDisabled [");
        T.append(getSessionTimeString());
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onVideoEnabled(DecoderCounters dVar) {
        StringBuilder T = outline.m3646T("videoEnabled [");
        T.append(getSessionTimeString());
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onVideoFrameProcessingOffset(long j, int i) {
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    @Deprecated
    public void onVideoInputFormatChanged(Format y0Var) {
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public void onVideoInputFormatChanged(Format y0Var, DecoderReuseEvaluation gVar) {
        StringBuilder T = outline.m3646T("videoFormatChanged [");
        T.append(getSessionTimeString());
        T.append(", ");
        T.append(Format.m2581d(y0Var));
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p805z6.VideoListener
    @Deprecated
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onVideoSizeChanged(VideoSize zVar) {
        StringBuilder T = outline.m3646T("videoSizeChanged [");
        T.append(zVar.f27379a);
        T.append(", ");
        T.append(zVar.f27380b);
        T.append("]");
        Log.d(TAG, T.toString());
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p741x4.AudioListener
    public void onVolumeChanged(float f) {
    }
}
