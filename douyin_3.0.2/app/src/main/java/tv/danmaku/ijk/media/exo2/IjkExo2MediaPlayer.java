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
import com.google.android.exoplayer2.p160a.AnalyticsListener;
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
import tv.danmaku.ijk.media.exo2.p331a.C6575a;
import tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.p332a.IjkTrackInfo;

/* renamed from: tv.danmaku.ijk.media.exo2.f */
/* loaded from: classes2.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements Player.AbstractC2064b, AnalyticsListener {

    /* renamed from: a */
    public static int f34162a = 2702;

    /* renamed from: ab */
    private static final String f34163ab = "IjkExo2MediaPlayer";

    /* renamed from: b */
    protected Context f34164b;

    /* renamed from: c */
    protected SimpleExoPlayer f34165c;

    /* renamed from: d */
    protected C6575a f34166d;

    /* renamed from: e */
    protected DefaultRenderersFactory f34167e;

    /* renamed from: f */
    protected MediaSource f34168f;

    /* renamed from: g */
    protected DefaultTrackSelector f34169g;

    /* renamed from: h */
    protected String f34170h;

    /* renamed from: i */
    protected Surface f34171i;

    /* renamed from: k */
    protected PlaybackParameters f34173k;

    /* renamed from: l */
    protected int f34174l;

    /* renamed from: m */
    protected int f34175m;

    /* renamed from: o */
    protected boolean f34177o;

    /* renamed from: u */
    protected ExoSourceManager f34183u;

    /* renamed from: v */
    protected File f34184v;

    /* renamed from: j */
    protected Map<String, String> f34172j = new HashMap();

    /* renamed from: p */
    protected boolean f34178p = true;

    /* renamed from: q */
    protected boolean f34179q = false;

    /* renamed from: r */
    protected boolean f34180r = false;

    /* renamed from: s */
    protected boolean f34181s = false;

    /* renamed from: t */
    protected boolean f34182t = false;

    /* renamed from: w */
    protected int f34185w = 0;

    /* renamed from: n */
    protected int f34176n = 1;

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo354a() {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo152a(Context context, int i) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo351a(AnalyticsListener.C2074a aVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo350a(AnalyticsListener.C2074a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo349a(AnalyticsListener.C2074a aVar, int i, int i2) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo347a(AnalyticsListener.C2074a aVar, int i, long j) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo346a(AnalyticsListener.C2074a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo345a(AnalyticsListener.C2074a aVar, int i, Format format) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo344a(AnalyticsListener.C2074a aVar, int i, DecoderCounters dVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo343a(AnalyticsListener.C2074a aVar, int i, String str, long j) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo342a(AnalyticsListener.C2074a aVar, @Nullable NetworkInfo networkInfo) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo341a(AnalyticsListener.C2074a aVar, Surface surface) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo340a(AnalyticsListener.C2074a aVar, ExoPlaybackException exoPlaybackException) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo339a(AnalyticsListener.C2074a aVar, Metadata metadata) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo338a(AnalyticsListener.C2074a aVar, TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo337a(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo336a(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar, IOException iOException, boolean z) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo335a(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo334a(AnalyticsListener.C2074a aVar, PlaybackParameters uVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo333a(AnalyticsListener.C2074a aVar, Exception exc) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo332a(AnalyticsListener.C2074a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo331a(AnalyticsListener.C2074a aVar, boolean z, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo330a(Timeline acVar, Object obj, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo327a(PlaybackParameters uVar) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo325a(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a_ */
    public void mo323a_(int i) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: b */
    public void mo322b(int i) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo321b(AnalyticsListener.C2074a aVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo319b(AnalyticsListener.C2074a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo317b(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo316b(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo315b(AnalyticsListener.C2074a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: b */
    public void mo314b(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo136c(int i) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: c */
    public void mo313c(AnalyticsListener.C2074a aVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: c */
    public void mo312c(AnalyticsListener.C2074a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: c */
    public void mo311c(AnalyticsListener.C2074a aVar, MediaSourceEventListener.C2394b bVar, MediaSourceEventListener.C2395c cVar) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo135c(boolean z) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: d */
    public void mo310d(AnalyticsListener.C2074a aVar) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: e */
    public void mo308e(AnalyticsListener.C2074a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo131e(boolean z) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: f */
    public void mo307f(AnalyticsListener.C2074a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo129f(boolean z) {
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: g */
    public void mo305g(AnalyticsListener.C2074a aVar) {
    }

    /* renamed from: g */
    public IjkTrackInfo[] mo120y() {
        return null;
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: h */
    public void mo303h(AnalyticsListener.C2074a aVar) {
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
        this.f34164b = context.getApplicationContext();
        this.f34183u = ExoSourceManager.m367a(context, this.f34172j);
    }

    /* renamed from: D */
    private int m355D() {
        if (this.f34165c != null) {
            for (int i = 0; i < this.f34165c.mo22754C(); i++) {
                if (this.f34165c.mo22725c(i) == 2) {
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
        this.f34171i = surface;
        if (this.f34165c != null) {
            if (surface != null && !surface.isValid()) {
                this.f34171i = null;
            }
            this.f34165c.mo23711a(surface);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo150a(Context context, Uri uri, Map<String, String> map) {
        if (map != null) {
            this.f34172j.clear();
            this.f34172j.putAll(map);
        }
        mo151a(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo148a(String str) {
        mo151a(this.f34164b, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo151a(Context context, Uri uri) {
        this.f34170h = uri.toString();
        this.f34168f = this.f34183u.m362a(this.f34170h, this.f34181s, this.f34182t, this.f34180r, this.f34184v);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo149a(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: b */
    public String mo138b() {
        return this.f34170h;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo137c() throws IllegalStateException {
        if (this.f34165c == null) {
            this.f34169g = new DefaultTrackSelector(new AdaptiveTrackSelection.C2432a(new DefaultBandwidthMeter()));
            this.f34166d = new C6575a(this.f34169g);
            this.f34167e = new DefaultRenderersFactory(this.f34164b, 2);
            this.f34165c = ExoPlayerFactory.m22760a(this.f34167e, this.f34169g, new DefaultLoadControl(), (DrmSessionManager<FrameworkMediaCrypto>) null);
            this.f34165c.mo22743a((Player.AbstractC2064b) this);
            this.f34165c.m23706a((AnalyticsListener) this);
            this.f34165c.mo22743a((Player.AbstractC2064b) this.f34166d);
            PlaybackParameters uVar = this.f34173k;
            if (uVar != null) {
                this.f34165c.mo22737a(uVar);
            }
            Surface surface = this.f34171i;
            if (surface != null) {
                this.f34165c.mo23711a(surface);
            }
            this.f34165c.mo22741a(this.f34168f);
            this.f34165c.mo22735a(false);
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo134d() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar != null) {
            abVar.mo22735a(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo132e() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar != null) {
            abVar.mo22713n();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo130f() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar != null) {
            abVar.mo22735a(false);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: h */
    public int mo127h() {
        return this.f34174l;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: i */
    public int mo126i() {
        return this.f34175m;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar == null) {
            return false;
        }
        switch (abVar.mo22723d()) {
            case 2:
            case 3:
                return this.f34165c.mo22721f();
            default:
                return false;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar != null) {
            abVar.mo22745a(j);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar == null) {
            return 0L;
        }
        return abVar.mo22707t();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar == null) {
            return 0L;
        }
        return abVar.mo22708s();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar != null) {
            abVar.mo22713n();
            this.f34165c = null;
        }
        ExoSourceManager eVar = this.f34183u;
        if (eVar != null) {
            eVar.m357c();
        }
        this.f34171i = null;
        this.f34170h = null;
        this.f34174l = 0;
        this.f34175m = 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo133d(boolean z) {
        this.f34180r = z;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: m */
    public boolean mo123m() {
        return this.f34180r;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar != null) {
            abVar.m23713a((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.f34185w;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        if (this.f34165c != null) {
            mo106l();
            this.f34166d = null;
        }
    }

    /* renamed from: q */
    public void m301q() {
        this.f34165c.mo22714m();
    }

    /* renamed from: g */
    public void m304g(boolean z) {
        this.f34181s = z;
    }

    /* renamed from: r */
    public boolean m300r() {
        return this.f34181s;
    }

    /* renamed from: s */
    public boolean m299s() {
        return this.f34182t;
    }

    /* renamed from: h */
    public void m302h(boolean z) {
        this.f34182t = z;
    }

    /* renamed from: t */
    public File m298t() {
        return this.f34184v;
    }

    /* renamed from: a */
    public void m326a(File file) {
        this.f34184v = file;
    }

    /* renamed from: u */
    public MediaSource m297u() {
        return this.f34168f;
    }

    /* renamed from: a */
    public void m328a(MediaSource sVar) {
        this.f34168f = sVar;
    }

    /* renamed from: v */
    public ExoSourceManager m296v() {
        return this.f34183u;
    }

    /* renamed from: a */
    public void m353a(@Size(min = 0) float f, @Size(min = 0) float f2) {
        PlaybackParameters uVar = new PlaybackParameters(f, f2);
        this.f34173k = uVar;
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar != null) {
            abVar.mo22737a(uVar);
        }
    }

    /* renamed from: w */
    public float m295w() {
        return this.f34165c.mo22716k().f17705b;
    }

    /* renamed from: x */
    public int m294x() {
        SimpleExoPlayer abVar = this.f34165c;
        if (abVar == null) {
            return 0;
        }
        return abVar.mo22705v();
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo324a(boolean z, int i) {
        if (!(this.f34177o == z && this.f34176n == i)) {
            if (this.f34179q) {
                switch (i) {
                    case 3:
                    case 4:
                        m225b(IMediaPlayer.f34355C, this.f34165c.mo22705v());
                        this.f34179q = false;
                        break;
                }
            }
            if (this.f34178p && i == 3) {
                m231A();
                this.f34178p = false;
            }
            switch (i) {
                case 2:
                    m225b(IMediaPlayer.f34354B, this.f34165c.mo22705v());
                    this.f34179q = true;
                    break;
                case 4:
                    m230B();
                    break;
            }
        }
        this.f34177o = z;
        this.f34176n = i;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo352a(ExoPlaybackException exoPlaybackException) {
        m228a(1, 1);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo320b(AnalyticsListener.C2074a aVar, int i) {
        m225b(f34162a, i);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo318b(AnalyticsListener.C2074a aVar, int i, DecoderCounters dVar) {
        this.f34185w = 0;
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: d */
    public void mo309d(AnalyticsListener.C2074a aVar, int i) {
        this.f34185w = i;
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo348a(AnalyticsListener.C2074a aVar, int i, int i2, int i3, float f) {
        this.f34174l = i;
        this.f34175m = i2;
        m227a(i, i2, 1, 1);
        if (i3 > 0) {
            m225b(10001, i3);
        }
    }
}
