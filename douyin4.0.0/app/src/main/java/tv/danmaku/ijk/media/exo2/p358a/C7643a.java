package tv.danmaku.ijk.media.exo2.p358a;

import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* compiled from: EventLogger.java */
/* renamed from: tv.danmaku.ijk.media.exo2.a.a */
/* loaded from: classes2.dex */
public final class C7643a implements Player.AbstractC2426b, AudioRendererEventListener, DefaultDrmSessionEventListener, MetadataOutput, MediaSourceEventListener, VideoRendererEventListener {

    /* renamed from: a */
    private static final String f37660a = "EventLogger";

    /* renamed from: b */
    private static final int f37661b = 3;

    /* renamed from: c */
    private static final NumberFormat f37662c = NumberFormat.getInstance(Locale.US);

    /* renamed from: d */
    private final MappingTrackSelector f37663d;

    /* renamed from: e */
    private final Timeline.C2442b f37664e = new Timeline.C2442b();

    /* renamed from: f */
    private final Timeline.C2441a f37665f = new Timeline.C2441a();

    /* renamed from: g */
    private final long f37666g = SystemClock.elapsedRealtime();

    /* renamed from: a */
    private static String m436a(int i, int i2) {
        return i < 2 ? "N/A" : i2 != 0 ? i2 != 8 ? i2 != 16 ? "?" : "YES" : "YES_NOT_SEAMLESS" : "NO";
    }

    /* renamed from: c */
    private static String m411c(int i) {
        switch (i) {
            case 1:
                return "I";
            case 2:
                return "B";
            case 3:
                return "R";
            case 4:
                return ExifInterface.f6153em;
            default:
                return "?";
        }
    }

