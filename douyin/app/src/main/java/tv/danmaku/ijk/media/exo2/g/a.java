package tv.danmaku.ijk.media.exo2.g;

import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.drm.c;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.d;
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
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.trackselection.d;
import com.google.android.exoplayer2.trackselection.g;
import com.google.android.exoplayer2.video.f;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* compiled from: EventLogger.java */
/* loaded from: classes2.dex */
public final class a implements Player.b, d, com.google.android.exoplayer2.audio.d, f, t, c {
    private static final String s0 = "EventLogger";
    private static final int t0 = 3;
    private static final NumberFormat u0 = NumberFormat.getInstance(Locale.US);
    private final com.google.android.exoplayer2.trackselection.d o0;
    private final a0.c p0 = new a0.c();
    private final a0.b q0 = new a0.b();
    private final long r0 = SystemClock.elapsedRealtime();

    static {
        u0.setMinimumFractionDigits(2);
        u0.setMaximumFractionDigits(2);
        u0.setGroupingUsed(false);
    }

    public a(com.google.android.exoplayer2.trackselection.d dVar) {
        this.o0 = dVar;
    }

    private static String a(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    private static String c(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 4 ? "?" : "INTERNAL" : "SEEK_ADJUSTMENT" : "SEEK" : "PERIOD_TRANSITION";
    }

    private static String c(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private static String d(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : "YES" : "NO_EXCEEDS_CAPABILITIES" : "NO_UNSUPPORTED_DRM" : "NO_UNSUPPORTED_TYPE" : "NO";
    }

    private static String e(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    private static String f(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "?" : ExifInterface.S4 : "R" : "B" : "I";
    }

    @Override // com.google.android.exoplayer2.source.t
    public void a(int i, s.a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.t
    public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.t
    public void a(int i, s.a aVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(boolean z) {
        Log.d(s0, "loading [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.source.t
    public void b(int i, s.a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.t
    public void b(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.t
    public void b(int i, @Nullable s.a aVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void b(boolean z) {
        Log.d(s0, "shuffleModeEnabled [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.source.t
    public void c(int i, s.a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.t
    public void c(int i, @Nullable s.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.video.f
    public void c(com.google.android.exoplayer2.decoder.d dVar) {
        Log.d(s0, "videoEnabled [" + d() + "]");
    }

    @Override // com.google.android.exoplayer2.video.f
    public void d(com.google.android.exoplayer2.decoder.d dVar) {
        Log.d(s0, "videoDisabled [" + d() + "]");
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void e() {
        Log.d(s0, "seekProcessed");
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void onRepeatModeChanged(int i) {
        Log.d(s0, "repeatMode [" + e(i) + "]");
    }

    private String d() {
        return a(SystemClock.elapsedRealtime() - this.r0);
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(boolean z, int i) {
        Log.d(s0, "state [" + d() + ", " + z + ", " + f(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void b(int i) {
        Log.d(s0, "positionDiscontinuity [" + c(i) + "]");
    }

    @Override // com.google.android.exoplayer2.drm.c
    public void c() {
        Log.d(s0, "drmKeysRemoved [" + d() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.d
    public void b(com.google.android.exoplayer2.decoder.d dVar) {
        Log.d(s0, "audioEnabled [" + d() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.d
    public void b(String str, long j, long j2) {
        Log.d(s0, "audioDecoderInitialized [" + d() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(com.google.android.exoplayer2.s sVar) {
        Log.d(s0, "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(sVar.f5041a), Float.valueOf(sVar.f5042b)));
    }

    @Override // com.google.android.exoplayer2.audio.d
    public void b(Format format) {
        Log.d(s0, "audioFormatChanged [" + d() + ", " + Format.c(format) + "]");
    }

    @Override // com.google.android.exoplayer2.drm.c
    public void b() {
        Log.d(s0, "drmKeysLoaded [" + d() + "]");
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(ExoPlaybackException exoPlaybackException) {
        Log.e(s0, "playerFailed [" + d() + "]", exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(TrackGroupArray trackGroupArray, g gVar) {
        String str;
        String str2;
        a aVar = this;
        d.a b2 = aVar.o0.b();
        if (b2 == null) {
            Log.d(s0, "Tracks []");
            return;
        }
        Log.d(s0, "Tracks [");
        int i = 0;
        while (true) {
            str = "  ]";
            str2 = " [";
            if (i >= b2.f5459a) {
                break;
            }
            TrackGroupArray c2 = b2.c(i);
            com.google.android.exoplayer2.trackselection.f a2 = gVar.a(i);
            if (c2.o0 > 0) {
                Log.d(s0, "  Renderer:" + i + str2);
                int i2 = 0;
                while (i2 < c2.o0) {
                    TrackGroup a3 = c2.a(i2);
                    String a4 = a(a3.o0, b2.a(i, i2, false));
                    Log.d(s0, "    Group:" + i2 + ", adaptive_supported=" + a4 + str2);
                    int i3 = 0;
                    while (i3 < a3.o0) {
                        String a5 = a(a2, a3, i3);
                        String d2 = d(b2.a(i, i2, i3));
                        Log.d(s0, "      " + a5 + " Track:" + i3 + ", " + Format.c(a3.a(i3)) + ", supported=" + d2);
                        i3++;
                        str2 = str2;
                    }
                    Log.d(s0, "    ]");
                    i2++;
                    c2 = c2;
                    str = str;
                }
                if (a2 != null) {
                    for (int i4 = 0; i4 < a2.length(); i4++) {
                        Metadata metadata = a2.a(i4).r0;
                        if (metadata != null) {
                            Log.d(s0, "    Metadata [");
                            aVar = this;
                            aVar.a(metadata, "      ");
                            Log.d(s0, "    ]");
                            break;
                        }
                    }
                }
                aVar = this;
                Log.d(s0, str);
            }
            i++;
        }
        String str3 = str2;
        TrackGroupArray b3 = b2.b();
        if (b3.o0 > 0) {
            Log.d(s0, "  Renderer:None [");
            int i5 = 0;
            while (i5 < b3.o0) {
                Log.d(s0, "    Group:" + i5 + str3);
                TrackGroup a6 = b3.a(i5);
                int i6 = 0;
                while (i6 < a6.o0) {
                    String c3 = c(false);
                    String d3 = d(0);
                    Log.d(s0, "      " + c3 + " Track:" + i6 + ", " + Format.c(a6.a(i6)) + ", supported=" + d3);
                    i6++;
                    b3 = b3;
                }
                Log.d(s0, "    ]");
                i5++;
                str3 = str3;
            }
            Log.d(s0, str);
        }
        Log.d(s0, "]");
    }

    @Override // com.google.android.exoplayer2.metadata.d
    public void a(Metadata metadata) {
        Log.d(s0, "onMetadata [");
        a(metadata, "  ");
        Log.d(s0, "]");
    }

    @Override // com.google.android.exoplayer2.audio.d
    public void a(int i) {
        Log.d(s0, "audioSessionId [" + i + "]");
    }

    @Override // com.google.android.exoplayer2.audio.d
    public void a(com.google.android.exoplayer2.decoder.d dVar) {
        Log.d(s0, "audioDisabled [" + d() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.d
    public void a(int i, long j, long j2) {
        a("audioTrackUnderrun [" + i + ", " + j + ", " + j2 + "]", (Exception) null);
    }

    @Override // com.google.android.exoplayer2.video.f
    public void a(String str, long j, long j2) {
        Log.d(s0, "videoDecoderInitialized [" + d() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.video.f
    public void a(Format format) {
        Log.d(s0, "videoFormatChanged [" + d() + ", " + Format.c(format) + "]");
    }

    @Override // com.google.android.exoplayer2.video.f
    public void a(int i, long j) {
        Log.d(s0, "droppedFrames [" + d() + ", " + i + "]");
    }

    @Override // com.google.android.exoplayer2.video.f
    public void a(int i, int i2, int i3, float f) {
        Log.d(s0, "videoSizeChanged [" + i + ", " + i2 + "]");
    }

    @Override // com.google.android.exoplayer2.video.f
    public void a(Surface surface) {
        Log.d(s0, "renderedFirstFrame [" + surface + "]");
    }

    @Override // com.google.android.exoplayer2.drm.c
    public void a(Exception exc) {
        a("drmSessionManagerError", exc);
    }

    @Override // com.google.android.exoplayer2.drm.c
    public void a() {
        Log.d(s0, "drmKeysRestored [" + d() + "]");
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(a0 a0Var, Object obj, int i) {
        int a2 = a0Var.a();
        int b2 = a0Var.b();
        Log.d(s0, "sourceInfo [periodCount=" + a2 + ", windowCount=" + b2);
        for (int i2 = 0; i2 < Math.min(a2, 3); i2++) {
            a0Var.a(i2, this.q0);
            Log.d(s0, "  period [" + a(this.q0.c()) + "]");
        }
        if (a2 > 3) {
            Log.d(s0, "  ...");
        }
        for (int i3 = 0; i3 < Math.min(b2, 3); i3++) {
            a0Var.a(i3, this.p0);
            Log.d(s0, "  window [" + a(this.p0.c()) + ", " + this.p0.f4451d + ", " + this.p0.e + "]");
        }
        if (b2 > 3) {
            Log.d(s0, "  ...");
        }
        Log.d(s0, "]");
    }

    @Override // com.google.android.exoplayer2.source.t
    public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
        a("loadError", iOException);
    }

    private void a(String str, Exception exc) {
        Log.e(s0, "internalError [" + d() + ", " + str + "]", exc);
    }

    private void a(Metadata metadata, String str) {
        for (int i = 0; i < metadata.a(); i++) {
            Metadata.Entry a2 = metadata.a(i);
            if (a2 instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) a2;
                Log.d(s0, str + String.format("%s: value=%s", textInformationFrame.o0, textInformationFrame.q0));
            } else if (a2 instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) a2;
                Log.d(s0, str + String.format("%s: url=%s", urlLinkFrame.o0, urlLinkFrame.q0));
            } else if (a2 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a2;
                Log.d(s0, str + String.format("%s: owner=%s", privFrame.o0, privFrame.p0));
            } else if (a2 instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) a2;
                Log.d(s0, str + String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.o0, geobFrame.p0, geobFrame.q0, geobFrame.r0));
            } else if (a2 instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) a2;
                Log.d(s0, str + String.format("%s: mimeType=%s, description=%s", apicFrame.o0, apicFrame.p0, apicFrame.q0));
            } else if (a2 instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a2;
                Log.d(s0, str + String.format("%s: language=%s, description=%s", commentFrame.o0, commentFrame.p0, commentFrame.q0));
            } else if (a2 instanceof Id3Frame) {
                Log.d(s0, str + String.format("%s", ((Id3Frame) a2).o0));
            } else if (a2 instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) a2;
                Log.d(s0, str + String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.o0, Long.valueOf(eventMessage.s0), eventMessage.p0));
            }
        }
    }

    private static String a(long j) {
        return j == C.f4435b ? "?" : u0.format(((float) j) / 1000.0f);
    }

    private static String a(com.google.android.exoplayer2.trackselection.f fVar, TrackGroup trackGroup, int i) {
        return c((fVar == null || fVar.a() != trackGroup || fVar.c(i) == -1) ? false : true);
    }
}
