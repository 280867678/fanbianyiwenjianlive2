package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p180a.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.exo2.p358a.C7643a;
import tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.p359a.IjkTrackInfo;

/* renamed from: tv.danmaku.ijk.media.exo2.f */
/* loaded from: classes2.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements Player.AbstractC2426b, AnalyticsListener {

    /* renamed from: a */
    public static int f37680a = 2702;

    /* renamed from: ab */
    private static final String f37681ab = "IjkExo2MediaPlayer";

    /* renamed from: b */
    protected Context f37682b;

    /* renamed from: c */
    protected SimpleExoPlayer f37683c;

    /* renamed from: d */
    protected C7643a f37684d;

    /* renamed from: e */
    protected DefaultRenderersFactory f37685e;

    /* renamed from: f */
    protected MediaSource f37686f;

    /* renamed from: g */
    protected DefaultTrackSelector f37687g;

    /* renamed from: h */
    protected String f37688h;

    /* renamed from: i */
    protected Surface f37689i;

    /* renamed from: k */
    protected PlaybackParameters f37691k;

    /* renamed from: l */
    protected int f37692l;

    /* renamed from: m */
    protected int f37693m;

    /* renamed from: o */
    protected boolean f37695o;

    /* renamed from: u */
    protected ExoSourceManager f37701u;

    /* renamed from: v */
    protected File f37702v;

    /* renamed from: j */
    protected Map<String, String> f37690j = new HashMap();

    /* renamed from: p */
    protected boolean f37696p = true;

    /* renamed from: q */
    protected boolean f37697q = false;

    /* renamed from: r */
    protected boolean f37698r = false;

    /* renamed from: s */
    protected boolean f37699s = false;

    /* renamed from: t */
    protected boolean f37700t = false;

    /* renamed from: w */
    protected int f37703w = 0;

    /* renamed from: n */
    protected int f37694n = 1;

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo354a() {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo152a(Context context, int i) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo351a(AnalyticsListener.C2436a aVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo350a(AnalyticsListener.C2436a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo349a(AnalyticsListener.C2436a aVar, int i, int i2) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo347a(AnalyticsListener.C2436a aVar, int i, long j) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo346a(AnalyticsListener.C2436a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo345a(AnalyticsListener.C2436a aVar, int i, Format format) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo344a(AnalyticsListener.C2436a aVar, int i, DecoderCounters dVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo343a(AnalyticsListener.C2436a aVar, int i, String str, long j) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo342a(AnalyticsListener.C2436a aVar, @Nullable NetworkInfo networkInfo) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo341a(AnalyticsListener.C2436a aVar, Surface surface) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo340a(AnalyticsListener.C2436a aVar, ExoPlaybackException exoPlaybackException) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo339a(AnalyticsListener.C2436a aVar, Metadata metadata) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo338a(AnalyticsListener.C2436a aVar, TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo337a(AnalyticsListener.C2436a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo336a(AnalyticsListener.C2436a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar, IOException iOException, boolean z) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo335a(AnalyticsListener.C2436a aVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo334a(AnalyticsListener.C2436a aVar, PlaybackParameters uVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo333a(AnalyticsListener.C2436a aVar, Exception exc) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo332a(AnalyticsListener.C2436a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo331a(AnalyticsListener.C2436a aVar, boolean z, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo330a(Timeline acVar, Object obj, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo327a(PlaybackParameters uVar) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo325a(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: b */
    public void mo323b(int i) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo322b(AnalyticsListener.C2436a aVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo320b(AnalyticsListener.C2436a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo318b(AnalyticsListener.C2436a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo317b(AnalyticsListener.C2436a aVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo316b(AnalyticsListener.C2436a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: b */
    public void mo315b(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo136c(int i) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: c */
    public void mo314c(AnalyticsListener.C2436a aVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: c */
    public void mo313c(AnalyticsListener.C2436a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: c */
    public void mo312c(AnalyticsListener.C2436a aVar, MediaSourceEventListener.C2756b bVar, MediaSourceEventListener.C2757c cVar) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo135c(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: c_ */
    public void mo311c_(int i) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: d */
    public void mo310d(AnalyticsListener.C2436a aVar) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: e */
    public void mo308e(AnalyticsListener.C2436a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo131e(boolean z) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: f */
    public void mo307f(AnalyticsListener.C2436a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo129f(boolean z) {
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: g */
    public void mo305g(AnalyticsListener.C2436a aVar) {
    }

    /* renamed from: g */
    public IjkTrackInfo[] mo120y() {
        return null;
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: h */
    public void mo303h(AnalyticsListener.C2436a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: j */
    public int mo125j() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: k */
    public int mo124k() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: n */
    public MediaInfo mo122n() {
        return null;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: o */
    public boolean mo121o() {
        return true;
    }

    public IjkExo2MediaPlayer(Context context) {
        this.f37682b = context.getApplicationContext();
        this.f37701u = ExoSourceManager.m367a(context, this.f37690j);
    }

    /* renamed from: D */
    private int m355D() {
        if (this.f37683c != null) {
            for (int i = 0; i < this.f37683c.mo25339C(); i++) {
                if (this.f37683c.mo25310c(i) == 2) {
                    return i;
                }
            }
        }
        return 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo108a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            mo109a((Surface) null);
        } else {
            mo109a(surfaceHolder.getSurface());
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo109a(Surface surface) {
        this.f37689i = surface;
        if (this.f37683c != null) {
            if (surface != null && !surface.isValid()) {
                this.f37689i = null;
            }
            this.f37683c.mo26296a(surface);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo150a(Context context, Uri uri, Map<String, String> map) {
        if (map != null) {
            this.f37690j.clear();
            this.f37690j.putAll(map);
        }
        mo151a(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo148a(String str) {
        mo151a(this.f37682b, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo151a(Context context, Uri uri) {
        this.f37688h = uri.toString();
        this.f37686f = this.f37701u.m362a(this.f37688h, this.f37699s, this.f37700t, this.f37698r, this.f37702v);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo149a(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: b */
    public String mo138b() {
        return this.f37688h;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo137c() throws IllegalStateException {
        if (this.f37683c == null) {
            this.f37687g = new DefaultTrackSelector(new AdaptiveTrackSelection.C2794a(new DefaultBandwidthMeter()));
            this.f37684d = new C7643a(this.f37687g);
            this.f37685e = new DefaultRenderersFactory(this.f37682b, 2);
            this.f37683c = ExoPlayerFactory.m25345a(this.f37685e, this.f37687g, new DefaultLoadControl(), (DrmSessionManager<FrameworkMediaCrypto>) null);
            this.f37683c.mo25328a((Player.AbstractC2426b) this);
            this.f37683c.m26291a((AnalyticsListener) this);
            this.f37683c.mo25328a((Player.AbstractC2426b) this.f37684d);
            PlaybackParameters uVar = this.f37691k;
            if (uVar != null) {
                this.f37683c.mo25322a(uVar);
            }
            Surface surface = this.f37689i;
            if (surface != null) {
                this.f37683c.mo26296a(surface);
            }
            this.f37683c.mo25326a(this.f37686f);
            this.f37683c.mo25320a(false);
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo134d() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar != null) {
            abVar.mo25320a(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo132e() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar != null) {
            abVar.mo25298n();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo130f() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar != null) {
            abVar.mo25320a(false);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: h */
    public int mo127h() {
        return this.f37692l;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: i */
    public int mo126i() {
        return this.f37693m;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar == null) {
            return false;
        }
        switch (abVar.mo25308d()) {
            case 2:
            case 3:
                return this.f37683c.mo25306f();
            default:
                return false;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar != null) {
            abVar.mo25330a(j);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar == null) {
            return 0L;
        }
        return abVar.mo25292t();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar == null) {
            return 0L;
        }
        return abVar.mo25293s();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar != null) {
            abVar.mo25298n();
            this.f37683c = null;
        }
        ExoSourceManager eVar = this.f37701u;
        if (eVar != null) {
            eVar.m357c();
        }
        this.f37689i = null;
        this.f37688h = null;
        this.f37692l = 0;
        this.f37693m = 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo133d(boolean z) {
        this.f37698r = z;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: m */
    public boolean mo123m() {
        return this.f37698r;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar != null) {
            abVar.m26298a((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.f37703w;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        if (this.f37683c != null) {
            mo106l();
            this.f37684d = null;
        }
    }

    /* renamed from: q */
    public void m301q() {
        this.f37683c.mo25299m();
    }

    /* renamed from: g */
    public void m304g(boolean z) {
        this.f37699s = z;
    }

    /* renamed from: r */
    public boolean m300r() {
        return this.f37699s;
    }

    /* renamed from: s */
    public boolean m299s() {
        return this.f37700t;
    }

    /* renamed from: h */
    public void m302h(boolean z) {
        this.f37700t = z;
    }

    /* renamed from: t */
    public File m298t() {
        return this.f37702v;
    }

    /* renamed from: a */
    public void m326a(File file) {
        this.f37702v = file;
    }

    /* renamed from: u */
    public MediaSource m297u() {
        return this.f37686f;
    }

    /* renamed from: a */
    public void m328a(MediaSource sVar) {
        this.f37686f = sVar;
    }

    /* renamed from: v */
    public ExoSourceManager m296v() {
        return this.f37701u;
    }

    /* renamed from: a */
    public void m353a(@Size(min = 0) float f, @Size(min = 0) float f2) {
        PlaybackParameters uVar = new PlaybackParameters(f, f2);
        this.f37691k = uVar;
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar != null) {
            abVar.mo25322a(uVar);
        }
    }

    /* renamed from: w */
    public float m295w() {
        return this.f37683c.mo25301k().f19731b;
    }

    /* renamed from: x */
    public int m294x() {
        SimpleExoPlayer abVar = this.f37683c;
        if (abVar == null) {
            return 0;
        }
        return abVar.mo25290v();
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo324a(boolean z, int i) {
        if (!(this.f37695o == z && this.f37694n == i)) {
            if (this.f37697q) {
                switch (i) {
                    case 3:
                    case 4:
                        m225b(IMediaPlayer.f37873C, this.f37683c.mo25290v());
                        this.f37697q = false;
                        break;
                }
            }
            if (this.f37696p && i == 3) {
                m231A();
                this.f37696p = false;
            }
            switch (i) {
                case 2:
                    m225b(IMediaPlayer.f37872B, this.f37683c.mo25290v());
                    this.f37697q = true;
                    break;
                case 4:
                    m230B();
                    break;
            }
        }
        this.f37695o = z;
        this.f37694n = i;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo352a(ExoPlaybackException exoPlaybackException) {
        m228a(1, 1);
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo321b(AnalyticsListener.C2436a aVar, int i) {
        m225b(f37680a, i);
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo319b(AnalyticsListener.C2436a aVar, int i, DecoderCounters dVar) {
        this.f37703w = 0;
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: d */
    public void mo309d(AnalyticsListener.C2436a aVar, int i) {
        this.f37703w = i;
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo348a(AnalyticsListener.C2436a aVar, int i, int i2, int i3, float f) {
        this.f37692l = i;
        this.f37693m = i2;
        m227a(i, i2, 1, 1);
        if (i3 > 0) {
            m225b(10001, i3);
        }
    }
}
