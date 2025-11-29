package com.niming.weipa.p271c;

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
import com.google.android.exoplayer2.upstream.HttpDataSource;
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

/* renamed from: com.niming.weipa.c.f */
/* loaded from: classes2.dex */
public class MyIjkExo2MediaPlayer extends AbstractMediaPlayer implements Player.AbstractC2064b, AnalyticsListener {

    /* renamed from: a */
    public static int f26963a = 2702;

    /* renamed from: ab */
    private static final String f26964ab = "IjkExo2MediaPlayer";

    /* renamed from: b */
    protected Context f26965b;

    /* renamed from: c */
    protected SimpleExoPlayer f26966c;

    /* renamed from: d */
    protected C6575a f26967d;

    /* renamed from: e */
    protected DefaultRenderersFactory f26968e;

    /* renamed from: f */
    protected MediaSource f26969f;

    /* renamed from: g */
    protected DefaultTrackSelector f26970g;

    /* renamed from: h */
    protected String f26971h;

    /* renamed from: i */
    protected Surface f26972i;

    /* renamed from: k */
    protected PlaybackParameters f26974k;

    /* renamed from: l */
    protected int f26975l;

    /* renamed from: m */
    protected int f26976m;

    /* renamed from: o */
    protected boolean f26978o;

    /* renamed from: u */
    protected MyExoSourceManager f26984u;

    /* renamed from: v */
    protected File f26985v;

    /* renamed from: j */
    protected Map<String, String> f26973j = new HashMap();

    /* renamed from: p */
    protected boolean f26979p = true;

    /* renamed from: q */
    protected boolean f26980q = false;

    /* renamed from: r */
    protected boolean f26981r = false;

    /* renamed from: s */
    protected boolean f26982s = false;

    /* renamed from: t */
    protected boolean f26983t = false;

    /* renamed from: w */
    protected int f26986w = 0;

    /* renamed from: n */
    protected int f26977n = 1;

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

    public MyIjkExo2MediaPlayer(Context context) {
        this.f26965b = context.getApplicationContext();
        this.f26984u = MyExoSourceManager.m9065a(context, this.f26973j);
    }

