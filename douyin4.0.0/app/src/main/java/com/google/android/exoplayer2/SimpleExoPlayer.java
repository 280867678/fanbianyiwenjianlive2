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
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.p180a.AnalyticsCollector;
import com.google.android.exoplayer2.p180a.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.video.VideoListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.ab */
/* loaded from: classes.dex */
public class SimpleExoPlayer implements Player.AbstractC2427c, Player.AbstractC2428d, ExoPlayer {

    /* renamed from: x */
    private static final String f15286x = "SimpleExoPlayer";

    /* renamed from: A */
    private final SurfaceHolder$CallbackC2438a f15287A;

    /* renamed from: B */
    private final CopyOnWriteArraySet<VideoListener> f15288B;

    /* renamed from: C */
    private final CopyOnWriteArraySet<TextOutput> f15289C;

    /* renamed from: D */
    private final CopyOnWriteArraySet<MetadataOutput> f15290D;

    /* renamed from: E */
    private final CopyOnWriteArraySet<VideoRendererEventListener> f15291E;

    /* renamed from: F */
    private final CopyOnWriteArraySet<AudioRendererEventListener> f15292F;

    /* renamed from: G */
    private final AnalyticsCollector f15293G;

    /* renamed from: H */
    private Format f15294H;

    /* renamed from: I */
    private Format f15295I;

    /* renamed from: J */
    private Surface f15296J;

    /* renamed from: K */
    private boolean f15297K;

    /* renamed from: L */
    private int f15298L;

    /* renamed from: M */
    private SurfaceHolder f15299M;

    /* renamed from: N */
    private TextureView f15300N;

    /* renamed from: O */
    private DecoderCounters f15301O;

    /* renamed from: P */
    private DecoderCounters f15302P;

    /* renamed from: Q */
    private int f15303Q;

    /* renamed from: R */
    private AudioAttributes f15304R;

    /* renamed from: S */
    private float f15305S;

    /* renamed from: T */
    private MediaSource f15306T;

    /* renamed from: U */
    private List<Cue> f15307U;

    /* renamed from: w */
    protected final Renderer[] f15308w;

    /* renamed from: y */
    private final ExoPlayer f15309y;

    /* renamed from: z */
    private final Handler f15310z;

