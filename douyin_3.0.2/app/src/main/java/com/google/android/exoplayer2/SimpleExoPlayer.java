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
import com.google.android.exoplayer2.p160a.AnalyticsCollector;
import com.google.android.exoplayer2.p160a.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.util.C2493ab;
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
public class SimpleExoPlayer implements Player.AbstractC2065c, Player.AbstractC2066d, ExoPlayer {

    /* renamed from: x */
    private static final String f13260x = "SimpleExoPlayer";

    /* renamed from: A */
    private final SurfaceHolder$CallbackC2076a f13261A;

    /* renamed from: B */
    private final CopyOnWriteArraySet<VideoListener> f13262B;

    /* renamed from: C */
    private final CopyOnWriteArraySet<TextOutput> f13263C;

    /* renamed from: D */
    private final CopyOnWriteArraySet<MetadataOutput> f13264D;

    /* renamed from: E */
    private final CopyOnWriteArraySet<VideoRendererEventListener> f13265E;

    /* renamed from: F */
    private final CopyOnWriteArraySet<AudioRendererEventListener> f13266F;

    /* renamed from: G */
    private final AnalyticsCollector f13267G;

    /* renamed from: H */
    private Format f13268H;

    /* renamed from: I */
    private Format f13269I;

    /* renamed from: J */
    private Surface f13270J;

    /* renamed from: K */
    private boolean f13271K;

    /* renamed from: L */
    private int f13272L;

    /* renamed from: M */
    private SurfaceHolder f13273M;

    /* renamed from: N */
    private TextureView f13274N;

    /* renamed from: O */
    private DecoderCounters f13275O;

    /* renamed from: P */
    private DecoderCounters f13276P;

    /* renamed from: Q */
    private int f13277Q;

    /* renamed from: R */
    private AudioAttributes f13278R;

    /* renamed from: S */
    private float f13279S;

    /* renamed from: T */
    private MediaSource f13280T;

    /* renamed from: U */
    private List<Cue> f13281U;

    /* renamed from: w */
    protected final Renderer[] f13282w;

    /* renamed from: y */
    private final ExoPlayer f13283y;

    /* renamed from: z */
    private final Handler f13284z;

