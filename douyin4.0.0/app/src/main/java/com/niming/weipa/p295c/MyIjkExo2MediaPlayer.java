package com.niming.weipa.p295c;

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
import com.google.android.exoplayer2.upstream.HttpDataSource;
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

/* renamed from: com.niming.weipa.c.f */
/* loaded from: classes2.dex */
public class MyIjkExo2MediaPlayer extends AbstractMediaPlayer implements Player.AbstractC2426b, AnalyticsListener {

    /* renamed from: a */
    public static int f29219a = 2702;

    /* renamed from: ab */
    private static final String f29220ab = "IjkExo2MediaPlayer";

    /* renamed from: b */
    protected Context f29221b;

    /* renamed from: c */
    protected SimpleExoPlayer f29222c;

    /* renamed from: d */
    protected C7643a f29223d;

    /* renamed from: e */
    protected DefaultRenderersFactory f29224e;

    /* renamed from: f */
    protected MediaSource f29225f;

    /* renamed from: g */
    protected DefaultTrackSelector f29226g;

    /* renamed from: h */
    protected String f29227h;

    /* renamed from: i */
    protected Surface f29228i;

    /* renamed from: k */
    protected PlaybackParameters f29230k;

    /* renamed from: l */
    protected int f29231l;

    /* renamed from: m */
    protected int f29232m;

    /* renamed from: o */
    protected boolean f29234o;

    /* renamed from: u */
    protected MyExoSourceManager f29240u;

    /* renamed from: v */
    protected File f29241v;

    /* renamed from: j */
    protected Map<String, String> f29229j = new HashMap();

    /* renamed from: p */
    protected boolean f29235p = true;

    /* renamed from: q */
    protected boolean f29236q = false;

    /* renamed from: r */
    protected boolean f29237r = false;

    /* renamed from: s */
    protected boolean f29238s = false;

    /* renamed from: t */
    protected boolean f29239t = false;

    /* renamed from: w */
    protected int f29242w = 0;

    /* renamed from: n */
    protected int f29233n = 1;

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

    public MyIjkExo2MediaPlayer(Context context) {
        this.f29221b = context.getApplicationContext();
        this.f29240u = MyExoSourceManager.m11362a(context, this.f29229j);
    }