    /* compiled from: SimpleExoPlayer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ab$b */
    /* loaded from: classes.dex */
    public interface AbstractC2439b extends VideoListener {
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public Player.AbstractC2428d mo25317b() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public Player.AbstractC2427c mo25311c() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SimpleExoPlayer(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        this(zVar, hVar, nVar, dVar, new AnalyticsCollector.C2433a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SimpleExoPlayer(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, AnalyticsCollector.C2433a aVar) {
        this(zVar, hVar, nVar, dVar, aVar, Clock.f20376a);
    }

    protected SimpleExoPlayer(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, AnalyticsCollector.C2433a aVar, Clock cVar) {
        this.f15287A = new SurfaceHolder$CallbackC2438a();
        this.f15288B = new CopyOnWriteArraySet<>();
        this.f15289C = new CopyOnWriteArraySet<>();
        this.f15290D = new CopyOnWriteArraySet<>();
        this.f15291E = new CopyOnWriteArraySet<>();
        this.f15292F = new CopyOnWriteArraySet<>();
        this.f15310z = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        Handler handler = this.f15310z;
        SurfaceHolder$CallbackC2438a aVar2 = this.f15287A;
        this.f15308w = zVar.mo22579a(handler, aVar2, aVar2, aVar2, aVar2, dVar);
        this.f15305S = 1.0f;
        this.f15303Q = 0;
        this.f15304R = AudioAttributes.f15428a;
        this.f15298L = 1;
        this.f15307U = Collections.emptyList();
        this.f15309y = m26277a(this.f15308w, hVar, nVar, cVar);
        this.f15293G = aVar.m26327a(this.f15309y, cVar);
        mo25328a((Player.AbstractC2426b) this.f15293G);
        this.f15291E.add(this.f15293G);
        this.f15292F.add(this.f15293G);
        m26281a((MetadataOutput) this.f15293G);
        if (dVar instanceof DefaultDrmSessionManager) {
            ((DefaultDrmSessionManager) dVar).m25967a(this.f15310z, this.f15293G);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: d */
    public void mo26257d(int i) {
        Renderer[] rendererArr;
        this.f15298L = i;
        for (Renderer renderer : this.f15308w) {
            if (renderer.mo22582a() == 2) {
                this.f15309y.mo25321a(renderer).m22602a(4).m22598a(Integer.valueOf(i)).m22588i();
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: H */
    public int mo26310H() {
        return this.f15298L;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: I */
    public void mo26309I() {
        mo26296a((Surface) null);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: a */
    public void mo26296a(Surface surface) {
        m26299S();
        m26295a(surface, false);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: b */
    public void mo26276b(Surface surface) {
        if (surface != null && surface == this.f15296J) {
            mo26296a((Surface) null);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: a */
    public void mo26294a(SurfaceHolder surfaceHolder) {
        m26299S();
        this.f15299M = surfaceHolder;
        if (surfaceHolder == null) {
            m26295a((Surface) null, false);
            return;
        }
        surfaceHolder.addCallback(this.f15287A);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            surface = null;
        }
        m26295a(surface, false);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: b */
    public void mo26275b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != null && surfaceHolder == this.f15299M) {
            mo26294a((SurfaceHolder) null);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: a */
    public void mo26293a(SurfaceView surfaceView) {
        mo26294a(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: b */
    public void mo26274b(SurfaceView surfaceView) {
        mo26275b(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: a */
    public void mo26292a(TextureView textureView) {
        m26299S();
        this.f15300N = textureView;
        Surface surface = null;
        if (textureView == null) {
            m26295a((Surface) null, true);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w(f15286x, "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f15287A);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture != null) {
            surface = new Surface(surfaceTexture);
        }
        m26295a(surface, true);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: b */
    public void mo26273b(TextureView textureView) {
        if (textureView != null && textureView == this.f15300N) {
            mo26292a((TextureView) null);
        }
    }

    @Deprecated
    /* renamed from: e */
    public void m26253e(int i) {
        int e = C2855ab.m22913e(i);
        m26283a(new AudioAttributes.C2452a().m26147c(e).m26149a(C2855ab.m22911f(i)).m26150a());
    }

    @Deprecated
    /* renamed from: J */
    public int m26308J() {
        return C2855ab.m22909g(this.f15304R.f15431d);
    }

    /* renamed from: K */
    public AnalyticsCollector m26307K() {
        return this.f15293G;
    }

    /* renamed from: a */
    public void m26291a(AnalyticsListener bVar) {
        this.f15293G.m26337a(bVar);
    }

    /* renamed from: b */
    public void m26272b(AnalyticsListener bVar) {
        this.f15293G.m26335b(bVar);
    }

    /* renamed from: a */
    public void m26283a(AudioAttributes aVar) {
        Renderer[] rendererArr;
        this.f15304R = aVar;
        for (Renderer renderer : this.f15308w) {
            if (renderer.mo22582a() == 1) {
                this.f15309y.mo25321a(renderer).m22602a(3).m22598a(aVar).m22588i();
            }
        }
    }

    /* renamed from: L */
    public AudioAttributes m26306L() {
        return this.f15304R;
    }

    /* renamed from: a */
    public void m26298a(float f) {
        Renderer[] rendererArr;
        this.f15305S = f;
        for (Renderer renderer : this.f15308w) {
            if (renderer.mo22582a() == 1) {
                this.f15309y.mo25321a(renderer).m22602a(2).m22598a(Float.valueOf(f)).m22588i();
            }
        }
    }

    /* renamed from: M */
    public float m26305M() {
        return this.f15305S;
    }

    @TargetApi(23)
    @Deprecated
    /* renamed from: a */
    public void m26297a(@Nullable PlaybackParams playbackParams) {
        PlaybackParameters uVar;
        if (playbackParams != null) {
            playbackParams.allowDefaults();
            uVar = new PlaybackParameters(playbackParams.getSpeed(), playbackParams.getPitch());
        } else {
            uVar = null;
        }
        mo25322a(uVar);
    }

    /* renamed from: N */
    public Format m26304N() {
        return this.f15294H;
    }

    /* renamed from: O */
    public Format m26303O() {
        return this.f15295I;
    }

    /* renamed from: P */
    public int m26302P() {
        return this.f15303Q;
    }

    /* renamed from: Q */
    public DecoderCounters m26301Q() {
        return this.f15301O;
    }

    /* renamed from: R */
    public DecoderCounters m26300R() {
        return this.f15302P;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: a */
    public void mo26279a(VideoListener eVar) {
        this.f15288B.add(eVar);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2428d
    /* renamed from: b */
    public void mo26264b(VideoListener eVar) {
        this.f15288B.remove(eVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m26290a(AbstractC2439b bVar) {
        this.f15288B.clear();
        if (bVar != null) {
            mo26279a((VideoListener) bVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m26271b(AbstractC2439b bVar) {
        mo26264b((VideoListener) bVar);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2427c
    /* renamed from: a */
    public void mo26280a(TextOutput hVar) {
        if (!this.f15307U.isEmpty()) {
            hVar.mo23298a(this.f15307U);
        }
        this.f15289C.add(hVar);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2427c
    /* renamed from: b */
    public void mo26265b(TextOutput hVar) {
        this.f15289C.remove(hVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m26259c(TextOutput hVar) {
        this.f15289C.clear();
        if (hVar != null) {
            mo26280a(hVar);
        }
    }

    @Deprecated
    /* renamed from: d */
    public void m26254d(TextOutput hVar) {
        mo26265b(hVar);
    }

    /* renamed from: a */
    public void m26281a(MetadataOutput dVar) {
        this.f15290D.add(dVar);
    }

    /* renamed from: b */
    public void m26266b(MetadataOutput dVar) {
        this.f15290D.remove(dVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m26260c(MetadataOutput dVar) {
        this.f15290D.retainAll(Collections.singleton(this.f15293G));
        if (dVar != null) {
            m26281a(dVar);
        }
    }

    @Deprecated
    /* renamed from: d */
    public void m26255d(MetadataOutput dVar) {
        m26266b(dVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m26278a(VideoRendererEventListener fVar) {
        this.f15291E.retainAll(Collections.singleton(this.f15293G));
        if (fVar != null) {
            m26263b(fVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m26263b(VideoRendererEventListener fVar) {
        this.f15291E.add(fVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m26258c(VideoRendererEventListener fVar) {
        this.f15291E.remove(fVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m26282a(AudioRendererEventListener dVar) {
        this.f15292F.retainAll(Collections.singleton(this.f15293G));
        if (dVar != null) {
            m26267b(dVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m26267b(AudioRendererEventListener dVar) {
        this.f15292F.add(dVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m26261c(AudioRendererEventListener dVar) {
        this.f15292F.remove(dVar);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public Looper mo25333a() {
        return this.f15309y.mo25333a();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25328a(Player.AbstractC2426b bVar) {
        this.f15309y.mo25328a(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo25314b(Player.AbstractC2426b bVar) {
        this.f15309y.mo25314b(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: d */
    public int mo25308d() {
        return this.f15309y.mo25308d();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: e */
    public ExoPlaybackException mo25307e() {
        return this.f15309y.mo25307e();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo25326a(MediaSource sVar) {
        mo25325a(sVar, true, true);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo25325a(MediaSource sVar, boolean z, boolean z2) {
        MediaSource sVar2 = this.f15306T;
        if (sVar2 != sVar) {
            if (sVar2 != null) {
                sVar2.mo24133a(this.f15293G);
                this.f15293G.m26334c();
            }
            sVar.mo24136a(this.f15310z, this.f15293G);
            this.f15306T = sVar;
        }
        this.f15309y.mo25325a(sVar, z, z2);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25320a(boolean z) {
        this.f15309y.mo25320a(z);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: f */
    public boolean mo25306f() {
        return this.f15309y.mo25306f();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: g */
    public int mo25305g() {
        return this.f15309y.mo25305g();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25332a(int i) {
        this.f15309y.mo25332a(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo25313b(boolean z) {
        this.f15309y.mo25313b(z);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: h */
    public boolean mo25304h() {
        return this.f15309y.mo25304h();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: i */
    public boolean mo25303i() {
        return this.f15309y.mo25303i();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: j */
    public void mo25302j() {
        this.f15293G.m26336b();
        this.f15309y.mo25302j();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo25316b(int i) {
        this.f15293G.m26336b();
        this.f15309y.mo25316b(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25330a(long j) {
        this.f15293G.m26336b();
        this.f15309y.mo25330a(j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25331a(int i, long j) {
        this.f15293G.m26336b();
        this.f15309y.mo25331a(i, j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo25322a(@Nullable PlaybackParameters uVar) {
        this.f15309y.mo25322a(uVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: k */
    public PlaybackParameters mo25301k() {
        return this.f15309y.mo25301k();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo25327a(@Nullable SeekParameters aaVar) {
        this.f15309y.mo25327a(aaVar);
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* renamed from: l */
    public Object mo25300l() {
        return this.f15309y.mo25300l();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: m */
    public void mo25299m() {
        mo25309c(false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public void mo25309c(boolean z) {
        this.f15309y.mo25309c(z);
        MediaSource sVar = this.f15306T;
        if (sVar != null) {
            sVar.mo24133a(this.f15293G);
            this.f15306T = null;
            this.f15293G.m26334c();
        }
        this.f15307U = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: n */
    public void mo25298n() {
        this.f15309y.mo25298n();
        m26299S();
        Surface surface = this.f15296J;
        if (surface != null) {
            if (this.f15297K) {
                surface.release();
            }
            this.f15296J = null;
        }
        MediaSource sVar = this.f15306T;
        if (sVar != null) {
            sVar.mo24133a(this.f15293G);
        }
        this.f15307U = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo25318a(ExoPlayer.C2568c... cVarArr) {
        this.f15309y.mo25318a(cVarArr);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public PlayerMessage mo25321a(PlayerMessage.AbstractC2883b bVar) {
        return this.f15309y.mo25321a(bVar);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: b */
    public void mo25312b(ExoPlayer.C2568c... cVarArr) {
        this.f15309y.mo25312b(cVarArr);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: C */
    public int mo25339C() {
        return this.f15309y.mo25339C();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public int mo25310c(int i) {
        return this.f15309y.mo25310c(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: D */
    public TrackGroupArray mo25338D() {
        return this.f15309y.mo25338D();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: E */
    public TrackSelectionArray mo25337E() {
        return this.f15309y.mo25337E();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: F */
    public Timeline mo25336F() {
        return this.f15309y.mo25336F();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: G */
    public Object mo25335G() {
        return this.f15309y.mo25335G();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: o */
    public int mo25297o() {
        return this.f15309y.mo25297o();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: p */
    public int mo25296p() {
        return this.f15309y.mo25296p();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: q */
    public int mo25295q() {
        return this.f15309y.mo25295q();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: r */
    public int mo25294r() {
        return this.f15309y.mo25294r();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: s */
    public long mo25293s() {
        return this.f15309y.mo25293s();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: t */
    public long mo25292t() {
        return this.f15309y.mo25292t();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: u */
    public long mo25291u() {
        return this.f15309y.mo25291u();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: v */
    public int mo25290v() {
        return this.f15309y.mo25290v();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: w */
    public boolean mo25289w() {
        return this.f15309y.mo25289w();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: x */
    public boolean mo25288x() {
        return this.f15309y.mo25288x();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: y */
    public boolean mo25287y() {
        return this.f15309y.mo25287y();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: z */
    public int mo25286z() {
        return this.f15309y.mo25286z();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: A */
    public int mo25341A() {
        return this.f15309y.mo25341A();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: B */
    public long mo25340B() {
        return this.f15309y.mo25340B();
    }

    /* renamed from: a */
    protected ExoPlayer m26277a(Renderer[] rendererArr, TrackSelector hVar, LoadControl nVar, Clock cVar) {
        return new ExoPlayerImpl(rendererArr, hVar, nVar, cVar);
    }

    /* renamed from: S */
    private void m26299S() {
        TextureView textureView = this.f15300N;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f15287A) {
                Log.w(f15286x, "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f15300N.setSurfaceTextureListener(null);
            }
            this.f15300N = null;
        }
        SurfaceHolder surfaceHolder = this.f15299M;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f15287A);
            this.f15299M = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26295a(Surface surface, boolean z) {
        Renderer[] rendererArr;
        ArrayList<PlayerMessage> arrayList = new ArrayList();
        for (Renderer renderer : this.f15308w) {
            if (renderer.mo22582a() == 2) {
                arrayList.add(this.f15309y.mo25321a(renderer).m22602a(1).m22598a(surface).m22588i());
            }
        }
        Surface surface2 = this.f15296J;
        if (!(surface2 == null || surface2 == surface)) {
            try {
                for (PlayerMessage wVar : arrayList) {
                    wVar.m22585l();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.f15297K) {
                this.f15296J.release();
            }
        }
        this.f15296J = surface;
        this.f15297K = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SimpleExoPlayer.java */
    /* renamed from: com.google.android.exoplayer2.ab$a */
    /* loaded from: classes.dex */
    public final class SurfaceHolder$CallbackC2438a implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, AudioRendererEventListener, MetadataOutput, TextOutput, VideoRendererEventListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        private SurfaceHolder$CallbackC2438a() {
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo425a(DecoderCounters dVar) {
            SimpleExoPlayer.this.f15301O = dVar;
            Iterator it = SimpleExoPlayer.this.f15291E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo425a(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo420a(String str, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f15291E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo420a(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo426a(Format format) {
            SimpleExoPlayer.this.f15294H = format;
            Iterator it = SimpleExoPlayer.this.f15291E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo426a(format);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo434a(int i, long j) {
            Iterator it = SimpleExoPlayer.this.f15291E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo434a(i, j);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo435a(int i, int i2, int i3, float f) {
            Iterator it = SimpleExoPlayer.this.f15288B.iterator();
            while (it.hasNext()) {
                ((VideoListener) it.next()).mo22613a(i, i2, i3, f);
            }
            Iterator it2 = SimpleExoPlayer.this.f15291E.iterator();
            while (it2.hasNext()) {
                ((VideoRendererEventListener) it2.next()).mo435a(i, i2, i3, f);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo427a(Surface surface) {
            if (SimpleExoPlayer.this.f15296J == surface) {
                Iterator it = SimpleExoPlayer.this.f15288B.iterator();
                while (it.hasNext()) {
                    ((VideoListener) it.next()).mo22612b();
                }
            }
            Iterator it2 = SimpleExoPlayer.this.f15291E.iterator();
            while (it2.hasNext()) {
                ((VideoRendererEventListener) it2.next()).mo427a(surface);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: b */
        public void mo413b(DecoderCounters dVar) {
            Iterator it = SimpleExoPlayer.this.f15291E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo413b(dVar);
            }
            SimpleExoPlayer.this.f15294H = null;
            SimpleExoPlayer.this.f15301O = null;
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: c */
        public void mo408c(DecoderCounters dVar) {
            SimpleExoPlayer.this.f15302P = dVar;
            Iterator it = SimpleExoPlayer.this.f15292F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo408c(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public void mo437a(int i) {
            SimpleExoPlayer.this.f15303Q = i;
            Iterator it = SimpleExoPlayer.this.f15292F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo437a(i);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: b */
        public void mo412b(String str, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f15292F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo412b(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: b */
        public void mo414b(Format format) {
            SimpleExoPlayer.this.f15295I = format;
            Iterator it = SimpleExoPlayer.this.f15292F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo414b(format);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public void mo433a(int i, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f15292F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo433a(i, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: d */
        public void mo404d(DecoderCounters dVar) {
            Iterator it = SimpleExoPlayer.this.f15292F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo404d(dVar);
            }
            SimpleExoPlayer.this.f15295I = null;
            SimpleExoPlayer.this.f15302P = null;
            SimpleExoPlayer.this.f15303Q = 0;
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        /* renamed from: a */
        public void mo23298a(List<Cue> list) {
            SimpleExoPlayer.this.f15307U = list;
            Iterator it = SimpleExoPlayer.this.f15289C.iterator();
            while (it.hasNext()) {
                ((TextOutput) it.next()).mo23298a(list);
            }
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataOutput
        /* renamed from: a */
        public void mo424a(Metadata metadata) {
            Iterator it = SimpleExoPlayer.this.f15290D.iterator();
            while (it.hasNext()) {
                ((MetadataOutput) it.next()).mo424a(metadata);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            SimpleExoPlayer.this.m26295a(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            SimpleExoPlayer.this.m26295a((Surface) null, false);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            SimpleExoPlayer.this.m26295a(new Surface(surfaceTexture), true);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            SimpleExoPlayer.this.m26295a((Surface) null, true);
            return true;
        }
    }
}
