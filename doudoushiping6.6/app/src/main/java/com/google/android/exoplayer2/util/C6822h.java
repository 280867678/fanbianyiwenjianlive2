package com.google.android.exoplayer2.util;

import android.net.NetworkInfo;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.view.Surface;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p192a.AbstractC5948b;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.android.exoplayer2.trackselection.AbstractC6683d;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.tomatolive.library.utils.ConstantUtils;
import io.reactivex.annotations.AbstractC17760g;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.util.h */
/* loaded from: classes4.dex */
public class C6822h implements AbstractC5948b {

    /* renamed from: a */
    private static final String f22513a = "EventLogger";

    /* renamed from: b */
    private static final int f22514b = 3;

    /* renamed from: c */
    private static final NumberFormat f22515c = NumberFormat.getInstance(Locale.US);
    @AbstractC0209ag

    /* renamed from: d */
    private final AbstractC6683d f22516d;

    /* renamed from: e */
    private final AbstractC5959af.C5962b f22517e = new AbstractC5959af.C5962b();

    /* renamed from: f */
    private final AbstractC5959af.C5961a f22518f = new AbstractC5959af.C5961a();

    /* renamed from: g */
    private final long f22519g = SystemClock.elapsedRealtime();

    /* renamed from: a */
    private static String m47689a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE";
    }

    /* renamed from: a */
    private static String m47688a(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    /* renamed from: a */
    private static String m47676a(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    /* renamed from: b */
    private static String m47675b(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "YES" : "NO_EXCEEDS_CAPABILITIES" : "NO_UNSUPPORTED_DRM" : "NO_UNSUPPORTED_TYPE" : "NO";
    }

    /* renamed from: c */
    private static String m47672c(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    /* renamed from: d */
    private static String m47671d(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "INTERNAL" : "AD_INSERTION" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
    }

    /* renamed from: e */
    private static String m47670e(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "DYNAMIC" : "RESET" : "PREPARED";
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onBandwidthEstimate(AbstractC5948b.C5949a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadCanceled(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadCompleted(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadStarted(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    static {
        f22515c.setMinimumFractionDigits(2);
        f22515c.setMaximumFractionDigits(2);
        f22515c.setGroupingUsed(false);
    }

    public C6822h(@AbstractC0209ag AbstractC6683d dVar) {
        this.f22516d = dVar;
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadingChanged(AbstractC5948b.C5949a aVar, boolean z) {
        m47683a(aVar, "loading", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlayerStateChanged(AbstractC5948b.C5949a aVar, boolean z, int i) {
        m47683a(aVar, TransferTable.f7661e, z + ", " + m47689a(i));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onRepeatModeChanged(AbstractC5948b.C5949a aVar, int i) {
        m47683a(aVar, "repeatMode", m47672c(i));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onShuffleModeChanged(AbstractC5948b.C5949a aVar, boolean z) {
        m47683a(aVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPositionDiscontinuity(AbstractC5948b.C5949a aVar, int i) {
        m47683a(aVar, "positionDiscontinuity", m47671d(i));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onSeekStarted(AbstractC5948b.C5949a aVar) {
        m47685a(aVar, "seekStarted");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlaybackParametersChanged(AbstractC5948b.C5949a aVar, C6849v vVar) {
        m47683a(aVar, "playbackParameters", C6812ad.m47774a("speed=%.2f, pitch=%.2f, skipSilence=%s", Float.valueOf(vVar.f22667b), Float.valueOf(vVar.f22668c), Boolean.valueOf(vVar.f22669d)));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onTimelineChanged(AbstractC5948b.C5949a aVar, int i) {
        int c = aVar.f17241b.mo48981c();
        int b = aVar.f17241b.mo48984b();
        m47678a("timelineChanged [" + m47686a(aVar) + ", periodCount=" + c + ", windowCount=" + b + ", reason=" + m47670e(i));
        for (int i2 = 0; i2 < Math.min(c, 3); i2++) {
            aVar.f17241b.m51030a(i2, this.f22518f);
            m47678a("  period [" + m47687a(this.f22518f.m51023a()) + "]");
        }
        if (c > 3) {
            m47678a("  ...");
        }
        for (int i3 = 0; i3 < Math.min(b, 3); i3++) {
            aVar.f17241b.m51028a(i3, this.f22517e);
            m47678a("  window [" + m47687a(this.f22517e.m51003c()) + ", " + this.f22517e.f17305d + ", " + this.f22517e.f17306e + "]");
        }
        if (b > 3) {
            m47678a("  ...");
        }
        m47678a("]");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlayerError(AbstractC5948b.C5949a aVar, ExoPlaybackException exoPlaybackException) {
        m47681a(aVar, "playerFailed", (Throwable) exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onTracksChanged(AbstractC5948b.C5949a aVar, TrackGroupArray trackGroupArray, C6689g gVar) {
        String str;
        String str2;
        int i;
        AbstractC6683d dVar = this.f22516d;
        AbstractC6683d.C6684a d = dVar != null ? dVar.m48353d() : null;
        if (d == null) {
            m47683a(aVar, "tracksChanged", "[]");
            return;
        }
        m47678a("tracksChanged [" + m47686a(aVar) + ", ");
        int a = d.m48352a();
        int i2 = 0;
        while (true) {
            str = "  ]";
            str2 = " [";
            if (i2 >= a) {
                break;
            }
            TrackGroupArray b = d.m48346b(i2);
            AbstractC6687f a2 = gVar.m48320a(i2);
            if (b.f19904b > 0) {
                StringBuilder sb = new StringBuilder();
                i = a;
                sb.append("  Renderer:");
                sb.append(i2);
                sb.append(str2);
                m47678a(sb.toString());
                for (int i3 = 0; i3 < b.f19904b; i3++) {
                    TrackGroup a3 = b.m49634a(i3);
                    b = b;
                    str = str;
                    String a4 = m47688a(a3.f19900a, d.m48349a(i2, i3, false));
                    m47678a("    Group:" + i3 + ", adaptive_supported=" + a4 + str2);
                    for (int i4 = 0; i4 < a3.f19900a; i4++) {
                        String a5 = m47679a(a2, a3, i4);
                        String b2 = m47675b(d.m48345b(i2, i3, i4));
                        str2 = str2;
                        m47678a("      " + a5 + " Track:" + i4 + ", " + Format.m51117c(a3.m49639a(i4)) + ", supported=" + b2);
                    }
                    m47678a("    ]");
                }
                String str3 = str;
                if (a2 != null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= a2.mo48325g()) {
                            break;
                        }
                        Metadata metadata = a2.mo48337a(i5).f17197f;
                        if (metadata != null) {
                            m47678a("    Metadata [");
                            m47680a(metadata, "      ");
                            m47678a("    ]");
                            break;
                        }
                        i5++;
                    }
                }
                m47678a(str3);
            } else {
                i = a;
            }
            i2++;
            a = i;
        }
        String str4 = str2;
        TrackGroupArray c = d.m48344c();
        if (c.f19904b > 0) {
            m47678a("  Renderer:None [");
            int i6 = 0;
            while (i6 < c.f19904b) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("    Group:");
                sb2.append(i6);
                String str5 = str4;
                sb2.append(str5);
                m47678a(sb2.toString());
                TrackGroup a6 = c.m49634a(i6);
                for (int i7 = 0; i7 < a6.f19900a; i7++) {
                    String a7 = m47676a(false);
                    String b3 = m47675b(0);
                    m47678a("      " + a7 + " Track:" + i7 + ", " + Format.m51117c(a6.m49639a(i7)) + ", supported=" + b3);
                }
                m47678a("    ]");
                i6++;
                str4 = str5;
            }
            m47678a(str);
        }
        m47678a("]");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onSeekProcessed(AbstractC5948b.C5949a aVar) {
        m47685a(aVar, "seekProcessed");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMetadata(AbstractC5948b.C5949a aVar, Metadata metadata) {
        m47678a("metadata [" + m47686a(aVar) + ", ");
        m47680a(metadata, ConstantUtils.PLACEHOLDER_STR_TWO);
        m47678a("]");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderEnabled(AbstractC5948b.C5949a aVar, int i, C6032d dVar) {
        m47683a(aVar, "decoderEnabled", m47669f(i));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onAudioSessionId(AbstractC5948b.C5949a aVar, int i) {
        m47683a(aVar, "audioSessionId", Integer.toString(i));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderInitialized(AbstractC5948b.C5949a aVar, int i, String str, long j) {
        m47683a(aVar, "decoderInitialized", m47669f(i) + ", " + str);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderInputFormatChanged(AbstractC5948b.C5949a aVar, int i, Format format) {
        m47683a(aVar, "decoderInputFormatChanged", m47669f(i) + ", " + Format.m51117c(format));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderDisabled(AbstractC5948b.C5949a aVar, int i, C6032d dVar) {
        m47683a(aVar, "decoderDisabled", m47669f(i));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onAudioUnderrun(AbstractC5948b.C5949a aVar, int i, long j, long j2) {
        m47682a(aVar, "audioTrackUnderrun", i + ", " + j + ", " + j2 + "]", null);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDroppedVideoFrames(AbstractC5948b.C5949a aVar, int i, long j) {
        m47683a(aVar, "droppedFrames", Integer.toString(i));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onVideoSizeChanged(AbstractC5948b.C5949a aVar, int i, int i2, int i3, float f) {
        m47683a(aVar, "videoSizeChanged", i + ", " + i2);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onRenderedFirstFrame(AbstractC5948b.C5949a aVar, Surface surface) {
        m47683a(aVar, "renderedFirstFrame", surface.toString());
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMediaPeriodCreated(AbstractC5948b.C5949a aVar) {
        m47685a(aVar, "mediaPeriodCreated");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMediaPeriodReleased(AbstractC5948b.C5949a aVar) {
        m47685a(aVar, "mediaPeriodReleased");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadError(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
        m47684a(aVar, "loadError", (Exception) iOException);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onReadingStarted(AbstractC5948b.C5949a aVar) {
        m47685a(aVar, "mediaPeriodReadingStarted");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onViewportSizeChange(AbstractC5948b.C5949a aVar, int i, int i2) {
        m47683a(aVar, "viewportSizeChanged", i + ", " + i2);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onNetworkTypeChanged(AbstractC5948b.C5949a aVar, @AbstractC0209ag NetworkInfo networkInfo) {
        m47683a(aVar, "networkTypeChanged", networkInfo == null ? AbstractC17760g.f56392a : networkInfo.toString());
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onUpstreamDiscarded(AbstractC5948b.C5949a aVar, AbstractC6568t.C6581c cVar) {
        m47683a(aVar, "upstreamDiscarded", Format.m51117c(cVar.f21028c));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDownstreamFormatChanged(AbstractC5948b.C5949a aVar, AbstractC6568t.C6581c cVar) {
        m47683a(aVar, "downstreamFormatChanged", Format.m51117c(cVar.f21028c));
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmSessionManagerError(AbstractC5948b.C5949a aVar, Exception exc) {
        m47684a(aVar, "drmSessionManagerError", exc);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysRestored(AbstractC5948b.C5949a aVar) {
        m47685a(aVar, "drmKeysRestored");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysRemoved(AbstractC5948b.C5949a aVar) {
        m47685a(aVar, "drmKeysRemoved");
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysLoaded(AbstractC5948b.C5949a aVar) {
        m47685a(aVar, "drmKeysLoaded");
    }

    /* renamed from: a */
    protected void m47678a(String str) {
        Log.d(f22513a, str);
    }

    /* renamed from: a */
    protected void m47677a(String str, Throwable th) {
        Log.e(f22513a, str, th);
    }

    /* renamed from: a */
    private void m47685a(AbstractC5948b.C5949a aVar, String str) {
        m47678a(m47674b(aVar, str));
    }

    /* renamed from: a */
    private void m47683a(AbstractC5948b.C5949a aVar, String str, String str2) {
        m47678a(m47673b(aVar, str, str2));
    }

    /* renamed from: a */
    private void m47681a(AbstractC5948b.C5949a aVar, String str, Throwable th) {
        m47677a(m47674b(aVar, str), th);
    }

    /* renamed from: a */
    private void m47682a(AbstractC5948b.C5949a aVar, String str, String str2, Throwable th) {
        m47677a(m47673b(aVar, str, str2), th);
    }

    /* renamed from: a */
    private void m47684a(AbstractC5948b.C5949a aVar, String str, Exception exc) {
        m47682a(aVar, "internalError", str, exc);
    }

    /* renamed from: a */
    private void m47680a(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m49943a(); i++) {
            m47678a(str + metadata.m49942a(i));
        }
    }

    /* renamed from: b */
    private String m47674b(AbstractC5948b.C5949a aVar, String str) {
        return str + " [" + m47686a(aVar) + "]";
    }

    /* renamed from: b */
    private String m47673b(AbstractC5948b.C5949a aVar, String str, String str2) {
        return str + " [" + m47686a(aVar) + ", " + str2 + "]";
    }

    /* renamed from: a */
    private String m47686a(AbstractC5948b.C5949a aVar) {
        String str = "window=" + aVar.f17242c;
        if (aVar.f17243d != null) {
            str = str + ", period=" + aVar.f17243d.f20812a;
            if (aVar.f17243d.m48972a()) {
                str = (str + ", adGroup=" + aVar.f17243d.f20813b) + ", ad=" + aVar.f17243d.f20814c;
            }
        }
        return m47687a(aVar.f17240a - this.f22519g) + ", " + m47687a(aVar.f17245f) + ", " + str;
    }

    /* renamed from: a */
    private static String m47687a(long j) {
        return j == C6011c.f17743b ? "?" : f22515c.format(((float) j) / 1000.0f);
    }

    /* renamed from: a */
    private static String m47679a(AbstractC6687f fVar, TrackGroup trackGroup, int i) {
        return m47676a((fVar == null || fVar.mo48326f() != trackGroup || fVar.mo48329c(i) == -1) ? false : true);
    }

    /* renamed from: f */
    private static String m47669f(int i) {
        if (i == 0) {
            return "default";
        }
        if (i == 1) {
            return "audio";
        }
        if (i == 2) {
            return "video";
        }
        if (i == 3) {
            return "text";
        }
        if (i == 4) {
            return C6639b.f21516l;
        }
        if (i == 5) {
            return AbstractC17760g.f56392a;
        }
        if (i < 10000) {
            return "?";
        }
        return "custom (" + i + ")";
    }
}
