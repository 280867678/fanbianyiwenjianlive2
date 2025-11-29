package tencent.p774y6;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p650u6.MappingTrackSelector;
import tencent.p650u6.TrackSelection;
import tencent.p650u6.TrackSelectionArray;
import tencent.p679v4.C;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.Format;
import tencent.p679v4.MediaItem;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.Player;
import tencent.p679v4.Timeline;
import tencent.p710w4.AnalyticsListener;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderReuseEvaluation;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaLoadData;
import tencent.p804z5.TrackGroup;
import tencent.p804z5.TrackGroupArray;
import tencent.p805z6.VideoSize;

/* renamed from: tencent.y6.p */
/* loaded from: classes.dex */
public class EventLogger implements AnalyticsListener {

    /* renamed from: e */
    public static final NumberFormat f26367e;

    /* renamed from: a */
    public final MappingTrackSelector f26368a;

    /* renamed from: b */
    public final Timeline.C5791c f26369b = new Timeline.C5791c();

    /* renamed from: c */
    public final Timeline.C5790b f26370c = new Timeline.C5790b();

    /* renamed from: d */
    public final long f26371d = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f26367e = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public EventLogger(MappingTrackSelector iVar, String str) {
        this.f26368a = iVar;
    }

    /* renamed from: c */
    public static String m599c(long j) {
        return j == -9223372036854775807L ? "?" : f26367e.format(((float) j) / 1000.0f);
    }

    /* renamed from: a */
    public final String m601a(AnalyticsListener.C6072a aVar, String str, String str2, Throwable th) {
        String b = m600b(aVar);
        String s = outline.m3603s(outline.m3657I(b, outline.m3657I(str, 2)), str, " [", b);
        if (str2 != null) {
            String valueOf = String.valueOf(s);
            s = outline.m3603s(str2.length() + valueOf.length() + 2, valueOf, ", ", str2);
        }
        String c = Log.m584c(th);
        if (!TextUtils.isEmpty(c)) {
            String valueOf2 = String.valueOf(s);
            String replace = c.replace("\n", "\n  ");
            StringBuilder sb = new StringBuilder(outline.m3657I(replace, valueOf2.length() + 4));
            sb.append(valueOf2);
            sb.append("\n  ");
            sb.append(replace);
            sb.append('\n');
            s = sb.toString();
        }
        return String.valueOf(s).concat("]");
    }

