package p485tv.danmaku.ijk.media.exo2.demo;

import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.video.AbstractC4614z;
import com.google.android.exoplayer2.video.C4613y;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2176l1;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1705s;
import p063c.p118i.p119a.p120a.p122c2.C1704r;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2100f;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2106a;
import p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2135i;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2120b;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2128f;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2130g;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2140l;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2142m;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2144n;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2202f0;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2403j;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2405k;
import p063c.p118i.p119a.p120a.p164o2.C2406l;

/* renamed from: tv.danmaku.ijk.media.exo2.demo.EventLogger */
/* loaded from: classes2.dex */
public final class EventLogger implements AbstractC2183m1.AbstractC2184a, AbstractC2100f, AbstractC1705s, AbstractC4614z, AbstractC2204g0 {
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final String TAG = "EventLogger";
    private static final NumberFormat TIME_FORMAT;
    private final AbstractC2403j trackSelector;
    private final AbstractC2521y1.C2524c window = new AbstractC2521y1.C2524c();
    private final AbstractC2521y1.C2523b period = new AbstractC2521y1.C2523b();
    private final long startTimeMs = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        TIME_FORMAT = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public EventLogger(AbstractC2403j abstractC2403j) {
        this.trackSelector = abstractC2403j;
    }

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

    private String getSessionTimeString() {
        return getTimeString(SystemClock.elapsedRealtime() - this.startTimeMs);
    }

    private static String getStateString(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "E" : "R" : "B" : "I";
    }

    private static String getTimeString(long j) {
        return j == -9223372036854775807L ? "?" : TIME_FORMAT.format(((float) j) / 1000.0f);
    }

