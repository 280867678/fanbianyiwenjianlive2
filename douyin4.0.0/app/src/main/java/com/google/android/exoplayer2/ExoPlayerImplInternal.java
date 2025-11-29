package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultMediaClock;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.TraceUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.k */
/* loaded from: classes.dex */
public final class ExoPlayerImplInternal implements Handler.Callback, DefaultMediaClock.AbstractC2565a, MediaPeriod.AbstractC2728a, MediaSource.AbstractC2730b, TrackSelector.AbstractC2801a, PlayerMessage.AbstractC2882a {

    /* renamed from: a */
    public static final int f17255a = 0;

    /* renamed from: b */
    public static final int f17256b = 1;

    /* renamed from: c */
    public static final int f17257c = 2;

    /* renamed from: d */
    private static final String f17258d = "ExoPlayerImplInternal";

    /* renamed from: e */
    private static final int f17259e = 0;

    /* renamed from: f */
    private static final int f17260f = 1;

    /* renamed from: g */
    private static final int f17261g = 2;

    /* renamed from: h */
    private static final int f17262h = 3;

    /* renamed from: i */
    private static final int f17263i = 4;

    /* renamed from: j */
    private static final int f17264j = 5;

    /* renamed from: k */
    private static final int f17265k = 6;

    /* renamed from: l */
    private static final int f17266l = 7;

    /* renamed from: m */
    private static final int f17267m = 8;

    /* renamed from: n */
    private static final int f17268n = 9;

    /* renamed from: o */
    private static final int f17269o = 10;

    /* renamed from: p */
    private static final int f17270p = 11;

    /* renamed from: q */
    private static final int f17271q = 12;

    /* renamed from: r */
    private static final int f17272r = 13;

    /* renamed from: s */
    private static final int f17273s = 14;

    /* renamed from: t */
    private static final int f17274t = 15;

    /* renamed from: u */
    private static final int f17275u = 10;

    /* renamed from: v */
    private static final int f17276v = 10;

    /* renamed from: w */
    private static final int f17277w = 1000;

    /* renamed from: A */
    private final TrackSelectorResult f17278A;

    /* renamed from: B */
    private final LoadControl f17279B;

    /* renamed from: C */
    private final HandlerWrapper f17280C;

    /* renamed from: D */
    private final HandlerThread f17281D;

    /* renamed from: E */
    private final Handler f17282E;

    /* renamed from: F */
    private final ExoPlayer f17283F;

    /* renamed from: G */
    private final Timeline.C2442b f17284G;

    /* renamed from: H */
    private final Timeline.C2441a f17285H;

    /* renamed from: I */
    private final long f17286I;

    /* renamed from: J */
    private final boolean f17287J;

    /* renamed from: K */
    private final DefaultMediaClock f17288K;

    /* renamed from: M */
    private final ArrayList<C2573b> f17290M;

    /* renamed from: N */
    private final Clock f17291N;

    /* renamed from: Q */
    private PlaybackInfo f17294Q;

    /* renamed from: R */
    private MediaSource f17295R;

    /* renamed from: S */
    private Renderer[] f17296S;

    /* renamed from: T */
    private boolean f17297T;

    /* renamed from: U */
    private boolean f17298U;

    /* renamed from: V */
    private boolean f17299V;

    /* renamed from: W */
    private int f17300W;

    /* renamed from: X */
    private boolean f17301X;

    /* renamed from: Y */
    private int f17302Y;

    /* renamed from: Z */
    private C2575d f17303Z;

    /* renamed from: aa */
    private long f17304aa;

    /* renamed from: ab */
    private int f17305ab;

    /* renamed from: x */
    private final Renderer[] f17306x;

    /* renamed from: y */
    private final RendererCapabilities[] f17307y;

    /* renamed from: z */
    private final TrackSelector f17308z;

    /* renamed from: O */
    private final MediaPeriodQueue f17292O = new MediaPeriodQueue();

    /* renamed from: P */
    private SeekParameters f17293P = SeekParameters.f15283e;

