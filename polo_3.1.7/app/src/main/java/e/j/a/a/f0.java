package e.j.a.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.h0.a;
import e.j.a.a.h0.c;
import e.j.a.a.i0.j;
import e.j.a.a.i0.l;
import e.j.a.a.o0.d;
import e.j.a.a.r0.z;
import e.j.a.a.s0.j;
import e.j.a.a.t0.h;
import e.j.a.a.v0.e;
import e.j.a.a.w;
import e.j.a.a.w0.g;
import e.j.a.a.w0.i0;
import e.j.a.a.x0.k;
import e.j.a.a.x0.n;
import e.j.a.a.x0.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: SimpleExoPlayer.java */
@TargetApi(16)
/* loaded from: classes.dex */
public class f0 extends e.j.a.a.b implements j, w.a, w.e, w.d, w.c {
    public z A;
    public List<e.j.a.a.s0.b> B;
    public k C;
    public e.j.a.a.x0.p.a D;
    public boolean E;

    /* renamed from: b  reason: collision with root package name */
    public final a0[] f8887b;

    /* renamed from: c  reason: collision with root package name */
    public final l f8888c;

    /* renamed from: d  reason: collision with root package name */
    public final Handler f8889d;

    /* renamed from: e  reason: collision with root package name */
    public final b f8890e;

    /* renamed from: f  reason: collision with root package name */
    public final CopyOnWriteArraySet<n> f8891f;

    /* renamed from: g  reason: collision with root package name */
    public final CopyOnWriteArraySet<e.j.a.a.i0.k> f8892g;

    /* renamed from: h  reason: collision with root package name */
    public final CopyOnWriteArraySet<j> f8893h;

    /* renamed from: i  reason: collision with root package name */
    public final CopyOnWriteArraySet<d> f8894i;
    public final CopyOnWriteArraySet<o> j;
    public final CopyOnWriteArraySet<l> k;
    public final e l;
    public final e.j.a.a.h0.a m;
    public final e.j.a.a.i0.j n;
    public Format o;
    public Format p;
    public Surface q;
    public boolean r;
    public SurfaceHolder s;
    public TextureView t;
    public int u;
    public int v;
    public e.j.a.a.j0.d w;
    public e.j.a.a.j0.d x;
    public int y;
    public float z;

    /* compiled from: SimpleExoPlayer.java */
    /* loaded from: classes.dex */
    public final class b implements o, l, j, d, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, j.c {
        public b() {
        }

        @Override // e.j.a.a.i0.j.c
        public void a(float f2) {
            f0.this.B();
        }

        @Override // e.j.a.a.i0.l
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            Iterator it = f0.this.k.iterator();
            while (it.hasNext()) {
                ((l) it.next()).onAudioDecoderInitialized(str, j, j2);
            }
        }

        @Override // e.j.a.a.i0.l
        public void onAudioDisabled(e.j.a.a.j0.d dVar) {
            Iterator it = f0.this.k.iterator();
            while (it.hasNext()) {
                ((l) it.next()).onAudioDisabled(dVar);
            }
            f0.this.p = null;
            f0.this.x = null;
            f0.this.y = 0;
        }

        @Override // e.j.a.a.i0.l
        public void onAudioEnabled(e.j.a.a.j0.d dVar) {
            f0.this.x = dVar;
            Iterator it = f0.this.k.iterator();
            while (it.hasNext()) {
                ((l) it.next()).onAudioEnabled(dVar);
            }
        }

        @Override // e.j.a.a.i0.l
        public void onAudioInputFormatChanged(Format format) {
            f0.this.p = format;
            Iterator it = f0.this.k.iterator();
            while (it.hasNext()) {
                ((l) it.next()).onAudioInputFormatChanged(format);
            }
        }

        @Override // e.j.a.a.i0.l
        public void onAudioSessionId(int i2) {
            if (f0.this.y != i2) {
                f0.this.y = i2;
                Iterator it = f0.this.f8892g.iterator();
                while (it.hasNext()) {
                    e.j.a.a.i0.k kVar = (e.j.a.a.i0.k) it.next();
                    if (!f0.this.k.contains(kVar)) {
                        kVar.onAudioSessionId(i2);
                    }
                }
                Iterator it2 = f0.this.k.iterator();
                while (it2.hasNext()) {
                    ((l) it2.next()).onAudioSessionId(i2);
                }
            }
        }