    private static String getTrackStatusString(AbstractC2405k abstractC2405k, C2244r0 c2244r0, int i) {
        return getTrackStatusString((abstractC2405k == null || abstractC2405k.mo8742a() != c2244r0 || abstractC2405k.mo8756t(i) == -1) ? false : true);
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void printInternalError(String str, Exception exc) {
        Log.e(TAG, "internalError [" + getSessionTimeString() + ", " + str + "]", exc);
    }

    private void printMetadata(C2092a c2092a, String str) {
        StringBuilder sb;
        String format;
        for (int i = 0; i < c2092a.mo7970E(); i++) {
            C2092a.AbstractC2094b mo7969D = c2092a.mo7969D(i);
            if (mo7969D instanceof C2142m) {
                C2142m c2142m = (C2142m) mo7969D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: value=%s", c2142m.f9279a, c2142m.f9291c);
            } else if (mo7969D instanceof C2144n) {
                C2144n c2144n = (C2144n) mo7969D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: url=%s", c2144n.f9279a, c2144n.f9293c);
            } else if (mo7969D instanceof C2140l) {
                C2140l c2140l = (C2140l) mo7969D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: owner=%s", c2140l.f9279a, c2140l.f9288b);
            } else if (mo7969D instanceof C2130g) {
                C2130g c2130g = (C2130g) mo7969D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: mimeType=%s, filename=%s, description=%s", c2130g.f9279a, c2130g.f9270b, c2130g.f9271c, c2130g.f9272d);
            } else if (mo7969D instanceof C2120b) {
                C2120b c2120b = (C2120b) mo7969D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: mimeType=%s, description=%s", c2120b.f9279a, c2120b.f9251b, c2120b.f9252c);
            } else if (mo7969D instanceof C2128f) {
                C2128f c2128f = (C2128f) mo7969D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: language=%s, description=%s", c2128f.f9279a, c2128f.f9267b, c2128f.f9268c);
            } else if (mo7969D instanceof AbstractC2135i) {
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s", ((AbstractC2135i) mo7969D).f9279a);
            } else if (mo7969D instanceof C2106a) {
                C2106a c2106a = (C2106a) mo7969D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("EMSG: scheme=%s, id=%d, value=%s", c2106a.f9220c, Long.valueOf(c2106a.f9223f), c2106a.f9221d);
            }
            sb.append(format);
            Log.d(TAG, sb.toString());
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public void onAudioDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "audioDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(String str) {
        C1704r.m8160a(this, str);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public void onAudioDisabled(C1746d c1746d) {
        Log.d(TAG, "audioDisabled [" + getSessionTimeString() + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public void onAudioEnabled(C1746d c1746d) {
        Log.d(TAG, "audioEnabled [" + getSessionTimeString() + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public void onAudioInputFormatChanged(C2503v0 c2503v0) {
        Log.d(TAG, "audioFormatChanged [" + getSessionTimeString() + ", " + C2503v0.m12347F(c2503v0) + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(C2503v0 c2503v0, C1750g c1750g) {
        C1704r.m8162c(this, c2503v0, c1750g);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(long j) {
        C1704r.m8163d(this, j);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public /* bridge */ /* synthetic */ void onAudioSinkError(Exception exc) {
        C1704r.m8164e(this, exc);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public /* bridge */ /* synthetic */ void onAudioUnderrun(int i, long j, long j2) {
        C1704r.m8165f(this, i, j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(int i, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0) {
        C2202f0.m10499a(this, i, c2199a, c2189a0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public void onDroppedFrames(int i, long j) {
        Log.d(TAG, "droppedFrames [" + getSessionTimeString() + ", " + i + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2183m1 abstractC2183m1, AbstractC2183m1.C2185b c2185b) {
        C2176l1.m10372a(this, abstractC2183m1, c2185b);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* bridge */ /* synthetic */ void mo32896x285eed75(boolean z) {
        C2176l1.m10373b(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* bridge */ /* synthetic */ void mo32895x87d9a236(boolean z) {
        C2176l1.m10374c(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        C2176l1.m10375d(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        C2176l1.m10376e(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public /* bridge */ /* synthetic */ void onLoadCanceled(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
        C2202f0.m10500b(this, i, c2199a, c2279w, c2189a0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public /* bridge */ /* synthetic */ void onLoadCompleted(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
        C2202f0.m10501c(this, i, c2199a, c2279w, c2189a0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public /* bridge */ /* synthetic */ void onLoadError(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0, IOException iOException, boolean z) {
        C2202f0.m10502d(this, i, c2199a, c2279w, c2189a0, iOException, z);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public /* bridge */ /* synthetic */ void onLoadStarted(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
        C2202f0.m10503e(this, i, c2199a, c2279w, c2189a0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onLoadingChanged(boolean z) {
        Log.d(TAG, "loading [" + z + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onMediaItemTransition(C1585a1 c1585a1, int i) {
        C2176l1.m10378g(this, c1585a1, i);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2100f
    public void onMetadata(C2092a c2092a) {
        Log.d(TAG, "onMetadata [");
        printMetadata(c2092a, "  ");
        Log.d(TAG, "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        C2176l1.m10379h(this, z, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onPlaybackParametersChanged(C2048j1 c2048j1) {
        Log.d(TAG, "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(c2048j1.f9031b), Float.valueOf(c2048j1.f9032c)));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
        C2176l1.m10381j(this, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo32894x54c8497(int i) {
        C2176l1.m10382k(this, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onPlayerError(C2414p0 c2414p0) {
        Log.e(TAG, "playerFailed [" + getSessionTimeString() + "]", c2414p0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onPlayerStateChanged(boolean z, int i) {
        Log.d(TAG, "state [" + getSessionTimeString() + ", " + z + ", " + getStateString(i) + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onPositionDiscontinuity(int i) {
        Log.d(TAG, "positionDiscontinuity [" + getDiscontinuityReasonString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public void onRenderedFirstFrame(Surface surface) {
        Log.d(TAG, "renderedFirstFrame [" + surface + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onRepeatModeChanged(int i) {
        Log.d(TAG, "repeatMode [" + getRepeatModeString(i) + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onSeekProcessed() {
        Log.d(TAG, "seekProcessed");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onShuffleModeEnabledChanged(boolean z) {
        Log.d(TAG, "shuffleModeEnabled [" + z + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        C1704r.m8166g(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(List<C2092a> list) {
        C2176l1.m10389r(this, list);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, int i) {
        C2176l1.m10390s(this, abstractC2521y1, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onTimelineChanged(AbstractC2521y1 abstractC2521y1, Object obj, int i) {
        int mo8451i = abstractC2521y1.mo8451i();
        int mo8452p = abstractC2521y1.mo8452p();
        Log.d(TAG, "sourceInfo [periodCount=" + mo8451i + ", windowCount=" + mo8452p);
        for (int i2 = 0; i2 < Math.min(mo8451i, 3); i2++) {
            abstractC2521y1.mo9117f(i2, this.period);
            Log.d(TAG, "  period [" + getTimeString(this.period.mo9132h()) + "]");
        }
        if (mo8451i > 3) {
            Log.d(TAG, "  ...");
        }
        for (int i3 = 0; i3 < Math.min(mo8452p, 3); i3++) {
            abstractC2521y1.mo9121n(i3, this.window);
            Log.d(TAG, "  window [" + getTimeString(this.window.mo9145d()) + ", " + this.window.f10813j + ", " + this.window.f10814k + "]");
        }
        if (mo8452p > 3) {
            Log.d(TAG, "  ...");
        }
        Log.d(TAG, "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onTracksChanged(C2247s0 c2247s0, C2406l c2406l) {
        String str;
        AbstractC2403j.C2404a mo8807g = this.trackSelector.mo8807g();
        if (mo8807g == null) {
            str = "Tracks []";
        } else {
            Log.d(TAG, "Tracks [");
            boolean z = false;
            int i = 0;
            while (i < mo8807g.mo8810c()) {
                C2247s0 mo8812e = mo8807g.mo8812e(i);
                AbstractC2405k mo8815a = c2406l.mo8815a(i);
                if (mo8812e.f9634b > 0) {
                    Log.d(TAG, "  Renderer:" + i + " [");
                    int i2 = 0;
                    while (i2 < mo8812e.f9634b) {
                        C2244r0 mo8468l = mo8812e.mo8468l(i2);
                        C2247s0 c2247s02 = mo8812e;
                        String adaptiveSupportString = getAdaptiveSupportString(mo8468l.f9622a, mo8807g.mo8808a(i, i2, z));
                        Log.d(TAG, "    Group:" + i2 + ", adaptive_supported=" + adaptiveSupportString + " [");
                        for (int i3 = 0; i3 < mo8468l.f9622a; i3++) {
                            getTrackStatusString(mo8815a, mo8468l, i3);
                        }
                        Log.d(TAG, "    ]");
                        i2++;
                        mo8812e = c2247s02;
                        z = false;
                    }
                    if (mo8815a != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= mo8815a.length()) {
                                break;
                            }
                            C2092a c2092a = mo8815a.mo8747g(i4).f10660j;
                            if (c2092a != null) {
                                Log.d(TAG, "    Metadata [");
                                printMetadata(c2092a, "      ");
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
            C2247s0 mo8814g = mo8807g.mo8814g();
            if (mo8814g.f9634b > 0) {
                Log.d(TAG, "  Renderer:None [");
                for (int i5 = 0; i5 < mo8814g.f9634b; i5++) {
                    Log.d(TAG, "    Group:" + i5 + " [");
                    C2244r0 mo8468l2 = mo8814g.mo8468l(i5);
                    for (int i6 = 0; i6 < mo8468l2.f9622a; i6++) {
                        String trackStatusString = getTrackStatusString(false);
                        String formatSupportString = getFormatSupportString(0);
                        Log.d(TAG, "      " + trackStatusString + " Track:" + i6 + ", " + C2503v0.m12347F(mo8468l2.mo8457l(i6)) + ", supported=" + formatSupportString);
                    }
                    Log.d(TAG, "    ]");
                }
                Log.d(TAG, "  ]");
            }
            str = "]";
        }
        Log.d(TAG, str);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(int i, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0) {
        C2202f0.m10504f(this, i, c2199a, c2189a0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public void onVideoDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "videoDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(String str) {
        C4613y.m19992a(this, str);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public void onVideoDisabled(C1746d c1746d) {
        Log.d(TAG, "videoDisabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public void onVideoEnabled(C1746d c1746d) {
        Log.d(TAG, "videoEnabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(long j, int i) {
        C4613y.m19993b(this, j, i);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public void onVideoInputFormatChanged(C2503v0 c2503v0) {
        Log.d(TAG, "videoFormatChanged [" + getSessionTimeString() + ", " + C2503v0.m12347F(c2503v0) + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(C2503v0 c2503v0, C1750g c1750g) {
        C4613y.m19995d(this, c2503v0, c1750g);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        Log.d(TAG, "videoSizeChanged [" + i + ", " + i2 + "]");
    }
}
