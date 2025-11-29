package com.google.android.exoplayer2;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C6881y;
import com.google.android.exoplayer2.audio.AbstractC5982e;
import com.google.android.exoplayer2.audio.C5974b;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.C6077h;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.metadata.AbstractC6271d;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p192a.AbstractC5948b;
import com.google.android.exoplayer2.p192a.C5944a;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.AbstractC6667j;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.trackselection.AbstractC6690h;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.util.AbstractC6817c;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.video.AbstractC6862e;
import com.google.android.exoplayer2.video.AbstractC6863f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.ae */
/* loaded from: classes4.dex */
public class C5955ae implements AbstractC6242i, AbstractC6873x.AbstractC6878e, AbstractC6873x.AbstractC6880g {

    /* renamed from: x */
    private static final String f17269x = "SimpleExoPlayer";

    /* renamed from: A */
    private final SurfaceHolder$CallbackC5957a f17270A;

    /* renamed from: B */
    private final CopyOnWriteArraySet<AbstractC6862e> f17271B;

    /* renamed from: C */
    private final CopyOnWriteArraySet<AbstractC6667j> f17272C;

    /* renamed from: D */
    private final CopyOnWriteArraySet<AbstractC6271d> f17273D;

    /* renamed from: E */
    private final CopyOnWriteArraySet<AbstractC6863f> f17274E;

    /* renamed from: F */
    private final CopyOnWriteArraySet<AbstractC5982e> f17275F;

    /* renamed from: G */
    private final C5944a f17276G;

    /* renamed from: H */
    private Format f17277H;

    /* renamed from: I */
    private Format f17278I;

    /* renamed from: J */
    private Surface f17279J;

    /* renamed from: K */
    private boolean f17280K;

    /* renamed from: L */
    private int f17281L;

    /* renamed from: M */
    private SurfaceHolder f17282M;

    /* renamed from: N */
    private TextureView f17283N;

    /* renamed from: O */
    private C6032d f17284O;

    /* renamed from: P */
    private C6032d f17285P;

    /* renamed from: Q */
    private int f17286Q;

    /* renamed from: R */
    private C5974b f17287R;

    /* renamed from: S */
    private float f17288S;

    /* renamed from: T */
    private AbstractC6541s f17289T;

    /* renamed from: U */
    private List<C6610b> f17290U;

    /* renamed from: w */
    protected final AbstractC6884z[] f17291w;

    /* renamed from: y */
    private final AbstractC6242i f17292y;

