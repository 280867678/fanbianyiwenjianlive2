package tv.danmaku.ijk.media.exo2.p331a;

import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.C2061C;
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
public final class C6575a implements Player.AbstractC2064b, AudioRendererEventListener, DefaultDrmSessionEventListener, MetadataOutput, MediaSourceEventListener, VideoRendererEventListener {

    /* renamed from: a */
    private static final String f34142a = "EventLogger";

    /* renamed from: b */
    private static final int f34143b = 3;

    /* renamed from: c */
    private static final NumberFormat f34144c = NumberFormat.getInstance(Locale.US);

    /* renamed from: d */
    private final MappingTrackSelector f34145d;

    /* renamed from: e */
    private final Timeline.C2080b f34146e = new Timeline.C2080b();

    /* renamed from: f */
    private final Timeline.C2079a f34147f = new Timeline.C2079a();

    /* renamed from: g */
    private final long f34148g = SystemClock.elapsedRealtime();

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
                return ExifInterface.f4742eg;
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
    public void mo432a(int i, MediaSource.C2367a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public void mo431a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public void mo429a(int i, MediaSource.C2367a aVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public void mo417b(int i, MediaSource.C2367a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public void mo416b(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: b */
    public void mo415b(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public void mo410c(int i, MediaSource.C2367a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: c */
    public void mo409c(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    static {
        f34144c.setMinimumFractionDigits(2);
        f34144c.setMaximumFractionDigits(2);
        f34144c.setGroupingUsed(false);
    }

    public C6575a(MappingTrackSelector dVar) {
        this.f34145d = dVar;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo325a(boolean z) {
        Log.d(f34142a, "loading [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo324a(boolean z, int i) {
        Log.d(f34142a, "state [" + m418b() + ", " + z + ", " + m411c(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a_ */
    public void mo323a_(int i) {
        Log.d(f34142a, "repeatMode [" + m402e(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: b */
    public void mo314b(boolean z) {
        Log.d(f34142a, "shuffleModeEnabled [" + z + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: b */
    public void mo322b(int i) {
        Log.d(f34142a, "positionDiscontinuity [" + m400f(i) + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo327a(PlaybackParameters uVar) {
        Log.d(f34142a, "playbackParameters " + String.format("[speed=%.2f, pitch=%.2f]", Float.valueOf(uVar.f17705b), Float.valueOf(uVar.f17706c)));
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo352a(ExoPlaybackException exoPlaybackException) {
        Log.e(f34142a, "playerFailed [" + m418b() + "]", exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
        MappingTrackSelector.C2436a d = this.f34145d.m20929d();
        if (d == null) {
            Log.d(f34142a, "Tracks []");
            return;
        }
        Log.d(f34142a, "Tracks [");
        for (int i = 0; i < d.f17686e; i++) {
            TrackGroupArray b = d.m20922b(i);
            TrackSelection a = gVar.m20896a(i);
            if (b.f15755b > 0) {
                Log.d(f34142a, "  Renderer:" + i + " [");
                for (int i2 = 0; i2 < b.f15755b; i2++) {
                    TrackGroup a2 = b.m22210a(i2);
                    String a3 = m436a(a2.f15751a, d.m20925a(i, i2, false));
                    Log.d(f34142a, "    Group:" + i2 + ", adaptive_supported=" + a3 + " [");
                    for (int i3 = 0; i3 < a2.f15751a; i3++) {
                        String a4 = m422a(a, a2, i3);
                        String d2 = m405d(d.m20926a(i, i2, i3));
                        Log.d(f34142a, "      " + a4 + " Track:" + i3 + ", " + Format.m23767c(a2.m22215a(i3)) + ", supported=" + d2);
                    }
                    Log.d(f34142a, "    ]");
                }
                if (a != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= a.mo20901g()) {
                            break;
                        }
                        Metadata metadata = a.mo20913a(i4).f13185f;
                        if (metadata != null) {
                            Log.d(f34142a, "    Metadata [");
                            m423a(metadata, "      ");
                            Log.d(f34142a, "    ]");
                            break;
                        }
                        i4++;
                    }
                }
                Log.d(f34142a, "  ]");
            }
        }
        TrackGroupArray b2 = d.m20923b();
        if (b2.f15755b > 0) {
            Log.d(f34142a, "  Renderer:None [");
            for (int i5 = 0; i5 < b2.f15755b; i5++) {
                Log.d(f34142a, "    Group:" + i5 + " [");
                TrackGroup a5 = b2.m22210a(i5);
                for (int i6 = 0; i6 < a5.f15751a; i6++) {
                    String c = m407c(false);
                    String d3 = m405d(0);
                    Log.d(f34142a, "      " + c + " Track:" + i6 + ", " + Format.m23767c(a5.m22215a(i6)) + ", supported=" + d3);
                }
                Log.d(f34142a, "    ]");
            }
            Log.d(f34142a, "  ]");
        }
        Log.d(f34142a, "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo354a() {
        Log.d(f34142a, "seekProcessed");
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    /* renamed from: a */
    public void mo424a(Metadata metadata) {
        Log.d(f34142a, "onMetadata [");
        m423a(metadata, "  ");
        Log.d(f34142a, "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: c */
    public void mo408c(DecoderCounters dVar) {
        Log.d(f34142a, "audioEnabled [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public void mo437a(int i) {
        Log.d(f34142a, "audioSessionId [" + i + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public void mo412b(String str, long j, long j2) {
        Log.d(f34142a, "audioDecoderInitialized [" + m418b() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: b */
    public void mo414b(Format format) {
        Log.d(f34142a, "audioFormatChanged [" + m418b() + ", " + Format.m23767c(format) + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: d */
    public void mo404d(DecoderCounters dVar) {
        Log.d(f34142a, "audioDisabled [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
    /* renamed from: a */
    public void mo433a(int i, long j, long j2) {
        m419a("audioTrackUnderrun [" + i + ", " + j + ", " + j2 + "]", (Exception) null);
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo425a(DecoderCounters dVar) {
        Log.d(f34142a, "videoEnabled [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo420a(String str, long j, long j2) {
        Log.d(f34142a, "videoDecoderInitialized [" + m418b() + ", " + str + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo426a(Format format) {
        Log.d(f34142a, "videoFormatChanged [" + m418b() + ", " + Format.m23767c(format) + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: b */
    public void mo413b(DecoderCounters dVar) {
        Log.d(f34142a, "videoDisabled [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo434a(int i, long j) {
        Log.d(f34142a, "droppedFrames [" + m418b() + ", " + i + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo435a(int i, int i2, int i3, float f) {
        Log.d(f34142a, "videoSizeChanged [" + i + ", " + i2 + "]");
    }

    @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
    /* renamed from: a */
    public void mo427a(Surface surface) {
        Log.d(f34142a, "renderedFirstFrame [" + surface + "]");
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: a */
    public void mo421a(Exception exc) {
        m419a("drmSessionManagerError", exc);
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: e */
    public void mo403e() {
        Log.d(f34142a, "drmKeysRestored [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: f */
    public void mo401f() {
        Log.d(f34142a, "drmKeysRemoved [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener
    /* renamed from: d */
    public void mo406d() {
        Log.d(f34142a, "drmKeysLoaded [" + m418b() + "]");
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo330a(Timeline acVar, Object obj, int i) {
        int c = acVar.mo21556c();
        int b = acVar.mo21559b();
        Log.d(f34142a, "sourceInfo [periodCount=" + c + ", windowCount=" + b);
        for (int i2 = 0; i2 < Math.min(c, 3); i2++) {
            acVar.m23664a(i2, this.f34147f);
            Log.d(f34142a, "  period [" + m428a(this.f34147f.m23657a()) + "]");
        }
        if (c > 3) {
            Log.d(f34142a, "  ...");
        }
        for (int i3 = 0; i3 < Math.min(b, 3); i3++) {
            acVar.m23662a(i3, this.f34146e);
            Log.d(f34142a, "  window [" + m428a(this.f34146e.m23637c()) + ", " + this.f34146e.f13296d + ", " + this.f34146e.f13297e + "]");
        }
        if (b > 3) {
            Log.d(f34142a, "  ...");
        }
        Log.d(f34142a, "]");
    }

    @Override // com.google.android.exoplayer2.source.MediaSourceEventListener
    /* renamed from: a */
    public void mo430a(int i, @Nullable MediaSource.C2367a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar, IOException iOException, boolean z) {
        m419a("loadError", iOException);
    }

    /* renamed from: a */
    private void m419a(String str, Exception exc) {
        Log.e(f34142a, "internalError [" + m418b() + ", " + str + "]", exc);
    }

    /* renamed from: a */
    private void m423a(Metadata metadata, String str) {
        for (int i = 0; i < metadata.m22542a(); i++) {
            Metadata.Entry a = metadata.m22541a(i);
            if (a instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) a;
                Log.d(f34142a, str + String.format("%s: value=%s", textInformationFrame.f15447g, textInformationFrame.f15456b));
            } else if (a instanceof UrlLinkFrame) {
                UrlLinkFrame urlLinkFrame = (UrlLinkFrame) a;
                Log.d(f34142a, str + String.format("%s: url=%s", urlLinkFrame.f15447g, urlLinkFrame.f15458b));
            } else if (a instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a;
                Log.d(f34142a, str + String.format("%s: owner=%s", privFrame.f15447g, privFrame.f15453b));
            } else if (a instanceof GeobFrame) {
                GeobFrame geobFrame = (GeobFrame) a;
                Log.d(f34142a, str + String.format("%s: mimeType=%s, filename=%s, description=%s", geobFrame.f15447g, geobFrame.f15443b, geobFrame.f15444c, geobFrame.f15445d));
            } else if (a instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) a;
                Log.d(f34142a, str + String.format("%s: mimeType=%s, description=%s", apicFrame.f15447g, apicFrame.f15420b, apicFrame.f15421c));
            } else if (a instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) a;
                Log.d(f34142a, str + String.format("%s: language=%s, description=%s", commentFrame.f15447g, commentFrame.f15439b, commentFrame.f15440c));
            } else if (a instanceof Id3Frame) {
                Log.d(f34142a, str + String.format("%s", ((Id3Frame) a).f15447g));
            } else if (a instanceof EventMessage) {
                EventMessage eventMessage = (EventMessage) a;
                Log.d(f34142a, str + String.format("EMSG: scheme=%s, id=%d, value=%s", eventMessage.f15410a, Long.valueOf(eventMessage.f15414e), eventMessage.f15411b));
            }
        }
    }

    /* renamed from: b */
    private String m418b() {
        return m428a(SystemClock.elapsedRealtime() - this.f34148g);
    }

    /* renamed from: a */
    private static String m428a(long j) {
        return j == C2061C.f13111b ? "?" : f34144c.format(((float) j) / 1000.0f);
    }

    /* renamed from: a */
    private static String m422a(TrackSelection fVar, TrackGroup trackGroup, int i) {
        return m407c((fVar == null || fVar.mo20902f() != trackGroup || fVar.mo20905c(i) == -1) ? false : true);
    }
}