    /* compiled from: SimpleExoPlayer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ab$b */
    /* loaded from: classes.dex */
    public interface AbstractC2077b extends VideoListener {
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public Player.AbstractC2066d mo22732b() {
        return this;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public Player.AbstractC2065c mo22726c() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SimpleExoPlayer(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        this(zVar, hVar, nVar, dVar, new AnalyticsCollector.C2071a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SimpleExoPlayer(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, AnalyticsCollector.C2071a aVar) {
        this(zVar, hVar, nVar, dVar, aVar, Clock.f18350a);
    }

    protected SimpleExoPlayer(RenderersFactory zVar, TrackSelector hVar, LoadControl nVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, AnalyticsCollector.C2071a aVar, Clock cVar) {
        this.f13261A = new SurfaceHolder$CallbackC2076a();
        this.f13262B = new CopyOnWriteArraySet<>();
        this.f13263C = new CopyOnWriteArraySet<>();
        this.f13264D = new CopyOnWriteArraySet<>();
        this.f13265E = new CopyOnWriteArraySet<>();
        this.f13266F = new CopyOnWriteArraySet<>();
        this.f13284z = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        Handler handler = this.f13284z;
        SurfaceHolder$CallbackC2076a aVar2 = this.f13261A;
        this.f13282w = zVar.mo19994a(handler, aVar2, aVar2, aVar2, aVar2, dVar);
        this.f13279S = 1.0f;
        this.f13277Q = 0;
        this.f13278R = AudioAttributes.f13402a;
        this.f13272L = 1;
        this.f13281U = Collections.emptyList();
        this.f13283y = m23692a(this.f13282w, hVar, nVar, cVar);
        this.f13267G = aVar.m23742a(this.f13283y, cVar);
        mo22743a((Player.AbstractC2064b) this.f13267G);
        this.f13265E.add(this.f13267G);
        this.f13266F.add(this.f13267G);
        m23696a((MetadataOutput) this.f13267G);
        if (dVar instanceof DefaultDrmSessionManager) {
            ((DefaultDrmSessionManager) dVar).m23382a(this.f13284z, this.f13267G);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: d */
    public void mo23672d(int i) {
        Renderer[] rendererArr;
        this.f13272L = i;
        for (Renderer renderer : this.f13282w) {
            if (renderer.mo19997a() == 2) {
                this.f13283y.mo22736a(renderer).m20017a(4).m20013a(Integer.valueOf(i)).m20003i();
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: H */
    public int mo23725H() {
        return this.f13272L;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: I */
    public void mo23724I() {
        mo23711a((Surface) null);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: a */
    public void mo23711a(Surface surface) {
        m23714S();
        m23710a(surface, false);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: b */
    public void mo23691b(Surface surface) {
        if (surface != null && surface == this.f13270J) {
            mo23711a((Surface) null);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: a */
    public void mo23709a(SurfaceHolder surfaceHolder) {
        m23714S();
        this.f13273M = surfaceHolder;
        if (surfaceHolder == null) {
            m23710a((Surface) null, false);
            return;
        }
        surfaceHolder.addCallback(this.f13261A);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            surface = null;
        }
        m23710a(surface, false);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: b */
    public void mo23690b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != null && surfaceHolder == this.f13273M) {
            mo23709a((SurfaceHolder) null);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: a */
    public void mo23708a(SurfaceView surfaceView) {
        mo23709a(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: b */
    public void mo23689b(SurfaceView surfaceView) {
        mo23690b(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: a */
    public void mo23707a(TextureView textureView) {
        m23714S();
        this.f13274N = textureView;
        Surface surface = null;
        if (textureView == null) {
            m23710a((Surface) null, true);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w(f13260x, "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f13261A);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture != null) {
            surface = new Surface(surfaceTexture);
        }
        m23710a(surface, true);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: b */
    public void mo23688b(TextureView textureView) {
        if (textureView != null && textureView == this.f13274N) {
            mo23707a((TextureView) null);
        }
    }

    @Deprecated
    /* renamed from: e */
    public void m23668e(int i) {
        int e = C2493ab.m20328e(i);
        m23698a(new AudioAttributes.C2090a().m23562c(e).m23564a(C2493ab.m20326f(i)).m23565a());
    }

    @Deprecated
    /* renamed from: J */
    public int m23723J() {
        return C2493ab.m20324g(this.f13278R.f13405d);
    }

    /* renamed from: K */
    public AnalyticsCollector m23722K() {
        return this.f13267G;
    }

    /* renamed from: a */
    public void m23706a(AnalyticsListener bVar) {
        this.f13267G.m23752a(bVar);
    }

    /* renamed from: b */
    public void m23687b(AnalyticsListener bVar) {
        this.f13267G.m23750b(bVar);
    }

    /* renamed from: a */
    public void m23698a(AudioAttributes aVar) {
        Renderer[] rendererArr;
        this.f13278R = aVar;
        for (Renderer renderer : this.f13282w) {
            if (renderer.mo19997a() == 1) {
                this.f13283y.mo22736a(renderer).m20017a(3).m20013a(aVar).m20003i();
            }
        }
    }

    /* renamed from: L */
    public AudioAttributes m23721L() {
        return this.f13278R;
    }

    /* renamed from: a */
    public void m23713a(float f) {
        Renderer[] rendererArr;
        this.f13279S = f;
        for (Renderer renderer : this.f13282w) {
            if (renderer.mo19997a() == 1) {
                this.f13283y.mo22736a(renderer).m20017a(2).m20013a(Float.valueOf(f)).m20003i();
            }
        }
    }

    /* renamed from: M */
    public float m23720M() {
        return this.f13279S;
    }

    @TargetApi(23)
    @Deprecated
    /* renamed from: a */
    public void m23712a(@Nullable PlaybackParams playbackParams) {
        PlaybackParameters uVar;
        if (playbackParams != null) {
            playbackParams.allowDefaults();
            uVar = new PlaybackParameters(playbackParams.getSpeed(), playbackParams.getPitch());
        } else {
            uVar = null;
        }
        mo22737a(uVar);
    }

    /* renamed from: N */
    public Format m23719N() {
        return this.f13268H;
    }

    /* renamed from: O */
    public Format m23718O() {
        return this.f13269I;
    }

    /* renamed from: P */
    public int m23717P() {
        return this.f13277Q;
    }

    /* renamed from: Q */
    public DecoderCounters m23716Q() {
        return this.f13275O;
    }

    /* renamed from: R */
    public DecoderCounters m23715R() {
        return this.f13276P;
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: a */
    public void mo23694a(VideoListener eVar) {
        this.f13262B.add(eVar);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2066d
    /* renamed from: b */
    public void mo23679b(VideoListener eVar) {
        this.f13262B.remove(eVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m23705a(AbstractC2077b bVar) {
        this.f13262B.clear();
        if (bVar != null) {
            mo23694a((VideoListener) bVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m23686b(AbstractC2077b bVar) {
        mo23679b((VideoListener) bVar);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2065c
    /* renamed from: a */
    public void mo23695a(TextOutput hVar) {
        if (!this.f13281U.isEmpty()) {
            hVar.mo20713a(this.f13281U);
        }
        this.f13263C.add(hVar);
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2065c
    /* renamed from: b */
    public void mo23680b(TextOutput hVar) {
        this.f13263C.remove(hVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m23674c(TextOutput hVar) {
        this.f13263C.clear();
        if (hVar != null) {
            mo23695a(hVar);
        }
    }

    @Deprecated
    /* renamed from: d */
    public void m23669d(TextOutput hVar) {
        mo23680b(hVar);
    }

    /* renamed from: a */
    public void m23696a(MetadataOutput dVar) {
        this.f13264D.add(dVar);
    }

    /* renamed from: b */
    public void m23681b(MetadataOutput dVar) {
        this.f13264D.remove(dVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m23675c(MetadataOutput dVar) {
        this.f13264D.retainAll(Collections.singleton(this.f13267G));
        if (dVar != null) {
            m23696a(dVar);
        }
    }

    @Deprecated
    /* renamed from: d */
    public void m23670d(MetadataOutput dVar) {
        m23681b(dVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m23693a(VideoRendererEventListener fVar) {
        this.f13265E.retainAll(Collections.singleton(this.f13267G));
        if (fVar != null) {
            m23678b(fVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m23678b(VideoRendererEventListener fVar) {
        this.f13265E.add(fVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m23673c(VideoRendererEventListener fVar) {
        this.f13265E.remove(fVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m23697a(AudioRendererEventListener dVar) {
        this.f13266F.retainAll(Collections.singleton(this.f13267G));
        if (dVar != null) {
            m23682b(dVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m23682b(AudioRendererEventListener dVar) {
        this.f13266F.add(dVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m23676c(AudioRendererEventListener dVar) {
        this.f13266F.remove(dVar);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public Looper mo22748a() {
        return this.f13283y.mo22748a();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22743a(Player.AbstractC2064b bVar) {
        this.f13283y.mo22743a(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo22729b(Player.AbstractC2064b bVar) {
        this.f13283y.mo22729b(bVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: d */
    public int mo22723d() {
        return this.f13283y.mo22723d();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: e */
    public ExoPlaybackException mo22722e() {
        return this.f13283y.mo22722e();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo22741a(MediaSource sVar) {
        mo22740a(sVar, true, true);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo22740a(MediaSource sVar, boolean z, boolean z2) {
        MediaSource sVar2 = this.f13280T;
        if (sVar2 != sVar) {
            if (sVar2 != null) {
                sVar2.mo21548a(this.f13267G);
                this.f13267G.m23749c();
            }
            sVar.mo21551a(this.f13284z, this.f13267G);
            this.f13280T = sVar;
        }
        this.f13283y.mo22740a(sVar, z, z2);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22735a(boolean z) {
        this.f13283y.mo22735a(z);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: f */
    public boolean mo22721f() {
        return this.f13283y.mo22721f();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: g */
    public int mo22720g() {
        return this.f13283y.mo22720g();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22747a(int i) {
        this.f13283y.mo22747a(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo22728b(boolean z) {
        this.f13283y.mo22728b(z);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: h */
    public boolean mo22719h() {
        return this.f13283y.mo22719h();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: i */
    public boolean mo22718i() {
        return this.f13283y.mo22718i();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: j */
    public void mo22717j() {
        this.f13267G.m23751b();
        this.f13283y.mo22717j();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo22731b(int i) {
        this.f13267G.m23751b();
        this.f13283y.mo22731b(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22745a(long j) {
        this.f13267G.m23751b();
        this.f13283y.mo22745a(j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22746a(int i, long j) {
        this.f13267G.m23751b();
        this.f13283y.mo22746a(i, j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo22737a(@Nullable PlaybackParameters uVar) {
        this.f13283y.mo22737a(uVar);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: k */
    public PlaybackParameters mo22716k() {
        return this.f13283y.mo22716k();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo22742a(@Nullable SeekParameters aaVar) {
        this.f13283y.mo22742a(aaVar);
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* renamed from: l */
    public Object mo22715l() {
        return this.f13283y.mo22715l();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: m */
    public void mo22714m() {
        mo22724c(false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public void mo22724c(boolean z) {
        this.f13283y.mo22724c(z);
        MediaSource sVar = this.f13280T;
        if (sVar != null) {
            sVar.mo21548a(this.f13267G);
            this.f13280T = null;
            this.f13267G.m23749c();
        }
        this.f13281U = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: n */
    public void mo22713n() {
        this.f13283y.mo22713n();
        m23714S();
        Surface surface = this.f13270J;
        if (surface != null) {
            if (this.f13271K) {
                surface.release();
            }
            this.f13270J = null;
        }
        MediaSource sVar = this.f13280T;
        if (sVar != null) {
            sVar.mo21548a(this.f13267G);
        }
        this.f13281U = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public void mo22733a(ExoPlayer.C2206c... cVarArr) {
        this.f13283y.mo22733a(cVarArr);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: a */
    public PlayerMessage mo22736a(PlayerMessage.AbstractC2520b bVar) {
        return this.f13283y.mo22736a(bVar);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* renamed from: b */
    public void mo22727b(ExoPlayer.C2206c... cVarArr) {
        this.f13283y.mo22727b(cVarArr);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: C */
    public int mo22754C() {
        return this.f13283y.mo22754C();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public int mo22725c(int i) {
        return this.f13283y.mo22725c(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: D */
    public TrackGroupArray mo22753D() {
        return this.f13283y.mo22753D();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: E */
    public TrackSelectionArray mo22752E() {
        return this.f13283y.mo22752E();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: F */
    public Timeline mo22751F() {
        return this.f13283y.mo22751F();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: G */
    public Object mo22750G() {
        return this.f13283y.mo22750G();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: o */
    public int mo22712o() {
        return this.f13283y.mo22712o();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: p */
    public int mo22711p() {
        return this.f13283y.mo22711p();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: q */
    public int mo22710q() {
        return this.f13283y.mo22710q();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: r */
    public int mo22709r() {
        return this.f13283y.mo22709r();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: s */
    public long mo22708s() {
        return this.f13283y.mo22708s();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: t */
    public long mo22707t() {
        return this.f13283y.mo22707t();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: u */
    public long mo22706u() {
        return this.f13283y.mo22706u();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: v */
    public int mo22705v() {
        return this.f13283y.mo22705v();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: w */
    public boolean mo22704w() {
        return this.f13283y.mo22704w();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: x */
    public boolean mo22703x() {
        return this.f13283y.mo22703x();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: y */
    public boolean mo22702y() {
        return this.f13283y.mo22702y();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: z */
    public int mo22701z() {
        return this.f13283y.mo22701z();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: A */
    public int mo22756A() {
        return this.f13283y.mo22756A();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: B */
    public long mo22755B() {
        return this.f13283y.mo22755B();
    }

    /* renamed from: a */
    protected ExoPlayer m23692a(Renderer[] rendererArr, TrackSelector hVar, LoadControl nVar, Clock cVar) {
        return new ExoPlayerImpl(rendererArr, hVar, nVar, cVar);
    }

    /* renamed from: S */
    private void m23714S() {
        TextureView textureView = this.f13274N;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f13261A) {
                Log.w(f13260x, "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f13274N.setSurfaceTextureListener(null);
            }
            this.f13274N = null;
        }
        SurfaceHolder surfaceHolder = this.f13273M;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f13261A);
            this.f13273M = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23710a(Surface surface, boolean z) {
        Renderer[] rendererArr;
        ArrayList<PlayerMessage> arrayList = new ArrayList();
        for (Renderer renderer : this.f13282w) {
            if (renderer.mo19997a() == 2) {
                arrayList.add(this.f13283y.mo22736a(renderer).m20017a(1).m20013a(surface).m20003i());
            }
        }
        Surface surface2 = this.f13270J;
        if (!(surface2 == null || surface2 == surface)) {
            try {
                for (PlayerMessage wVar : arrayList) {
                    wVar.m20000l();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.f13271K) {
                this.f13270J.release();
            }
        }
        this.f13270J = surface;
        this.f13271K = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SimpleExoPlayer.java */
    /* renamed from: com.google.android.exoplayer2.ab$a */
    /* loaded from: classes.dex */
    public final class SurfaceHolder$CallbackC2076a implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, AudioRendererEventListener, MetadataOutput, TextOutput, VideoRendererEventListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        private SurfaceHolder$CallbackC2076a() {
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo425a(DecoderCounters dVar) {
            SimpleExoPlayer.this.f13275O = dVar;
            Iterator it = SimpleExoPlayer.this.f13265E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo425a(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo420a(String str, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f13265E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo420a(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo426a(Format format) {
            SimpleExoPlayer.this.f13268H = format;
            Iterator it = SimpleExoPlayer.this.f13265E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo426a(format);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo434a(int i, long j) {
            Iterator it = SimpleExoPlayer.this.f13265E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo434a(i, j);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo435a(int i, int i2, int i3, float f) {
            Iterator it = SimpleExoPlayer.this.f13262B.iterator();
            while (it.hasNext()) {
                ((VideoListener) it.next()).mo20028a(i, i2, i3, f);
            }
            Iterator it2 = SimpleExoPlayer.this.f13265E.iterator();
            while (it2.hasNext()) {
                ((VideoRendererEventListener) it2.next()).mo435a(i, i2, i3, f);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo427a(Surface surface) {
            if (SimpleExoPlayer.this.f13270J == surface) {
                Iterator it = SimpleExoPlayer.this.f13262B.iterator();
                while (it.hasNext()) {
                    ((VideoListener) it.next()).mo20027b();
                }
            }
            Iterator it2 = SimpleExoPlayer.this.f13265E.iterator();
            while (it2.hasNext()) {
                ((VideoRendererEventListener) it2.next()).mo427a(surface);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: b */
        public void mo413b(DecoderCounters dVar) {
            Iterator it = SimpleExoPlayer.this.f13265E.iterator();
            while (it.hasNext()) {
                ((VideoRendererEventListener) it.next()).mo413b(dVar);
            }
            SimpleExoPlayer.this.f13268H = null;
            SimpleExoPlayer.this.f13275O = null;
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: c */
        public void mo408c(DecoderCounters dVar) {
            SimpleExoPlayer.this.f13276P = dVar;
            Iterator it = SimpleExoPlayer.this.f13266F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo408c(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public void mo437a(int i) {
            SimpleExoPlayer.this.f13277Q = i;
            Iterator it = SimpleExoPlayer.this.f13266F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo437a(i);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: b */
        public void mo412b(String str, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f13266F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo412b(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: b */
        public void mo414b(Format format) {
            SimpleExoPlayer.this.f13269I = format;
            Iterator it = SimpleExoPlayer.this.f13266F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo414b(format);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public void mo433a(int i, long j, long j2) {
            Iterator it = SimpleExoPlayer.this.f13266F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo433a(i, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: d */
        public void mo404d(DecoderCounters dVar) {
            Iterator it = SimpleExoPlayer.this.f13266F.iterator();
            while (it.hasNext()) {
                ((AudioRendererEventListener) it.next()).mo404d(dVar);
            }
            SimpleExoPlayer.this.f13269I = null;
            SimpleExoPlayer.this.f13276P = null;
            SimpleExoPlayer.this.f13277Q = 0;
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        /* renamed from: a */
        public void mo20713a(List<Cue> list) {
            SimpleExoPlayer.this.f13281U = list;
            Iterator it = SimpleExoPlayer.this.f13263C.iterator();
            while (it.hasNext()) {
                ((TextOutput) it.next()).mo20713a(list);
            }
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataOutput
        /* renamed from: a */
        public void mo424a(Metadata metadata) {
            Iterator it = SimpleExoPlayer.this.f13264D.iterator();
            while (it.hasNext()) {
                ((MetadataOutput) it.next()).mo424a(metadata);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            SimpleExoPlayer.this.m23710a(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            SimpleExoPlayer.this.m23710a((Surface) null, false);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            SimpleExoPlayer.this.m23710a(new Surface(surfaceTexture), true);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            SimpleExoPlayer.this.m23710a((Surface) null, true);
            return true;
        }
    }
}
