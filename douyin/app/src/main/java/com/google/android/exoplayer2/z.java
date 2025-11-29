package com.google.android.exoplayer2;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.b0.a;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.d;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.h;
import com.google.android.exoplayer2.trackselection.g;
import com.google.android.exoplayer2.u;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.video.e;
import com.google.android.exoplayer2.video.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: SimpleExoPlayer.java */
@TargetApi(16)
/* loaded from: classes.dex */
public class z implements g, Player.d, Player.c {
    private static final String U = "SimpleExoPlayer";
    private final CopyOnWriteArraySet<e> A;
    private final CopyOnWriteArraySet<h> B;
    private final CopyOnWriteArraySet<d> C;
    private final CopyOnWriteArraySet<f> D;
    private final CopyOnWriteArraySet<com.google.android.exoplayer2.audio.d> E;
    private final com.google.android.exoplayer2.b0.a F;
    private Format G;
    private Format H;
    private Surface I;
    private boolean J;
    private int K;
    private SurfaceHolder L;
    private TextureView M;
    private com.google.android.exoplayer2.decoder.d N;
    private com.google.android.exoplayer2.decoder.d O;
    private int P;
    private com.google.android.exoplayer2.audio.a Q;
    private float R;
    private s S;
    private List<Cue> T;
    protected final Renderer[] w;
    private final g x;
    private final Handler y;
    private final b z;

    /* compiled from: SimpleExoPlayer.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface c extends e {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public z(x xVar, com.google.android.exoplayer2.trackselection.h hVar, m mVar, @Nullable com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.h> dVar) {
        this(xVar, hVar, mVar, dVar, new a.C0179a());
    }

    private void M() {
        TextureView textureView = this.M;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.z) {
                Log.w(U, "SurfaceTextureListener already unset or replaced.");
            } else {
                this.M.setSurfaceTextureListener(null);
            }
            this.M = null;
        }
        SurfaceHolder surfaceHolder = this.L;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.z);
            this.L = null;
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.c A() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void B() {
        a((Surface) null);
    }

    @Override // com.google.android.exoplayer2.Player.d
    public int C() {
        return this.K;
    }

    public com.google.android.exoplayer2.b0.a D() {
        return this.F;
    }

    public com.google.android.exoplayer2.audio.a E() {
        return this.Q;
    }

    public com.google.android.exoplayer2.decoder.d F() {
        return this.O;
    }

    public Format G() {
        return this.H;
    }

    public int H() {
        return this.P;
    }

    @Deprecated
    public int I() {
        return b0.e(this.Q.f4474c);
    }

    public com.google.android.exoplayer2.decoder.d J() {
        return this.N;
    }

    public Format K() {
        return this.G;
    }

    public float L() {
        return this.R;
    }

    @Override // com.google.android.exoplayer2.Player
    public ExoPlaybackException g() {
        return this.x.g();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        return this.x.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        return this.x.getDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.x.getPlaybackState();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        return this.x.getRepeatMode();
    }

    @Override // com.google.android.exoplayer2.Player
    public int h() {
        return this.x.h();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean i() {
        return this.x.i();
    }

    @Override // com.google.android.exoplayer2.Player
    public void j() {
        this.F.f();
        this.x.j();
    }

    @Override // com.google.android.exoplayer2.Player
    public int k() {
        return this.x.k();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean l() {
        return this.x.l();
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    public Object m() {
        return this.x.m();
    }

    @Override // com.google.android.exoplayer2.Player
    public int n() {
        return this.x.n();
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.d o() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean p() {
        return this.x.p();
    }

    @Override // com.google.android.exoplayer2.Player
    public long q() {
        return this.x.q();
    }

    @Override // com.google.android.exoplayer2.Player
    public int r() {
        return this.x.r();
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
        this.x.release();
        M();
        Surface surface = this.I;
        if (surface != null) {
            if (this.J) {
                surface.release();
            }
            this.I = null;
        }
        s sVar = this.S;
        if (sVar != null) {
            sVar.a(this.F);
        }
        this.T = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.Player
    public Object s() {
        return this.x.s();
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(long j) {
        this.F.f();
        this.x.seekTo(j);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(int i) {
        this.x.setRepeatMode(i);
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        b(false);
    }

    @Override // com.google.android.exoplayer2.Player
    public long t() {
        return this.x.t();
    }

    @Override // com.google.android.exoplayer2.Player
    public int u() {
        return this.x.u();
    }

    @Override // com.google.android.exoplayer2.Player
    public int v() {
        return this.x.v();
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray w() {
        return this.x.w();
    }

    @Override // com.google.android.exoplayer2.Player
    public a0 x() {
        return this.x.x();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean y() {
        return this.x.y();
    }

    @Override // com.google.android.exoplayer2.Player
    public g z() {
        return this.x.z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SimpleExoPlayer.java */
    /* loaded from: classes.dex */
    public final class b implements f, com.google.android.exoplayer2.audio.d, h, d, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        private b() {
        }