    /* renamed from: c */
    private static String m407c(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    /* renamed from: d */
    private static String m405d(int i) {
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

    /* renamed from: e */
    private static String m402e(int i) {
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

    /* renamed from: f */
    private static String m400f(int i) {
        if (i == 4) {
            return "INTERNAL";
        }
        switch (i) {
            case 0:
                return "PERIOD_TRANSITION";
            case 1:
                return "SEEK";
            case 2:
                return "SEEK_ADJUSTMENT";
            default:
                return "?";
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public void mo432a(int i, MediaSource.C2729a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public void mo431a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public void mo429a(int i, MediaSource.C2729a aVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public void mo417b(int i, MediaSource.C2729a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public void mo416b(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public void mo415b(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public void mo410c(int i, MediaSource.C2729a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public void mo409c(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
    }

    static {
        f37662c.setMinimumFractionDigits(2);
        f37662c.setMaximumFractionDigits(2);
        f37662c.setGroupingUsed(false);
    }

    public C7643a(MappingTrackSelector dVar) {
        this.f37663d = dVar;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo325a(boolean z) {
        Log.d(f37660a, "loading [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo324a(boolean z, int i) {
        Log.d(f37660a, "state [" + m418b() + ", " + z + ", " + m411c(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: c_ */
    public void mo311c_(int i) {
        Log.d(f37660a, "repeatMode [" + m402e(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: b */
    public void mo315b(boolean z) {
        Log.d(f37660a, "shuffleModeEnabled [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: b */
    public void mo323b(int i) {
        Log.d(f37660a, "positionDiscontinuity [" + m400f(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo327a(PlaybackParameters uVar) {
        Log.d(f37660a, "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(uVar.f19731b), Float.valueOf(uVar.f19732c)));
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo352a(ExoPlaybackException exoPlaybackException) {
        Log.e(f37660a, "playerFailed [" + m418b() + "]", exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        MappingTrackSelector.C2798a d = this.f37663d.m23514d();
        if (d == null) {
            Log.d(f37660a, "Tracks []");
            return;
        }
        Log.d(f37660a, "Tracks [");
        for (int i = 0; i < d.f19712e; i++) {
            TrackGroupArray b = d.m23507b(i);
            TrackSelection a = gVar.m23481a(i);
            if (b.f17781b > 0) {
                Log.d(f37660a, "  Renderer:" + i + " [");
                for (int i2 = 0; i2 < b.f17781b; i2++) {
                    TrackGroup a2 = b.m24795a(i2);
                    String a3 = m436a(a2.f17777a, d.m23510a(i, i2, false));
                    Log.d(f37660a, "    Group:" + i2 + ", adaptive_supported=" + a3 + " [");
                    for (int i3 = 0; i3 < a2.f17777a; i3++) {
                        String a4 = m422a(a, a2, i3);
                        String d2 = m405d(d.m23511a(i, i2, i3));
                        Log.d(f37660a, "      " + a4 + " Track:" + i3 + ", " + Format.m26352c(a2.m24800a(i3)) + ", supported=" + d2);
                    }
                    Log.d(f37660a, "    ]");
                }
                if (a != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= a.mo23486g()) {
                            break;
                        }
                        Metadata metadata = a.mo23498a(i4).f15211f;
                        if (metadata != null) {
                            Log.d(f37660a, "    Metadata [");
                            m423a(metadata, "      ");
                            Log.d(f37660a, "    ]");
                            break;
                        }
                        i4++;
                    }
                }
                Log.d(f37660a, "  ]");
            }
        }
        TrackGroupArray b2 = d.m23508b();
        if (b2.f17781b > 0) {
            Log.d(f37660a, "  Renderer:None [");
            for (int i5 = 0; i5 < b2.f17781b; i5++) {
                Log.d(f37660a, "    Group:" + i5 + " [");
                TrackGroup a5 = b2.m24795a(i5);
                for (int i6 = 0; i6 < a5.f17777a; i6++) {
                    String c = m407c(false);
                    String d3 = m405d(0);
                    Log.d(f37660a, "      " + c + " Track:" + i6 + ", " + Format.m26352c(a5.m24800a(i6)) + ", supported=" + d3);
                }
                Log.d(f37660a, "    ]");
            }
            Log.d(f37660a, "  ]");
        }
        Log.d(f37660a, "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo354a() {
        Log.d(f37660a, "seekProcessed");
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    /* renamed from: a */
    public void mo424a(Metadata metadata) {
        Log.d(f37660a, "onMetadata [");
        m423a(metadata, "  ");
        Log.d(f37660a, "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: c */
    public void mo408c(DecoderCounters dVar) {
        Log.d(f37660a, "audioEnabled [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public void mo437a(int i) {
        Log.d(f37660a, "audioSessionId [" + i + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public void mo412b(String str, long j, long j2) {
        Log.d(f37660a, "audioDecoderInitialized [" + m418b() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public void mo414b(Format format) {
        Log.d(f37660a, "audioFormatChanged [" + m418b() + ", " + Format.m26352c(format) + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: d */
    public void mo404d(DecoderCounters dVar) {
        Log.d(f37660a, "audioDisabled [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public void mo433a(int i, long j, long j2) {
        m419a("audioTrackUnderrun [" + i + ", " + j + ", " + j2 + "]", (Exception) null);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo425a(DecoderCounters dVar) {
        Log.d(f37660a, "videoEnabled [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo420a(String str, long j, long j2) {
        Log.d(f37660a, "videoDecoderInitialized [" + m418b() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo426a(Format format) {
        Log.d(f37660a, "videoFormatChanged [" + m418b() + ", " + Format.m26352c(format) + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: b */
    public void mo413b(DecoderCounters dVar) {
        Log.d(f37660a, "videoDisabled [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo434a(int i, long j) {
        Log.d(f37660a, "droppedFrames [" + m418b() + ", " + i + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo435a(int i, int i2, int i3, float f) {
        Log.d(f37660a, "videoSizeChanged [" + i + ", " + i2 + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo427a(Surface surface) {
        Log.d(f37660a, "renderedFirstFrame [" + surface + "]");
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: a */
    public void mo421a(Exception exc) {
        m419a("drmSessionManagerError", exc);
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: e */
    public void mo403e() {
        Log.d(f37660a, "drmKeysRestored [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: f */
    public void mo401f() {
        Log.d(f37660a, "drmKeysRemoved [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: d */
    public void mo406d() {
        Log.d(f37660a, "drmKeysLoaded [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo330a(Timeline acVar, Object obj, int i) {
        int c = acVar.mo24141c();
        int b = acVar.mo24144b();
        Log.d(f37660a, "sourceInfo [periodCount=" + c + ", windowCount=" + b);
        for (int i2 = 0; i2 < Math.min(c, 3); i2++) {
            acVar.m26249a(i2, this.f37665f);
            Log.d(f37660a, "  period [" + m428a(this.f37665f.m26242a()) + "]");
        }
        if (c > 3) {
            Log.d(f37660a, "  ...");
        }
        for (int i3 = 0; i3 < Math.min(b, 3); i3++) {
            acVar.m26247a(i3, this.f37664e);
            Log.d(f37660a, "  window [" + m428a(this.f37664e.m26222c()) + ", " + this.f37664e.f15322d + ", " + this.f37664e.f15323e + "]");
        }
        if (b > 3) {
            Log.d(f37660a, "  ...");
        }
        Log.d(f37660a, "]");
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public void mo430a(int i, @Nullable MediaSource.C2729a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar, IOException iOException, boolean z) {
        m419a("loadError", iOException);
    }

    /* renamed from: a */
    private void m419a(String str, Exception exc) {
        Log.e(f37660a, "internalError [" + m418b() + ", " + str + "]", exc);
    }

    /* renamed from: a */
    private void m423a(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m25127a(); i++) {
            Metadata.Entry a = metadata.m25126a(i);
            if (a instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) a;
                Log.d(f37660a, str + String.format("%s: value=%s", textInformationFrame.f17473g, textInformationFrame.f17482b));
            } else if (a instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) a;
                Log.d(f37660a, str + String.format("%s: url=%s", urlLinkFrame.f17473g, urlLinkFrame.f17484b));
            } else if (a instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a;
                Log.d(f37660a, str + String.format("%s: owner=%s", privFrame.f17473g, privFrame.f17479b));
            } else if (a instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) a;
                Log.d(f37660a, str + String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.f17473g, geobFrame.f17469b, geobFrame.f17470c, geobFrame.f17471d));
            } else if (a instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) a;
                Log.d(f37660a, str + String.format("%s: mimeType=%s, description=%s", apicFrame.f17473g, apicFrame.f17446b, apicFrame.f17447c));
            } else if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                Log.d(f37660a, str + String.format("%s: language=%s, description=%s", commentFrame.f17473g, commentFrame.f17465b, commentFrame.f17466c));
            } else if (a instanceof Id3Frame) {
                Log.d(f37660a, str + String.format("%s", ((Id3Frame) a).f17473g));
            } else if (a instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) a;
                Log.d(f37660a, str + String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.f17436a, Long.valueOf(eventMessage.f17440e), eventMessage.f17437b));
            }
        }
    }

    /* renamed from: b */
    private String m418b() {
        return m428a(SystemClock.elapsedRealtime() - this.f37666g);
    }

    /* renamed from: a */
    private static String m428a(long j) {
        return j == C2423C.f15137b ? "?" : f37662c.format(((float) j) / 1000.0f);
    }

    /* renamed from: a */
    private static String m422a(TrackSelection fVar, TrackGroup trackGroup, int i) {
        return m407c((fVar == null || fVar.mo23487f() != trackGroup || fVar.mo23490c(i) == -1) ? false : true);
    }
}