    /* renamed from: D */
    private int m11350D() {
        if (this.f29222c != null) {
            for (int i = 0; i < this.f29222c.mo25339C(); i++) {
                if (this.f29222c.mo25310c(i) == 2) {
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
        this.f29228i = surface;
        if (this.f29222c != null) {
            if (surface != null && !surface.isValid()) {
                this.f29228i = null;
            }
            this.f29222c.mo26296a(surface);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo150a(Context context, Uri uri, Map<String, String> map) {
        if (map != null) {
            this.f29229j.clear();
            this.f29229j.putAll(map);
        }
        mo151a(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo148a(String str) {
        mo151a(this.f29221b, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo151a(Context context, Uri uri) {
        this.f29227h = uri.toString();
        this.f29225f = this.f29240u.m11357a(this.f29227h, this.f29238s, this.f29239t, this.f29237r, this.f29241v);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo149a(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: b */
    public String mo138b() {
        return this.f29227h;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo137c() throws IllegalStateException {
        if (this.f29222c == null) {
            this.f29226g = new DefaultTrackSelector(new AdaptiveTrackSelection.C2794a(new DefaultBandwidthMeter()));
            this.f29223d = new C7643a(this.f29226g);
            this.f29224e = new DefaultRenderersFactory(this.f29221b, 2);
            this.f29222c = ExoPlayerFactory.m25345a(this.f29224e, this.f29226g, new DefaultLoadControl(), (DrmSessionManager<FrameworkMediaCrypto>) null);
            this.f29222c.mo25328a((Player.AbstractC2426b) this);
            this.f29222c.m26291a((AnalyticsListener) this);
            this.f29222c.mo25328a((Player.AbstractC2426b) this.f29223d);
            PlaybackParameters uVar = this.f29230k;
            if (uVar != null) {
                this.f29222c.mo25322a(uVar);
            }
            Surface surface = this.f29228i;
            if (surface != null) {
                this.f29222c.mo26296a(surface);
            }
            this.f29222c.mo25326a(this.f29225f);
            this.f29222c.mo25320a(false);
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo134d() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar != null) {
            abVar.mo25320a(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo132e() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar != null) {
            abVar.mo25298n();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo130f() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar != null) {
            abVar.mo25320a(false);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: h */
    public int mo127h() {
        return this.f29231l;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: i */
    public int mo126i() {
        return this.f29232m;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar == null) {
            return false;
        }
        switch (abVar.mo25308d()) {
            case 2:
            case 3:
                return this.f29222c.mo25306f();
            default:
                return false;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar != null) {
            abVar.mo25330a(j);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar == null) {
            return 0L;
        }
        return abVar.mo25292t();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar == null) {
            return 0L;
        }
        return abVar.mo25293s();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar != null) {
            abVar.mo25298n();
            this.f29222c = null;
        }
        MyExoSourceManager eVar = this.f29240u;
        if (eVar != null) {
            eVar.m11352c();
        }
        this.f29228i = null;
        this.f29227h = null;
        this.f29231l = 0;
        this.f29232m = 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo133d(boolean z) {
        this.f29237r = z;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: m */
    public boolean mo123m() {
        return this.f29237r;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar != null) {
            abVar.m26298a((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.f29242w;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        if (this.f29222c != null) {
            mo106l();
            this.f29223d = null;
        }
    }

    /* renamed from: q */
    public void m11343q() {
        this.f29222c.mo25299m();
    }

    /* renamed from: g */
    public void m11345g(boolean z) {
        this.f29238s = z;
    }

    /* renamed from: r */
    public boolean m11342r() {
        return this.f29238s;
    }

    /* renamed from: s */
    public boolean m11341s() {
        return this.f29239t;
    }

    /* renamed from: h */
    public void m11344h(boolean z) {
        this.f29239t = z;
    }

    /* renamed from: t */
    public File m11340t() {
        return this.f29241v;
    }

    /* renamed from: a */
    public void m11347a(File file) {
        this.f29241v = file;
    }

    /* renamed from: u */
    public MediaSource m11339u() {
        return this.f29225f;
    }

    /* renamed from: a */
    public void m11348a(MediaSource sVar) {
        this.f29225f = sVar;
    }

    /* renamed from: v */
    public MyExoSourceManager m11338v() {
        return this.f29240u;
    }

    /* renamed from: a */
    public void m11349a(@Size(min = 0) float f, @Size(min = 0) float f2) {
        PlaybackParameters uVar = new PlaybackParameters(f, f2);
        this.f29230k = uVar;
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar != null) {
            abVar.mo25322a(uVar);
        }
    }

    /* renamed from: w */
    public float m11337w() {
        return this.f29222c.mo25301k().f19731b;
    }

    /* renamed from: x */
    public int m11336x() {
        SimpleExoPlayer abVar = this.f29222c;
        if (abVar == null) {
            return 0;
        }
        return abVar.mo25290v();
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo324a(boolean z, int i) {
        if (!(this.f29234o == z && this.f29233n == i)) {
            if (this.f29236q) {
                switch (i) {
                    case 3:
                    case 4:
                        m225b(IMediaPlayer.f37873C, this.f29222c.mo25290v());
                        this.f29236q = false;
                        break;
                }
            }
            if (this.f29235p && i == 3) {
                m231A();
                this.f29235p = false;
            }
            switch (i) {
                case 2:
                    m225b(IMediaPlayer.f37872B, this.f29222c.mo25290v());
                    this.f29236q = true;
                    break;
                case 4:
                    m230B();
                    break;
            }
        }
        this.f29234o = z;
        this.f29233n = i;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public void mo352a(ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException.getCause() instanceof HttpDataSource.InvalidResponseCodeException) {
            m228a(99999, ((HttpDataSource.InvalidResponseCodeException) exoPlaybackException.getCause()).responseCode);
        } else {
            m228a(1, 1);
        }
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo321b(AnalyticsListener.C2436a aVar, int i) {
        m225b(f29219a, i);
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: b */
    public void mo319b(AnalyticsListener.C2436a aVar, int i, DecoderCounters dVar) {
        this.f29242w = 0;
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: d */
    public void mo309d(AnalyticsListener.C2436a aVar, int i) {
        this.f29242w = i;
    }

    @Override // com.google.android.exoplayer2.p180a.AnalyticsListener
    /* renamed from: a */
    public void mo348a(AnalyticsListener.C2436a aVar, int i, int i2, int i3, float f) {
        this.f29231l = i;
        this.f29232m = i2;
        m227a(i, i2, 1, 1);
        if (i3 > 0) {
            m225b(10001, i3);
        }
    }
}