    /* renamed from: b */
    public final String m600b(AnalyticsListener.C6072a aVar) {
        String p = outline.m3609p(18, "window=", aVar.f23305c);
        if (aVar.f23306d != null) {
            String valueOf = String.valueOf(p);
            int b = aVar.f23304b.mo196b(aVar.f23306d.f26999a);
            StringBuilder sb = new StringBuilder(valueOf.length() + 20);
            sb.append(valueOf);
            sb.append(", period=");
            sb.append(b);
            p = sb.toString();
            if (aVar.f23306d.m361a()) {
                String valueOf2 = String.valueOf(p);
                int i = aVar.f23306d.f27000b;
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 21);
                sb2.append(valueOf2);
                sb2.append(", adGroup=");
                sb2.append(i);
                String valueOf3 = String.valueOf(sb2.toString());
                int i2 = aVar.f23306d.f27001c;
                StringBuilder sb3 = new StringBuilder(valueOf3.length() + 16);
                sb3.append(valueOf3);
                sb3.append(", ad=");
                sb3.append(i2);
                p = sb3.toString();
            }
        }
        String c = m599c(aVar.f23303a - this.f26371d);
        String c2 = m599c(aVar.f23307e);
        return outline.m3653M(outline.m3648R(outline.m3657I(p, outline.m3657I(c2, outline.m3657I(c, 23))), "eventTime=", c, ", mediaPos=", c2), ", ", p);
    }

    /* renamed from: d */
    public final void m598d(Metadata aVar, String str) {
        int i = 0;
        while (true) {
            Metadata.AbstractC4477b[] bVarArr = aVar.f17734a;
            if (i < bVarArr.length) {
                String valueOf = String.valueOf(bVarArr[i]);
                StringBuilder sb = new StringBuilder(valueOf.length() + str.length());
                sb.append(str);
                sb.append(valueOf);
                Log.d("ExoPlayer", sb.toString());
                i++;
            } else {
                return;
            }
        }
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioDecoderInitialized(AnalyticsListener.C6072a aVar, String str, long j) {
        Log.d("ExoPlayer", m601a(aVar, "audioDecoderInitialized", str, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioDecoderReleased(AnalyticsListener.C6072a aVar, String str) {
        Log.d("ExoPlayer", m601a(aVar, "audioDecoderReleased", str, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioDisabled(AnalyticsListener.C6072a aVar, DecoderCounters dVar) {
        Log.d("ExoPlayer", m601a(aVar, "audioDisabled", null, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioEnabled(AnalyticsListener.C6072a aVar, DecoderCounters dVar) {
        Log.d("ExoPlayer", m601a(aVar, "audioEnabled", null, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioInputFormatChanged(AnalyticsListener.C6072a aVar, Format y0Var, DecoderReuseEvaluation gVar) {
        Log.d("ExoPlayer", m601a(aVar, "audioInputFormat", Format.m2581d(y0Var), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioUnderrun(AnalyticsListener.C6072a aVar, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder(55);
        sb.append(i);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        Log.e("ExoPlayer", m601a(aVar, "audioTrackUnderrun", sb.toString(), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onBandwidthEstimate(AnalyticsListener.C6072a aVar, int i, long j, long j2) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDownstreamFormatChanged(AnalyticsListener.C6072a aVar, MediaLoadData a0Var) {
        Log.d("ExoPlayer", m601a(aVar, "downstreamFormat", Format.m2581d(a0Var.f26984c), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmKeysLoaded(AnalyticsListener.C6072a aVar) {
        Log.d("ExoPlayer", m601a(aVar, "drmKeysLoaded", null, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmKeysRemoved(AnalyticsListener.C6072a aVar) {
        Log.d("ExoPlayer", m601a(aVar, "drmKeysRemoved", null, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmKeysRestored(AnalyticsListener.C6072a aVar) {
        Log.d("ExoPlayer", m601a(aVar, "drmKeysRestored", null, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmSessionAcquired(AnalyticsListener.C6072a aVar, int i) {
        Log.d("ExoPlayer", m601a(aVar, "drmSessionAcquired", outline.m3609p(17, "state=", i), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmSessionManagerError(AnalyticsListener.C6072a aVar, Exception exc) {
        Log.e("ExoPlayer", m601a(aVar, "internalError", "drmSessionManagerError", exc));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmSessionReleased(AnalyticsListener.C6072a aVar) {
        Log.d("ExoPlayer", m601a(aVar, "drmSessionReleased", null, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDroppedVideoFrames(AnalyticsListener.C6072a aVar, int i, long j) {
        Log.d("ExoPlayer", m601a(aVar, "droppedFrames", Integer.toString(i), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onIsLoadingChanged(AnalyticsListener.C6072a aVar, boolean z) {
        Log.d("ExoPlayer", m601a(aVar, "loading", Boolean.toString(z), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onIsPlayingChanged(AnalyticsListener.C6072a aVar, boolean z) {
        Log.d("ExoPlayer", m601a(aVar, "isPlaying", Boolean.toString(z), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onLoadCanceled(AnalyticsListener.C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onLoadCompleted(AnalyticsListener.C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onLoadError(AnalyticsListener.C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var, IOException iOException, boolean z) {
        Log.e("ExoPlayer", m601a(aVar, "internalError", "loadError", iOException));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onLoadStarted(AnalyticsListener.C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onMediaItemTransition(AnalyticsListener.C6072a aVar, MediaItem d1Var, int i) {
        String b = m600b(aVar);
        String str = i != 0 ? i != 1 ? i != 2 ? i != 3 ? "?" : "PLAYLIST_CHANGED" : "SEEK" : "AUTO" : "REPEAT";
        StringBuilder R = outline.m3648R(str.length() + outline.m3657I(b, 21), "mediaItem [", b, ", reason=", str);
        R.append("]");
        Log.d("ExoPlayer", R.toString());
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onMetadata(AnalyticsListener.C6072a aVar, Metadata aVar2) {
        String valueOf = String.valueOf(m600b(aVar));
        Log.d("ExoPlayer", valueOf.length() != 0 ? "metadata [".concat(valueOf) : new String("metadata ["));
        m598d(aVar2, "  ");
        Log.d("ExoPlayer", "]");
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlayWhenReadyChanged(AnalyticsListener.C6072a aVar, boolean z, int i) {
        String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "?" : "END_OF_MEDIA_ITEM" : "REMOTE" : "AUDIO_BECOMING_NOISY" : "AUDIO_FOCUS_LOSS" : "USER_REQUEST";
        StringBuilder sb = new StringBuilder(str.length() + 7);
        sb.append(z);
        sb.append(", ");
        sb.append(str);
        Log.d("ExoPlayer", m601a(aVar, "playWhenReady", sb.toString(), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlaybackParametersChanged(AnalyticsListener.C6072a aVar, PlaybackParameters m1Var) {
        Log.d("ExoPlayer", m601a(aVar, "playbackParameters", m1Var.toString(), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlaybackStateChanged(AnalyticsListener.C6072a aVar, int i) {
        Log.d("ExoPlayer", m601a(aVar, "state", i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE", null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlaybackSuppressionReasonChanged(AnalyticsListener.C6072a aVar, int i) {
        Log.d("ExoPlayer", m601a(aVar, "playbackSuppressionReason", i != 0 ? i != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS" : "NONE", null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlayerError(AnalyticsListener.C6072a aVar, ExoPlaybackException r0Var) {
        Log.e("ExoPlayer", m601a(aVar, "playerFailed", null, r0Var));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPositionDiscontinuity(AnalyticsListener.C6072a aVar, Player.C5754f fVar, Player.C5754f fVar2, int i) {
        StringBuilder T = outline.m3646T("reason=");
        T.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "?" : "INTERNAL" : "REMOVE" : "SKIP" : "SEEK_ADJUSTMENT" : "SEEK" : "AUTO_TRANSITION");
        T.append(", PositionInfo:old [");
        T.append("window=");
        T.append(fVar.f21978b);
        T.append(", period=");
        T.append(fVar.f21980d);
        T.append(", pos=");
        T.append(fVar.f21981e);
        if (fVar.f21983g != -1) {
            T.append(", contentPos=");
            T.append(fVar.f21982f);
            T.append(", adGroup=");
            T.append(fVar.f21983g);
            T.append(", ad=");
            T.append(fVar.f21984h);
        }
        T.append("], PositionInfo:new [");
        T.append("window=");
        T.append(fVar2.f21978b);
        T.append(", period=");
        T.append(fVar2.f21980d);
        T.append(", pos=");
        T.append(fVar2.f21981e);
        if (fVar2.f21983g != -1) {
            T.append(", contentPos=");
            T.append(fVar2.f21982f);
            T.append(", adGroup=");
            T.append(fVar2.f21983g);
            T.append(", ad=");
            T.append(fVar2.f21984h);
        }
        T.append("]");
        Log.d("ExoPlayer", m601a(aVar, "positionDiscontinuity", T.toString(), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onRenderedFirstFrame(AnalyticsListener.C6072a aVar, Object obj, long j) {
        Log.d("ExoPlayer", m601a(aVar, "renderedFirstFrame", String.valueOf(obj), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onRepeatModeChanged(AnalyticsListener.C6072a aVar, int i) {
        Log.d("ExoPlayer", m601a(aVar, "repeatMode", i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF", null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onShuffleModeChanged(AnalyticsListener.C6072a aVar, boolean z) {
        Log.d("ExoPlayer", m601a(aVar, "shuffleModeEnabled", Boolean.toString(z), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onSkipSilenceEnabledChanged(AnalyticsListener.C6072a aVar, boolean z) {
        Log.d("ExoPlayer", m601a(aVar, "skipSilenceEnabled", Boolean.toString(z), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onStaticMetadataChanged(AnalyticsListener.C6072a aVar, List<Metadata> list) {
        String valueOf = String.valueOf(m600b(aVar));
        Log.d("ExoPlayer", valueOf.length() != 0 ? "staticMetadata [".concat(valueOf) : new String("staticMetadata ["));
        for (int i = 0; i < list.size(); i++) {
            Metadata aVar2 = list.get(i);
            if (aVar2.f17734a.length != 0) {
                StringBuilder sb = new StringBuilder(24);
                sb.append("  Metadata:");
                sb.append(i);
                sb.append(" [");
                Log.d("ExoPlayer", sb.toString());
                m598d(aVar2, "    ");
                Log.d("ExoPlayer", "  ]");
            }
        }
        Log.d("ExoPlayer", "]");
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onSurfaceSizeChanged(AnalyticsListener.C6072a aVar, int i, int i2) {
        StringBuilder sb = new StringBuilder(24);
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        Log.d("ExoPlayer", m601a(aVar, "surfaceSize", sb.toString(), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onTimelineChanged(AnalyticsListener.C6072a aVar, int i) {
        int i2 = aVar.f23304b.mo194i();
        int p = aVar.f23304b.mo191p();
        String b = m600b(aVar);
        String str = i != 0 ? i != 1 ? "?" : "SOURCE_UPDATE" : "PLAYLIST_CHANGED";
        StringBuilder sb = new StringBuilder(str.length() + outline.m3657I(b, 69));
        sb.append("timeline [");
        sb.append(b);
        sb.append(", periodCount=");
        sb.append(i2);
        sb.append(", windowCount=");
        sb.append(p);
        sb.append(", reason=");
        sb.append(str);
        Log.d("ExoPlayer", sb.toString());
        for (int i3 = 0; i3 < Math.min(i2, 3); i3++) {
            aVar.f23304b.m2571f(i3, this.f26370c);
            String c = m599c(C.m2787c(this.f26370c.f22265d));
            StringBuilder sb2 = new StringBuilder(outline.m3657I(c, 11));
            sb2.append("  period [");
            sb2.append(c);
            sb2.append("]");
            Log.d("ExoPlayer", sb2.toString());
        }
        if (i2 > 3) {
            Log.d("ExoPlayer", "  ...");
        }
        for (int i4 = 0; i4 < Math.min(p, 3); i4++) {
            aVar.f23304b.m2567n(i4, this.f26369b);
            String c2 = m599c(this.f26369b.m2559b());
            Timeline.C5791c cVar = this.f26369b;
            boolean z = cVar.f22280h;
            boolean z2 = cVar.f22281i;
            StringBuilder sb3 = new StringBuilder(outline.m3657I(c2, 42));
            sb3.append("  window [");
            sb3.append(c2);
            sb3.append(", seekable=");
            sb3.append(z);
            sb3.append(", dynamic=");
            sb3.append(z2);
            sb3.append("]");
            Log.d("ExoPlayer", sb3.toString());
        }
        if (p > 3) {
            Log.d("ExoPlayer", "  ...");
        }
        Log.d("ExoPlayer", "]");
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onTracksChanged(AnalyticsListener.C6072a aVar, TrackGroupArray r0Var, TrackSelectionArray kVar) {
        EventLogger pVar;
        String str;
        EventLogger pVar2 = this;
        MappingTrackSelector iVar = pVar2.f26368a;
        MappingTrackSelector.C5578a aVar2 = iVar != null ? iVar.f21181c : null;
        if (aVar2 == null) {
            Log.d("ExoPlayer", pVar2.m601a(aVar, "tracks", "[]", null));
            return;
        }
        String valueOf = String.valueOf(m600b(aVar));
        Log.d("ExoPlayer", valueOf.length() != 0 ? "tracks [".concat(valueOf) : new String("tracks ["));
        int i = aVar2.f21182a;
        int i2 = 0;
        while (true) {
            String str2 = "    Group:";
            String str3 = " [";
            if (i2 < i) {
                TrackGroupArray r0Var2 = aVar2.f21185d[i2];
                i = i;
                TrackSelection jVar = kVar.f21190b[i2];
                if (r0Var2.f27210a == 0) {
                    String str4 = aVar2.f21183b[i2];
                    StringBuilder sb = new StringBuilder(outline.m3657I(str4, 5));
                    sb.append("  ");
                    sb.append(str4);
                    sb.append(" []");
                    Log.d("ExoPlayer", sb.toString());
                    pVar = pVar2;
                } else {
                    String str5 = aVar2.f21183b[i2];
                    StringBuilder sb2 = new StringBuilder(outline.m3657I(str5, 4));
                    sb2.append("  ");
                    sb2.append(str5);
                    sb2.append(str3);
                    Log.d("ExoPlayer", sb2.toString());
                    for (int i3 = 0; i3 < r0Var2.f27210a; i3++) {
                        TrackGroup q0Var = r0Var2.f27211b[i3];
                        int i4 = q0Var.f27205a;
                        int a = aVar2.m3089a(i2, i3, false);
                        r0Var2 = r0Var2;
                        if (i4 < 2) {
                            str = "N/A";
                        } else if (a == 0) {
                            str = "NO";
                        } else if (a == 8) {
                            str = "YES_NOT_SEAMLESS";
                        } else if (a == 16) {
                            str = "YES";
                        } else {
                            throw new IllegalStateException();
                        }
                        StringBuilder sb3 = new StringBuilder(str.length() + 44);
                        sb3.append(str2);
                        sb3.append(i3);
                        sb3.append(", adaptive_supported=");
                        sb3.append(str);
                        sb3.append(str3);
                        Log.d("ExoPlayer", sb3.toString());
                        for (int i5 = 0; i5 < q0Var.f27205a; i5++) {
                            String str6 = jVar != null && jVar.mo3084l() == q0Var && jVar.mo3083t(i5) != -1 ? "[X]" : "[ ]";
                            String a2 = C.m2789a(aVar2.m3088b(i2, i3, i5));
                            str3 = str3;
                            String d = Format.m2581d(q0Var.f27206b[i5]);
                            q0Var = q0Var;
                            str2 = str2;
                            StringBuilder sb4 = new StringBuilder(a2.length() + outline.m3657I(d, str6.length() + 38));
                            sb4.append("      ");
                            sb4.append(str6);
                            sb4.append(" Track:");
                            sb4.append(i5);
                            sb4.append(", ");
                            sb4.append(d);
                            sb4.append(", supported=");
                            sb4.append(a2);
                            Log.d("ExoPlayer", sb4.toString());
                        }
                        Log.d("ExoPlayer", "    ]");
                    }
                    if (jVar != null) {
                        for (int i6 = 0; i6 < jVar.length(); i6++) {
                            Metadata aVar3 = jVar.mo3087d(i6).f22203j;
                            if (aVar3 != null) {
                                Log.d("ExoPlayer", "    Metadata [");
                                pVar = this;
                                pVar.m598d(aVar3, "      ");
                                Log.d("ExoPlayer", "    ]");
                                break;
                            }
                        }
                    }
                    pVar = this;
                    Log.d("ExoPlayer", "  ]");
                }
                i2++;
                pVar2 = pVar;
            } else {
                String str7 = str2;
                String str8 = str3;
                TrackGroupArray r0Var3 = aVar2.f21188g;
                if (r0Var3.f27210a > 0) {
                    Log.d("ExoPlayer", "  Unmapped [");
                    int i7 = 0;
                    while (i7 < r0Var3.f27210a) {
                        StringBuilder sb5 = new StringBuilder(23);
                        String str9 = str7;
                        sb5.append(str9);
                        sb5.append(i7);
                        String str10 = str8;
                        sb5.append(str10);
                        Log.d("ExoPlayer", sb5.toString());
                        TrackGroup q0Var2 = r0Var3.f27211b[i7];
                        for (int i8 = 0; i8 < q0Var2.f27205a; i8++) {
                            String a3 = C.m2789a(0);
                            String d2 = Format.m2581d(q0Var2.f27206b[i8]);
                            r0Var3 = r0Var3;
                            str9 = str9;
                            StringBuilder sb6 = new StringBuilder(a3.length() + outline.m3657I(d2, 41));
                            sb6.append("      ");
                            sb6.append("[ ]");
                            sb6.append(" Track:");
                            sb6.append(i8);
                            sb6.append(", ");
                            sb6.append(d2);
                            sb6.append(", supported=");
                            sb6.append(a3);
                            Log.d("ExoPlayer", sb6.toString());
                        }
                        r0Var3 = r0Var3;
                        str7 = str9;
                        Log.d("ExoPlayer", "    ]");
                        i7++;
                        str8 = str10;
                    }
                    Log.d("ExoPlayer", "  ]");
                }
                Log.d("ExoPlayer", "]");
                return;
            }
        }
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onUpstreamDiscarded(AnalyticsListener.C6072a aVar, MediaLoadData a0Var) {
        Log.d("ExoPlayer", m601a(aVar, "upstreamDiscarded", Format.m2581d(a0Var.f26984c), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoDecoderInitialized(AnalyticsListener.C6072a aVar, String str, long j) {
        Log.d("ExoPlayer", m601a(aVar, "videoDecoderInitialized", str, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoDecoderReleased(AnalyticsListener.C6072a aVar, String str) {
        Log.d("ExoPlayer", m601a(aVar, "videoDecoderReleased", str, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoDisabled(AnalyticsListener.C6072a aVar, DecoderCounters dVar) {
        Log.d("ExoPlayer", m601a(aVar, "videoDisabled", null, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoEnabled(AnalyticsListener.C6072a aVar, DecoderCounters dVar) {
        Log.d("ExoPlayer", m601a(aVar, "videoEnabled", null, null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoInputFormatChanged(AnalyticsListener.C6072a aVar, Format y0Var, DecoderReuseEvaluation gVar) {
        Log.d("ExoPlayer", m601a(aVar, "videoInputFormat", Format.m2581d(y0Var), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoSizeChanged(AnalyticsListener.C6072a aVar, VideoSize zVar) {
        int i = zVar.f27379a;
        int i2 = zVar.f27380b;
        StringBuilder sb = new StringBuilder(24);
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        Log.d("ExoPlayer", m601a(aVar, "videoSize", sb.toString(), null));
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVolumeChanged(AnalyticsListener.C6072a aVar, float f) {
        Log.d("ExoPlayer", m601a(aVar, "volume", Float.toString(f), null));
    }
}
