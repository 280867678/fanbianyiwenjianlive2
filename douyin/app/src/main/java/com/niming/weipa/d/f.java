package com.niming.weipa.d;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.b0.b;
import com.google.android.exoplayer2.decoder.d;
import com.google.android.exoplayer2.e;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.trackselection.g;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.z;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.player.a;
import tv.danmaku.ijk.media.player.k;
import tv.danmaku.ijk.media.player.n.h;

/* compiled from: MyIjkExo2MediaPlayer.java */
/* loaded from: classes2.dex */
public class f extends a implements Player.b, b {
    public static int S0 = 2702;
    private static final String T0 = "IjkExo2MediaPlayer";
    protected s A0;
    protected DefaultTrackSelector B0;
    protected String C0;
    protected Surface D0;
    protected com.google.android.exoplayer2.s F0;
    protected int G0;
    protected int H0;
    protected boolean J0;
    protected e P0;
    protected File Q0;
    protected Context w0;
    protected z x0;
    protected tv.danmaku.ijk.media.exo2.g.a y0;
    protected DefaultRenderersFactory z0;
    protected Map<String, String> E0 = new HashMap();
    protected boolean K0 = true;
    protected boolean L0 = false;
    protected boolean M0 = false;
    protected boolean N0 = false;
    protected boolean O0 = false;
    protected int R0 = 0;
    protected int I0 = 1;

    public f(Context context) {
        this.w0 = context.getApplicationContext();
        this.P0 = e.a(context, this.E0);
    }

