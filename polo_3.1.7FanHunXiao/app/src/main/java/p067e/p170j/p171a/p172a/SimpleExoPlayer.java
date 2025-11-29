package p067e.p170j.p171a.p172a;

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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import p067e.p170j.p171a.p172a.Player;
import p067e.p170j.p171a.p172a.p173h0.AbstractC4358c;
import p067e.p170j.p171a.p172a.p173h0.AnalyticsCollector;
import p067e.p170j.p171a.p172a.p174i0.AudioAttributes;
import p067e.p170j.p171a.p172a.p174i0.AudioFocusManager;
import p067e.p170j.p171a.p172a.p174i0.AudioListener;
import p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p176k0.FrameworkMediaCrypto;
import p067e.p170j.p171a.p172a.p190o0.MetadataOutput;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.TextOutput;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p214t0.TrackSelector;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.Clock;
import p067e.p170j.p171a.p172a.p220x0.AbstractC4663n;
import p067e.p170j.p171a.p172a.p220x0.VideoFrameMetadataListener;
import p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener;
import p067e.p170j.p171a.p172a.p220x0.p221p.CameraMotionListener;

@TargetApi(16)
/* renamed from: e.j.a.a.f0 */
/* loaded from: classes.dex */
public class SimpleExoPlayer extends BasePlayer implements ExoPlayer, Player.AbstractC4631a, Player.AbstractC4635e, Player.AbstractC4634d, Player.AbstractC4633c {

    /* renamed from: A */
    public MediaSource f13369A;

    /* renamed from: B */
    public List<Cue> f13370B;

    /* renamed from: C */
    public VideoFrameMetadataListener f13371C;

    /* renamed from: D */
    public CameraMotionListener f13372D;

    /* renamed from: E */
    public boolean f13373E;

    /* renamed from: b */
    public final Renderer[] f13374b;

    /* renamed from: c */
    public final ExoPlayerImpl f13375c;

    /* renamed from: d */
    public final Handler f13376d;

    /* renamed from: e */
    public final SurfaceHolder$CallbackC4350b f13377e;

    /* renamed from: f */
    public final CopyOnWriteArraySet<AbstractC4663n> f13378f;

    /* renamed from: g */
    public final CopyOnWriteArraySet<AudioListener> f13379g;

    /* renamed from: h */
    public final CopyOnWriteArraySet<TextOutput> f13380h;

    /* renamed from: i */
    public final CopyOnWriteArraySet<MetadataOutput> f13381i;

    /* renamed from: j */
    public final CopyOnWriteArraySet<VideoRendererEventListener> f13382j;

    /* renamed from: k */
    public final CopyOnWriteArraySet<AudioRendererEventListener> f13383k;

    /* renamed from: l */
    public final BandwidthMeter f13384l;

    /* renamed from: m */
    public final AnalyticsCollector f13385m;

    /* renamed from: n */
    public final AudioFocusManager f13386n;

    /* renamed from: o */
    public Format f13387o;

    /* renamed from: p */
    public Format f13388p;

    /* renamed from: q */
    public Surface f13389q;

    /* renamed from: r */
    public boolean f13390r;

    /* renamed from: s */
    public SurfaceHolder f13391s;

    /* renamed from: t */
    public TextureView f13392t;

    /* renamed from: u */
    public int f13393u;

    /* renamed from: v */
    public int f13394v;

    /* renamed from: w */
    public DecoderCounters f13395w;

    /* renamed from: x */
    public DecoderCounters f13396x;

    /* renamed from: y */
    public int f13397y;

    /* renamed from: z */
    public float f13398z;

