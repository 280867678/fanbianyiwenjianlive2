package com.google.android.exoplayer2.util;

import android.net.NetworkInfo;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p160a.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.util.h */
/* loaded from: classes.dex */
public class EventLogger implements AnalyticsListener {

    /* renamed from: a */
    private static final String f18368a = "EventLogger";

    /* renamed from: b */
    private static final int f18369b = 3;

    /* renamed from: c */
    private static final NumberFormat f18370c = NumberFormat.getInstance(Locale.US);
    @Nullable

    /* renamed from: d */
    private final MappingTrackSelector f18371d;

    /* renamed from: e */
    private final Timeline.C2080b f18372e = new Timeline.C2080b();

    /* renamed from: f */
    private final Timeline.C2079a f18373f = new Timeline.C2079a();

    /* renamed from: g */
    private final long f18374g = SystemClock.elapsedRealtime();

    /* renamed from: a */
    private static String m20281a(int i) {
        switch (i) {
            case 1:
                return "IDLE";
            case 2:
                return "BUFFERING";
            case 3:
                return "READY";
            case 4:
                return "ENDED";
            default:
                return "?";
        }
    }

    /* renamed from: a */
    private static String m20280a(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    /* renamed from: a */
    private static String m20269a(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    /* renamed from: b */
    private static String m20268b(int i) {
        switch (i) {
            case 0:
                return "NO";
            case 1:
                return "NO_UNSUPPORTED_TYPE";
            case 2:
                return "NO_UNSUPPORTED_DRM";
            case 3:
                return "NO_EXCEEDS_CAPABILITIES";
            case 4:
                return "YES";
            default:
                return "?";
        }
    }

    /* renamed from: c */
    private static String m20265c(int i) {
        switch (i) {
            case 0:
                return "OFF";
            case 1:
                return "ONE";
            case 2:
                return "ALL";
            default:
                return "?";
        }
    }

    /* renamed from: d */
    private static String m20264d(int i) {
        switch (i) {
            case 0:
                return "PERIOD_TRANSITION";
            case 1:
                return "SEEK";
            case 2:
                return "SEEK_ADJUSTMENT";
            case 3:
                return "AD_INSERTION";
            case 4:
                return "INTERNAL";
            default:
                return "?";
        }
    }

    /* renamed from: e */
    private static String m20263e(int i) {
        switch (i) {
            case 0:
                return "PREPARED";
            case 1:
                return "RESET";
            case 2:
                return "DYNAMIC";
            default:
                return "?";
        }
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo346a(AnalyticsListener.C2074a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo337a(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo317b(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: c */
    public void mo311c(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    static {
        f18370c.setMinimumFractionDigits(2);
        f18370c.setMaximumFractionDigits(2);
        f18370c.setGroupingUsed(false);
    }

    public EventLogger(@Nullable MappingTrackSelector dVar) {
        this.f18371d = dVar;
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo315b(AnalyticsListener.C2074a aVar, boolean z) {
        m20276a(aVar, "loading", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo331a(AnalyticsListener.C2074a aVar, boolean z, int i) {
        m20276a(aVar, "state", z + ", " + m20281a(i));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: c */
    public void mo312c(AnalyticsListener.C2074a aVar, int i) {
        m20276a(aVar, "repeatMode", m20265c(i));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo332a(AnalyticsListener.C2074a aVar, boolean z) {
        m20276a(aVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo320b(AnalyticsListener.C2074a aVar, int i) {
        m20276a(aVar, "positionDiscontinuity", m20264d(i));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo351a(AnalyticsListener.C2074a aVar) {
        m20278a(aVar, "seekStarted");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo334a(AnalyticsListener.C2074a aVar, PlaybackParameters uVar) {
        m20276a(aVar, "playbackParameters", C2493ab.m20366a("speed=%.2f, pitch=%.2f, skipSilence=%s", Float.valueOf(uVar.f17705b), Float.valueOf(uVar.f17706c), Boolean.valueOf(uVar.f17707d)));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo350a(AnalyticsListener.C2074a aVar, int i) {
        int c = aVar.f13247b.mo21556c();
        int b = aVar.f13247b.mo21559b();
        m20271a("timelineChanged [" + m20261i(aVar) + ", periodCount=" + c + ", windowCount=" + b + ", reason=" + m20263e(i));
        for (int i2 = 0; i2 < Math.min(c, 3); i2++) {
            aVar.f13247b.m23664a(i2, this.f18373f);
            m20271a("  period [" + m20279a(this.f18373f.m23657a()) + "]");
        }
        if (c > 3) {
            m20271a("  ...");
        }
        for (int i3 = 0; i3 < Math.min(b, 3); i3++) {
            aVar.f13247b.m23662a(i3, this.f18372e);
            m20271a("  window [" + m20279a(this.f18372e.m23637c()) + ", " + this.f18372e.f13296d + ", " + this.f18372e.f13297e + "]");
        }
        if (b > 3) {
            m20271a("  ...");
        }
        m20271a("]");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo340a(AnalyticsListener.C2074a aVar, ExoPlaybackException exoPlaybackException) {
        m20274a(aVar, "playerFailed", (Throwable) exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo338a(AnalyticsListener.C2074a aVar, TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        MappingTrackSelector dVar = this.f18371d;
        MappingTrackSelector.C2436a d = dVar != null ? dVar.m20929d() : null;
        if (d == null) {
            m20276a(aVar, "tracksChanged", "[]");
            return;
        }
        m20271a("tracksChanged [" + m20261i(aVar) + ", ");
        int a = d.m20928a();
        for (int i = 0; i < a; i++) {
            TrackGroupArray b = d.m20922b(i);
            TrackSelection a2 = gVar.m20896a(i);
            if (b.f15755b > 0) {
                m20271a("  Renderer:" + i + " [");
                for (int i2 = 0; i2 < b.f15755b; i2++) {
                    TrackGroup a3 = b.m22210a(i2);
                    String a4 = m20280a(a3.f15751a, d.m20925a(i, i2, false));
                    m20271a("    Group:" + i2 + ", adaptive_supported=" + a4 + " [");
                    for (int i3 = 0; i3 < a3.f15751a; i3++) {
                        String a5 = m20272a(a2, a3, i3);
                        String b2 = m20268b(d.m20921b(i, i2, i3));
                        m20271a("      " + a5 + " Track:" + i3 + ", " + Format.m23767c(a3.m22215a(i3)) + ", supported=" + b2);
                    }
                    m20271a("    ]");
                }
                if (a2 != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= a2.mo20901g()) {
                            break;
                        }
                        Metadata metadata = a2.mo20913a(i4).f13185f;
                        if (metadata != null) {
                            m20271a("    Metadata [");
                            m20273a(metadata, "      ");
                            m20271a("    ]");
                            break;
                        }
                        i4++;
                    }
                }
                m20271a("  ]");
            }
        }
        TrackGroupArray c = d.m20920c();
        if (c.f15755b > 0) {
            m20271a("  Renderer:None [");
            for (int i5 = 0; i5 < c.f15755b; i5++) {
                m20271a("    Group:" + i5 + " [");
                TrackGroup a6 = c.m22210a(i5);
                for (int i6 = 0; i6 < a6.f15751a; i6++) {
                    String a7 = m20269a(false);
                    String b3 = m20268b(0);
                    m20271a("      " + a7 + " Track:" + i6 + ", " + Format.m23767c(a6.m22215a(i6)) + ", supported=" + b3);
                }
                m20271a("    ]");
            }
            m20271a("  ]");
        }
        m20271a("]");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo321b(AnalyticsListener.C2074a aVar) {
        m20278a(aVar, "seekProcessed");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo339a(AnalyticsListener.C2074a aVar, Metadata metadata) {
        m20271a("metadata [" + m20261i(aVar) + ", ");
        m20273a(metadata, "  ");
        m20271a("]");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo344a(AnalyticsListener.C2074a aVar, int i, DecoderCounters dVar) {
        m20276a(aVar, "decoderEnabled", m20262f(i));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: d */
    public void mo309d(AnalyticsListener.C2074a aVar, int i) {
        m20276a(aVar, "audioSessionId", Integer.toString(i));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo343a(AnalyticsListener.C2074a aVar, int i, String str, long j) {
        m20276a(aVar, "decoderInitialized", m20262f(i) + ", " + str);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo345a(AnalyticsListener.C2074a aVar, int i, Format format) {
        m20276a(aVar, "decoderInputFormatChanged", m20262f(i) + ", " + Format.m23767c(format));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo318b(AnalyticsListener.C2074a aVar, int i, DecoderCounters dVar) {
        m20276a(aVar, "decoderDisabled", m20262f(i));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo319b(AnalyticsListener.C2074a aVar, int i, long j, long j2) {
        m20275a(aVar, "audioTrackUnderrun", i + ", " + j + ", " + j2 + "]", (Throwable) null);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo347a(AnalyticsListener.C2074a aVar, int i, long j) {
        m20276a(aVar, "droppedFrames", Integer.toString(i));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo348a(AnalyticsListener.C2074a aVar, int i, int i2, int i3, float f) {
        m20276a(aVar, "videoSizeChanged", i + ", " + i2);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo341a(AnalyticsListener.C2074a aVar, Surface surface) {
        m20276a(aVar, "renderedFirstFrame", surface.toString());
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: c */
    public void mo313c(AnalyticsListener.C2074a aVar) {
        m20278a(aVar, "mediaPeriodCreated");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: d */
    public void mo310d(AnalyticsListener.C2074a aVar) {
        m20278a(aVar, "mediaPeriodReleased");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo336a(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar, IOException iOException, boolean z) {
        m20277a(aVar, "loadError", (Exception) iOException);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: e */
    public void mo308e(AnalyticsListener.C2074a aVar) {
        m20278a(aVar, "mediaPeriodReadingStarted");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo349a(AnalyticsListener.C2074a aVar, int i, int i2) {
        m20276a(aVar, "viewportSizeChanged", i + ", " + i2);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo342a(AnalyticsListener.C2074a aVar, @Nullable NetworkInfo networkInfo) {
        m20276a(aVar, "networkTypeChanged", networkInfo == null ? "none" : networkInfo.toString());
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo316b(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2395c cVar) {
        m20276a(aVar, "upstreamDiscarded", Format.m23767c(cVar.f16879c));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo335a(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2395c cVar) {
        m20276a(aVar, "downstreamFormatChanged", Format.m23767c(cVar.f16879c));
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo333a(AnalyticsListener.C2074a aVar, Exception exc) {
        m20277a(aVar, "drmSessionManagerError", exc);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: g */
    public void mo305g(AnalyticsListener.C2074a aVar) {
        m20278a(aVar, "drmKeysRestored");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: h */
    public void mo303h(AnalyticsListener.C2074a aVar) {
        m20278a(aVar, "drmKeysRemoved");
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: f */
    public void mo307f(AnalyticsListener.C2074a aVar) {
        m20278a(aVar, "drmKeysLoaded");
    }

    /* renamed from: a */
    protected void m20271a(String str) {
        Log.d(f18368a, str);
    }

    /* renamed from: a */
    protected void m20270a(String str, Throwable th) {
        Log.e(f18368a, str, th);
    }

    /* renamed from: a */
    private void m20278a(AnalyticsListener.C2074a aVar, String str) {
        m20271a(m20267b(aVar, str));
    }

    /* renamed from: a */
    private void m20276a(AnalyticsListener.C2074a aVar, String str, String str2) {
        m20271a(m20266b(aVar, str, str2));
    }

    /* renamed from: a */
    private void m20274a(AnalyticsListener.C2074a aVar, String str, Throwable th) {
        m20270a(m20267b(aVar, str), th);
    }

    /* renamed from: a */
    private void m20275a(AnalyticsListener.C2074a aVar, String str, String str2, Throwable th) {
        m20270a(m20266b(aVar, str, str2), th);
    }

    /* renamed from: a */
    private void m20277a(AnalyticsListener.C2074a aVar, String str, Exception exc) {
        m20275a(aVar, "internalError", str, exc);
    }

    /* renamed from: a */
    private void m20273a(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m22542a(); i++) {
            m20271a(str + metadata.m22541a(i));
        }
    }

    /* renamed from: b */
    private String m20267b(AnalyticsListener.C2074a aVar, String str) {
        return str + " [" + m20261i(aVar) + "]";
    }

    /* renamed from: b */
    private String m20266b(AnalyticsListener.C2074a aVar, String str, String str2) {
        return str + " [" + m20261i(aVar) + ", " + str2 + "]";
    }

    /* renamed from: i */
    private String m20261i(AnalyticsListener.C2074a aVar) {
        String str = "window=" + aVar.f13248c;
        if (aVar.f13249d != null) {
            str = str + ", period=" + aVar.f13249d.f16663a;
            if (aVar.f13249d.m21547a()) {
                str = (str + ", adGroup=" + aVar.f13249d.f16664b) + ", ad=" + aVar.f13249d.f16665c;
            }
        }
        return m20279a(aVar.f13246a - this.f18374g) + ", " + m20279a(aVar.f13251f) + ", " + str;
    }

    /* renamed from: a */
    private static String m20279a(long j) {
        return j == C2061C.f13111b ? "?" : f18370c.format(((float) j) / 1000.0f);
    }

    /* renamed from: a */
    private static String m20272a(TrackSelection fVar, TrackGroup trackGroup, int i) {
        return m20269a((fVar == null || fVar.mo20902f() != trackGroup || fVar.mo20905c(i) == -1) ? false : true);
    }

    /* renamed from: f */
    private static String m20262f(int i) {
        switch (i) {
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return MimeTypes.f18429c;
            case 4:
                return TtmlNode.f17445l;
            case 5:
                return "none";
            default:
                if (i < 10000) {
                    return "?";
                }
                return "custom (" + i + ")";
        }
    }
}