    /* renamed from: D */
    private int m9053D() {
        if (this.f26966c != null) {
            for (int i = 0; i < this.f26966c.mo22754C(); i++) {
                if (this.f26966c.mo22725c(i) == 2) {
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
        this.f26972i = surface;
        if (this.f26966c != null) {
            if (surface != null && !surface.isValid()) {
                this.f26972i = null;
            }
            this.f26966c.mo23711a(surface);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo150a(Context context, Uri uri, Map<String, String> map) {
        if (map != null) {
            this.f26973j.clear();
            this.f26973j.putAll(map);
        }
        mo151a(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo148a(String str) {
        mo151a(this.f26965b, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo151a(Context context, Uri uri) {
        this.f26971h = uri.toString();
        this.f26969f = this.f26984u.m9060a(this.f26971h, this.f26982s, this.f26983t, this.f26981r, this.f26985v);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: a */
    public void mo149a(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: b */
    public String mo138b() {
        return this.f26971h;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: c */
    public void mo137c() throws IllegalStateException {
        if (this.f26966c == null) {
            this.f26970g = new DefaultTrackSelector(new AdaptiveTrackSelection.C2432a(new DefaultBandwidthMeter()));
            this.f26967d = new C6575a(this.f26970g);
            this.f26968e = new DefaultRenderersFactory(this.f26965b, 2);
            this.f26966c = ExoPlayerFactory.m22760a(this.f26968e, this.f26970g, new DefaultLoadControl(), (DrmSessionManager<FrameworkMediaCrypto>) null);
            this.f26966c.mo22743a((Player.AbstractC2064b) this);
            this.f26966c.m23706a((AnalyticsListener) this);
            this.f26966c.mo22743a((Player.AbstractC2064b) this.f26967d);
            PlaybackParameters uVar = this.f26974k;
            if (uVar != null) {
                this.f26966c.mo22737a(uVar);
            }
            Surface surface = this.f26972i;
            if (surface != null) {
                this.f26966c.mo23711a(surface);
            }
            this.f26966c.mo22741a(this.f26969f);
            this.f26966c.mo22735a(false);
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo134d() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar != null) {
            abVar.mo22735a(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: e */
    public void mo132e() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar != null) {
            abVar.mo22713n();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: f */
    public void mo130f() throws IllegalStateException {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar != null) {
            abVar.mo22735a(false);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: h */
    public int mo127h() {
        return this.f26975l;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: i */
    public int mo126i() {
        return this.f26976m;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar == null) {
            return false;
        }
        switch (abVar.mo22723d()) {
            case 2:
            case 3:
                return this.f26966c.mo22721f();
            default:
                return false;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar != null) {
            abVar.mo22745a(j);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar == null) {
            return 0L;
        }
        return abVar.mo22707t();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar == null) {
            return 0L;
        }
        return abVar.mo22708s();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: l */
    public void mo106l() {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar != null) {
            abVar.mo22713n();
            this.f26966c = null;
        }
        MyExoSourceManager eVar = this.f26984u;
        if (eVar != null) {
            eVar.m9055c();
        }
        this.f26972i = null;
        this.f26971h = null;
        this.f26975l = 0;
        this.f26976m = 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: d */
    public void mo133d(boolean z) {
        this.f26981r = z;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: m */
    public boolean mo123m() {
        return this.f26981r;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar != null) {
            abVar.m23713a((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.f26986w;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: p */
    public void mo105p() {
        if (this.f26966c != null) {
            mo106l();
            this.f26967d = null;
        }
    }

    /* renamed from: q */
    public void m9046q() {
        this.f26966c.mo22714m();
    }

    /* renamed from: g */
    public void m9048g(boolean z) {
        this.f26982s = z;
    }

    /* renamed from: r */
    public boolean m9045r() {
        return this.f26982s;
    }

    /* renamed from: s */
    public boolean m9044s() {
        return this.f26983t;
    }

    /* renamed from: h */
    public void m9047h(boolean z) {
        this.f26983t = z;
    }

    /* renamed from: t */
    public File m9043t() {
        return this.f26985v;
    }

    /* renamed from: a */
    public void m9050a(File file) {
        this.f26985v = file;
    }

    /* renamed from: u */
    public MediaSource m9042u() {
        return this.f26969f;
    }

    /* renamed from: a */
    public void m9051a(MediaSource sVar) {
        this.f26969f = sVar;
    }

    /* renamed from: v */
    public MyExoSourceManager m9041v() {
        return this.f26984u;
    }

    /* renamed from: a */
    public void m9052a(@Size(min = 0) float f, @Size(min = 0) float f2) {
        PlaybackParameters uVar = new PlaybackParameters(f, f2);
        this.f26974k = uVar;
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar != null) {
            abVar.mo22737a(uVar);
        }
    }

    /* renamed from: w */
    public float m9040w() {
        return this.f26966c.mo22716k().f17705b;
    }

    /* renamed from: x */
    public int m9039x() {
        SimpleExoPlayer abVar = this.f26966c;
        if (abVar == null) {
            return 0;
        }
        return abVar.mo22705v();
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo324a(boolean z, int i) {
        if (!(this.f26978o == z && this.f26977n == i)) {
            if (this.f26980q) {
                switch (i) {
                    case 3:
                    case 4:
                        m225b(IMediaPlayer.f34355C, this.f26966c.mo22705v());
                        this.f26980q = false;
                        break;
                }
            }
            if (this.f26979p && i == 3) {
                m231A();
                this.f26979p = false;
            }
            switch (i) {
                case 2:
                    m225b(IMediaPlayer.f34354B, this.f26966c.mo22705v());
                    this.f26980q = true;
                    break;
                case 4:
                    m230B();
                    break;
            }
        }
        this.f26978o = z;
        this.f26977n = i;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public void mo352a(ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException.getCause() instanceof HttpDataSource.InvalidResponseCodeException) {
            m228a(99999, ((HttpDataSource.InvalidResponseCodeException) exoPlaybackException.getCause()).responseCode);
        } else {
            m228a(1, 1);
        }
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo320b(AnalyticsListener.C2074a aVar, int i) {
        m225b(f26963a, i);
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: b */
    public void mo318b(AnalyticsListener.C2074a aVar, int i, DecoderCounters dVar) {
        this.f26986w = 0;
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: d */
    public void mo309d(AnalyticsListener.C2074a aVar, int i) {
        this.f26986w = i;
    }

    @Override // com.google.android.exoplayer2.p160a.AnalyticsListener
    /* renamed from: a */
    public void mo348a(AnalyticsListener.C2074a aVar, int i, int i2, int i3, float f) {
        this.f26975l = i;
        this.f26976m = i2;
        m227a(i, i2, 1, 1);
        if (i3 > 0) {
            m225b(10001, i3);
        }
    }
}