    /* renamed from: z */
    private final Handler f17293z;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.ae$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5958b extends AbstractC6862e {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: b */
    public AbstractC6873x.AbstractC6880g mo47425b() {
        return this;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: c */
    public AbstractC6873x.AbstractC6878e mo47421c() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C5955ae(AbstractC5953ac acVar, AbstractC6690h hVar, AbstractC6301o oVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar) {
        this(acVar, hVar, oVar, dVar, new C5944a.C5945a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C5955ae(AbstractC5953ac acVar, AbstractC6690h hVar, AbstractC6301o oVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, C5944a.C5945a aVar) {
        this(acVar, hVar, oVar, dVar, aVar, AbstractC6817c.f22495a);
    }

    protected C5955ae(AbstractC5953ac acVar, AbstractC6690h hVar, AbstractC6301o oVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, C5944a.C5945a aVar, AbstractC6817c cVar) {
        this.f17270A = new SurfaceHolder$CallbackC5957a();
        this.f17271B = new CopyOnWriteArraySet<>();
        this.f17272C = new CopyOnWriteArraySet<>();
        this.f17273D = new CopyOnWriteArraySet<>();
        this.f17274E = new CopyOnWriteArraySet<>();
        this.f17275F = new CopyOnWriteArraySet<>();
        this.f17293z = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        Handler handler = this.f17293z;
        SurfaceHolder$CallbackC5957a aVar2 = this.f17270A;
        this.f17291w = acVar.mo50127a(handler, aVar2, aVar2, aVar2, aVar2, dVar);
        this.f17288S = 1.0f;
        this.f17286Q = 0;
        this.f17287R = C5974b.f17411a;
        this.f17281L = 1;
        this.f17290U = Collections.emptyList();
        this.f17292y = m51051a(this.f17291w, hVar, oVar, cVar);
        this.f17276G = aVar.m51093a(this.f17292y, cVar);
        mo47427a((AbstractC6873x.AbstractC6876c) this.f17276G);
        this.f17274E.add(this.f17276G);
        this.f17275F.add(this.f17276G);
        m51053a((AbstractC6271d) this.f17276G);
        if (dVar instanceof DefaultDrmSessionManager) {
            ((DefaultDrmSessionManager) dVar).m50745a(this.f17293z, this.f17276G);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: d */
    public void mo47380d(int i) {
        AbstractC6884z[] zVarArr;
        this.f17281L = i;
        for (AbstractC6884z zVar : this.f17291w) {
            if (zVar.mo47358a() == 2) {
                this.f17292y.mo50106a(zVar).m47378a(4).m47374a(Integer.valueOf(i)).m47364i();
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: H */
    public int mo47392H() {
        return this.f17281L;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: I */
    public void mo47391I() {
        mo47390a((Surface) null);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: a */
    public void mo47390a(Surface surface) {
        m51067S();
        m51064a(surface, false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: b */
    public void mo47385b(Surface surface) {
        if (surface != null && surface == this.f17279J) {
            mo47390a((Surface) null);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: a */
    public void mo47389a(SurfaceHolder surfaceHolder) {
        m51067S();
        this.f17282M = surfaceHolder;
        if (surfaceHolder == null) {
            m51064a((Surface) null, false);
            return;
        }
        surfaceHolder.addCallback(this.f17270A);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            surface = null;
        }
        m51064a(surface, false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: b */
    public void mo47384b(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != null && surfaceHolder == this.f17282M) {
            mo47389a((SurfaceHolder) null);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: a */
    public void mo47388a(SurfaceView surfaceView) {
        mo47389a(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: b */
    public void mo47383b(SurfaceView surfaceView) {
        mo47384b(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: a */
    public void mo47387a(TextureView textureView) {
        m51067S();
        this.f17283N = textureView;
        Surface surface = null;
        if (textureView == null) {
            m51064a((Surface) null, true);
            return;
        }
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w(f17269x, "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f17270A);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture != null) {
            surface = new Surface(surfaceTexture);
        }
        m51064a(surface, true);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: b */
    public void mo47382b(TextureView textureView) {
        if (textureView != null && textureView == this.f17283N) {
            mo47387a((TextureView) null);
        }
    }

    @Deprecated
    /* renamed from: e */
    public void m51034e(int i) {
        int e = C6812ad.m47736e(i);
        m51055a(new C5974b.C5976a().m50928c(e).m50930a(C6812ad.m47734f(i)).m50931a());
    }

    @Deprecated
    /* renamed from: J */
    public int m51076J() {
        return C6812ad.m47732g(this.f17287R.f17414d);
    }

    /* renamed from: K */
    public C5944a m51075K() {
        return this.f17276G;
    }

    /* renamed from: a */
    public void m51063a(AbstractC5948b bVar) {
        this.f17276G.m51102a(bVar);
    }

    /* renamed from: b */
    public void m51050b(AbstractC5948b bVar) {
        this.f17276G.m51099b(bVar);
    }

    /* renamed from: a */
    public void m51055a(C5974b bVar) {
        AbstractC6884z[] zVarArr;
        this.f17287R = bVar;
        for (AbstractC6884z zVar : this.f17291w) {
            if (zVar.mo47358a() == 1) {
                this.f17292y.mo50106a(zVar).m47378a(3).m47374a(bVar).m47364i();
            }
        }
    }

    /* renamed from: L */
    public C5974b m51074L() {
        return this.f17287R;
    }

    /* renamed from: a */
    public void m51066a(float f) {
        AbstractC6884z[] zVarArr;
        this.f17288S = f;
        for (AbstractC6884z zVar : this.f17291w) {
            if (zVar.mo47358a() == 1) {
                this.f17292y.mo50106a(zVar).m47378a(2).m47374a(Float.valueOf(f)).m47364i();
            }
        }
    }

    /* renamed from: M */
    public float m51073M() {
        return this.f17288S;
    }

    @TargetApi(23)
    @Deprecated
    /* renamed from: a */
    public void m51065a(@AbstractC0209ag PlaybackParams playbackParams) {
        C6849v vVar;
        if (playbackParams != null) {
            playbackParams.allowDefaults();
            vVar = new C6849v(playbackParams.getSpeed(), playbackParams.getPitch());
        } else {
            vVar = null;
        }
        mo47428a(vVar);
    }

    /* renamed from: N */
    public Format m51072N() {
        return this.f17277H;
    }

    /* renamed from: O */
    public Format m51071O() {
        return this.f17278I;
    }

    /* renamed from: P */
    public int m51070P() {
        return this.f17286Q;
    }

    /* renamed from: Q */
    public C6032d m51069Q() {
        return this.f17284O;
    }

    /* renamed from: R */
    public C6032d m51068R() {
        return this.f17285P;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: a */
    public void mo47386a(AbstractC6862e eVar) {
        this.f17271B.add(eVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6880g
    /* renamed from: b */
    public void mo47381b(AbstractC6862e eVar) {
        this.f17271B.remove(eVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m51062a(AbstractC5958b bVar) {
        this.f17271B.clear();
        if (bVar != null) {
            mo47386a((AbstractC6862e) bVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m51049b(AbstractC5958b bVar) {
        mo47381b((AbstractC6862e) bVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6878e
    /* renamed from: a */
    public void mo47394a(AbstractC6667j jVar) {
        if (!this.f17290U.isEmpty()) {
            jVar.mo48189a(this.f17290U);
        }
        this.f17272C.add(jVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6878e
    /* renamed from: b */
    public void mo47393b(AbstractC6667j jVar) {
        this.f17272C.remove(jVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m51039c(AbstractC6667j jVar) {
        this.f17272C.clear();
        if (jVar != null) {
            mo47394a(jVar);
        }
    }

    @Deprecated
    /* renamed from: d */
    public void m51035d(AbstractC6667j jVar) {
        mo47393b(jVar);
    }

    /* renamed from: a */
    public void m51053a(AbstractC6271d dVar) {
        this.f17273D.add(dVar);
    }

    /* renamed from: b */
    public void m51044b(AbstractC6271d dVar) {
        this.f17273D.remove(dVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m51040c(AbstractC6271d dVar) {
        this.f17273D.retainAll(Collections.singleton(this.f17276G));
        if (dVar != null) {
            m51053a(dVar);
        }
    }

    @Deprecated
    /* renamed from: d */
    public void m51036d(AbstractC6271d dVar) {
        m51044b(dVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m51052a(AbstractC6863f fVar) {
        this.f17274E.retainAll(Collections.singleton(this.f17276G));
        if (fVar != null) {
            m51043b(fVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m51043b(AbstractC6863f fVar) {
        this.f17274E.add(fVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m51038c(AbstractC6863f fVar) {
        this.f17274E.remove(fVar);
    }

    @Deprecated
    /* renamed from: a */
    public void m51054a(AbstractC5982e eVar) {
        this.f17275F.retainAll(Collections.singleton(this.f17276G));
        if (eVar != null) {
            m51045b(eVar);
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m51045b(AbstractC5982e eVar) {
        this.f17275F.add(eVar);
    }

    @Deprecated
    /* renamed from: c */
    public void m51041c(AbstractC5982e eVar) {
        this.f17275F.remove(eVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public Looper mo50113a() {
        return this.f17292y.mo50113a();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47427a(AbstractC6873x.AbstractC6876c cVar) {
        this.f17292y.mo47427a(cVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: b */
    public void mo47423b(AbstractC6873x.AbstractC6876c cVar) {
        this.f17292y.mo47423b(cVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: d */
    public int mo47418d() {
        return this.f17292y.mo47418d();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: e */
    public ExoPlaybackException mo47417e() {
        return this.f17292y.mo47417e();
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public void mo50110a(AbstractC6541s sVar) {
        mo50109a(sVar, true, true);
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public void mo50109a(AbstractC6541s sVar, boolean z, boolean z2) {
        AbstractC6541s sVar2 = this.f17289T;
        if (sVar2 != sVar) {
            if (sVar2 != null) {
                sVar2.mo48973a(this.f17276G);
                this.f17276G.m51100b();
            }
            sVar.mo48976a(this.f17293z, this.f17276G);
            this.f17289T = sVar;
        }
        this.f17292y.mo50109a(sVar, z, z2);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47426a(boolean z) {
        this.f17292y.mo47426a(z);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: f */
    public boolean mo47416f() {
        return this.f17292y.mo47416f();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: g */
    public int mo47415g() {
        return this.f17292y.mo47415g();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47431a(int i) {
        this.f17292y.mo47431a(i);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: b */
    public void mo47422b(boolean z) {
        this.f17292y.mo47422b(z);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: h */
    public boolean mo47414h() {
        return this.f17292y.mo47414h();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: i */
    public boolean mo47413i() {
        return this.f17292y.mo47413i();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: j */
    public void mo47412j() {
        this.f17276G.m51107a();
        this.f17292y.mo47412j();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: b */
    public void mo47424b(int i) {
        this.f17276G.m51107a();
        this.f17292y.mo47424b(i);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47429a(long j) {
        this.f17276G.m51107a();
        this.f17292y.mo47429a(j);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47430a(int i, long j) {
        this.f17276G.m51107a();
        this.f17292y.mo47430a(i, j);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47428a(@AbstractC0209ag C6849v vVar) {
        this.f17292y.mo47428a(vVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: k */
    public C6849v mo47411k() {
        return this.f17292y.mo47411k();
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public void mo50111a(@AbstractC0209ag C5954ad adVar) {
        this.f17292y.mo50111a(adVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    @AbstractC0209ag
    /* renamed from: l */
    public Object mo47410l() {
        return this.f17292y.mo47410l();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: m */
    public void mo47409m() {
        mo47419c(false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: c */
    public void mo47419c(boolean z) {
        this.f17292y.mo47419c(z);
        AbstractC6541s sVar = this.f17289T;
        if (sVar != null) {
            sVar.mo48973a(this.f17276G);
            this.f17289T = null;
            this.f17276G.m51100b();
        }
        this.f17290U = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: n */
    public void mo47408n() {
        this.f17292y.mo47408n();
        m51067S();
        Surface surface = this.f17279J;
        if (surface != null) {
            if (this.f17280K) {
                surface.release();
            }
            this.f17279J = null;
        }
        AbstractC6541s sVar = this.f17289T;
        if (sVar != null) {
            sVar.mo48973a(this.f17276G);
        }
        this.f17290U = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public void mo50104a(AbstractC6242i.C6245c... cVarArr) {
        this.f17292y.mo50104a(cVarArr);
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public C6881y mo50106a(C6881y.AbstractC6883b bVar) {
        return this.f17292y.mo50106a(bVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: b */
    public void mo50102b(AbstractC6242i.C6245c... cVarArr) {
        this.f17292y.mo50102b(cVarArr);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: C */
    public int mo47436C() {
        return this.f17292y.mo47436C();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: c */
    public int mo47420c(int i) {
        return this.f17292y.mo47420c(i);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: D */
    public TrackGroupArray mo47435D() {
        return this.f17292y.mo47435D();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: E */
    public C6689g mo47434E() {
        return this.f17292y.mo47434E();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: F */
    public AbstractC5959af mo47433F() {
        return this.f17292y.mo47433F();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: G */
    public Object mo47432G() {
        return this.f17292y.mo47432G();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: o */
    public int mo47407o() {
        return this.f17292y.mo47407o();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: p */
    public int mo47406p() {
        return this.f17292y.mo47406p();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: q */
    public int mo47405q() {
        return this.f17292y.mo47405q();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: r */
    public int mo47404r() {
        return this.f17292y.mo47404r();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: s */
    public long mo47403s() {
        return this.f17292y.mo47403s();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: t */
    public long mo47402t() {
        return this.f17292y.mo47402t();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: u */
    public long mo47401u() {
        return this.f17292y.mo47401u();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: v */
    public int mo47400v() {
        return this.f17292y.mo47400v();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: w */
    public boolean mo47399w() {
        return this.f17292y.mo47399w();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: x */
    public boolean mo47398x() {
        return this.f17292y.mo47398x();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: y */
    public boolean mo47397y() {
        return this.f17292y.mo47397y();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: z */
    public int mo47396z() {
        return this.f17292y.mo47396z();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: A */
    public int mo47438A() {
        return this.f17292y.mo47438A();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: B */
    public long mo47437B() {
        return this.f17292y.mo47437B();
    }

    /* renamed from: a */
    protected AbstractC6242i m51051a(AbstractC6884z[] zVarArr, AbstractC6690h hVar, AbstractC6301o oVar, AbstractC6817c cVar) {
        return new C6247k(zVarArr, hVar, oVar, cVar);
    }

    /* renamed from: S */
    private void m51067S() {
        TextureView textureView = this.f17283N;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f17270A) {
                Log.w(f17269x, "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f17283N.setSurfaceTextureListener(null);
            }
            this.f17283N = null;
        }
        SurfaceHolder surfaceHolder = this.f17282M;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f17270A);
            this.f17282M = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m51064a(Surface surface, boolean z) {
        AbstractC6884z[] zVarArr;
        ArrayList<C6881y> arrayList = new ArrayList();
        for (AbstractC6884z zVar : this.f17291w) {
            if (zVar.mo47358a() == 2) {
                arrayList.add(this.f17292y.mo50106a(zVar).m47378a(1).m47374a(surface).m47364i());
            }
        }
        Surface surface2 = this.f17279J;
        if (!(surface2 == null || surface2 == surface)) {
            try {
                for (C6881y yVar : arrayList) {
                    yVar.m47361l();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.f17280K) {
                this.f17279J.release();
            }
        }
        this.f17279J = surface;
        this.f17280K = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ae$a */
    /* loaded from: classes4.dex */
    public final class SurfaceHolder$CallbackC5957a implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, AbstractC5982e, AbstractC6271d, AbstractC6667j, AbstractC6863f {
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        private SurfaceHolder$CallbackC5957a() {
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6863f
        public void onVideoEnabled(C6032d dVar) {
            C5955ae.this.f17284O = dVar;
            Iterator it2 = C5955ae.this.f17274E.iterator();
            while (it2.hasNext()) {
                ((AbstractC6863f) it2.next()).onVideoEnabled(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6863f
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            Iterator it2 = C5955ae.this.f17274E.iterator();
            while (it2.hasNext()) {
                ((AbstractC6863f) it2.next()).onVideoDecoderInitialized(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6863f
        public void onVideoInputFormatChanged(Format format) {
            C5955ae.this.f17277H = format;
            Iterator it2 = C5955ae.this.f17274E.iterator();
            while (it2.hasNext()) {
                ((AbstractC6863f) it2.next()).onVideoInputFormatChanged(format);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6863f
        public void onDroppedFrames(int i, long j) {
            Iterator it2 = C5955ae.this.f17274E.iterator();
            while (it2.hasNext()) {
                ((AbstractC6863f) it2.next()).onDroppedFrames(i, j);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6863f
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            Iterator it2 = C5955ae.this.f17271B.iterator();
            while (it2.hasNext()) {
                ((AbstractC6862e) it2.next()).onVideoSizeChanged(i, i2, i3, f);
            }
            Iterator it3 = C5955ae.this.f17274E.iterator();
            while (it3.hasNext()) {
                ((AbstractC6863f) it3.next()).onVideoSizeChanged(i, i2, i3, f);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6863f
        public void onRenderedFirstFrame(Surface surface) {
            if (C5955ae.this.f17279J == surface) {
                Iterator it2 = C5955ae.this.f17271B.iterator();
                while (it2.hasNext()) {
                    ((AbstractC6862e) it2.next()).onRenderedFirstFrame();
                }
            }
            Iterator it3 = C5955ae.this.f17274E.iterator();
            while (it3.hasNext()) {
                ((AbstractC6863f) it3.next()).onRenderedFirstFrame(surface);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6863f
        public void onVideoDisabled(C6032d dVar) {
            Iterator it2 = C5955ae.this.f17274E.iterator();
            while (it2.hasNext()) {
                ((AbstractC6863f) it2.next()).onVideoDisabled(dVar);
            }
            C5955ae.this.f17277H = null;
            C5955ae.this.f17284O = null;
        }

        @Override // com.google.android.exoplayer2.audio.AbstractC5982e
        public void onAudioEnabled(C6032d dVar) {
            C5955ae.this.f17285P = dVar;
            Iterator it2 = C5955ae.this.f17275F.iterator();
            while (it2.hasNext()) {
                ((AbstractC5982e) it2.next()).onAudioEnabled(dVar);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AbstractC5982e
        public void onAudioSessionId(int i) {
            C5955ae.this.f17286Q = i;
            Iterator it2 = C5955ae.this.f17275F.iterator();
            while (it2.hasNext()) {
                ((AbstractC5982e) it2.next()).onAudioSessionId(i);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AbstractC5982e
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            Iterator it2 = C5955ae.this.f17275F.iterator();
            while (it2.hasNext()) {
                ((AbstractC5982e) it2.next()).onAudioDecoderInitialized(str, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AbstractC5982e
        public void onAudioInputFormatChanged(Format format) {
            C5955ae.this.f17278I = format;
            Iterator it2 = C5955ae.this.f17275F.iterator();
            while (it2.hasNext()) {
                ((AbstractC5982e) it2.next()).onAudioInputFormatChanged(format);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AbstractC5982e
        public void onAudioSinkUnderrun(int i, long j, long j2) {
            Iterator it2 = C5955ae.this.f17275F.iterator();
            while (it2.hasNext()) {
                ((AbstractC5982e) it2.next()).onAudioSinkUnderrun(i, j, j2);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AbstractC5982e
        public void onAudioDisabled(C6032d dVar) {
            Iterator it2 = C5955ae.this.f17275F.iterator();
            while (it2.hasNext()) {
                ((AbstractC5982e) it2.next()).onAudioDisabled(dVar);
            }
            C5955ae.this.f17278I = null;
            C5955ae.this.f17285P = null;
            C5955ae.this.f17286Q = 0;
        }

        @Override // com.google.android.exoplayer2.text.AbstractC6667j
        /* renamed from: a */
        public void mo48189a(List<C6610b> list) {
            C5955ae.this.f17290U = list;
            Iterator it2 = C5955ae.this.f17272C.iterator();
            while (it2.hasNext()) {
                ((AbstractC6667j) it2.next()).mo48189a(list);
            }
        }

        @Override // com.google.android.exoplayer2.metadata.AbstractC6271d
        public void onMetadata(Metadata metadata) {
            Iterator it2 = C5955ae.this.f17273D.iterator();
            while (it2.hasNext()) {
                ((AbstractC6271d) it2.next()).onMetadata(metadata);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            C5955ae.this.m51064a(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C5955ae.this.m51064a((Surface) null, false);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            C5955ae.this.m51064a(new Surface(surfaceTexture), true);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C5955ae.this.m51064a((Surface) null, true);
            return true;
        }
    }
}
