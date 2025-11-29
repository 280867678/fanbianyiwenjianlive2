package com.google.android.exoplayer2.util;

import android.net.NetworkInfo;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.b0.b;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.s;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.trackselection.d;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.trackselection.g;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* compiled from: EventLogger.java */
/* loaded from: classes.dex */
public class h implements b {
    private static final String s0 = "EventLogger";
    private static final int t0 = 3;
    private static final NumberFormat u0 = NumberFormat.getInstance(Locale.US);
    @Nullable
    private final d o0;
    private final a0.c p0 = new a0.c();
    private final a0.b q0 = new a0.b();
    private final long r0 = SystemClock.elapsedRealtime();

    static {
        u0.setMinimumFractionDigits(2);
        u0.setMaximumFractionDigits(2);
        u0.setGroupingUsed(false);
    }

    public h(@Nullable d dVar) {
        this.o0 = dVar;
    }

    private static String a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "INTERNAL" : "AD_INSERTION" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
    }

    private static String a(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    private static String a(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private static String b(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "YES" : "NO_EXCEEDS_CAPABILITIES" : "NO_UNSUPPORTED_DRM" : "NO_UNSUPPORTED_TYPE" : "NO";
    }

    private static String c(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    private static String d(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE";
    }

    private static String e(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "DYNAMIC" : "RESET" : "PREPARED";
    }

    private String i(b.a aVar) {
        String str = "window=" + aVar.f4541c;
        if (aVar.f4542d != null) {
            str = str + ", period=" + aVar.f4542d.f5281a;
            if (aVar.f4542d.a()) {
                str = (str + ", adGroup=" + aVar.f4542d.f5282b) + ", ad=" + aVar.f4542d.f5283c;
            }
        }
        return a(aVar.f4539a - this.r0) + ", " + a(aVar.f) + ", " + str;
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, boolean z) {
        b(aVar, "loading", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, int i) {
        b(aVar, "repeatMode", c(i));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void c(b.a aVar, int i) {
        int a2 = aVar.f4540b.a();
        int b2 = aVar.f4540b.b();
        a("timelineChanged [" + i(aVar) + ", periodCount=" + a2 + ", windowCount=" + b2 + ", reason=" + e(i));
        for (int i2 = 0; i2 < Math.min(a2, 3); i2++) {
            aVar.f4540b.a(i2, this.q0);
            a("  period [" + a(this.q0.c()) + "]");
        }
        if (a2 > 3) {
            a("  ...");
        }
        for (int i3 = 0; i3 < Math.min(b2, 3); i3++) {
            aVar.f4540b.a(i3, this.p0);
            a("  window [" + a(this.p0.c()) + ", " + this.p0.f4451d + ", " + this.p0.e + "]");
        }
        if (b2 > 3) {
            a("  ...");
        }
        a("]");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void c(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void d(b.a aVar, int i) {
        b(aVar, "audioSessionId", Integer.toString(i));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void e(b.a aVar) {
        b(aVar, "mediaPeriodCreated");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void f(b.a aVar) {
        b(aVar, "seekStarted");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void g(b.a aVar) {
        b(aVar, "mediaPeriodReadingStarted");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void h(b.a aVar) {
        b(aVar, "drmKeysRemoved");
    }

    private static String f(int i) {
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
            return com.google.android.exoplayer2.text.ttml.b.w;
        }
        if (i == 5) {
            return "none";
        }
        if (i < 10000) {
            return "?";
        }
        return "custom (" + i + ")";
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, boolean z, int i) {
        b(aVar, "state", z + ", " + d(i));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, boolean z) {
        b(aVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void d(b.a aVar) {
        b(aVar, "drmKeysLoaded");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i) {
        b(aVar, "positionDiscontinuity", a(i));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, int i, com.google.android.exoplayer2.decoder.d dVar) {
        b(aVar, "decoderDisabled", f(i));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, s sVar) {
        b(aVar, "playbackParameters", b0.a("speed=%.2f, pitch=%.2f, skipSilence=%s", Float.valueOf(sVar.f5041a), Float.valueOf(sVar.f5042b), Boolean.valueOf(sVar.f5043c)));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, int i, long j, long j2) {
        a(aVar, "audioTrackUnderrun", i + ", " + j + ", " + j2 + "]", (Throwable) null);
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, t.c cVar) {
        b(aVar, "upstreamDiscarded", Format.c(cVar.f5312c));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar) {
        b(aVar, "drmKeysRestored");
    }

    private void b(b.a aVar, String str) {
        a(a(aVar, str));
    }

    private void b(b.a aVar, String str, String str2) {
        a(a(aVar, str, str2));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, ExoPlaybackException exoPlaybackException) {
        a(aVar, "playerFailed", (Throwable) exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, TrackGroupArray trackGroupArray, g gVar) {
        String str;
        String str2;
        d dVar = this.o0;
        d.a b2 = dVar != null ? dVar.b() : null;
        if (b2 == null) {
            b(aVar, "tracksChanged", "[]");
            return;
        }
        a("tracksChanged [" + i(aVar) + ", ");
        int a2 = b2.a();
        int i = 0;
        while (true) {
            str = "  ]";
            str2 = " [";
            if (i >= a2) {
                break;
            }
            TrackGroupArray c2 = b2.c(i);
            f a3 = gVar.a(i);
            if (c2.o0 > 0) {
                StringBuilder sb = new StringBuilder();
                a2 = a2;
                sb.append("  Renderer:");
                sb.append(i);
                sb.append(str2);
                a(sb.toString());
                int i2 = 0;
                while (i2 < c2.o0) {
                    TrackGroup a4 = c2.a(i2);
                    String a5 = a(a4.o0, b2.a(i, i2, false));
                    a("    Group:" + i2 + ", adaptive_supported=" + a5 + str2);
                    int i3 = 0;
                    while (i3 < a4.o0) {
                        String a6 = a(a3, a4, i3);
                        String b3 = b(b2.b(i, i2, i3));
                        a("      " + a6 + " Track:" + i3 + ", " + Format.c(a4.a(i3)) + ", supported=" + b3);
                        i3++;
                        str2 = str2;
                    }
                    a("    ]");
                    i2++;
                    c2 = c2;
                    str = str;
                }
                if (a3 != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= a3.length()) {
                            break;
                        }
                        Metadata metadata = a3.a(i4).r0;
                        if (metadata != null) {
                            a("    Metadata [");
                            a(metadata, "      ");
                            a("    ]");
                            break;
                        }
                        i4++;
                    }
                }
                a(str);
            } else {
                a2 = a2;
            }
            i++;
        }
        String str3 = str2;
        TrackGroupArray c3 = b2.c();
        if (c3.o0 > 0) {
            a("  Renderer:None [");
            int i5 = 0;
            while (i5 < c3.o0) {
                a("    Group:" + i5 + str3);
                TrackGroup a7 = c3.a(i5);
                for (int i6 = 0; i6 < a7.o0; i6++) {
                    String a8 = a(false);
                    String b4 = b(0);
                    a("      " + a8 + " Track:" + i6 + ", " + Format.c(a7.a(i6)) + ", supported=" + b4);
                }
                a("    ]");
                i5++;
                str3 = str3;
            }
            a(str);
        }
        a("]");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void c(b.a aVar) {
        b(aVar, "mediaPeriodReleased");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar) {
        b(aVar, "seekProcessed");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, Metadata metadata) {
        a("metadata [" + i(aVar) + ", ");
        a(metadata, "  ");
        a("]");
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, com.google.android.exoplayer2.decoder.d dVar) {
        b(aVar, "decoderEnabled", f(i));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, String str, long j) {
        b(aVar, "decoderInitialized", f(i) + ", " + str);
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, Format format) {
        b(aVar, "decoderInputFormatChanged", f(i) + ", " + Format.c(format));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, long j) {
        b(aVar, "droppedFrames", Integer.toString(i));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, int i2, int i3, float f) {
        b(aVar, "videoSizeChanged", i + ", " + i2);
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, Surface surface) {
        b(aVar, "renderedFirstFrame", surface.toString());
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
        a(aVar, "loadError", (Exception) iOException);
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, int i2) {
        b(aVar, "viewportSizeChanged", i + ", " + i2);
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, @Nullable NetworkInfo networkInfo) {
        b(aVar, "networkTypeChanged", networkInfo == null ? "none" : networkInfo.toString());
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, t.c cVar) {
        b(aVar, "downstreamFormatChanged", Format.c(cVar.f5312c));
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, Exception exc) {
        a(aVar, "drmSessionManagerError", exc);
    }

    protected void a(String str) {
        Log.d(s0, str);
    }

    protected void a(String str, Throwable th) {
        Log.e(s0, str, th);
    }

    private void a(b.a aVar, String str, Throwable th) {
        a(a(aVar, str), th);
    }

    private void a(b.a aVar, String str, String str2, Throwable th) {
        a(a(aVar, str, str2), th);
    }

    private void a(b.a aVar, String str, Exception exc) {
        a(aVar, "internalError", str, exc);
    }

    private void a(Metadata metadata, String str) {
        for (int i = 0; i < metadata.a(); i++) {
            a(str + metadata.a(i));
        }
    }

    private String a(b.a aVar, String str) {
        return str + " [" + i(aVar) + "]";
    }

    private String a(b.a aVar, String str, String str2) {
        return str + " [" + i(aVar) + ", " + str2 + "]";
    }

    private static String a(long j) {
        return j == C.f4435b ? "?" : u0.format(((float) j) / 1000.0f);
    }

    private static String a(f fVar, TrackGroup trackGroup, int i) {
        return a((fVar == null || fVar.a() != trackGroup || fVar.c(i) == -1) ? false : true);
    }
}