        @Override // com.google.android.exoplayer2.video.f
        public void a(String str, long j, long j2) {
            Iterator it = z.this.D.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.d
        public void b(com.google.android.exoplayer2.decoder.d dVar) {
            z.this.O = dVar;
            Iterator it = z.this.E.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.d) it.next()).b(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.video.f
        public void c(com.google.android.exoplayer2.decoder.d dVar) {
            z.this.N = dVar;
            Iterator it = z.this.D.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.video.f
        public void d(com.google.android.exoplayer2.decoder.d dVar) {
            Iterator it = z.this.D.iterator();
            while (it.hasNext()) {
                ((f) it.next()).d(dVar);
            }
            z.this.G = null;
            z.this.N = null;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            z.this.a(new Surface(surfaceTexture), true);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            z.this.a((Surface) null, true);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            z.this.a(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            z.this.a((Surface) null, false);
        }

        @Override // com.google.android.exoplayer2.video.f
        public void a(Format format) {
            z.this.G = format;
            Iterator it = z.this.D.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(format);
            }
        }

        @Override // com.google.android.exoplayer2.audio.d
        public void b(String str, long j, long j2) {
            Iterator it = z.this.E.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.d) it.next()).b(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.video.f
        public void a(int i, long j) {
            Iterator it = z.this.D.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(i, j);
            }
        }

        @Override // com.google.android.exoplayer2.audio.d
        public void b(Format format) {
            z.this.H = format;
            Iterator it = z.this.E.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.d) it.next()).b(format);
            }
        }

        @Override // com.google.android.exoplayer2.video.f
        public void a(int i, int i2, int i3, float f) {
            Iterator it = z.this.A.iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(i, i2, i3, f);
            }
            Iterator it2 = z.this.D.iterator();
            while (it2.hasNext()) {
                ((f) it2.next()).a(i, i2, i3, f);
            }
        }

        @Override // com.google.android.exoplayer2.video.f
        public void a(Surface surface) {
            if (z.this.I == surface) {
                Iterator it = z.this.A.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).a();
                }
            }
            Iterator it2 = z.this.D.iterator();
            while (it2.hasNext()) {
                ((f) it2.next()).a(surface);
            }
        }

        @Override // com.google.android.exoplayer2.audio.d
        public void a(int i) {
            z.this.P = i;
            Iterator it = z.this.E.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.d) it.next()).a(i);
            }
        }

        @Override // com.google.android.exoplayer2.audio.d
        public void a(int i, long j, long j2) {
            Iterator it = z.this.E.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.d) it.next()).a(i, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.d
        public void a(com.google.android.exoplayer2.decoder.d dVar) {
            Iterator it = z.this.E.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.d) it.next()).a(dVar);
            }
            z.this.H = null;
            z.this.O = null;
            z.this.P = 0;
        }

        @Override // com.google.android.exoplayer2.text.h
        public void a(List<Cue> list) {
            z.this.T = list;
            Iterator it = z.this.B.iterator();
            while (it.hasNext()) {
                ((h) it.next()).a(list);
            }
        }

        @Override // com.google.android.exoplayer2.metadata.d
        public void a(Metadata metadata) {
            Iterator it = z.this.C.iterator();
            while (it.hasNext()) {
                ((d) it.next()).a(metadata);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public z(x xVar, com.google.android.exoplayer2.trackselection.h hVar, m mVar, @Nullable com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.h> dVar, a.C0179a aVar) {
        this(xVar, hVar, mVar, dVar, aVar, com.google.android.exoplayer2.util.c.f5641a);
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void c(int i) {
        Renderer[] rendererArr;
        this.K = i;
        for (Renderer renderer : this.w) {
            if (renderer.d() == 2) {
                this.x.a(renderer).a(4).a(Integer.valueOf(i)).l();
            }
        }
    }

    @Deprecated
    public void d(int i) {
        int b2 = b0.b(i);
        a(new a.b().c(b2).a(b0.a(i)).a());
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean e() {
        return this.x.e();
    }

    @Override // com.google.android.exoplayer2.Player
    public int f() {
        return this.x.f();
    }

    protected z(x xVar, com.google.android.exoplayer2.trackselection.h hVar, m mVar, @Nullable com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.h> dVar, a.C0179a aVar, com.google.android.exoplayer2.util.c cVar) {
        this.z = new b();
        this.A = new CopyOnWriteArraySet<>();
        this.B = new CopyOnWriteArraySet<>();
        this.C = new CopyOnWriteArraySet<>();
        this.D = new CopyOnWriteArraySet<>();
        this.E = new CopyOnWriteArraySet<>();
        this.y = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        Handler handler = this.y;
        b bVar = this.z;
        this.w = xVar.a(handler, bVar, bVar, bVar, bVar, dVar);
        this.R = 1.0f;
        this.P = 0;
        this.Q = com.google.android.exoplayer2.audio.a.e;
        this.K = 1;
        this.T = Collections.emptyList();
        this.x = a(this.w, hVar, mVar, cVar);
        this.F = aVar.a(this.x, cVar);
        a((Player.b) this.F);
        this.D.add(this.F);
        this.E.add(this.F);
        a((d) this.F);
        if (dVar instanceof DefaultDrmSessionManager) {
            ((DefaultDrmSessionManager) dVar).a(this.y, this.F);
        }
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void b(Surface surface) {
        if (surface != null && surface == this.I) {
            a((Surface) null);
        }
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != null && surfaceHolder == this.L) {
            a((SurfaceHolder) null);
        }
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void a(Surface surface) {
        M();
        a(surface, false);
    }

    @Deprecated
    public void d(h hVar) {
        this.B.clear();
        if (hVar != null) {
            b(hVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void b(SurfaceView surfaceView) {
        b(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void a(SurfaceHolder surfaceHolder) {
        M();
        this.L = surfaceHolder;
        if (surfaceHolder == null) {
            a((Surface) null, false);
            return;
        }
        surfaceHolder.addCallback(this.z);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            surface = null;
        }
        a(surface, false);
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void b(TextureView textureView) {
        M();
        this.M = textureView;
        Surface surface = null;
        if (textureView == null) {
            a((Surface) null, true);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w(U, "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.z);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture != null) {
            surface = new Surface(surfaceTexture);
        }
        a(surface, true);
    }

    @Deprecated
    public void d(d dVar) {
        this.C.retainAll(Collections.singleton(this.F));
        if (dVar != null) {
            a(dVar);
        }
    }

    @Deprecated
    public void c(h hVar) {
        a(hVar);
    }

    public void c(d dVar) {
        this.C.remove(dVar);
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean d() {
        return this.x.d();
    }

    @Deprecated
    public void c(f fVar) {
        this.D.retainAll(Collections.singleton(this.F));
        if (fVar != null) {
            a(fVar);
        }
    }

    @Deprecated
    public void c(com.google.android.exoplayer2.audio.d dVar) {
        this.E.retainAll(Collections.singleton(this.F));
        if (dVar != null) {
            a(dVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void a(SurfaceView surfaceView) {
        a(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void a(TextureView textureView) {
        if (textureView != null && textureView == this.M) {
            b((TextureView) null);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void c(boolean z) {
        this.x.c(z);
    }

    public void b(com.google.android.exoplayer2.b0.b bVar) {
        this.F.b(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    public s c() {
        return this.x.c();
    }

    public void a(com.google.android.exoplayer2.b0.b bVar) {
        this.F.a(bVar);
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void b(e eVar) {
        this.A.remove(eVar);
    }

    public void a(com.google.android.exoplayer2.audio.a aVar) {
        Renderer[] rendererArr;
        this.Q = aVar;
        for (Renderer renderer : this.w) {
            if (renderer.d() == 1) {
                this.x.a(renderer).a(3).a(aVar).l();
            }
        }
    }

    @Deprecated
    public void b(c cVar) {
        this.A.clear();
        if (cVar != null) {
            a((e) cVar);
        }
    }

    @Override // com.google.android.exoplayer2.Player.c
    public void b(h hVar) {
        if (!this.T.isEmpty()) {
            hVar.a(this.T);
        }
        this.B.add(hVar);
    }

    @Deprecated
    public void b(d dVar) {
        c(dVar);
    }

    @Deprecated
    public void b(f fVar) {
        this.D.remove(fVar);
    }

    @Deprecated
    public void b(com.google.android.exoplayer2.audio.d dVar) {
        this.E.remove(dVar);
    }

    public void a(float f) {
        Renderer[] rendererArr;
        this.R = f;
        for (Renderer renderer : this.w) {
            if (renderer.d() == 1) {
                this.x.a(renderer).a(2).a(Float.valueOf(f)).l();
            }
        }
    }

    @Override // com.google.android.exoplayer2.g
    public Looper b() {
        return this.x.b();
    }

    @Override // com.google.android.exoplayer2.Player
    public void b(Player.b bVar) {
        this.x.b(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    public void b(boolean z) {
        this.x.b(z);
        s sVar = this.S;
        if (sVar != null) {
            sVar.a(this.F);
            this.S = null;
            this.F.g();
        }
        this.T = Collections.emptyList();
    }

    @TargetApi(23)
    @Deprecated
    public void a(@Nullable PlaybackParams playbackParams) {
        s sVar;
        if (playbackParams != null) {
            playbackParams.allowDefaults();
            sVar = new s(playbackParams.getSpeed(), playbackParams.getPitch());
        } else {
            sVar = null;
        }
        a(sVar);
    }

    @Override // com.google.android.exoplayer2.Player.d
    public void a(e eVar) {
        this.A.add(eVar);
    }

    @Deprecated
    public void a(c cVar) {
        b((e) cVar);
    }

    @Override // com.google.android.exoplayer2.g
    public void b(g.c... cVarArr) {
        this.x.b(cVarArr);
    }

    @Override // com.google.android.exoplayer2.Player.c
    public void a(h hVar) {
        this.B.remove(hVar);
    }

    @Override // com.google.android.exoplayer2.Player
    public int b(int i) {
        return this.x.b(i);
    }

    public void a(d dVar) {
        this.C.add(dVar);
    }

    @Deprecated
    public void a(f fVar) {
        this.D.add(fVar);
    }

    @Deprecated
    public void a(com.google.android.exoplayer2.audio.d dVar) {
        this.E.add(dVar);
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(Player.b bVar) {
        this.x.a(bVar);
    }

    @Override // com.google.android.exoplayer2.g
    public void a(s sVar) {
        a(sVar, true, true);
    }

    @Override // com.google.android.exoplayer2.g
    public void a(s sVar, boolean z, boolean z2) {
        s sVar2 = this.S;
        if (sVar2 != sVar) {
            if (sVar2 != null) {
                sVar2.a(this.F);
                this.F.g();
            }
            sVar.a(this.y, this.F);
            this.S = sVar;
        }
        this.x.a(sVar, z, z2);
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(boolean z) {
        this.x.a(z);
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(int i) {
        this.F.f();
        this.x.a(i);
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(int i, long j) {
        this.F.f();
        this.x.a(i, j);
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(@Nullable s sVar) {
        this.x.a(sVar);
    }

    @Override // com.google.android.exoplayer2.g
    public void a(@Nullable y yVar) {
        this.x.a(yVar);
    }

    @Override // com.google.android.exoplayer2.g
    public u a(u.b bVar) {
        return this.x.a(bVar);
    }

    @Override // com.google.android.exoplayer2.g
    public void a(g.c... cVarArr) {
        this.x.a(cVarArr);
    }

    @Override // com.google.android.exoplayer2.Player
    public int a() {
        return this.x.a();
    }

    protected g a(Renderer[] rendererArr, com.google.android.exoplayer2.trackselection.h hVar, m mVar, com.google.android.exoplayer2.util.c cVar) {
        return new i(rendererArr, hVar, mVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Surface surface, boolean z) {
        Renderer[] rendererArr;
        ArrayList<u> arrayList = new ArrayList();
        for (Renderer renderer : this.w) {
            if (renderer.d() == 2) {
                arrayList.add(this.x.a(renderer).a(1).a(surface).l());
            }
        }
        Surface surface2 = this.I;
        if (!(surface2 == null || surface2 == surface)) {
            try {
                for (u uVar : arrayList) {
                    uVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.J) {
                this.I.release();
            }
        }
        this.I = surface;
        this.J = z;
    }
}