    private int w() {
        if (this.x0 != null) {
            for (int i = 0; i < this.x0.f(); i++) {
                if (this.x0.b(i) == 2) {
                    return i;
                }
            }
        }
        return 0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(int i) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Context context, int i) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            a((Surface) null);
        } else {
            a(surfaceHolder.getSurface());
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(a0 a0Var, Object obj, int i) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, int i2) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, long j) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, Format format) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, d dVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, String str, long j) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, @Nullable NetworkInfo networkInfo) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, Surface surface) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, ExoPlaybackException exoPlaybackException) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, Metadata metadata) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, com.google.android.exoplayer2.s sVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, TrackGroupArray trackGroupArray, g gVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, Exception exc) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, boolean z, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(com.google.android.exoplayer2.s sVar) {
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(TrackGroupArray trackGroupArray, g gVar) {
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int b() {
        return this.G0;
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void b(int i) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, t.c cVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void b(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public String c() {
        return this.C0;
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void c(b.a aVar) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void c(b.a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void c(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int d() {
        return this.H0;
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void d(b.a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void d(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void e() {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void e(b.a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void e(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public k f() {
        return null;
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void f(b.a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void f(boolean z) {
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void g(b.a aVar) {
    }

    public void g(boolean z) {
        this.O0 = z;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean g() {
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getAudioSessionId() {
        return this.R0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public long getCurrentPosition() {
        z zVar = this.x0;
        if (zVar == null) {
            return 0L;
        }
        return zVar.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public long getDuration() {
        z zVar = this.x0;
        if (zVar == null) {
            return 0L;
        }
        return zVar.getDuration();
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getVideoSarDen() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public int getVideoSarNum() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void h(b.a aVar) {
    }

    @Override // tv.danmaku.ijk.media.player.d
    public h[] h() {
        return null;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean i() {
        return this.M0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public boolean isPlaying() {
        z zVar = this.x0;
        if (zVar == null) {
            return false;
        }
        int playbackState = zVar.getPlaybackState();
        if (playbackState == 2 || playbackState == 3) {
            return this.x0.e();
        }
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void j() throws IllegalStateException {
        if (this.x0 == null) {
            this.B0 = new DefaultTrackSelector(new a.C0208a(new com.google.android.exoplayer2.upstream.k()));
            this.y0 = new tv.danmaku.ijk.media.exo2.g.a(this.B0);
            this.z0 = new DefaultRenderersFactory(this.w0, 2);
            this.x0 = com.google.android.exoplayer2.h.a(this.z0, this.B0, new e(), (com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.h>) null);
            this.x0.a((Player.b) this);
            this.x0.a((b) this);
            this.x0.a((Player.b) this.y0);
            com.google.android.exoplayer2.s sVar = this.F0;
            if (sVar != null) {
                this.x0.a(sVar);
            }
            Surface surface = this.D0;
            if (surface != null) {
                this.x0.a(surface);
            }
            this.x0.a(this.A0);
            this.x0.c(false);
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    public int o() {
        z zVar = this.x0;
        if (zVar == null) {
            return 0;
        }
        return zVar.a();
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void onRepeatModeChanged(int i) {
    }

    public File p() {
        return this.Q0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void pause() throws IllegalStateException {
        z zVar = this.x0;
        if (zVar != null) {
            zVar.c(false);
        }
    }

    public e q() {
        return this.P0;
    }

    public s r() {
        return this.A0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void release() {
        if (this.x0 != null) {
            a();
            this.y0 = null;
        }
    }

    public float s() {
        return this.x0.c().f5041a;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void seekTo(long j) throws IllegalStateException {
        z zVar = this.x0;
        if (zVar != null) {
            zVar.seekTo(j);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void setVolume(float f, float f2) {
        z zVar = this.x0;
        if (zVar != null) {
            zVar.a((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void start() throws IllegalStateException {
        z zVar = this.x0;
        if (zVar != null) {
            zVar.c(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void stop() throws IllegalStateException {
        z zVar = this.x0;
        if (zVar != null) {
            zVar.release();
        }
    }

    public boolean t() {
        return this.O0;
    }

    public boolean u() {
        return this.N0;
    }

    public void v() {
        this.x0.stop();
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void b(b.a aVar, int i, d dVar) {
        this.R0 = 0;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void c(boolean z) {
        this.M0 = z;
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void d(b.a aVar, int i) {
        this.R0 = i;
    }

    public void h(boolean z) {
        this.N0 = z;
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Surface surface) {
        this.D0 = surface;
        if (this.x0 != null) {
            if (surface != null && !surface.isValid()) {
                this.D0 = null;
            }
            this.x0.a(surface);
        }
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Context context, Uri uri, Map<String, String> map) {
        if (map != null) {
            this.E0.clear();
            this.E0.putAll(map);
        }
        a(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(String str) {
        a(this.w0, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(Context context, Uri uri) {
        this.C0 = uri.toString();
        this.A0 = this.P0.a(this.C0, this.N0, this.O0, this.M0, this.Q0);
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // tv.danmaku.ijk.media.player.d
    public void a() {
        z zVar = this.x0;
        if (zVar != null) {
            zVar.release();
            this.x0 = null;
        }
        e eVar = this.P0;
        if (eVar != null) {
            eVar.b();
        }
        this.D0 = null;
        this.C0 = null;
        this.G0 = 0;
        this.H0 = 0;
    }

    public void a(File file) {
        this.Q0 = file;
    }

    public void a(s sVar) {
        this.A0 = sVar;
    }

    public void a(@Size(min = 0) float f, @Size(min = 0) float f2) {
        com.google.android.exoplayer2.s sVar = new com.google.android.exoplayer2.s(f, f2);
        this.F0 = sVar;
        z zVar = this.x0;
        if (zVar != null) {
            zVar.a(sVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(boolean z, int i) {
        if (!(this.J0 == z && this.I0 == i)) {
            if (this.L0 && (i == 3 || i == 4)) {
                b(tv.danmaku.ijk.media.player.d.L, this.x0.a());
                this.L0 = false;
            }
            if (this.K0 && i == 3) {
                l();
                this.K0 = false;
            }
            if (i == 2) {
                b(tv.danmaku.ijk.media.player.d.K, this.x0.a());
                this.L0 = true;
            } else if (i != 3 && i == 4) {
                k();
            }
        }
        this.J0 = z;
        this.I0 = i;
    }

    @Override // com.google.android.exoplayer2.Player.b
    public void a(ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException.getCause() instanceof HttpDataSource.InvalidResponseCodeException) {
            a(99999, ((HttpDataSource.InvalidResponseCodeException) exoPlaybackException.getCause()).responseCode);
        } else {
            a(1, 1);
        }
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i) {
        b(S0, i);
    }

    @Override // com.google.android.exoplayer2.b0.b
    public void a(b.a aVar, int i, int i2, int i3, float f) {
        this.G0 = i;
        this.H0 = i2;
        a(i, i2, 1, 1);
        if (i3 > 0) {
            b(10001, i3);
        }
    }
}