    /* compiled from: SimpleExoPlayer.java */
    /* renamed from: e.j.a.a.f0$b */
    /* loaded from: classes.dex */
    public final class SurfaceHolder$CallbackC4350b implements VideoRendererEventListener, AudioRendererEventListener, TextOutput, MetadataOutput, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, AudioFocusManager.AbstractC4372c {
        public SurfaceHolder$CallbackC4350b() {
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioFocusManager.AbstractC4372c
        /* renamed from: a */
        public void mo8650a(float f) {
            SimpleExoPlayer.this.m8800B();
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f13383k.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).onAudioDecoderInitialized(str, j, j2);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
        public void onAudioDisabled(DecoderCounters dVar) {
            Iterator it = SimpleExoPlayer.this.f13383k.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).onAudioDisabled(dVar);
            }
            SimpleExoPlayer.this.f13388p = null;
            SimpleExoPlayer.this.f13396x = null;
            SimpleExoPlayer.this.f13397y = 0;
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
        public void onAudioEnabled(DecoderCounters dVar) {
            SimpleExoPlayer.this.f13396x = dVar;
            Iterator it = SimpleExoPlayer.this.f13383k.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).onAudioEnabled(dVar);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
        public void onAudioInputFormatChanged(Format format) {
            SimpleExoPlayer.this.f13388p = format;
            Iterator it = SimpleExoPlayer.this.f13383k.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).onAudioInputFormatChanged(format);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
        public void onAudioSessionId(int i) {
            if (SimpleExoPlayer.this.f13397y != i) {
                SimpleExoPlayer.this.f13397y = i;
                Iterator it = SimpleExoPlayer.this.f13379g.iterator();
                while (it.hasNext()) {
                    AudioListener kVar = (AudioListener) it.next();
                    if (!SimpleExoPlayer.this.f13383k.contains(kVar)) {
                        kVar.onAudioSessionId(i);
                    }
                }
                Iterator it2 = SimpleExoPlayer.this.f13383k.iterator();
                while (it2.hasNext()) {
                    ((AudioRendererEventListener) it2.next()).onAudioSessionId(i);
                }
            }
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener
        public void onAudioSinkUnderrun(int i, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f13383k.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).onAudioSinkUnderrun(i, j, j2);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p205s0.TextOutput
        public void onCues(List<Cue> list) {
            SimpleExoPlayer.this.f13370B = list;
            Iterator it = SimpleExoPlayer.this.f13380h.iterator();
            while (it.hasNext()) {
                ((TextOutput) it.next()).onCues(list);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
        public void onDroppedFrames(int i, long j) {
            Iterator it = SimpleExoPlayer.this.f13382j.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).onDroppedFrames(i, j);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p190o0.MetadataOutput
        public void onMetadata(Metadata metadata) {
            Iterator it = SimpleExoPlayer.this.f13381i.iterator();
            while (it.hasNext()) {
                ((MetadataOutput) it.next()).onMetadata(metadata);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
        public void onRenderedFirstFrame(Surface surface) {
            if (SimpleExoPlayer.this.f13389q == surface) {
                Iterator it = SimpleExoPlayer.this.f13378f.iterator();
                while (it.hasNext()) {
                    ((AbstractC4663n) it.next()).mo5997a();
                }
            }
            Iterator it2 = SimpleExoPlayer.this.f13382j.iterator();
            while (it2.hasNext()) {
                ((VideoRendererEventListener) it2.next()).onRenderedFirstFrame(surface);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            SimpleExoPlayer.this.m8796a(new Surface(surfaceTexture), true);
            SimpleExoPlayer.this.m8797a(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            SimpleExoPlayer.this.m8796a((Surface) null, true);
            SimpleExoPlayer.this.m8797a(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            SimpleExoPlayer.this.m8797a(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f13382j.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).onVideoDecoderInitialized(str, j, j2);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
        public void onVideoDisabled(DecoderCounters dVar) {
            Iterator it = SimpleExoPlayer.this.f13382j.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).onVideoDisabled(dVar);
            }
            SimpleExoPlayer.this.f13387o = null;
            SimpleExoPlayer.this.f13395w = null;
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
        public void onVideoEnabled(DecoderCounters dVar) {
            SimpleExoPlayer.this.f13395w = dVar;
            Iterator it = SimpleExoPlayer.this.f13382j.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).onVideoEnabled(dVar);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
        public void onVideoInputFormatChanged(Format format) {
            SimpleExoPlayer.this.f13387o = format;
            Iterator it = SimpleExoPlayer.this.f13382j.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).onVideoInputFormatChanged(format);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            Iterator it = SimpleExoPlayer.this.f13378f.iterator();
            while (it.hasNext()) {
                AbstractC4663n nVar = (AbstractC4663n) it.next();
                if (!SimpleExoPlayer.this.f13382j.contains(nVar)) {
                    nVar.onVideoSizeChanged(i, i2, i3, f);
                }
            }
            Iterator it2 = SimpleExoPlayer.this.f13382j.iterator();
            while (it2.hasNext()) {
                ((VideoRendererEventListener) it2.next()).onVideoSizeChanged(i, i2, i3, f);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            SimpleExoPlayer.this.m8797a(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            SimpleExoPlayer.this.m8796a(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            SimpleExoPlayer.this.m8796a((Surface) null, false);
            SimpleExoPlayer.this.m8797a(0, 0);
        }

        @Override // p067e.p170j.p171a.p172a.p174i0.AudioFocusManager.AbstractC4372c
        /* renamed from: a */
        public void mo8649a(int i) {
            SimpleExoPlayer f0Var = SimpleExoPlayer.this;
            f0Var.m8781a(f0Var.mo6386e(), i);
        }
    }

    public SimpleExoPlayer(Context context, RenderersFactory d0Var, TrackSelector hVar, LoadControl pVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, BandwidthMeter eVar, AnalyticsCollector.C4355a aVar, Looper looper) {
        this(context, d0Var, hVar, pVar, jVar, eVar, aVar, Clock.f16415a, looper);
    }

    /* renamed from: A */
    public final void m8801A() {
        TextureView textureView = this.f13392t;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f13377e) {
                C4646o.m6182d("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f13392t.setSurfaceTextureListener(null);
            }
            this.f13392t = null;
        }
        SurfaceHolder surfaceHolder = this.f13391s;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f13377e);
            this.f13391s = null;
        }
    }

    /* renamed from: B */
    public final void m8800B() {
        Renderer[] a0VarArr;
        float d = this.f13398z * this.f13386n.m8657d();
        for (Renderer a0Var : this.f13374b) {
            if (a0Var.getTrackType() == 1) {
                PlayerMessage a = this.f13375c.m8430a(a0Var);
                a.m5953a(2);
                a.m5952a(Float.valueOf(d));
                a.m5941k();
            }
        }
    }

    /* renamed from: C */
    public final void m8799C() {
        if (Looper.myLooper() != mo6374q()) {
            C4646o.m6184b("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://google.github.io/ExoPlayer/faqs.html#what-do-player-is-accessed-on-the-wrong-thread-warnings-mean", this.f13373E ? null : new IllegalStateException());
            this.f13373E = true;
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public long getCurrentPosition() {
        m8799C();
        return this.f13375c.getCurrentPosition();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public long getDuration() {
        m8799C();
        return this.f13375c.getDuration();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public int getPlaybackState() {
        m8799C();
        return this.f13375c.getPlaybackState();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public int getRepeatMode() {
        m8799C();
        return this.f13375c.getRepeatMode();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    @Nullable
    /* renamed from: i */
    public Player.AbstractC4635e mo6382i() {
        return this;
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: j */
    public long mo6381j() {
        m8799C();
        return this.f13375c.mo6381j();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: l */
    public long mo6379l() {
        m8799C();
        return this.f13375c.mo6379l();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: m */
    public int mo6378m() {
        m8799C();
        return this.f13375c.mo6378m();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: o */
    public TrackGroupArray mo6376o() {
        m8799C();
        return this.f13375c.mo6376o();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: p */
    public Timeline mo6375p() {
        m8799C();
        return this.f13375c.mo6375p();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: q */
    public Looper mo6374q() {
        return this.f13375c.mo6374q();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: r */
    public boolean mo6373r() {
        m8799C();
        return this.f13375c.mo6373r();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: s */
    public long mo6372s() {
        m8799C();
        return this.f13375c.mo6372s();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    public void setRepeatMode(int i) {
        m8799C();
        this.f13375c.setRepeatMode(i);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: t */
    public TrackSelectionArray mo6371t() {
        m8799C();
        return this.f13375c.mo6371t();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    @Nullable
    /* renamed from: u */
    public Player.AbstractC4634d mo6370u() {
        return this;
    }

    /* renamed from: y */
    public int m8769y() {
        m8799C();
        return this.f13375c.m8426z();
    }

    /* renamed from: z */
    public void m8768z() {
        this.f13386n.m8655e();
        this.f13375c.m8438A();
        m8801A();
        Surface surface = this.f13389q;
        if (surface != null) {
            if (this.f13390r) {
                surface.release();
            }
            this.f13389q = null;
        }
        MediaSource zVar = this.f13369A;
        if (zVar != null) {
            zVar.mo7012a(this.f13385m);
            this.f13369A = null;
        }
        this.f13384l.mo6445a(this.f13385m);
        this.f13370B = Collections.emptyList();
    }

    public SimpleExoPlayer(Context context, RenderersFactory d0Var, TrackSelector hVar, LoadControl pVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, BandwidthMeter eVar, AnalyticsCollector.C4355a aVar, Clock gVar, Looper looper) {
        this.f13384l = eVar;
        this.f13377e = new SurfaceHolder$CallbackC4350b();
        this.f13378f = new CopyOnWriteArraySet<>();
        this.f13379g = new CopyOnWriteArraySet<>();
        this.f13380h = new CopyOnWriteArraySet<>();
        this.f13381i = new CopyOnWriteArraySet<>();
        this.f13382j = new CopyOnWriteArraySet<>();
        this.f13383k = new CopyOnWriteArraySet<>();
        this.f13376d = new Handler(looper);
        Handler handler = this.f13376d;
        SurfaceHolder$CallbackC4350b bVar = this.f13377e;
        this.f13374b = d0Var.mo8687a(handler, bVar, bVar, bVar, bVar, jVar);
        this.f13398z = 1.0f;
        this.f13397y = 0;
        AudioAttributes hVar2 = AudioAttributes.f13475e;
        this.f13370B = Collections.emptyList();
        this.f13375c = new ExoPlayerImpl(this.f13374b, hVar, pVar, eVar, gVar, looper);
        this.f13385m = aVar.m8716a(this.f13375c, gVar);
        mo6394a((Player.AbstractC4632b) this.f13385m);
        this.f13382j.add(this.f13385m);
        this.f13378f.add(this.f13385m);
        this.f13383k.add(this.f13385m);
        this.f13379g.add(this.f13385m);
        m8785a((MetadataOutput) this.f13385m);
        eVar.mo6446a(this.f13376d, this.f13385m);
        if (jVar instanceof DefaultDrmSessionManager) {
            ((DefaultDrmSessionManager) jVar).m19191a(this.f13376d, this.f13385m);
        }
        this.f13386n = new AudioFocusManager(context, this.f13377e);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: c */
    public void mo6388c(boolean z) {
        m8799C();
        m8781a(z, this.f13386n.m8664a(z, getPlaybackState()));
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: d */
    public long mo6387d() {
        m8799C();
        return this.f13375c.mo6387d();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: e */
    public boolean mo6386e() {
        m8799C();
        return this.f13375c.mo6386e();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    @Nullable
    /* renamed from: f */
    public ExoPlaybackException mo6385f() {
        m8799C();
        return this.f13375c.mo6385f();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: g */
    public int mo6384g() {
        m8799C();
        return this.f13375c.mo6384g();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: h */
    public int mo6383h() {
        m8799C();
        return this.f13375c.mo6383h();
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: b */
    public void mo6361b(Surface surface) {
        m8799C();
        if (surface != null && surface == this.f13389q) {
            mo6367a((Surface) null);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: c */
    public boolean mo6389c() {
        m8799C();
        return this.f13375c.mo6389c();
    }

    /* renamed from: b */
    public void m8780b(SurfaceHolder surfaceHolder) {
        m8799C();
        m8801A();
        this.f13391s = surfaceHolder;
        if (surfaceHolder == null) {
            m8796a((Surface) null, false);
            m8797a(0, 0);
            return;
        }
        surfaceHolder.addCallback(this.f13377e);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            m8796a((Surface) null, false);
            m8797a(0, 0);
            return;
        }
        m8796a(surface, false);
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        m8797a(surfaceFrame.width(), surfaceFrame.height());
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: a */
    public void mo6367a(@Nullable Surface surface) {
        m8799C();
        m8801A();
        int i = 0;
        m8796a(surface, false);
        if (surface != null) {
            i = -1;
        }
        m8797a(i, i);
    }

    /* renamed from: a */
    public void m8795a(SurfaceHolder surfaceHolder) {
        m8799C();
        if (surfaceHolder != null && surfaceHolder == this.f13391s) {
            m8780b((SurfaceHolder) null);
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: a */
    public void mo6366a(SurfaceView surfaceView) {
        m8780b(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: a */
    public void mo6365a(TextureView textureView) {
        m8799C();
        if (textureView != null && textureView == this.f13392t) {
            mo6359b((TextureView) null);
        }
    }

    /* renamed from: a */
    public void m8798a(float f) {
        m8799C();
        float a = C4643i0.m6286a(f, 0.0f, 1.0f);
        if (this.f13398z != a) {
            this.f13398z = a;
            m8800B();
            Iterator<AudioListener> it = this.f13379g.iterator();
            while (it.hasNext()) {
                it.next().mo8648a(a);
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: b */
    public void mo6360b(SurfaceView surfaceView) {
        m8795a(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: b */
    public void mo6359b(TextureView textureView) {
        m8799C();
        m8801A();
        this.f13392t = textureView;
        if (textureView == null) {
            m8796a((Surface) null, true);
            m8797a(0, 0);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            C4646o.m6182d("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f13377e);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m8796a((Surface) null, true);
            m8797a(0, 0);
            return;
        }
        m8796a(new Surface(surfaceTexture), true);
        m8797a(textureView.getWidth(), textureView.getHeight());
    }

    /* renamed from: a */
    public void m8786a(AbstractC4358c cVar) {
        m8799C();
        this.f13385m.m8723a(cVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: a */
    public void mo6363a(AbstractC4663n nVar) {
        this.f13378f.add(nVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: a */
    public void mo6364a(VideoFrameMetadataListener kVar) {
        Renderer[] a0VarArr;
        m8799C();
        this.f13371C = kVar;
        for (Renderer a0Var : this.f13374b) {
            if (a0Var.getTrackType() == 2) {
                PlayerMessage a = this.f13375c.m8430a(a0Var);
                a.m5953a(6);
                a.m5952a(kVar);
                a.m5941k();
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: b */
    public void mo6357b(AbstractC4663n nVar) {
        this.f13378f.remove(nVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: b */
    public void mo6358b(VideoFrameMetadataListener kVar) {
        Renderer[] a0VarArr;
        m8799C();
        if (this.f13371C == kVar) {
            for (Renderer a0Var : this.f13374b) {
                if (a0Var.getTrackType() == 2) {
                    PlayerMessage a = this.f13375c.m8430a(a0Var);
                    a.m5953a(6);
                    a.m5952a((Object) null);
                    a.m5941k();
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: a */
    public void mo6362a(CameraMotionListener aVar) {
        Renderer[] a0VarArr;
        m8799C();
        this.f13372D = aVar;
        for (Renderer a0Var : this.f13374b) {
            if (a0Var.getTrackType() == 5) {
                PlayerMessage a = this.f13375c.m8430a(a0Var);
                a.m5953a(7);
                a.m5952a(aVar);
                a.m5941k();
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4635e
    /* renamed from: b */
    public void mo6356b(CameraMotionListener aVar) {
        Renderer[] a0VarArr;
        m8799C();
        if (this.f13372D == aVar) {
            for (Renderer a0Var : this.f13374b) {
                if (a0Var.getTrackType() == 5) {
                    PlayerMessage a = this.f13375c.m8430a(a0Var);
                    a.m5953a(7);
                    a.m5952a((Object) null);
                    a.m5941k();
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4634d
    /* renamed from: a */
    public void mo6369a(TextOutput jVar) {
        this.f13380h.remove(jVar);
    }

    /* renamed from: a */
    public void m8785a(MetadataOutput dVar) {
        this.f13381i.add(dVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: a */
    public void mo6394a(Player.AbstractC4632b bVar) {
        m8799C();
        this.f13375c.mo6394a(bVar);
    }

    /* renamed from: a */
    public void m8784a(MediaSource zVar) {
        m8783a(zVar, true, true);
    }

    /* renamed from: a */
    public void m8783a(MediaSource zVar, boolean z, boolean z2) {
        m8799C();
        MediaSource zVar2 = this.f13369A;
        if (zVar2 != null) {
            zVar2.mo7012a(this.f13385m);
            this.f13385m.m8717i();
        }
        this.f13369A = zVar;
        zVar.mo7014a(this.f13376d, this.f13385m);
        m8781a(mo6386e(), this.f13386n.m8658c(mo6386e()));
        this.f13375c.m8434a(zVar, z, z2);
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4634d
    /* renamed from: b */
    public void mo6368b(TextOutput jVar) {
        if (!this.f13370B.isEmpty()) {
            jVar.onCues(this.f13370B);
        }
        this.f13380h.add(jVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: b */
    public void mo6391b(Player.AbstractC4632b bVar) {
        m8799C();
        this.f13375c.mo6391b(bVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: b */
    public PlaybackParameters mo6392b() {
        m8799C();
        return this.f13375c.mo6392b();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: b */
    public void mo6390b(boolean z) {
        m8799C();
        this.f13375c.mo6390b(z);
        MediaSource zVar = this.f13369A;
        if (zVar != null) {
            zVar.mo7012a(this.f13385m);
            this.f13385m.m8717i();
            if (z) {
                this.f13369A = null;
            }
        }
        this.f13386n.m8655e();
        this.f13370B = Collections.emptyList();
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: a */
    public void mo6393a(boolean z) {
        m8799C();
        this.f13375c.mo6393a(z);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: a */
    public void mo6395a(int i, long j) {
        m8799C();
        this.f13385m.m8718h();
        this.f13375c.mo6395a(i, j);
    }

    /* renamed from: a */
    public void m8782a(@Nullable PlaybackParameters uVar) {
        m8799C();
        this.f13375c.m8431a(uVar);
    }

    @Override // p067e.p170j.p171a.p172a.Player
    /* renamed from: a */
    public int mo6396a(int i) {
        m8799C();
        return this.f13375c.mo6396a(i);
    }

    /* renamed from: a */
    public final void m8796a(@Nullable Surface surface, boolean z) {
        Renderer[] a0VarArr;
        ArrayList<PlayerMessage> arrayList = new ArrayList();
        for (Renderer a0Var : this.f13374b) {
            if (a0Var.getTrackType() == 2) {
                PlayerMessage a = this.f13375c.m8430a(a0Var);
                a.m5953a(1);
                a.m5952a(surface);
                a.m5941k();
                arrayList.add(a);
            }
        }
        Surface surface2 = this.f13389q;
        if (!(surface2 == null || surface2 == surface)) {
            try {
                for (PlayerMessage yVar : arrayList) {
                    yVar.m5954a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.f13390r) {
                this.f13389q.release();
            }
        }
        this.f13389q = surface;
        this.f13390r = z;
    }

    /* renamed from: a */
    public final void m8797a(int i, int i2) {
        if (i != this.f13393u || i2 != this.f13394v) {
            this.f13393u = i;
            this.f13394v = i2;
            Iterator<AbstractC4663n> it = this.f13378f.iterator();
            while (it.hasNext()) {
                it.next().mo5996a(i, i2);
            }
        }
    }

    /* renamed from: a */
    public final void m8781a(boolean z, int i) {
        ExoPlayerImpl lVar = this.f13375c;
        boolean z2 = false;
        boolean z3 = z && i != -1;
        if (i != 1) {
            z2 = true;
        }
        lVar.m8429a(z3, z2);
    }
}