    /* renamed from: L */
    private final C2574c f17289L = new C2574c();

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector hVar, TrackSelectorResult iVar, LoadControl nVar, boolean z, int i, boolean z2, Handler handler, ExoPlayer hVar2, Clock cVar) {
        this.f17306x = rendererArr;
        this.f17308z = hVar;
        this.f17278A = iVar;
        this.f17279B = nVar;
        this.f17298U = z;
        this.f17300W = i;
        this.f17301X = z2;
        this.f17282E = handler;
        this.f17283F = hVar2;
        this.f17291N = cVar;
        this.f17286I = nVar.mo25027e();
        this.f17287J = nVar.mo25026f();
        this.f17294Q = new PlaybackInfo(Timeline.f15312a, C2423C.f15137b, TrackGroupArray.f17780a, iVar);
        this.f17307y = new RendererCapabilities[rendererArr.length];
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            rendererArr[i2].mo24856a(i2);
            this.f17307y[i2] = rendererArr[i2].mo24850b();
        }
        this.f17288K = new DefaultMediaClock(this, cVar);
        this.f17290M = new ArrayList<>();
        this.f17296S = new Renderer[0];
        this.f17284G = new Timeline.C2442b();
        this.f17285H = new Timeline.C2441a();
        hVar.m23480a((TrackSelector.AbstractC2801a) this);
        this.f17281D = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f17281D.start();
        this.f17280C = cVar.mo22720a(this.f17281D.getLooper(), this);
    }

    /* renamed from: a */
    public void m25264a(MediaSource sVar, boolean z, boolean z2) {
        this.f17280C.mo22715a(0, z ? 1 : 0, z2 ? 1 : 0, sVar).sendToTarget();
    }

    /* renamed from: a */
    public void m25261a(boolean z) {
        this.f17280C.mo22716a(1, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: a */
    public void m25282a(int i) {
        this.f17280C.mo22716a(12, i, 0).sendToTarget();
    }

    /* renamed from: b */
    public void m25247b(boolean z) {
        this.f17280C.mo22716a(13, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: a */
    public void m25275a(Timeline acVar, int i, long j) {
        this.f17280C.mo22713a(3, new C2575d(acVar, i, j)).sendToTarget();
    }

    /* renamed from: b */
    public void m25249b(PlaybackParameters uVar) {
        this.f17280C.mo22713a(4, uVar).sendToTarget();
    }

    /* renamed from: a */
    public void m25276a(SeekParameters aaVar) {
        this.f17280C.mo22713a(5, aaVar).sendToTarget();
    }

    /* renamed from: c */
    public void m25241c(boolean z) {
        this.f17280C.mo22716a(6, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.AbstractC2882a
    /* renamed from: a */
    public synchronized void mo22584a(PlayerMessage wVar) {
        if (this.f17297T) {
            Log.w(f17258d, "Ignoring messages sent after release.");
            wVar.m22595b(false);
            return;
        }
        this.f17280C.mo22713a(14, wVar).sendToTarget();
    }

    /* renamed from: a */
    public synchronized void m25284a() {
        if (!this.f17297T) {
            this.f17280C.mo22709b(7);
            boolean z = false;
            while (!this.f17297T) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: b */
    public Looper m25257b() {
        return this.f17281D.getLooper();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.AbstractC2730b
    /* renamed from: a */
    public void mo24130a(MediaSource sVar, Timeline acVar, Object obj) {
        this.f17280C.mo22713a(8, new C2572a(sVar, acVar, obj)).sendToTarget();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.AbstractC2728a
    /* renamed from: a */
    public void mo24009a(MediaPeriod rVar) {
        this.f17280C.mo22713a(9, rVar).sendToTarget();
    }

    /* renamed from: b */
    public void mo23927a(MediaPeriod rVar) {
        this.f17280C.mo22713a(10, rVar).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.AbstractC2801a
    /* renamed from: c */
    public void mo23476c() {
        this.f17280C.mo22709b(11);
    }

    @Override // com.google.android.exoplayer2.DefaultMediaClock.AbstractC2565a
    /* renamed from: a */
    public void mo25262a(PlaybackParameters uVar) {
        this.f17282E.obtainMessage(1, uVar).sendToTarget();
        m25283a(uVar.f19731b);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    m25250b((MediaSource) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    m25234e(message.arg1 != 0);
                    break;
                case 2:
                    m25229h();
                    break;
                case 3:
                    m25272a((C2575d) message.obj);
                    break;
                case 4:
                    m25243c((PlaybackParameters) message.obj);
                    break;
                case 5:
                    m25253b((SeekParameters) message.obj);
                    break;
                case 6:
                    m25260a(message.arg1 != 0, true);
                    break;
                case 7:
                    m25227i();
                    return true;
                case 8:
                    m25274a((C2572a) message.obj);
                    break;
                case 9:
                    m25244c((MediaPeriod) message.obj);
                    break;
                case 10:
                    m25239d((MediaPeriod) message.obj);
                    break;
                case 11:
                    m25224l();
                    break;
                case 12:
                    m25246c(message.arg1);
                    break;
                case 13:
                    m25232f(message.arg1 != 0);
                    break;
                case 14:
                    m25248b((PlayerMessage) message.obj);
                    break;
                case 15:
                    m25238d((PlayerMessage) message.obj);
                    break;
                default:
                    return false;
            }
            m25240d();
        } catch (ExoPlaybackException e) {
            Log.e(f17258d, "Playback error.", e);
            m25260a(false, false);
            this.f17282E.obtainMessage(2, e).sendToTarget();
            m25240d();
        } catch (IOException e2) {
            Log.e(f17258d, "Source error.", e2);
            m25260a(false, false);
            this.f17282E.obtainMessage(2, ExoPlaybackException.createForSource(e2)).sendToTarget();
            m25240d();
        } catch (RuntimeException e3) {
            Log.e(f17258d, "Internal runtime error.", e3);
            m25260a(false, false);
            this.f17282E.obtainMessage(2, ExoPlaybackException.m26382a(e3)).sendToTarget();
            m25240d();
        }
        return true;
    }

    /* renamed from: b */
    private void m25256b(int i) {
        if (this.f17294Q.f18971f != i) {
            this.f17294Q = this.f17294Q.m23911b(i);
        }
    }

    /* renamed from: d */
    private void m25237d(boolean z) {
        if (this.f17294Q.f18972g != z) {
            this.f17294Q = this.f17294Q.m23912a(z);
        }
    }

    /* renamed from: d */
    private void m25240d() {
        if (this.f17289L.m25213a(this.f17294Q)) {
            this.f17282E.obtainMessage(0, this.f17289L.f17319b, this.f17289L.f17320c ? this.f17289L.f17321d : -1, this.f17294Q).sendToTarget();
            this.f17289L.m25210b(this.f17294Q);
        }
    }

    /* renamed from: b */
    private void m25250b(MediaSource sVar, boolean z, boolean z2) {
        this.f17302Y++;
        m25259a(true, z, z2);
        this.f17279B.mo25034a();
        this.f17295R = sVar;
        m25256b(2);
        sVar.mo24135a(this.f17283F, true, this);
        this.f17280C.mo22709b(2);
    }

    /* renamed from: e */
    private void m25234e(boolean z) throws ExoPlaybackException {
        this.f17299V = false;
        this.f17298U = z;
        if (!z) {
            m25233f();
            m25231g();
        } else if (this.f17294Q.f18971f == 3) {
            m25236e();
            this.f17280C.mo22709b(2);
        } else if (this.f17294Q.f18971f == 2) {
            this.f17280C.mo22709b(2);
        }
    }

    /* renamed from: c */
    private void m25246c(int i) throws ExoPlaybackException {
        this.f17300W = i;
        if (!this.f17292O.m24887a(i)) {
            m25230g(true);
        }
    }

    /* renamed from: f */
    private void m25232f(boolean z) throws ExoPlaybackException {
        this.f17301X = z;
        if (!this.f17292O.m24870a(z)) {
            m25230g(true);
        }
    }

    /* renamed from: g */
    private void m25230g(boolean z) throws ExoPlaybackException {
        MediaSource.C2729a aVar = this.f17292O.m24863c().f17556h.f17699a;
        long a = m25265a(aVar, this.f17294Q.f18975j, true);
        if (a != this.f17294Q.f18975j) {
            PlaybackInfo tVar = this.f17294Q;
            this.f17294Q = tVar.m23914a(aVar, a, tVar.f18970e);
            if (z) {
                this.f17289L.m25212b(4);
            }
        }
    }

    /* renamed from: e */
    private void m25236e() throws ExoPlaybackException {
        this.f17299V = false;
        this.f17288K.m25361a();
        for (Renderer renderer : this.f17296S) {
            renderer.mo24843h_();
        }
    }

    /* renamed from: f */
    private void m25233f() throws ExoPlaybackException {
        this.f17288K.m25358b();
        for (Renderer renderer : this.f17296S) {
            m25277a(renderer);
        }
    }

    /* renamed from: g */
    private void m25231g() throws ExoPlaybackException {
        if (this.f17292O.m24860f()) {
            MediaPeriodHolder c = this.f17292O.m24863c();
            long c2 = c.f17549a.mo24004c();
            if (c2 != C2423C.f15137b) {
                m25279a(c2);
                if (c2 != this.f17294Q.f18975j) {
                    PlaybackInfo tVar = this.f17294Q;
                    this.f17294Q = tVar.m23914a(tVar.f18968c, c2, this.f17294Q.f18970e);
                    this.f17289L.m25212b(4);
                }
            } else {
                this.f17304aa = this.f17288K.m25356c();
                long b = c.m25015b(this.f17304aa);
                m25255b(this.f17294Q.f18975j, b);
                this.f17294Q.f18975j = b;
            }
            this.f17294Q.f18976k = this.f17296S.length == 0 ? c.f17556h.f17703e : c.m25019a(true);
        }
    }

    /* renamed from: h */
    private void m25229h() throws ExoPlaybackException, IOException {
        Renderer[] rendererArr;
        long b = this.f17291N.mo22719b();
        m25220p();
        if (!this.f17292O.m24860f()) {
            m25222n();
            m25278a(b, 10L);
            return;
        }
        MediaPeriodHolder c = this.f17292O.m24863c();
        TraceUtil.m22696a("doSomeWork");
        m25231g();
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        c.f17549a.mo24011a(this.f17294Q.f18975j - this.f17286I, this.f17287J);
        boolean z = true;
        boolean z2 = true;
        for (Renderer renderer : this.f17296S) {
            renderer.mo23758a(this.f17304aa, elapsedRealtime);
            z2 = z2 && renderer.mo23755o();
            boolean z3 = renderer.mo22633n() || renderer.mo23755o() || m25245c(renderer);
            if (!z3) {
                renderer.mo24841j();
            }
            z = z && z3;
        }
        if (!z) {
            m25222n();
        }
        long j = c.f17556h.f17703e;
        if (z2 && ((j == C2423C.f15137b || j <= this.f17294Q.f18975j) && c.f17556h.f17705g)) {
            m25256b(4);
            m25233f();
        } else if (this.f17294Q.f18971f == 2 && m25228h(z)) {
            m25256b(3);
            if (this.f17298U) {
                m25236e();
            }
        } else if (this.f17294Q.f18971f == 3 && (this.f17296S.length != 0 ? !z : !m25223m())) {
            this.f17299V = this.f17298U;
            m25256b(2);
            m25233f();
        }
        if (this.f17294Q.f18971f == 2) {
            for (Renderer renderer2 : this.f17296S) {
                renderer2.mo24841j();
            }
        }
        if ((this.f17298U && this.f17294Q.f18971f == 3) || this.f17294Q.f18971f == 2) {
            m25278a(b, 10L);
        } else if (this.f17296S.length == 0 || this.f17294Q.f18971f == 4) {
            this.f17280C.mo22708c(2);
        } else {
            m25278a(b, 1000L);
        }
        TraceUtil.m22697a();
    }

    /* renamed from: a */
    private void m25278a(long j, long j2) {
        this.f17280C.mo22708c(2);
        this.f17280C.mo22714a(2, j + j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m25272a(com.google.android.exoplayer2.ExoPlayerImplInternal.C2575d r21) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.m25272a(com.google.android.exoplayer2.k$d):void");
    }

    /* renamed from: a */
    private long m25267a(MediaSource.C2729a aVar, long j) throws ExoPlaybackException {
        return m25265a(aVar, j, this.f17292O.m24863c() != this.f17292O.m24862d());
    }

    /* renamed from: a */
    private long m25265a(MediaSource.C2729a aVar, long j, boolean z) throws ExoPlaybackException {
        m25233f();
        this.f17299V = false;
        m25256b(2);
        MediaPeriodHolder c = this.f17292O.m24863c();
        MediaPeriodHolder oVar = c;
        while (true) {
            if (oVar == null) {
                break;
            } else if (m25266a(aVar, j, oVar)) {
                this.f17292O.m24880a(oVar);
                break;
            } else {
                oVar = this.f17292O.m24858h();
            }
        }
        if (c != oVar || z) {
            for (Renderer renderer : this.f17296S) {
                m25254b(renderer);
            }
            this.f17296S = new Renderer[0];
            c = null;
        }
        if (oVar != null) {
            m25269a(c);
            if (oVar.f17555g) {
                long b = oVar.f17549a.mo24006b(j);
                oVar.f17549a.mo24011a(b - this.f17286I, this.f17287J);
                j = b;
            }
            m25279a(j);
            m25218r();
        } else {
            this.f17292O.m24864b(true);
            m25279a(j);
        }
        this.f17280C.mo22709b(2);
        return j;
    }

    /* renamed from: a */
    private boolean m25266a(MediaSource.C2729a aVar, long j, MediaPeriodHolder oVar) {
        if (!aVar.equals(oVar.f17556h.f17699a) || !oVar.f17554f) {
            return false;
        }
        this.f17294Q.f18966a.m26249a(oVar.f17556h.f17699a.f18689a, this.f17285H);
        int b = this.f17285H.m26233b(j);
        return b == -1 || this.f17285H.m26241a(b) == oVar.f17556h.f17701c;
    }

    /* renamed from: a */
    private void m25279a(long j) throws ExoPlaybackException {
        if (this.f17292O.m24860f()) {
            j = this.f17292O.m24863c().m25023a(j);
        }
        this.f17304aa = j;
        this.f17288K.m25360a(this.f17304aa);
        for (Renderer renderer : this.f17296S) {
            renderer.mo24855a(this.f17304aa);
        }
    }

    /* renamed from: c */
    private void m25243c(PlaybackParameters uVar) {
        this.f17288K.mo22726a(uVar);
    }

    /* renamed from: b */
    private void m25253b(SeekParameters aaVar) {
        this.f17293P = aaVar;
    }

    /* renamed from: a */
    private void m25260a(boolean z, boolean z2) {
        m25259a(true, z, z);
        this.f17289L.m25215a(this.f17302Y + (z2 ? 1 : 0));
        this.f17302Y = 0;
        this.f17279B.mo25030b();
        m25256b(1);
    }

    /* renamed from: i */
    private void m25227i() {
        m25259a(true, true, true);
        this.f17279B.mo25029c();
        m25256b(1);
        this.f17281D.quit();
        synchronized (this) {
            this.f17297T = true;
            notifyAll();
        }
    }

    /* renamed from: j */
    private int m25226j() {
        Timeline acVar = this.f17294Q.f18966a;
        if (acVar.m26250a()) {
            return 0;
        }
        return acVar.m26247a(acVar.mo24150b(this.f17301X), this.f17284G).f15324f;
    }

    /* renamed from: a */
    private void m25259a(boolean z, boolean z2, boolean z3) {
        MediaSource.C2729a aVar;
        MediaSource sVar;
        this.f17280C.mo22708c(2);
        this.f17299V = false;
        this.f17288K.m25358b();
        this.f17304aa = 0L;
        for (Renderer renderer : this.f17296S) {
            try {
                m25254b(renderer);
            } catch (ExoPlaybackException | RuntimeException e) {
                Log.e(f17258d, "Stop failed.", e);
            }
        }
        this.f17296S = new Renderer[0];
        this.f17292O.m24864b(!z2);
        m25237d(false);
        if (z2) {
            this.f17303Z = null;
        }
        if (z3) {
            this.f17292O.m24881a(Timeline.f15312a);
            Iterator<C2573b> it = this.f17290M.iterator();
            while (it.hasNext()) {
                it.next().f17314a.m22595b(false);
            }
            this.f17290M.clear();
            this.f17305ab = 0;
        }
        Timeline acVar = z3 ? Timeline.f15312a : this.f17294Q.f18966a;
        Object obj = z3 ? null : this.f17294Q.f18967b;
        if (z2) {
            aVar = new MediaSource.C2729a(m25226j());
        } else {
            aVar = this.f17294Q.f18968c;
        }
        long j = C2423C.f15137b;
        long j2 = z2 ? -9223372036854775807L : this.f17294Q.f18975j;
        if (!z2) {
            j = this.f17294Q.f18970e;
        }
        this.f17294Q = new PlaybackInfo(acVar, obj, aVar, j2, j, this.f17294Q.f18971f, false, z3 ? TrackGroupArray.f17780a : this.f17294Q.f18973h, z3 ? this.f17278A : this.f17294Q.f18974i);
        if (z && (sVar = this.f17295R) != null) {
            sVar.mo24134a(this);
            this.f17295R = null;
        }
    }

    /* renamed from: b */
    private void m25248b(PlayerMessage wVar) throws ExoPlaybackException {
        if (wVar.m22591f() == C2423C.f15137b) {
            m25242c(wVar);
        } else if (this.f17295R == null || this.f17302Y > 0) {
            this.f17290M.add(new C2573b(wVar));
        } else {
            C2573b bVar = new C2573b(wVar);
            if (m25273a(bVar)) {
                this.f17290M.add(bVar);
                Collections.sort(this.f17290M);
                return;
            }
            wVar.m22595b(false);
        }
    }

    /* renamed from: c */
    private void m25242c(PlayerMessage wVar) throws ExoPlaybackException {
        if (wVar.m22592e().getLooper() == this.f17280C.mo22718a()) {
            m25235e(wVar);
            if (this.f17294Q.f18971f == 3 || this.f17294Q.f18971f == 2) {
                this.f17280C.mo22709b(2);
                return;
            }
            return;
        }
        this.f17280C.mo22713a(15, wVar).sendToTarget();
    }

    /* renamed from: d */
    private void m25238d(final PlayerMessage wVar) {
        wVar.m22592e().post(new Runnable() { // from class: com.google.android.exoplayer2.k.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ExoPlayerImplInternal.this.m25235e(wVar);
                } catch (ExoPlaybackException e) {
                    Log.e(ExoPlayerImplInternal.f17258d, "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m25235e(PlayerMessage wVar) throws ExoPlaybackException {
        if (!wVar.m22586k()) {
            try {
                wVar.m22596b().mo22583a(wVar.m22594c(), wVar.m22593d());
            } finally {
                wVar.m22595b(true);
            }
        }
    }

    /* renamed from: k */
    private void m25225k() {
        for (int size = this.f17290M.size() - 1; size >= 0; size--) {
            if (!m25273a(this.f17290M.get(size))) {
                this.f17290M.get(size).f17314a.m22595b(false);
                this.f17290M.remove(size);
            }
        }
        Collections.sort(this.f17290M);
    }

    /* renamed from: a */
    private boolean m25273a(C2573b bVar) {
        if (bVar.f17317d == null) {
            Pair<Integer, Long> a = m25271a(new C2575d(bVar.f17314a.m22603a(), bVar.f17314a.m22590g(), C2423C.m26389b(bVar.f17314a.m22591f())), false);
            if (a == null) {
                return false;
            }
            bVar.m25217a(((Integer) a.first).intValue(), ((Long) a.second).longValue(), this.f17294Q.f18966a.mo24154a(((Integer) a.first).intValue(), this.f17285H, true).f15314b);
        } else {
            int a2 = this.f17294Q.f18966a.mo24152a(bVar.f17317d);
            if (a2 == -1) {
                return false;
            }
            bVar.f17315b = a2;
        }
        return true;
    }

    /* renamed from: b */
    private void m25255b(long j, long j2) throws ExoPlaybackException {
        if (!this.f17290M.isEmpty() && !this.f17294Q.f18968c.m24132a()) {
            if (this.f17294Q.f18969d == j) {
                j--;
            }
            int i = this.f17294Q.f18968c.f18689a;
            int i2 = this.f17305ab;
            C2573b bVar = i2 > 0 ? this.f17290M.get(i2 - 1) : null;
            while (bVar != null && (bVar.f17315b > i || (bVar.f17315b == i && bVar.f17316c > j))) {
                this.f17305ab--;
                int i3 = this.f17305ab;
                bVar = i3 > 0 ? this.f17290M.get(i3 - 1) : null;
            }
            C2573b bVar2 = this.f17305ab < this.f17290M.size() ? this.f17290M.get(this.f17305ab) : null;
            while (bVar2 != null && bVar2.f17317d != null && (bVar2.f17315b < i || (bVar2.f17315b == i && bVar2.f17316c <= j))) {
                this.f17305ab++;
                bVar2 = this.f17305ab < this.f17290M.size() ? this.f17290M.get(this.f17305ab) : null;
            }
            while (bVar2 != null && bVar2.f17317d != null && bVar2.f17315b == i && bVar2.f17316c > j && bVar2.f17316c <= j2) {
                m25242c(bVar2.f17314a);
                if (bVar2.f17314a.m22589h() || bVar2.f17314a.m22586k()) {
                    this.f17290M.remove(this.f17305ab);
                } else {
                    this.f17305ab++;
                }
                bVar2 = this.f17305ab < this.f17290M.size() ? this.f17290M.get(this.f17305ab) : null;
            }
        }
    }

    /* renamed from: a */
    private void m25277a(Renderer renderer) throws ExoPlaybackException {
        if (renderer.mo24845g_() == 2) {
            renderer.mo24840k();
        }
    }

    /* renamed from: b */
    private void m25254b(Renderer renderer) throws ExoPlaybackException {
        this.f17288K.m25357b(renderer);
        m25277a(renderer);
        renderer.mo24839l();
    }

    /* renamed from: l */
    private void m25224l() throws ExoPlaybackException {
        if (this.f17292O.m24860f()) {
            float f = this.f17288K.mo22723e().f19731b;
            MediaPeriodHolder d = this.f17292O.m24862d();
            boolean z = true;
            for (MediaPeriodHolder c = this.f17292O.m24863c(); c != null && c.f17554f; c = c.f17557i) {
                if (c.m25016b(f)) {
                    if (z) {
                        MediaPeriodHolder c2 = this.f17292O.m24863c();
                        boolean a = this.f17292O.m24880a(c2);
                        boolean[] zArr = new boolean[this.f17306x.length];
                        long a2 = c2.m25021a(this.f17294Q.f18975j, a, zArr);
                        m25268a(c2.f17558j, c2.f17559k);
                        if (!(this.f17294Q.f18971f == 4 || a2 == this.f17294Q.f18975j)) {
                            PlaybackInfo tVar = this.f17294Q;
                            this.f17294Q = tVar.m23914a(tVar.f18968c, a2, this.f17294Q.f18970e);
                            this.f17289L.m25212b(4);
                            m25279a(a2);
                        }
                        boolean[] zArr2 = new boolean[this.f17306x.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            Renderer[] rendererArr = this.f17306x;
                            if (i >= rendererArr.length) {
                                break;
                            }
                            Renderer renderer = rendererArr[i];
                            zArr2[i] = renderer.mo24845g_() != 0;
                            SampleStream xVar = c2.f17551c[i];
                            if (xVar != null) {
                                i2++;
                            }
                            if (zArr2[i]) {
                                if (xVar != renderer.mo24847f()) {
                                    m25254b(renderer);
                                } else if (zArr[i]) {
                                    renderer.mo24855a(this.f17304aa);
                                }
                            }
                            i++;
                        }
                        this.f17294Q = this.f17294Q.m23915a(c2.f17558j, c2.f17559k);
                        m25258a(zArr2, i2);
                    } else {
                        this.f17292O.m24880a(c);
                        if (c.f17554f) {
                            c.m25022a(Math.max(c.f17556h.f17700b, c.m25015b(this.f17304aa)), false);
                            m25268a(c.f17558j, c.f17559k);
                        }
                    }
                    if (this.f17294Q.f18971f != 4) {
                        m25218r();
                        m25231g();
                        this.f17280C.mo22709b(2);
                        return;
                    }
                    return;
                }
                if (c == d) {
                    z = false;
                }
            }
        }
    }

    /* renamed from: a */
    private void m25268a(TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        this.f17279B.mo25031a(this.f17306x, trackGroupArray, iVar.f19728c);
    }

    /* renamed from: a */
    private void m25283a(float f) {
        TrackSelection[] a;
        for (MediaPeriodHolder e = this.f17292O.m24861e(); e != null; e = e.f17557i) {
            if (e.f17559k != null) {
                for (TrackSelection fVar : e.f17559k.f19728c.m23482a()) {
                    if (fVar != null) {
                        fVar.mo23499a(f);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private boolean m25228h(boolean z) {
        if (this.f17296S.length == 0) {
            return m25223m();
        }
        if (!z) {
            return false;
        }
        if (!this.f17294Q.f18972g) {
            return true;
        }
        MediaPeriodHolder b = this.f17292O.m24868b();
        long a = b.m25019a(!b.f17556h.f17705g);
        return a == Long.MIN_VALUE || this.f17279B.mo25032a(a - b.m25015b(this.f17304aa), this.f17288K.mo22723e().f19731b, this.f17299V);
    }

    /* renamed from: m */
    private boolean m25223m() {
        MediaPeriodHolder c = this.f17292O.m24863c();
        long j = c.f17556h.f17703e;
        return j == C2423C.f15137b || this.f17294Q.f18975j < j || (c.f17557i != null && (c.f17557i.f17554f || c.f17557i.f17556h.f17699a.m24132a()));
    }

    /* renamed from: n */
    private void m25222n() throws IOException {
        MediaPeriodHolder b = this.f17292O.m24868b();
        MediaPeriodHolder d = this.f17292O.m24862d();
        if (!(b == null || b.f17554f)) {
            if (d == null || d.f17557i == b) {
                for (Renderer renderer : this.f17296S) {
                    if (!renderer.mo24846g()) {
                        return;
                    }
                }
                b.f17549a.mo24003i_();
            }
        }
    }

    /* renamed from: a */
    private void m25274a(C2572a aVar) throws ExoPlaybackException {
        if (aVar.f17311a == this.f17295R) {
            Timeline acVar = this.f17294Q.f18966a;
            Timeline acVar2 = aVar.f17312b;
            Object obj = aVar.f17313c;
            this.f17292O.m24881a(acVar2);
            this.f17294Q = this.f17294Q.m23916a(acVar2, obj);
            m25225k();
            int i = this.f17302Y;
            long j = 0;
            if (i > 0) {
                this.f17289L.m25215a(i);
                this.f17302Y = 0;
                C2575d dVar = this.f17303Z;
                if (dVar != null) {
                    Pair<Integer, Long> a = m25271a(dVar, true);
                    this.f17303Z = null;
                    if (a == null) {
                        m25221o();
                        return;
                    }
                    int intValue = ((Integer) a.first).intValue();
                    long longValue = ((Long) a.second).longValue();
                    MediaSource.C2729a a2 = this.f17292O.m24885a(intValue, longValue);
                    this.f17294Q = this.f17294Q.m23914a(a2, a2.m24132a() ? 0L : longValue, longValue);
                } else if (this.f17294Q.f18969d != C2423C.f15137b) {
                } else {
                    if (acVar2.m26250a()) {
                        m25221o();
                        return;
                    }
                    Pair<Integer, Long> b = m25252b(acVar2, acVar2.mo24150b(this.f17301X), C2423C.f15137b);
                    int intValue2 = ((Integer) b.first).intValue();
                    long longValue2 = ((Long) b.second).longValue();
                    MediaSource.C2729a a3 = this.f17292O.m24885a(intValue2, longValue2);
                    this.f17294Q = this.f17294Q.m23914a(a3, a3.m24132a() ? 0L : longValue2, longValue2);
                }
            } else {
                int i2 = this.f17294Q.f18968c.f18689a;
                long j2 = this.f17294Q.f18970e;
                if (!acVar.m26250a()) {
                    MediaPeriodHolder e = this.f17292O.m24861e();
                    int a4 = acVar2.mo24152a(e == null ? acVar.mo24154a(i2, this.f17285H, true).f15314b : e.f17550b);
                    if (a4 == -1) {
                        int a5 = m25281a(i2, acVar, acVar2);
                        if (a5 == -1) {
                            m25221o();
                            return;
                        }
                        Pair<Integer, Long> b2 = m25252b(acVar2, acVar2.m26249a(a5, this.f17285H).f15315c, C2423C.f15137b);
                        int intValue3 = ((Integer) b2.first).intValue();
                        long longValue3 = ((Long) b2.second).longValue();
                        MediaSource.C2729a a6 = this.f17292O.m24885a(intValue3, longValue3);
                        acVar2.mo24154a(intValue3, this.f17285H, true);
                        if (e != null) {
                            Object obj2 = this.f17285H.f15314b;
                            e.f17556h = e.f17556h.m24890a(-1);
                            while (e.f17557i != null) {
                                e = e.f17557i;
                                if (e.f17550b.equals(obj2)) {
                                    e.f17556h = this.f17292O.m24877a(e.f17556h, intValue3);
                                } else {
                                    e.f17556h = e.f17556h.m24890a(-1);
                                }
                            }
                        }
                        if (!a6.m24132a()) {
                            j = longValue3;
                        }
                        this.f17294Q = this.f17294Q.m23914a(a6, m25267a(a6, j), longValue3);
                        return;
                    }
                    if (a4 != i2) {
                        this.f17294Q = this.f17294Q.m23917a(a4);
                    }
                    MediaSource.C2729a aVar2 = this.f17294Q.f18968c;
                    if (aVar2.m24132a()) {
                        MediaSource.C2729a a7 = this.f17292O.m24885a(a4, j2);
                        if (!a7.equals(aVar2)) {
                            if (!a7.m24132a()) {
                                j = j2;
                            }
                            this.f17294Q = this.f17294Q.m23914a(a7, m25267a(a7, j), j2);
                            return;
                        }
                    }
                    if (!this.f17292O.m24874a(aVar2, this.f17304aa)) {
                        m25230g(false);
                    }
                } else if (!acVar2.m26250a()) {
                    MediaSource.C2729a a8 = this.f17292O.m24885a(i2, j2);
                    PlaybackInfo tVar = this.f17294Q;
                    if (!a8.m24132a()) {
                        j = j2;
                    }
                    this.f17294Q = tVar.m23914a(a8, j, j2);
                }
            }
        }
    }

    /* renamed from: o */
    private void m25221o() {
        m25256b(4);
        m25259a(false, true, false);
    }

    /* renamed from: a */
    private int m25281a(int i, Timeline acVar, Timeline acVar2) {
        int c = acVar.mo24141c();
        int i2 = i;
        int i3 = -1;
        for (int i4 = 0; i4 < c && i3 == -1; i4++) {
            i2 = acVar.m26248a(i2, this.f17285H, this.f17284G, this.f17300W, this.f17301X);
            if (i2 == -1) {
                break;
            }
            i3 = acVar2.mo24152a(acVar.mo24154a(i2, this.f17285H, true).f15314b);
        }
        return i3;
    }

    /* renamed from: a */
    private Pair<Integer, Long> m25271a(C2575d dVar, boolean z) {
        int a;
        Timeline acVar = this.f17294Q.f18966a;
        Timeline acVar2 = dVar.f17322a;
        if (acVar.m26250a()) {
            return null;
        }
        if (acVar2.m26250a()) {
            acVar2 = acVar;
        }
        try {
            Pair<Integer, Long> a2 = acVar2.m26245a(this.f17284G, this.f17285H, dVar.f17323b, dVar.f17324c);
            if (acVar == acVar2) {
                return a2;
            }
            int a3 = acVar.mo24152a(acVar2.mo24154a(((Integer) a2.first).intValue(), this.f17285H, true).f15314b);
            if (a3 != -1) {
                return Pair.create(Integer.valueOf(a3), a2.second);
            }
            if (!z || (a = m25281a(((Integer) a2.first).intValue(), acVar2, acVar)) == -1) {
                return null;
            }
            return m25252b(acVar, acVar.m26249a(a, this.f17285H).f15315c, C2423C.f15137b);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalSeekPositionException(acVar, dVar.f17323b, dVar.f17324c);
        }
    }

    /* renamed from: b */
    private Pair<Integer, Long> m25252b(Timeline acVar, int i, long j) {
        return acVar.m26245a(this.f17284G, this.f17285H, i, j);
    }

    /* renamed from: p */
    private void m25220p() throws ExoPlaybackException, IOException {
        MediaSource sVar = this.f17295R;
        if (sVar != null) {
            if (this.f17302Y > 0) {
                sVar.mo24083b();
                return;
            }
            m25219q();
            MediaPeriodHolder b = this.f17292O.m24868b();
            int i = 0;
            if (b == null || b.m25017b()) {
                m25237d(false);
            } else if (!this.f17294Q.f18972g) {
                m25218r();
            }
            if (this.f17292O.m24860f()) {
                MediaPeriodHolder c = this.f17292O.m24863c();
                MediaPeriodHolder d = this.f17292O.m24862d();
                boolean z = false;
                while (this.f17298U && c != d && this.f17304aa >= c.f17557i.f17553e) {
                    if (z) {
                        m25240d();
                    }
                    int i2 = c.f17556h.f17704f ? 0 : 3;
                    MediaPeriodHolder h = this.f17292O.m24858h();
                    m25269a(c);
                    this.f17294Q = this.f17294Q.m23914a(h.f17556h.f17699a, h.f17556h.f17700b, h.f17556h.f17702d);
                    this.f17289L.m25212b(i2);
                    m25231g();
                    c = h;
                    z = true;
                }
                if (d.f17556h.f17705g) {
                    while (true) {
                        Renderer[] rendererArr = this.f17306x;
                        if (i < rendererArr.length) {
                            Renderer renderer = rendererArr[i];
                            SampleStream xVar = d.f17551c[i];
                            if (xVar != null && renderer.mo24847f() == xVar && renderer.mo24846g()) {
                                renderer.mo24844h();
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                } else if (d.f17557i != null && d.f17557i.f17554f) {
                    int i3 = 0;
                    while (true) {
                        Renderer[] rendererArr2 = this.f17306x;
                        if (i3 < rendererArr2.length) {
                            Renderer renderer2 = rendererArr2[i3];
                            SampleStream xVar2 = d.f17551c[i3];
                            if (renderer2.mo24847f() != xVar2) {
                                return;
                            }
                            if (xVar2 == null || renderer2.mo24846g()) {
                                i3++;
                            } else {
                                return;
                            }
                        } else {
                            TrackSelectorResult iVar = d.f17559k;
                            MediaPeriodHolder g = this.f17292O.m24859g();
                            TrackSelectorResult iVar2 = g.f17559k;
                            boolean z2 = g.f17549a.mo24004c() != C2423C.f15137b;
                            int i4 = 0;
                            while (true) {
                                Renderer[] rendererArr3 = this.f17306x;
                                if (i4 < rendererArr3.length) {
                                    Renderer renderer3 = rendererArr3[i4];
                                    if (iVar.m23475a(i4)) {
                                        if (z2) {
                                            renderer3.mo24844h();
                                        } else if (!renderer3.mo24842i()) {
                                            TrackSelection a = iVar2.f19728c.m23481a(i4);
                                            boolean a2 = iVar2.m23475a(i4);
                                            boolean z3 = this.f17307y[i4].mo22582a() == 5;
                                            RendererConfiguration yVar = iVar.f19727b[i4];
                                            RendererConfiguration yVar2 = iVar2.f19727b[i4];
                                            if (!a2 || !yVar2.equals(yVar) || z3) {
                                                renderer3.mo24844h();
                                            } else {
                                                renderer3.mo24851a(m25263a(a), g.f17551c[i4], g.m25025a());
                                            }
                                        }
                                    }
                                    i4++;
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: q */
    private void m25219q() throws IOException {
        this.f17292O.m24883a(this.f17304aa);
        if (this.f17292O.m24888a()) {
            MediaPeriodInfo a = this.f17292O.m24882a(this.f17304aa, this.f17294Q);
            if (a == null) {
                this.f17295R.mo24083b();
                return;
            }
            this.f17292O.m24869a(this.f17307y, this.f17308z, this.f17279B.mo25028d(), this.f17295R, this.f17294Q.f18966a.mo24154a(a.f17699a.f18689a, this.f17285H, true).f15314b, a).mo24010a(this, a.f17700b);
            m25237d(true);
        }
    }

    /* renamed from: c */
    private void m25244c(MediaPeriod rVar) throws ExoPlaybackException {
        if (this.f17292O.m24875a(rVar)) {
            MediaPeriodHolder b = this.f17292O.m24868b();
            b.m25024a(this.f17288K.mo22723e().f19731b);
            m25268a(b.f17558j, b.f17559k);
            if (!this.f17292O.m24860f()) {
                m25279a(this.f17292O.m24858h().f17556h.f17700b);
                m25269a((MediaPeriodHolder) null);
            }
            m25218r();
        }
    }

    /* renamed from: d */
    private void m25239d(MediaPeriod rVar) {
        if (this.f17292O.m24875a(rVar)) {
            this.f17292O.m24883a(this.f17304aa);
            m25218r();
        }
    }

    /* renamed from: r */
    private void m25218r() {
        MediaPeriodHolder b = this.f17292O.m24868b();
        long d = b.m25009d();
        if (d == Long.MIN_VALUE) {
            m25237d(false);
            return;
        }
        boolean a = this.f17279B.mo25033a(d - b.m25015b(this.f17304aa), this.f17288K.mo22723e().f19731b);
        m25237d(a);
        if (a) {
            b.m25008d(this.f17304aa);
        }
    }

    /* renamed from: a */
    private void m25269a(@Nullable MediaPeriodHolder oVar) throws ExoPlaybackException {
        MediaPeriodHolder c = this.f17292O.m24863c();
        if (c != null && oVar != c) {
            boolean[] zArr = new boolean[this.f17306x.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                Renderer[] rendererArr = this.f17306x;
                if (i < rendererArr.length) {
                    Renderer renderer = rendererArr[i];
                    zArr[i] = renderer.mo24845g_() != 0;
                    if (c.f17559k.m23475a(i)) {
                        i2++;
                    }
                    if (zArr[i] && (!c.f17559k.m23475a(i) || (renderer.mo24842i() && renderer.mo24847f() == oVar.f17551c[i]))) {
                        m25254b(renderer);
                    }
                    i++;
                } else {
                    this.f17294Q = this.f17294Q.m23915a(c.f17558j, c.f17559k);
                    m25258a(zArr, i2);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private void m25258a(boolean[] zArr, int i) throws ExoPlaybackException {
        this.f17296S = new Renderer[i];
        MediaPeriodHolder c = this.f17292O.m24863c();
        int i2 = 0;
        for (int i3 = 0; i3 < this.f17306x.length; i3++) {
            if (c.f17559k.m23475a(i3)) {
                i2++;
                m25280a(i3, zArr[i3], i2);
            }
        }
    }

    /* renamed from: a */
    private void m25280a(int i, boolean z, int i2) throws ExoPlaybackException {
        MediaPeriodHolder c = this.f17292O.m24863c();
        Renderer renderer = this.f17306x[i];
        this.f17296S[i2] = renderer;
        if (renderer.mo24845g_() == 0) {
            RendererConfiguration yVar = c.f17559k.f19727b[i];
            Format[] a = m25263a(c.f17559k.f19728c.m23481a(i));
            boolean z2 = this.f17298U && this.f17294Q.f18971f == 3;
            renderer.mo24853a(yVar, a, c.f17551c[i], this.f17304aa, !z && z2, c.m25025a());
            this.f17288K.m25359a(renderer);
            if (z2) {
                renderer.mo24843h_();
            }
        }
    }

    /* renamed from: c */
    private boolean m25245c(Renderer renderer) {
        MediaPeriodHolder d = this.f17292O.m24862d();
        return d.f17557i != null && d.f17557i.f17554f && renderer.mo24846g();
    }

    @NonNull
    /* renamed from: a */
    private static Format[] m25263a(TrackSelection fVar) {
        int g = fVar != null ? fVar.mo23486g() : 0;
        Format[] formatArr = new Format[g];
        for (int i = 0; i < g; i++) {
            formatArr[i] = fVar.mo23498a(i);
        }
        return formatArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: com.google.android.exoplayer2.k$d */
    /* loaded from: classes.dex */
    public static final class C2575d {

        /* renamed from: a */
        public final Timeline f17322a;

        /* renamed from: b */
        public final int f17323b;

        /* renamed from: c */
        public final long f17324c;

        public C2575d(Timeline acVar, int i, long j) {
            this.f17322a = acVar;
            this.f17323b = i;
            this.f17324c = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: com.google.android.exoplayer2.k$b */
    /* loaded from: classes.dex */
    public static final class C2573b implements Comparable<C2573b> {

        /* renamed from: a */
        public final PlayerMessage f17314a;

        /* renamed from: b */
        public int f17315b;

        /* renamed from: c */
        public long f17316c;
        @Nullable

        /* renamed from: d */
        public Object f17317d;

        public C2573b(PlayerMessage wVar) {
            this.f17314a = wVar;
        }

        /* renamed from: a */
        public void m25217a(int i, long j, Object obj) {
            this.f17315b = i;
            this.f17316c = j;
            this.f17317d = obj;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2573b bVar) {
            if ((this.f17317d == null) != (bVar.f17317d == null)) {
                return this.f17317d != null ? -1 : 1;
            }
            if (this.f17317d == null) {
                return 0;
            }
            int i = this.f17315b - bVar.f17315b;
            return i != 0 ? i : C2855ab.m22932b(this.f17316c, bVar.f17316c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: com.google.android.exoplayer2.k$a */
    /* loaded from: classes.dex */
    public static final class C2572a {

        /* renamed from: a */
        public final MediaSource f17311a;

        /* renamed from: b */
        public final Timeline f17312b;

        /* renamed from: c */
        public final Object f17313c;

        public C2572a(MediaSource sVar, Timeline acVar, Object obj) {
            this.f17311a = sVar;
            this.f17312b = acVar;
            this.f17313c = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: com.google.android.exoplayer2.k$c */
    /* loaded from: classes.dex */
    public static final class C2574c {

        /* renamed from: a */
        private PlaybackInfo f17318a;

        /* renamed from: b */
        private int f17319b;

        /* renamed from: c */
        private boolean f17320c;

        /* renamed from: d */
        private int f17321d;

        private C2574c() {
        }

        /* renamed from: a */
        public boolean m25213a(PlaybackInfo tVar) {
            return tVar != this.f17318a || this.f17319b > 0 || this.f17320c;
        }

        /* renamed from: b */
        public void m25210b(PlaybackInfo tVar) {
            this.f17318a = tVar;
            this.f17319b = 0;
            this.f17320c = false;
        }

        /* renamed from: a */
        public void m25215a(int i) {
            this.f17319b += i;
        }

        /* renamed from: b */
        public void m25212b(int i) {
            boolean z = true;
            if (!this.f17320c || this.f17321d == 4) {
                this.f17320c = true;
                this.f17321d = i;
                return;
            }
            if (i != 4) {
                z = false;
            }
            Assertions.m22987a(z);
        }
    }
}