        @Override // e.j.a.a.i0.l
        public void onAudioSinkUnderrun(int i2, long j, long j2) {
            Iterator it = f0.this.k.iterator();
            while (it.hasNext()) {
                ((l) it.next()).onAudioSinkUnderrun(i2, j, j2);
            }
        }

        @Override // e.j.a.a.s0.j
        public void onCues(List<e.j.a.a.s0.b> list) {
            f0.this.B = list;
            Iterator it = f0.this.f8893h.iterator();
            while (it.hasNext()) {
                ((e.j.a.a.s0.j) it.next()).onCues(list);
            }
        }

        @Override // e.j.a.a.x0.o
        public void onDroppedFrames(int i2, long j) {
            Iterator it = f0.this.j.iterator();
            while (it.hasNext()) {
                ((o) it.next()).onDroppedFrames(i2, j);
            }
        }

        @Override // e.j.a.a.o0.d
        public void onMetadata(Metadata metadata) {
            Iterator it = f0.this.f8894i.iterator();
            while (it.hasNext()) {
                ((d) it.next()).onMetadata(metadata);
            }
        }

        @Override // e.j.a.a.x0.o
        public void onRenderedFirstFrame(Surface surface) {
            if (f0.this.q == surface) {
                Iterator it = f0.this.f8891f.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).a();
                }
            }
            Iterator it2 = f0.this.j.iterator();
            while (it2.hasNext()) {
                ((o) it2.next()).onRenderedFirstFrame(surface);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
            f0.this.a(new Surface(surfaceTexture), true);
            f0.this.a(i2, i3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            f0.this.a((Surface) null, true);
            f0.this.a(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            f0.this.a(i2, i3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // e.j.a.a.x0.o
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            Iterator it = f0.this.j.iterator();
            while (it.hasNext()) {
                ((o) it.next()).onVideoDecoderInitialized(str, j, j2);
            }
        }

        @Override // e.j.a.a.x0.o
        public void onVideoDisabled(e.j.a.a.j0.d dVar) {
            Iterator it = f0.this.j.iterator();
            while (it.hasNext()) {
                ((o) it.next()).onVideoDisabled(dVar);
            }
            f0.this.o = null;
            f0.this.w = null;
        }

        @Override // e.j.a.a.x0.o
        public void onVideoEnabled(e.j.a.a.j0.d dVar) {
            f0.this.w = dVar;
            Iterator it = f0.this.j.iterator();
            while (it.hasNext()) {
                ((o) it.next()).onVideoEnabled(dVar);
            }
        }

        @Override // e.j.a.a.x0.o
        public void onVideoInputFormatChanged(Format format) {
            f0.this.o = format;
            Iterator it = f0.this.j.iterator();
            while (it.hasNext()) {
                ((o) it.next()).onVideoInputFormatChanged(format);
            }
        }

        @Override // e.j.a.a.x0.o
        public void onVideoSizeChanged(int i2, int i3, int i4, float f2) {
            Iterator it = f0.this.f8891f.iterator();
            while (it.hasNext()) {
                n nVar = (n) it.next();
                if (!f0.this.j.contains(nVar)) {
                    nVar.onVideoSizeChanged(i2, i3, i4, f2);
                }
            }
            Iterator it2 = f0.this.j.iterator();
            while (it2.hasNext()) {
                ((o) it2.next()).onVideoSizeChanged(i2, i3, i4, f2);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
            f0.this.a(i3, i4);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            f0.this.a(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            f0.this.a((Surface) null, false);
            f0.this.a(0, 0);
        }

        @Override // e.j.a.a.i0.j.c
        public void a(int i2) {
            f0 f0Var = f0.this;
            f0Var.a(f0Var.e(), i2);
        }
    }

    public f0(Context context, d0 d0Var, h hVar, p pVar, @Nullable e.j.a.a.k0.j<e.j.a.a.k0.n> jVar, e eVar, a.C0089a aVar, Looper looper) {
        this(context, d0Var, hVar, pVar, jVar, eVar, aVar, g.f10852a, looper);
    }

    public final void A() {
        TextureView textureView = this.t;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f8890e) {
                e.j.a.a.w0.o.d("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.t.setSurfaceTextureListener(null);
            }
            this.t = null;
        }
        SurfaceHolder surfaceHolder = this.s;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f8890e);
            this.s = null;
        }
    }

    public final void B() {
        a0[] a0VarArr;
        float d2 = this.z * this.n.d();
        for (a0 a0Var : this.f8887b) {
            if (a0Var.getTrackType() == 1) {
                y a2 = this.f8888c.a(a0Var);
                a2.a(2);
                a2.a(Float.valueOf(d2));
                a2.k();
            }
        }
    }

    public final void C() {
        if (Looper.myLooper() != q()) {
            e.j.a.a.w0.o.b("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://google.github.io/ExoPlayer/faqs.html#what-do-player-is-accessed-on-the-wrong-thread-warnings-mean", this.E ? null : new IllegalStateException());
            this.E = true;
        }
    }

    @Override // e.j.a.a.w
    public long getCurrentPosition() {
        C();
        return this.f8888c.getCurrentPosition();
    }

    @Override // e.j.a.a.w
    public long getDuration() {
        C();
        return this.f8888c.getDuration();
    }

    @Override // e.j.a.a.w
    public int getPlaybackState() {
        C();
        return this.f8888c.getPlaybackState();
    }

    @Override // e.j.a.a.w
    public int getRepeatMode() {
        C();
        return this.f8888c.getRepeatMode();
    }

    @Override // e.j.a.a.w
    @Nullable
    public w.e i() {
        return this;
    }

    @Override // e.j.a.a.w
    public long j() {
        C();
        return this.f8888c.j();
    }

    @Override // e.j.a.a.w
    public long l() {
        C();
        return this.f8888c.l();
    }

    @Override // e.j.a.a.w
    public int m() {
        C();
        return this.f8888c.m();
    }

    @Override // e.j.a.a.w
    public TrackGroupArray o() {
        C();
        return this.f8888c.o();
    }

    @Override // e.j.a.a.w
    public g0 p() {
        C();
        return this.f8888c.p();
    }

    @Override // e.j.a.a.w
    public Looper q() {
        return this.f8888c.q();
    }

    @Override // e.j.a.a.w
    public boolean r() {
        C();
        return this.f8888c.r();
    }

    @Override // e.j.a.a.w
    public long s() {
        C();
        return this.f8888c.s();
    }

    @Override // e.j.a.a.w
    public void setRepeatMode(int i2) {
        C();
        this.f8888c.setRepeatMode(i2);
    }

    @Override // e.j.a.a.w
    public e.j.a.a.t0.g t() {
        C();
        return this.f8888c.t();
    }

    @Override // e.j.a.a.w
    @Nullable
    public w.d u() {
        return this;
    }

    public int y() {
        C();
        return this.f8888c.z();
    }

    public void z() {
        this.n.e();
        this.f8888c.A();
        A();
        Surface surface = this.q;
        if (surface != null) {
            if (this.r) {
                surface.release();
            }
            this.q = null;
        }
        z zVar = this.A;
        if (zVar != null) {
            zVar.a(this.m);
            this.A = null;
        }
        this.l.a(this.m);
        this.B = Collections.emptyList();
    }

    public f0(Context context, d0 d0Var, h hVar, p pVar, @Nullable e.j.a.a.k0.j<e.j.a.a.k0.n> jVar, e eVar, a.C0089a aVar, g gVar, Looper looper) {
        this.l = eVar;
        this.f8890e = new b();
        this.f8891f = new CopyOnWriteArraySet<>();
        this.f8892g = new CopyOnWriteArraySet<>();
        this.f8893h = new CopyOnWriteArraySet<>();
        this.f8894i = new CopyOnWriteArraySet<>();
        this.j = new CopyOnWriteArraySet<>();
        this.k = new CopyOnWriteArraySet<>();
        this.f8889d = new Handler(looper);
        Handler handler = this.f8889d;
        b bVar = this.f8890e;
        this.f8887b = d0Var.a(handler, bVar, bVar, bVar, bVar, jVar);
        this.z = 1.0f;
        this.y = 0;
        e.j.a.a.i0.h hVar2 = e.j.a.a.i0.h.f8968e;
        this.B = Collections.emptyList();
        this.f8888c = new l(this.f8887b, hVar, pVar, eVar, gVar, looper);
        this.m = aVar.a(this.f8888c, gVar);
        a((w.b) this.m);
        this.j.add(this.m);
        this.f8891f.add(this.m);
        this.k.add(this.m);
        this.f8892g.add(this.m);
        a((d) this.m);
        eVar.a(this.f8889d, this.m);
        if (jVar instanceof DefaultDrmSessionManager) {
            ((DefaultDrmSessionManager) jVar).a(this.f8889d, this.m);
        }
        this.n = new e.j.a.a.i0.j(context, this.f8890e);
    }

    @Override // e.j.a.a.w
    public void c(boolean z) {
        C();
        a(z, this.n.a(z, getPlaybackState()));
    }

    @Override // e.j.a.a.w
    public long d() {
        C();
        return this.f8888c.d();
    }

    @Override // e.j.a.a.w
    public boolean e() {
        C();
        return this.f8888c.e();
    }

    @Override // e.j.a.a.w
    @Nullable
    public ExoPlaybackException f() {
        C();
        return this.f8888c.f();
    }

    @Override // e.j.a.a.w
    public int g() {
        C();
        return this.f8888c.g();
    }

    @Override // e.j.a.a.w
    public int h() {
        C();
        return this.f8888c.h();
    }

    @Override // e.j.a.a.w.e
    public void b(Surface surface) {
        C();
        if (surface != null && surface == this.q) {
            a((Surface) null);
        }
    }

    @Override // e.j.a.a.w
    public boolean c() {
        C();
        return this.f8888c.c();
    }

    public void b(SurfaceHolder surfaceHolder) {
        C();
        A();
        this.s = surfaceHolder;
        if (surfaceHolder == null) {
            a((Surface) null, false);
            a(0, 0);
            return;
        }
        surfaceHolder.addCallback(this.f8890e);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            a((Surface) null, false);
            a(0, 0);
            return;
        }
        a(surface, false);
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        a(surfaceFrame.width(), surfaceFrame.height());
    }

    @Override // e.j.a.a.w.e
    public void a(@Nullable Surface surface) {
        C();
        A();
        int i2 = 0;
        a(surface, false);
        if (surface != null) {
            i2 = -1;
        }
        a(i2, i2);
    }

    public void a(SurfaceHolder surfaceHolder) {
        C();
        if (surfaceHolder != null && surfaceHolder == this.s) {
            b((SurfaceHolder) null);
        }
    }

    @Override // e.j.a.a.w.e
    public void a(SurfaceView surfaceView) {
        b(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // e.j.a.a.w.e
    public void a(TextureView textureView) {
        C();
        if (textureView != null && textureView == this.t) {
            b((TextureView) null);
        }
    }

    public void a(float f2) {
        C();
        float a2 = i0.a(f2, 0.0f, 1.0f);
        if (this.z != a2) {
            this.z = a2;
            B();
            Iterator<e.j.a.a.i0.k> it = this.f8892g.iterator();
            while (it.hasNext()) {
                it.next().a(a2);
            }
        }
    }

    @Override // e.j.a.a.w.e
    public void b(SurfaceView surfaceView) {
        a(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // e.j.a.a.w.e
    public void b(TextureView textureView) {
        C();
        A();
        this.t = textureView;
        if (textureView == null) {
            a((Surface) null, true);
            a(0, 0);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            e.j.a.a.w0.o.d("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f8890e);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            a((Surface) null, true);
            a(0, 0);
            return;
        }
        a(new Surface(surfaceTexture), true);
        a(textureView.getWidth(), textureView.getHeight());
    }

    public void a(c cVar) {
        C();
        this.m.a(cVar);
    }

    @Override // e.j.a.a.w.e
    public void a(n nVar) {
        this.f8891f.add(nVar);
    }

    @Override // e.j.a.a.w.e
    public void a(k kVar) {
        a0[] a0VarArr;
        C();
        this.C = kVar;
        for (a0 a0Var : this.f8887b) {
            if (a0Var.getTrackType() == 2) {
                y a2 = this.f8888c.a(a0Var);
                a2.a(6);
                a2.a(kVar);
                a2.k();
            }
        }
    }

    @Override // e.j.a.a.w.e
    public void b(n nVar) {
        this.f8891f.remove(nVar);
    }

    @Override // e.j.a.a.w.e
    public void b(k kVar) {
        a0[] a0VarArr;
        C();
        if (this.C == kVar) {
            for (a0 a0Var : this.f8887b) {
                if (a0Var.getTrackType() == 2) {
                    y a2 = this.f8888c.a(a0Var);
                    a2.a(6);
                    a2.a((Object) null);
                    a2.k();
                }
            }
        }
    }

    @Override // e.j.a.a.w.e
    public void a(e.j.a.a.x0.p.a aVar) {
        a0[] a0VarArr;
        C();
        this.D = aVar;
        for (a0 a0Var : this.f8887b) {
            if (a0Var.getTrackType() == 5) {
                y a2 = this.f8888c.a(a0Var);
                a2.a(7);
                a2.a(aVar);
                a2.k();
            }
        }
    }

    @Override // e.j.a.a.w.e
    public void b(e.j.a.a.x0.p.a aVar) {
        a0[] a0VarArr;
        C();
        if (this.D == aVar) {
            for (a0 a0Var : this.f8887b) {
                if (a0Var.getTrackType() == 5) {
                    y a2 = this.f8888c.a(a0Var);
                    a2.a(7);
                    a2.a((Object) null);
                    a2.k();
                }
            }
        }
    }

    @Override // e.j.a.a.w.d
    public void a(e.j.a.a.s0.j jVar) {
        this.f8893h.remove(jVar);
    }

    public void a(d dVar) {
        this.f8894i.add(dVar);
    }

    @Override // e.j.a.a.w
    public void a(w.b bVar) {
        C();
        this.f8888c.a(bVar);
    }

    public void a(z zVar) {
        a(zVar, true, true);
    }

    public void a(z zVar, boolean z, boolean z2) {
        C();
        z zVar2 = this.A;
        if (zVar2 != null) {
            zVar2.a(this.m);
            this.m.i();
        }
        this.A = zVar;
        zVar.a(this.f8889d, this.m);
        a(e(), this.n.c(e()));
        this.f8888c.a(zVar, z, z2);
    }

    @Override // e.j.a.a.w.d
    public void b(e.j.a.a.s0.j jVar) {
        if (!this.B.isEmpty()) {
            jVar.onCues(this.B);
        }
        this.f8893h.add(jVar);
    }

    @Override // e.j.a.a.w
    public void b(w.b bVar) {
        C();
        this.f8888c.b(bVar);
    }

    @Override // e.j.a.a.w
    public u b() {
        C();
        return this.f8888c.b();
    }

    @Override // e.j.a.a.w
    public void b(boolean z) {
        C();
        this.f8888c.b(z);
        z zVar = this.A;
        if (zVar != null) {
            zVar.a(this.m);
            this.m.i();
            if (z) {
                this.A = null;
            }
        }
        this.n.e();
        this.B = Collections.emptyList();
    }

    @Override // e.j.a.a.w
    public void a(boolean z) {
        C();
        this.f8888c.a(z);
    }

    @Override // e.j.a.a.w
    public void a(int i2, long j) {
        C();
        this.m.h();
        this.f8888c.a(i2, j);
    }

    public void a(@Nullable u uVar) {
        C();
        this.f8888c.a(uVar);
    }

    @Override // e.j.a.a.w
    public int a(int i2) {
        C();
        return this.f8888c.a(i2);
    }

    public final void a(@Nullable Surface surface, boolean z) {
        a0[] a0VarArr;
        ArrayList<y> arrayList = new ArrayList();
        for (a0 a0Var : this.f8887b) {
            if (a0Var.getTrackType() == 2) {
                y a2 = this.f8888c.a(a0Var);
                a2.a(1);
                a2.a(surface);
                a2.k();
                arrayList.add(a2);
            }
        }
        Surface surface2 = this.q;
        if (!(surface2 == null || surface2 == surface)) {
            try {
                for (y yVar : arrayList) {
                    yVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.r) {
                this.q.release();
            }
        }
        this.q = surface;
        this.r = z;
    }

    public final void a(int i2, int i3) {
        if (i2 != this.u || i3 != this.v) {
            this.u = i2;
            this.v = i3;
            Iterator<n> it = this.f8891f.iterator();
            while (it.hasNext()) {
                it.next().a(i2, i3);
            }
        }
    }

    public final void a(boolean z, int i2) {
        l lVar = this.f8888c;
        boolean z2 = false;
        boolean z3 = z && i2 != -1;
        if (i2 != 1) {
            z2 = true;
        }
        lVar.a(z3, z2);
    }
}
