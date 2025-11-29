package tv.danmaku.ijk.media.exo2.demo;

import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.video.AbstractC4709z;
import com.google.android.exoplayer2.video.C4708y;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2218l1;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1747s;
import p063c.p120j.p121a.p122a.p124c2.C1746r;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p144k2.AbstractC2142f;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p146j.C2148a;
import p063c.p120j.p121a.p122a.p144k2.p149m.AbstractC2177i;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2162b;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2170f;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2172g;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2182l;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2184m;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2186n;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2244f0;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2445j;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2447k;
import p063c.p120j.p121a.p122a.p166o2.C2448l;

/* loaded from: classes2.dex */
public final class EventLogger implements AbstractC2225m1.AbstractC2226a, AbstractC2142f, AbstractC1747s, AbstractC4709z, AbstractC2246g0 {
    private static final int MAX_TIMELINE_ITEM_LINES = 3;
    private static final String TAG = "EventLogger";
    private static final NumberFormat TIME_FORMAT;
    private final AbstractC2445j trackSelector;
    private final AbstractC2563y1.C2566c window = new AbstractC2563y1.C2566c();
    private final AbstractC2563y1.C2565b period = new AbstractC2563y1.C2565b();
    private final long startTimeMs = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        TIME_FORMAT = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public EventLogger(AbstractC2445j abstractC2445j) {
        this.trackSelector = abstractC2445j;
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

    private static String getTrackStatusString(AbstractC2447k abstractC2447k, C2286r0 c2286r0, int i) {
        return getTrackStatusString((abstractC2447k == null || abstractC2447k.mo18676a() != c2286r0 || abstractC2447k.mo18672t(i) == -1) ? false : true);
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void printInternalError(String str, Exception exc) {
        Log.e(TAG, "internalError [" + getSessionTimeString() + ", " + str + "]", exc);
    }

    private void printMetadata(C2134a c2134a, String str) {
        StringBuilder sb;
        String format;
        for (int i = 0; i < c2134a.m19645E(); i++) {
            C2134a.AbstractC2136b m19646D = c2134a.m19646D(i);
            if (m19646D instanceof C2184m) {
                C2184m c2184m = (C2184m) m19646D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: value=%s", c2184m.f9313a, c2184m.f9325c);
            } else if (m19646D instanceof C2186n) {
                C2186n c2186n = (C2186n) m19646D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: url=%s", c2186n.f9313a, c2186n.f9327c);
            } else if (m19646D instanceof C2182l) {
                C2182l c2182l = (C2182l) m19646D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: owner=%s", c2182l.f9313a, c2182l.f9322b);
            } else if (m19646D instanceof C2172g) {
                C2172g c2172g = (C2172g) m19646D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: mimeType=%s, filename=%s, description=%s", c2172g.f9313a, c2172g.f9304b, c2172g.f9305c, c2172g.f9306d);
            } else if (m19646D instanceof C2162b) {
                C2162b c2162b = (C2162b) m19646D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: mimeType=%s, description=%s", c2162b.f9313a, c2162b.f9285b, c2162b.f9286c);
            } else if (m19646D instanceof C2170f) {
                C2170f c2170f = (C2170f) m19646D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s: language=%s, description=%s", c2170f.f9313a, c2170f.f9301b, c2170f.f9302c);
            } else if (m19646D instanceof AbstractC2177i) {
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("%s", ((AbstractC2177i) m19646D).f9313a);
            } else if (m19646D instanceof C2148a) {
                C2148a c2148a = (C2148a) m19646D;
                sb = new StringBuilder();
                sb.append(str);
                format = String.format("EMSG: scheme=%s, id=%d, value=%s", c2148a.f9254c, Long.valueOf(c2148a.f9257f), c2148a.f9255d);
            }
            sb.append(format);
            Log.d(TAG, sb.toString());
        }
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public void onAudioDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "audioDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(String str) {
        C1746r.m21087a(this, str);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public void onAudioDisabled(C1788d c1788d) {
        Log.d(TAG, "audioDisabled [" + getSessionTimeString() + "]");
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public void onAudioEnabled(C1788d c1788d) {
        Log.d(TAG, "audioEnabled [" + getSessionTimeString() + "]");
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public void onAudioInputFormatChanged(C2545v0 c2545v0) {
        Log.d(TAG, "audioFormatChanged [" + getSessionTimeString() + ", " + C2545v0.m18054F(c2545v0) + "]");
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(C2545v0 c2545v0, C1792g c1792g) {
        C1746r.m21085c(this, c2545v0, c1792g);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(long j) {
        C1746r.m21084d(this, j);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public /* bridge */ /* synthetic */ void onAudioSinkError(Exception exc) {
        C1746r.m21083e(this, exc);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public /* bridge */ /* synthetic */ void onAudioUnderrun(int i, long j, long j2) {
        C1746r.m21082f(this, i, j, j2);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(int i, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0) {
        C2244f0.m19479a(this, i, c2241a, c2231a0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public void onDroppedFrames(int i, long j) {
        Log.d(TAG, "droppedFrames [" + getSessionTimeString() + ", " + i + "]");
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2225m1 abstractC2225m1, AbstractC2225m1.C2227b c2227b) {
        C2218l1.m19517a(this, abstractC2225m1, c2227b);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* bridge */ /* synthetic */ void mo12x285eed75(boolean z) {
        C2218l1.m19516b(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* bridge */ /* synthetic */ void mo11x87d9a236(boolean z) {
        C2218l1.m19515c(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        C2218l1.m19514d(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        C2218l1.m19513e(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public /* bridge */ /* synthetic */ void onLoadCanceled(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
        C2244f0.m19478b(this, i, c2241a, c2321w, c2231a0);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public /* bridge */ /* synthetic */ void onLoadCompleted(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
        C2244f0.m19477c(this, i, c2241a, c2321w, c2231a0);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public /* bridge */ /* synthetic */ void onLoadError(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0, IOException iOException, boolean z) {
        C2244f0.m19476d(this, i, c2241a, c2321w, c2231a0, iOException, z);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public /* bridge */ /* synthetic */ void onLoadStarted(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
        C2244f0.m19475e(this, i, c2241a, c2321w, c2231a0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onLoadingChanged(boolean z) {
        Log.d(TAG, "loading [" + z + "]");
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onMediaItemTransition(C1627a1 c1627a1, int i) {
        C2218l1.m19511g(this, c1627a1, i);
    }

    @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2142f
    public void onMetadata(C2134a c2134a) {
        Log.d(TAG, "onMetadata [");
        printMetadata(c2134a, "  ");
        Log.d(TAG, "]");
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        C2218l1.m19510h(this, z, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onPlaybackParametersChanged(C2090j1 c2090j1) {
        Log.d(TAG, "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(c2090j1.f9065b), Float.valueOf(c2090j1.f9066c)));
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
        C2218l1.m19508j(this, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo10x54c8497(int i) {
        C2218l1.m19507k(this, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onPlayerError(C2456p0 c2456p0) {
        Log.e(TAG, "playerFailed [" + getSessionTimeString() + "]", c2456p0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onPlayerStateChanged(boolean z, int i) {
        Log.d(TAG, "state [" + getSessionTimeString() + ", " + z + ", " + getStateString(i) + "]");
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onPositionDiscontinuity(int i) {
        Log.d(TAG, "positionDiscontinuity [" + getDiscontinuityReasonString(i) + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public void onRenderedFirstFrame(Surface surface) {
        Log.d(TAG, "renderedFirstFrame [" + surface + "]");
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onRepeatModeChanged(int i) {
        Log.d(TAG, "repeatMode [" + getRepeatModeString(i) + "]");
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onSeekProcessed() {
        Log.d(TAG, "seekProcessed");
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onShuffleModeEnabledChanged(boolean z) {
        Log.d(TAG, "shuffleModeEnabled [" + z + "]");
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        C1746r.m21081g(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(List<C2134a> list) {
        C2218l1.m19500r(this, list);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, int i) {
        C2218l1.m19499s(this, abstractC2563y1, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onTimelineChanged(AbstractC2563y1 abstractC2563y1, Object obj, int i) {
        int mo13134i = abstractC2563y1.mo13134i();
        int mo13131p = abstractC2563y1.mo13131p();
        Log.d(TAG, "sourceInfo [periodCount=" + mo13134i + ", windowCount=" + mo13131p);
        for (int i2 = 0; i2 < Math.min(mo13134i, 3); i2++) {
            abstractC2563y1.m17835f(i2, this.period);
            Log.d(TAG, "  period [" + getTimeString(this.period.m17820h()) + "]");
        }
        if (mo13134i > 3) {
            Log.d(TAG, "  ...");
        }
        for (int i3 = 0; i3 < Math.min(mo13131p, 3); i3++) {
            abstractC2563y1.m17830n(i3, this.window);
            Log.d(TAG, "  window [" + getTimeString(this.window.m17808d()) + ", " + this.window.f10847j + ", " + this.window.f10848k + "]");
        }
        if (mo13131p > 3) {
            Log.d(TAG, "  ...");
        }
        Log.d(TAG, "]");
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onTracksChanged(C2289s0 c2289s0, C2448l c2448l) {
        String str;
        AbstractC2445j.C2446a m18687g = this.trackSelector.m18687g();
        if (m18687g == null) {
            str = "Tracks []";
        } else {
            Log.d(TAG, "Tracks [");
            boolean z = false;
            int i = 0;
            while (i < m18687g.m18681c()) {
                C2289s0 m18679e = m18687g.m18679e(i);
                AbstractC2447k m18671a = c2448l.m18671a(i);
                if (m18679e.f9668b > 0) {
                    Log.d(TAG, "  Renderer:" + i + " [");
                    int i2 = 0;
                    while (i2 < m18679e.f9668b) {
                        C2286r0 m19265n = m18679e.m19265n(i2);
                        C2289s0 c2289s02 = m18679e;
                        String adaptiveSupportString = getAdaptiveSupportString(m19265n.f9656a, m18687g.m18683a(i, i2, z));
                        Log.d(TAG, "    Group:" + i2 + ", adaptive_supported=" + adaptiveSupportString + " [");
                        for (int i3 = 0; i3 < m19265n.f9656a; i3++) {
                            getTrackStatusString(m18671a, m19265n, i3);
                        }
                        Log.d(TAG, "    ]");
                        i2++;
                        m18679e = c2289s02;
                        z = false;
                    }
                    if (m18671a != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= m18671a.length()) {
                                break;
                            }
                            C2134a c2134a = m18671a.mo18675g(i4).f10694j;
                            if (c2134a != null) {
                                Log.d(TAG, "    Metadata [");
                                printMetadata(c2134a, "      ");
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
            C2289s0 m18677g = m18687g.m18677g();
            if (m18677g.f9668b > 0) {
                Log.d(TAG, "  Renderer:None [");
                for (int i5 = 0; i5 < m18677g.f9668b; i5++) {
                    Log.d(TAG, "    Group:" + i5 + " [");
                    C2286r0 m19265n2 = m18677g.m19265n(i5);
                    for (int i6 = 0; i6 < m19265n2.f9656a; i6++) {
                        String trackStatusString = getTrackStatusString(false);
                        String formatSupportString = getFormatSupportString(0);
                        Log.d(TAG, "      " + trackStatusString + " Track:" + i6 + ", " + C2545v0.m18054F(m19265n2.m19271n(i6)) + ", supported=" + formatSupportString);
                    }
                    Log.d(TAG, "    ]");
                }
                Log.d(TAG, "  ]");
            }
            str = "]";
        }
        Log.d(TAG, str);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(int i, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0) {
        C2244f0.m19474f(this, i, c2241a, c2231a0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public void onVideoDecoderInitialized(String str, long j, long j2) {
        Log.d(TAG, "videoDecoderInitialized [" + getSessionTimeString() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(String str) {
        C4708y.m11700a(this, str);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public void onVideoDisabled(C1788d c1788d) {
        Log.d(TAG, "videoDisabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public void onVideoEnabled(C1788d c1788d) {
        Log.d(TAG, "videoEnabled [" + getSessionTimeString() + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(long j, int i) {
        C4708y.m11699b(this, j, i);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public void onVideoInputFormatChanged(C2545v0 c2545v0) {
        Log.d(TAG, "videoFormatChanged [" + getSessionTimeString() + ", " + C2545v0.m18054F(c2545v0) + "]");
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(C2545v0 c2545v0, C1792g c1792g) {
        C4708y.m11697d(this, c2545v0, c1792g);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
        Log.d(TAG, "videoSizeChanged [" + i + ", " + i2 + "]");
    }
}
