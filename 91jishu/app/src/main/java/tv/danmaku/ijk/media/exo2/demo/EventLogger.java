package tv.danmaku.ijk.media.exo2.demo;

import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.video.AbstractC4636z;
import com.google.android.exoplayer2.video.C4635y;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2194l1;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1723s;
import p063c.p118i.p119a.p120a.p122c2.C1722r;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2118f;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2124a;
import p063c.p118i.p119a.p120a.p142k2.p147m.AbstractC2153i;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2138b;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2146f;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2148g;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2158l;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2160m;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2162n;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2220f0;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2421j;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2423k;
import p063c.p118i.p119a.p120a.p164o2.C2424l;

/* loaded from: classes2.dex */
public final class EventLogger implements AbstractC2201m1.AbstractC2202a, AbstractC2118f, AbstractC1723s, AbstractC4636z, AbstractC2222g0 {
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final String TAG = "EventLogger";
    private static final NumberFormat TIME_FORMAT;
    private final AbstractC2421j trackSelector;
    private final AbstractC2539y1.C2542c window = new AbstractC2539y1.C2542c();
    private final AbstractC2539y1.C2541b period = new AbstractC2539y1.C2541b();
    private final long startTimeMs = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        TIME_FORMAT = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public EventLogger(AbstractC2421j abstractC2421j) {
        this.trackSelector = abstractC2421j;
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

    private static String getTrackStatusString(AbstractC2423k abstractC2423k, C2262r0 c2262r0, int i) {
        return getTrackStatusString((abstractC2423k == null || abstractC2423k.mo17669a() != c2262r0 || abstractC2423k.mo17665t(i) == -1) ? false : true);
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void printInternalError(String str, Exception exc) {
        Log.e(TAG, "internalError [" + getSessionTimeString() + ", " + str + "]", exc);
    }

    private void printMetadata(C2110a c2110a, String str) {
        StringBuilder sb;
        String format;
        for (int i = 0; i < c2110a.m18638E(); i++) {
            C2110a.AbstractC2112b m18639D = c2110a.m18639D(i);
            if (m18639D instanceof C2160m) {
                C2160m c2160m = (C2160m) m18639D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: value=%s", c2160m.f9285a, c2160m.f9297c);
            } else if (m18639D instanceof C2162n) {
                C2162n c2162n = (C2162n) m18639D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: url=%s", c2162n.f9285a, c2162n.f9299c);
            } else if (m18639D instanceof C2158l) {
                C2158l c2158l = (C2158l) m18639D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: owner=%s", c2158l.f9285a, c2158l.f9294b);
            } else if (m18639D instanceof C2148g) {
                C2148g c2148g = (C2148g) m18639D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: mimeType=%s, filename=%s, description=%s", c2148g.f9285a, c2148g.f9276b, c2148g.f9277c, c2148g.f9278d);
            } else if (m18639D instanceof C2138b) {
                C2138b c2138b = (C2138b) m18639D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: mimeType=%s, description=%s", c2138b.f9285a, c2138b.f9257b, c2138b.f9258c);
            } else if (m18639D instanceof C2146f) {
                C2146f c2146f = (C2146f) m18639D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: language=%s, description=%s", c2146f.f9285a, c2146f.f9273b, c2146f.f9274c);
            } else if (m18639D instanceof AbstractC2153i) {
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s", ((AbstractC2153i) m18639D).f9285a);
            } else if (m18639D instanceof C2124a) {
                C2124a c2124a = (C2124a) m18639D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("EMSG: scheme=%s, id=%d, value=%s", c2124a.f9226c, Long.valueOf(c2124a.f9229f), c2124a.f9227d);
            }
            sb.append(format);
            Log.d(TAG, sb.toString());
        }
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public void onAudioDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "audioDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(String str) {
        C1722r.m20080a(this, str);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public void onAudioDisabled(C1764d c1764d) {
        Log.d(TAG, "audioDisabled [" + getSessionTimeString() + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public void onAudioEnabled(C1764d c1764d) {
        Log.d(TAG, "audioEnabled [" + getSessionTimeString() + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public void onAudioInputFormatChanged(C2521v0 c2521v0) {
        Log.d(TAG, "audioFormatChanged [" + getSessionTimeString() + ", " + C2521v0.m17047F(c2521v0) + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(C2521v0 c2521v0, C1768g c1768g) {
        C1722r.m20078c(this, c2521v0, c1768g);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(long j) {
        C1722r.m20077d(this, j);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public /* bridge */ /* synthetic */ void onAudioSinkError(Exception exc) {
        C1722r.m20076e(this, exc);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public /* bridge */ /* synthetic */ void onAudioUnderrun(int i, long j, long j2) {
        C1722r.m20075f(this, i, j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(int i, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0) {
        C2220f0.m18472a(this, i, c2217a, c2207a0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public void onDroppedFrames(int i, long j) {
        Log.d(TAG, "droppedFrames [" + getSessionTimeString() + ", " + i + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2201m1 abstractC2201m1, AbstractC2201m1.C2203b c2203b) {
        C2194l1.m18510a(this, abstractC2201m1, c2203b);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* bridge */ /* synthetic */ void mo12x285eed75(boolean z) {
        C2194l1.m18509b(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* bridge */ /* synthetic */ void mo11x87d9a236(boolean z) {
        C2194l1.m18508c(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        C2194l1.m18507d(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        C2194l1.m18506e(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public /* bridge */ /* synthetic */ void onLoadCanceled(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
        C2220f0.m18471b(this, i, c2217a, c2297w, c2207a0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public /* bridge */ /* synthetic */ void onLoadCompleted(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
        C2220f0.m18470c(this, i, c2217a, c2297w, c2207a0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public /* bridge */ /* synthetic */ void onLoadError(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0, IOException iOException, boolean z) {
        C2220f0.m18469d(this, i, c2217a, c2297w, c2207a0, iOException, z);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public /* bridge */ /* synthetic */ void onLoadStarted(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
        C2220f0.m18468e(this, i, c2217a, c2297w, c2207a0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onLoadingChanged(boolean z) {
        Log.d(TAG, "loading [" + z + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onMediaItemTransition(C1603a1 c1603a1, int i) {
        C2194l1.m18504g(this, c1603a1, i);
    }

    @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2118f
    public void onMetadata(C2110a c2110a) {
        Log.d(TAG, "onMetadata [");
        printMetadata(c2110a, "  ");
        Log.d(TAG, "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        C2194l1.m18503h(this, z, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onPlaybackParametersChanged(C2066j1 c2066j1) {
        Log.d(TAG, "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(c2066j1.f9037b), Float.valueOf(c2066j1.f9038c)));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
        C2194l1.m18501j(this, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo10x54c8497(int i) {
        C2194l1.m18500k(this, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onPlayerError(C2432p0 c2432p0) {
        Log.e(TAG, "playerFailed [" + getSessionTimeString() + "]", c2432p0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onPlayerStateChanged(boolean z, int i) {
        Log.d(TAG, "state [" + getSessionTimeString() + ", " + z + ", " + getStateString(i) + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onPositionDiscontinuity(int i) {
        Log.d(TAG, "positionDiscontinuity [" + getDiscontinuityReasonString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public void onRenderedFirstFrame(Surface surface) {
        Log.d(TAG, "renderedFirstFrame [" + surface + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onRepeatModeChanged(int i) {
        Log.d(TAG, "repeatMode [" + getRepeatModeString(i) + "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onSeekProcessed() {
        Log.d(TAG, "seekProcessed");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onShuffleModeEnabledChanged(boolean z) {
        Log.d(TAG, "shuffleModeEnabled [" + z + "]");
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        C1722r.m20074g(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(List<C2110a> list) {
        C2194l1.m18493r(this, list);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, int i) {
        C2194l1.m18492s(this, abstractC2539y1, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onTimelineChanged(AbstractC2539y1 abstractC2539y1, Object obj, int i) {
        int mo12224i = abstractC2539y1.mo12224i();
        int mo12221p = abstractC2539y1.mo12221p();
        Log.d(TAG, "sourceInfo [periodCount=" + mo12224i + ", windowCount=" + mo12221p);
        for (int i2 = 0; i2 < Math.min(mo12224i, 3); i2++) {
            abstractC2539y1.m16828f(i2, this.period);
            Log.d(TAG, "  period [" + getTimeString(this.period.m16813h()) + "]");
        }
        if (mo12224i > 3) {
            Log.d(TAG, "  ...");
        }
        for (int i3 = 0; i3 < Math.min(mo12221p, 3); i3++) {
            abstractC2539y1.m16823n(i3, this.window);
            Log.d(TAG, "  window [" + getTimeString(this.window.m16801d()) + ", " + this.window.f10819j + ", " + this.window.f10820k + "]");
        }
        if (mo12221p > 3) {
            Log.d(TAG, "  ...");
        }
        Log.d(TAG, "]");
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onTracksChanged(C2265s0 c2265s0, C2424l c2424l) {
        String str;
        AbstractC2421j.C2422a m17680g = this.trackSelector.m17680g();
        if (m17680g == null) {
            str = "Tracks []";
        } else {
            Log.d(TAG, "Tracks [");
            boolean z = false;
            int i = 0;
            while (i < m17680g.m17674c()) {
                C2265s0 m17672e = m17680g.m17672e(i);
                AbstractC2423k m17664a = c2424l.m17664a(i);
                if (m17672e.f9640b > 0) {
                    Log.d(TAG, "  Renderer:" + i + " [");
                    int i2 = 0;
                    while (i2 < m17672e.f9640b) {
                        C2262r0 m18258l = m17672e.m18258l(i2);
                        C2265s0 c2265s02 = m17672e;
                        String adaptiveSupportString = getAdaptiveSupportString(m18258l.f9628a, m17680g.m17676a(i, i2, z));
                        Log.d(TAG, "    Group:" + i2 + ", adaptive_supported=" + adaptiveSupportString + " [");
                        for (int i3 = 0; i3 < m18258l.f9628a; i3++) {
                            getTrackStatusString(m17664a, m18258l, i3);
                        }
                        Log.d(TAG, "    ]");
                        i2++;
                        m17672e = c2265s02;
                        z = false;
                    }
                    if (m17664a != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= m17664a.length()) {
                                break;
                            }
                            C2110a c2110a = m17664a.mo17668g(i4).f10666j;
                            if (c2110a != null) {
                                Log.d(TAG, "    Metadata [");
                                printMetadata(c2110a, "      ");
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
            C2265s0 m17670g = m17680g.m17670g();
            if (m17670g.f9640b > 0) {
                Log.d(TAG, "  Renderer:None [");
                for (int i5 = 0; i5 < m17670g.f9640b; i5++) {
                    Log.d(TAG, "    Group:" + i5 + " [");
                    C2262r0 m18258l2 = m17670g.m18258l(i5);
                    for (int i6 = 0; i6 < m18258l2.f9628a; i6++) {
                        String trackStatusString = getTrackStatusString(false);
                        String formatSupportString = getFormatSupportString(0);
                        Log.d(TAG, "      " + trackStatusString + " Track:" + i6 + ", " + C2521v0.m17047F(m18258l2.m18264l(i6)) + ", supported=" + formatSupportString);
                    }
                    Log.d(TAG, "    ]");
                }
                Log.d(TAG, "  ]");
            }
            str = "]";
        }
        Log.d(TAG, str);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(int i, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0) {
        C2220f0.m18467f(this, i, c2217a, c2207a0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public void onVideoDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "videoDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(String str) {
        C4635y.m10790a(this, str);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public void onVideoDisabled(C1764d c1764d) {
        Log.d(TAG, "videoDisabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public void onVideoEnabled(C1764d c1764d) {
        Log.d(TAG, "videoEnabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(long j, int i) {
        C4635y.m10789b(this, j, i);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public void onVideoInputFormatChanged(C2521v0 c2521v0) {
        Log.d(TAG, "videoFormatChanged [" + getSessionTimeString() + ", " + C2521v0.m17047F(c2521v0) + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(C2521v0 c2521v0, C1768g c1768g) {
        C4635y.m10787d(this, c2521v0, c1768g);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        Log.d(TAG, "videoSizeChanged [" + i + ", " + i2 + "]");
    }
}
