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
import com.google.android.exoplayer2.util.C2493ab;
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
public final class ExoPlayerImplInternal implements Handler.Callback, DefaultMediaClock.AbstractC2203a, MediaPeriod.AbstractC2366a, MediaSource.AbstractC2368b, TrackSelector.AbstractC2439a, PlayerMessage.AbstractC2519a {

    /* renamed from: a */
    public static final int f15229a = 0;

    /* renamed from: b */
    public static final int f15230b = 1;

    /* renamed from: c */
    public static final int f15231c = 2;

    /* renamed from: d */
    private static final String f15232d = "ExoPlayerImplInternal";

    /* renamed from: e */
    private static final int f15233e = 0;

    /* renamed from: f */
    private static final int f15234f = 1;

    /* renamed from: g */
    private static final int f15235g = 2;

    /* renamed from: h */
    private static final int f15236h = 3;

    /* renamed from: i */
    private static final int f15237i = 4;

    /* renamed from: j */
    private static final int f15238j = 5;

    /* renamed from: k */
    private static final int f15239k = 6;

    /* renamed from: l */
    private static final int f15240l = 7;

    /* renamed from: m */
    private static final int f15241m = 8;

    /* renamed from: n */
    private static final int f15242n = 9;

    /* renamed from: o */
    private static final int f15243o = 10;

    /* renamed from: p */
    private static final int f15244p = 11;

    /* renamed from: q */
    private static final int f15245q = 12;

    /* renamed from: r */
    private static final int f15246r = 13;

    /* renamed from: s */
    private static final int f15247s = 14;

    /* renamed from: t */
    private static final int f15248t = 15;

    /* renamed from: u */
    private static final int f15249u = 10;

    /* renamed from: v */
    private static final int f15250v = 10;

    /* renamed from: w */
    private static final int f15251w = 1000;

    /* renamed from: A */
    private final TrackSelectorResult f15252A;

    /* renamed from: B */
    private final LoadControl f15253B;

    /* renamed from: C */
    private final HandlerWrapper f15254C;

    /* renamed from: D */
    private final HandlerThread f15255D;

    /* renamed from: E */
    private final Handler f15256E;

    /* renamed from: F */
    private final ExoPlayer f15257F;

    /* renamed from: G */
    private final Timeline.C2080b f15258G;

    /* renamed from: H */
    private final Timeline.C2079a f15259H;

    /* renamed from: I */
    private final long f15260I;

    /* renamed from: J */
    private final boolean f15261J;

    /* renamed from: K */
    private final DefaultMediaClock f15262K;

    /* renamed from: M */
    private final ArrayList<C2211b> f15264M;

    /* renamed from: N */
    private final Clock f15265N;

    /* renamed from: Q */
    private PlaybackInfo f15268Q;

    /* renamed from: R */
    private MediaSource f15269R;

    /* renamed from: S */
    private Renderer[] f15270S;

    /* renamed from: T */
    private boolean f15271T;

    /* renamed from: U */
    private boolean f15272U;

    /* renamed from: V */
    private boolean f15273V;

    /* renamed from: W */
    private int f15274W;

    /* renamed from: X */
    private boolean f15275X;

    /* renamed from: Y */
    private int f15276Y;

    /* renamed from: Z */
    private C2213d f15277Z;

    /* renamed from: aa */
    private long f15278aa;

    /* renamed from: ab */
    private int f15279ab;

    /* renamed from: x */
    private final Renderer[] f15280x;

    /* renamed from: y */
    private final RendererCapabilities[] f15281y;

    /* renamed from: z */
    private final TrackSelector f15282z;

    /* renamed from: O */
    private final MediaPeriodQueue f15266O = new MediaPeriodQueue();

    /* renamed from: P */
    private SeekParameters f15267P = SeekParameters.f13257e;

    /* renamed from: L */
    private final C2212c f15263L = new C2212c();

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector hVar, TrackSelectorResult iVar, LoadControl nVar, boolean z, int i, boolean z2, Handler handler, ExoPlayer hVar2, Clock cVar) {
        this.f15280x = rendererArr;
        this.f15282z = hVar;
        this.f15252A = iVar;
        this.f15253B = nVar;
        this.f15272U = z;
        this.f15274W = i;
        this.f15275X = z2;
        this.f15256E = handler;
        this.f15257F = hVar2;
        this.f15265N = cVar;
        this.f15260I = nVar.mo22442e();
        this.f15261J = nVar.mo22441f();
        this.f15268Q = new PlaybackInfo(Timeline.f13286a, C2061C.f13111b, TrackGroupArray.f15754a, iVar);
        this.f15281y = new RendererCapabilities[rendererArr.length];
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            rendererArr[i2].mo22271a(i2);
            this.f15281y[i2] = rendererArr[i2].mo22265b();
        }
        this.f15262K = new DefaultMediaClock(this, cVar);
        this.f15264M = new ArrayList<>();
        this.f15270S = new Renderer[0];
        this.f15258G = new Timeline.C2080b();
        this.f15259H = new Timeline.C2079a();
        hVar.m20895a((TrackSelector.AbstractC2439a) this);
        this.f15255D = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f15255D.start();
        this.f15254C = cVar.mo20135a(this.f15255D.getLooper(), this);
    }

    /* renamed from: a */
    public void m22679a(MediaSource sVar, boolean z, boolean z2) {
        this.f15254C.mo20130a(0, z ? 1 : 0, z2 ? 1 : 0, sVar).sendToTarget();
    }

    /* renamed from: a */
    public void m22676a(boolean z) {
        this.f15254C.mo20131a(1, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: a */
    public void m22697a(int i) {
        this.f15254C.mo20131a(12, i, 0).sendToTarget();
    }

    /* renamed from: b */
    public void m22662b(boolean z) {
        this.f15254C.mo20131a(13, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: a */
    public void m22690a(Timeline acVar, int i, long j) {
        this.f15254C.mo20128a(3, new C2213d(acVar, i, j)).sendToTarget();
    }

    /* renamed from: b */
    public void m22664b(PlaybackParameters uVar) {
        this.f15254C.mo20128a(4, uVar).sendToTarget();
    }

    /* renamed from: a */
    public void m22691a(SeekParameters aaVar) {
        this.f15254C.mo20128a(5, aaVar).sendToTarget();
    }

    /* renamed from: c */
    public void m22656c(boolean z) {
        this.f15254C.mo20131a(6, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.AbstractC2519a
    /* renamed from: a */
    public synchronized void mo19999a(PlayerMessage wVar) {
        if (this.f15271T) {
            Log.w(f15232d, "Ignoring messages sent after release.");
            wVar.m20010b(false);
            return;
        }
        this.f15254C.mo20128a(14, wVar).sendToTarget();
    }

    /* renamed from: a */
    public synchronized void m22699a() {
        if (!this.f15271T) {
            this.f15254C.mo20124b(7);
            boolean z = false;
            while (!this.f15271T) {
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
    public Looper m22672b() {
        return this.f15255D.getLooper();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.AbstractC2368b
    /* renamed from: a */
    public void mo21545a(MediaSource sVar, Timeline acVar, Object obj) {
        this.f15254C.mo20128a(8, new C2210a(sVar, acVar, obj)).sendToTarget();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.AbstractC2366a
    /* renamed from: a */
    public void mo21424a(MediaPeriod rVar) {
        this.f15254C.mo20128a(9, rVar).sendToTarget();
    }

    /* renamed from: b */
    public void mo21342a(MediaPeriod rVar) {
        this.f15254C.mo20128a(10, rVar).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.AbstractC2439a
    /* renamed from: c */
    public void mo20891c() {
        this.f15254C.mo20124b(11);
    }

    @Override // com.google.android.exoplayer2.DefaultMediaClock.AbstractC2203a
    /* renamed from: a */
    public void mo22677a(PlaybackParameters uVar) {
        this.f15256E.obtainMessage(1, uVar).sendToTarget();
        m22698a(uVar.f17705b);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    m22665b((MediaSource) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    m22649e(message.arg1 != 0);
                    break;
                case 2:
                    m22644h();
                    break;
                case 3:
                    m22687a((C2213d) message.obj);
                    break;
                case 4:
                    m22658c((PlaybackParameters) message.obj);
                    break;
                case 5:
                    m22668b((SeekParameters) message.obj);
                    break;
                case 6:
                    m22675a(message.arg1 != 0, true);
                    break;
                case 7:
                    m22642i();
                    return true;
                case 8:
                    m22689a((C2210a) message.obj);
                    break;
                case 9:
                    m22659c((MediaPeriod) message.obj);
                    break;
                case 10:
                    m22654d((MediaPeriod) message.obj);
                    break;
                case 11:
                    m22639l();
                    break;
                case 12:
                    m22661c(message.arg1);
                    break;
                case 13:
                    m22647f(message.arg1 != 0);
                    break;
                case 14:
                    m22663b((PlayerMessage) message.obj);
                    break;
                case 15:
                    m22653d((PlayerMessage) message.obj);
                    break;
                default:
                    return false;
            }
            m22655d();
        } catch (ExoPlaybackException e) {
            Log.e(f15232d, "Playback error.", e);
            m22675a(false, false);
            this.f15256E.obtainMessage(2, e).sendToTarget();
            m22655d();
        } catch (IOException e2) {
            Log.e(f15232d, "Source error.", e2);
            m22675a(false, false);
            this.f15256E.obtainMessage(2, ExoPlaybackException.createForSource(e2)).sendToTarget();
            m22655d();
        } catch (RuntimeException e3) {
            Log.e(f15232d, "Internal runtime error.", e3);
            m22675a(false, false);
            this.f15256E.obtainMessage(2, ExoPlaybackException.m23797a(e3)).sendToTarget();
            m22655d();
        }
        return true;
    }

    /* renamed from: b */
    private void m22671b(int i) {
        if (this.f15268Q.f16945f != i) {
            this.f15268Q = this.f15268Q.m21326b(i);
        }
    }

    /* renamed from: d */
    private void m22652d(boolean z) {
        if (this.f15268Q.f16946g != z) {
            this.f15268Q = this.f15268Q.m21327a(z);
        }
    }

    /* renamed from: d */
    private void m22655d() {
        if (this.f15263L.m22628a(this.f15268Q)) {
            this.f15256E.obtainMessage(0, this.f15263L.f15293b, this.f15263L.f15294c ? this.f15263L.f15295d : -1, this.f15268Q).sendToTarget();
            this.f15263L.m22625b(this.f15268Q);
        }
    }

    /* renamed from: b */
    private void m22665b(MediaSource sVar, boolean z, boolean z2) {
        this.f15276Y++;
        m22674a(true, z, z2);
        this.f15253B.mo22449a();
        this.f15269R = sVar;
        m22671b(2);
        sVar.mo21550a(this.f15257F, true, this);
        this.f15254C.mo20124b(2);
    }

    /* renamed from: e */
    private void m22649e(boolean z) throws ExoPlaybackException {
        this.f15273V = false;
        this.f15272U = z;
        if (!z) {
            m22648f();
            m22646g();
        } else if (this.f15268Q.f16945f == 3) {
            m22651e();
            this.f15254C.mo20124b(2);
        } else if (this.f15268Q.f16945f == 2) {
            this.f15254C.mo20124b(2);
        }
    }

    /* renamed from: c */
    private void m22661c(int i) throws ExoPlaybackException {
        this.f15274W = i;
        if (!this.f15266O.m22302a(i)) {
            m22645g(true);
        }
    }

    /* renamed from: f */
    private void m22647f(boolean z) throws ExoPlaybackException {
        this.f15275X = z;
        if (!this.f15266O.m22285a(z)) {
            m22645g(true);
        }
    }

    /* renamed from: g */
    private void m22645g(boolean z) throws ExoPlaybackException {
        MediaSource.C2367a aVar = this.f15266O.m22278c().f15530h.f15673a;
        long a = m22680a(aVar, this.f15268Q.f16949j, true);
        if (a != this.f15268Q.f16949j) {
            PlaybackInfo tVar = this.f15268Q;
            this.f15268Q = tVar.m21329a(aVar, a, tVar.f16944e);
            if (z) {
                this.f15263L.m22627b(4);
            }
        }
    }

    /* renamed from: e */
    private void m22651e() throws ExoPlaybackException {
        this.f15273V = false;
        this.f15262K.m22776a();
        for (Renderer renderer : this.f15270S) {
            renderer.mo22257i_();
        }
    }

    /* renamed from: f */
    private void m22648f() throws ExoPlaybackException {
        this.f15262K.m22773b();
        for (Renderer renderer : this.f15270S) {
            m22692a(renderer);
        }
    }

    /* renamed from: g */
    private void m22646g() throws ExoPlaybackException {
        if (this.f15266O.m22275f()) {
            MediaPeriodHolder c = this.f15266O.m22278c();
            long c2 = c.f15523a.mo21419c();
            if (c2 != C2061C.f13111b) {
                m22694a(c2);
                if (c2 != this.f15268Q.f16949j) {
                    PlaybackInfo tVar = this.f15268Q;
                    this.f15268Q = tVar.m21329a(tVar.f16942c, c2, this.f15268Q.f16944e);
                    this.f15263L.m22627b(4);
                }
            } else {
                this.f15278aa = this.f15262K.m22771c();
                long b = c.m22430b(this.f15278aa);
                m22670b(this.f15268Q.f16949j, b);
                this.f15268Q.f16949j = b;
            }
            this.f15268Q.f16950k = this.f15270S.length == 0 ? c.f15530h.f15677e : c.m22434a(true);
        }
    }

    /* renamed from: h */
    private void m22644h() throws ExoPlaybackException, IOException {
        Renderer[] rendererArr;
        long b = this.f15265N.mo20134b();
        m22635p();
        if (!this.f15266O.m22275f()) {
            m22637n();
            m22693a(b, 10L);
            return;
        }
        MediaPeriodHolder c = this.f15266O.m22278c();
        TraceUtil.m20111a("doSomeWork");
        m22646g();
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        c.f15523a.mo21426a(this.f15268Q.f16949j - this.f15260I, this.f15261J);
        boolean z = true;
        boolean z2 = true;
        for (Renderer renderer : this.f15270S) {
            renderer.mo21173a(this.f15278aa, elapsedRealtime);
            z2 = z2 && renderer.mo21170o();
            boolean z3 = renderer.mo20048n() || renderer.mo21170o() || m22660c(renderer);
            if (!z3) {
                renderer.mo22256j();
            }
            z = z && z3;
        }
        if (!z) {
            m22637n();
        }
        long j = c.f15530h.f15677e;
        if (z2 && ((j == C2061C.f13111b || j <= this.f15268Q.f16949j) && c.f15530h.f15679g)) {
            m22671b(4);
            m22648f();
        } else if (this.f15268Q.f16945f == 2 && m22643h(z)) {
            m22671b(3);
            if (this.f15272U) {
                m22651e();
            }
        } else if (this.f15268Q.f16945f == 3 && (this.f15270S.length != 0 ? !z : !m22638m())) {
            this.f15273V = this.f15272U;
            m22671b(2);
            m22648f();
        }
        if (this.f15268Q.f16945f == 2) {
            for (Renderer renderer2 : this.f15270S) {
                renderer2.mo22256j();
            }
        }
        if ((this.f15272U && this.f15268Q.f16945f == 3) || this.f15268Q.f16945f == 2) {
            m22693a(b, 10L);
        } else if (this.f15270S.length == 0 || this.f15268Q.f16945f == 4) {
            this.f15254C.mo20123c(2);
        } else {
            m22693a(b, 1000L);
        }
        TraceUtil.m20112a();
    }

    /* renamed from: a */
    private void m22693a(long j, long j2) {
        this.f15254C.mo20123c(2);
        this.f15254C.mo20129a(2, j + j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m22687a(com.google.android.exoplayer2.ExoPlayerImplInternal.C2213d r21) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.m22687a(com.google.android.exoplayer2.k$d):void");
    }

    /* renamed from: a */
    private long m22682a(MediaSource.C2367a aVar, long j) throws ExoPlaybackException {
        return m22680a(aVar, j, this.f15266O.m22278c() != this.f15266O.m22277d());
    }

    /* renamed from: a */
    private long m22680a(MediaSource.C2367a aVar, long j, boolean z) throws ExoPlaybackException {
        m22648f();
        this.f15273V = false;
        m22671b(2);
        MediaPeriodHolder c = this.f15266O.m22278c();
        MediaPeriodHolder oVar = c;
        while (true) {
            if (oVar == null) {
                break;
            } else if (m22681a(aVar, j, oVar)) {
                this.f15266O.m22295a(oVar);
                break;
            } else {
                oVar = this.f15266O.m22273h();
            }
        }
        if (c != oVar || z) {
            for (Renderer renderer : this.f15270S) {
                m22669b(renderer);
            }
            this.f15270S = new Renderer[0];
            c = null;
        }
        if (oVar != null) {
            m22684a(c);
            if (oVar.f15529g) {
                long b = oVar.f15523a.mo21421b(j);
                oVar.f15523a.mo21426a(b - this.f15260I, this.f15261J);
                j = b;
            }
            m22694a(j);
            m22633r();
        } else {
            this.f15266O.m22279b(true);
            m22694a(j);
        }
        this.f15254C.mo20124b(2);
        return j;
    }

    /* renamed from: a */
    private boolean m22681a(MediaSource.C2367a aVar, long j, MediaPeriodHolder oVar) {
        if (!aVar.equals(oVar.f15530h.f15673a) || !oVar.f15528f) {
            return false;
        }
        this.f15268Q.f16940a.m23664a(oVar.f15530h.f15673a.f16663a, this.f15259H);
        int b = this.f15259H.m23648b(j);
        return b == -1 || this.f15259H.m23656a(b) == oVar.f15530h.f15675c;
    }

    /* renamed from: a */
    private void m22694a(long j) throws ExoPlaybackException {
        if (this.f15266O.m22275f()) {
            j = this.f15266O.m22278c().m22438a(j);
        }
        this.f15278aa = j;
        this.f15262K.m22775a(this.f15278aa);
        for (Renderer renderer : this.f15270S) {
            renderer.mo22270a(this.f15278aa);
        }
    }

    /* renamed from: c */
    private void m22658c(PlaybackParameters uVar) {
        this.f15262K.mo20141a(uVar);
    }

    /* renamed from: b */
    private void m22668b(SeekParameters aaVar) {
        this.f15267P = aaVar;
    }

    /* renamed from: a */
    private void m22675a(boolean z, boolean z2) {
        m22674a(true, z, z);
        this.f15263L.m22630a(this.f15276Y + (z2 ? 1 : 0));
        this.f15276Y = 0;
        this.f15253B.mo22445b();
        m22671b(1);
    }

    /* renamed from: i */
    private void m22642i() {
        m22674a(true, true, true);
        this.f15253B.mo22444c();
        m22671b(1);
        this.f15255D.quit();
        synchronized (this) {
            this.f15271T = true;
            notifyAll();
        }
    }

    /* renamed from: j */
    private int m22641j() {
        Timeline acVar = this.f15268Q.f16940a;
        if (acVar.m23665a()) {
            return 0;
        }
        return acVar.m23662a(acVar.mo21565b(this.f15275X), this.f15258G).f13298f;
    }

    /* renamed from: a */
    private void m22674a(boolean z, boolean z2, boolean z3) {
        MediaSource.C2367a aVar;
        MediaSource sVar;
        this.f15254C.mo20123c(2);
        this.f15273V = false;
        this.f15262K.m22773b();
        this.f15278aa = 0L;
        for (Renderer renderer : this.f15270S) {
            try {
                m22669b(renderer);
            } catch (ExoPlaybackException | RuntimeException e) {
                Log.e(f15232d, "Stop failed.", e);
            }
        }
        this.f15270S = new Renderer[0];
        this.f15266O.m22279b(!z2);
        m22652d(false);
        if (z2) {
            this.f15277Z = null;
        }
        if (z3) {
            this.f15266O.m22296a(Timeline.f13286a);
            Iterator<C2211b> it = this.f15264M.iterator();
            while (it.hasNext()) {
                it.next().f15288a.m20010b(false);
            }
            this.f15264M.clear();
            this.f15279ab = 0;
        }
        Timeline acVar = z3 ? Timeline.f13286a : this.f15268Q.f16940a;
        Object obj = z3 ? null : this.f15268Q.f16941b;
        if (z2) {
            aVar = new MediaSource.C2367a(m22641j());
        } else {
            aVar = this.f15268Q.f16942c;
        }
        long j = C2061C.f13111b;
        long j2 = z2 ? -9223372036854775807L : this.f15268Q.f16949j;
        if (!z2) {
            j = this.f15268Q.f16944e;
        }
        this.f15268Q = new PlaybackInfo(acVar, obj, aVar, j2, j, this.f15268Q.f16945f, false, z3 ? TrackGroupArray.f15754a : this.f15268Q.f16947h, z3 ? this.f15252A : this.f15268Q.f16948i);
        if (z && (sVar = this.f15269R) != null) {
            sVar.mo21549a(this);
            this.f15269R = null;
        }
    }

    /* renamed from: b */
    private void m22663b(PlayerMessage wVar) throws ExoPlaybackException {
        if (wVar.m20006f() == C2061C.f13111b) {
            m22657c(wVar);
        } else if (this.f15269R == null || this.f15276Y > 0) {
            this.f15264M.add(new C2211b(wVar));
        } else {
            C2211b bVar = new C2211b(wVar);
            if (m22688a(bVar)) {
                this.f15264M.add(bVar);
                Collections.sort(this.f15264M);
                return;
            }
            wVar.m20010b(false);
        }
    }

    /* renamed from: c */
    private void m22657c(PlayerMessage wVar) throws ExoPlaybackException {
        if (wVar.m20007e().getLooper() == this.f15254C.mo20133a()) {
            m22650e(wVar);
            if (this.f15268Q.f16945f == 3 || this.f15268Q.f16945f == 2) {
                this.f15254C.mo20124b(2);
                return;
            }
            return;
        }
        this.f15254C.mo20128a(15, wVar).sendToTarget();
    }

    /* renamed from: d */
    private void m22653d(final PlayerMessage wVar) {
        wVar.m20007e().post(new Runnable() { // from class: com.google.android.exoplayer2.k.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ExoPlayerImplInternal.this.m22650e(wVar);
                } catch (ExoPlaybackException e) {
                    Log.e(ExoPlayerImplInternal.f15232d, "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m22650e(PlayerMessage wVar) throws ExoPlaybackException {
        if (!wVar.m20001k()) {
            try {
                wVar.m20011b().mo19998a(wVar.m20009c(), wVar.m20008d());
            } finally {
                wVar.m20010b(true);
            }
        }
    }

    /* renamed from: k */
    private void m22640k() {
        for (int size = this.f15264M.size() - 1; size >= 0; size--) {
            if (!m22688a(this.f15264M.get(size))) {
                this.f15264M.get(size).f15288a.m20010b(false);
                this.f15264M.remove(size);
            }
        }
        Collections.sort(this.f15264M);
    }

    /* renamed from: a */
    private boolean m22688a(C2211b bVar) {
        if (bVar.f15291d == null) {
            Pair<Integer, Long> a = m22686a(new C2213d(bVar.f15288a.m20018a(), bVar.f15288a.m20005g(), C2061C.m23804b(bVar.f15288a.m20006f())), false);
            if (a == null) {
                return false;
            }
            bVar.m22632a(((Integer) a.first).intValue(), ((Long) a.second).longValue(), this.f15268Q.f16940a.mo21569a(((Integer) a.first).intValue(), this.f15259H, true).f13288b);
        } else {
            int a2 = this.f15268Q.f16940a.mo21567a(bVar.f15291d);
            if (a2 == -1) {
                return false;
            }
            bVar.f15289b = a2;
        }
        return true;
    }

    /* renamed from: b */
    private void m22670b(long j, long j2) throws ExoPlaybackException {
        if (!this.f15264M.isEmpty() && !this.f15268Q.f16942c.m21547a()) {
            if (this.f15268Q.f16943d == j) {
                j--;
            }
            int i = this.f15268Q.f16942c.f16663a;
            int i2 = this.f15279ab;
            C2211b bVar = i2 > 0 ? this.f15264M.get(i2 - 1) : null;
            while (bVar != null && (bVar.f15289b > i || (bVar.f15289b == i && bVar.f15290c > j))) {
                this.f15279ab--;
                int i3 = this.f15279ab;
                bVar = i3 > 0 ? this.f15264M.get(i3 - 1) : null;
            }
            C2211b bVar2 = this.f15279ab < this.f15264M.size() ? this.f15264M.get(this.f15279ab) : null;
            while (bVar2 != null && bVar2.f15291d != null && (bVar2.f15289b < i || (bVar2.f15289b == i && bVar2.f15290c <= j))) {
                this.f15279ab++;
                bVar2 = this.f15279ab < this.f15264M.size() ? this.f15264M.get(this.f15279ab) : null;
            }
            while (bVar2 != null && bVar2.f15291d != null && bVar2.f15289b == i && bVar2.f15290c > j && bVar2.f15290c <= j2) {
                m22657c(bVar2.f15288a);
                if (bVar2.f15288a.m20004h() || bVar2.f15288a.m20001k()) {
                    this.f15264M.remove(this.f15279ab);
                } else {
                    this.f15279ab++;
                }
                bVar2 = this.f15279ab < this.f15264M.size() ? this.f15264M.get(this.f15279ab) : null;
            }
        }
    }

    /* renamed from: a */
    private void m22692a(Renderer renderer) throws ExoPlaybackException {
        if (renderer.mo22259h_() == 2) {
            renderer.mo22255k();
        }
    }

    /* renamed from: b */
    private void m22669b(Renderer renderer) throws ExoPlaybackException {
        this.f15262K.m22772b(renderer);
        m22692a(renderer);
        renderer.mo22254l();
    }

    /* renamed from: l */
    private void m22639l() throws ExoPlaybackException {
        if (this.f15266O.m22275f()) {
            float f = this.f15262K.mo20138e().f17705b;
            MediaPeriodHolder d = this.f15266O.m22277d();
            boolean z = true;
            for (MediaPeriodHolder c = this.f15266O.m22278c(); c != null && c.f15528f; c = c.f15531i) {
                if (c.m22431b(f)) {
                    if (z) {
                        MediaPeriodHolder c2 = this.f15266O.m22278c();
                        boolean a = this.f15266O.m22295a(c2);
                        boolean[] zArr = new boolean[this.f15280x.length];
                        long a2 = c2.m22436a(this.f15268Q.f16949j, a, zArr);
                        m22683a(c2.f15532j, c2.f15533k);
                        if (!(this.f15268Q.f16945f == 4 || a2 == this.f15268Q.f16949j)) {
                            PlaybackInfo tVar = this.f15268Q;
                            this.f15268Q = tVar.m21329a(tVar.f16942c, a2, this.f15268Q.f16944e);
                            this.f15263L.m22627b(4);
                            m22694a(a2);
                        }
                        boolean[] zArr2 = new boolean[this.f15280x.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            Renderer[] rendererArr = this.f15280x;
                            if (i >= rendererArr.length) {
                                break;
                            }
                            Renderer renderer = rendererArr[i];
                            zArr2[i] = renderer.mo22259h_() != 0;
                            SampleStream xVar = c2.f15525c[i];
                            if (xVar != null) {
                                i2++;
                            }
                            if (zArr2[i]) {
                                if (xVar != renderer.mo22262f()) {
                                    m22669b(renderer);
                                } else if (zArr[i]) {
                                    renderer.mo22270a(this.f15278aa);
                                }
                            }
                            i++;
                        }
                        this.f15268Q = this.f15268Q.m21330a(c2.f15532j, c2.f15533k);
                        m22673a(zArr2, i2);
                    } else {
                        this.f15266O.m22295a(c);
                        if (c.f15528f) {
                            c.m22437a(Math.max(c.f15530h.f15674b, c.m22430b(this.f15278aa)), false);
                            m22683a(c.f15532j, c.f15533k);
                        }
                    }
                    if (this.f15268Q.f16945f != 4) {
                        m22633r();
                        m22646g();
                        this.f15254C.mo20124b(2);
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
    private void m22683a(TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        this.f15253B.mo22446a(this.f15280x, trackGroupArray, iVar.f17702c);
    }

    /* renamed from: a */
    private void m22698a(float f) {
        TrackSelection[] a;
        for (MediaPeriodHolder e = this.f15266O.m22276e(); e != null; e = e.f15531i) {
            if (e.f15533k != null) {
                for (TrackSelection fVar : e.f15533k.f17702c.m20897a()) {
                    if (fVar != null) {
                        fVar.mo20914a(f);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private boolean m22643h(boolean z) {
        if (this.f15270S.length == 0) {
            return m22638m();
        }
        if (!z) {
            return false;
        }
        if (!this.f15268Q.f16946g) {
            return true;
        }
        MediaPeriodHolder b = this.f15266O.m22283b();
        long a = b.m22434a(!b.f15530h.f15679g);
        return a == Long.MIN_VALUE || this.f15253B.mo22447a(a - b.m22430b(this.f15278aa), this.f15262K.mo20138e().f17705b, this.f15273V);
    }

    /* renamed from: m */
    private boolean m22638m() {
        MediaPeriodHolder c = this.f15266O.m22278c();
        long j = c.f15530h.f15677e;
        return j == C2061C.f13111b || this.f15268Q.f16949j < j || (c.f15531i != null && (c.f15531i.f15528f || c.f15531i.f15530h.f15673a.m21547a()));
    }

    /* renamed from: n */
    private void m22637n() throws IOException {
        MediaPeriodHolder b = this.f15266O.m22283b();
        MediaPeriodHolder d = this.f15266O.m22277d();
        if (!(b == null || b.f15528f)) {
            if (d == null || d.f15531i == b) {
                for (Renderer renderer : this.f15270S) {
                    if (!renderer.mo22261g()) {
                        return;
                    }
                }
                b.f15523a.mo21418j_();
            }
        }
    }

    /* renamed from: a */
    private void m22689a(C2210a aVar) throws ExoPlaybackException {
        if (aVar.f15285a == this.f15269R) {
            Timeline acVar = this.f15268Q.f16940a;
            Timeline acVar2 = aVar.f15286b;
            Object obj = aVar.f15287c;
            this.f15266O.m22296a(acVar2);
            this.f15268Q = this.f15268Q.m21331a(acVar2, obj);
            m22640k();
            int i = this.f15276Y;
            long j = 0;
            if (i > 0) {
                this.f15263L.m22630a(i);
                this.f15276Y = 0;
                C2213d dVar = this.f15277Z;
                if (dVar != null) {
                    Pair<Integer, Long> a = m22686a(dVar, true);
                    this.f15277Z = null;
                    if (a == null) {
                        m22636o();
                        return;
                    }
                    int intValue = ((Integer) a.first).intValue();
                    long longValue = ((Long) a.second).longValue();
                    MediaSource.C2367a a2 = this.f15266O.m22300a(intValue, longValue);
                    this.f15268Q = this.f15268Q.m21329a(a2, a2.m21547a() ? 0L : longValue, longValue);
                } else if (this.f15268Q.f16943d != C2061C.f13111b) {
                } else {
                    if (acVar2.m23665a()) {
                        m22636o();
                        return;
                    }
                    Pair<Integer, Long> b = m22667b(acVar2, acVar2.mo21565b(this.f15275X), C2061C.f13111b);
                    int intValue2 = ((Integer) b.first).intValue();
                    long longValue2 = ((Long) b.second).longValue();
                    MediaSource.C2367a a3 = this.f15266O.m22300a(intValue2, longValue2);
                    this.f15268Q = this.f15268Q.m21329a(a3, a3.m21547a() ? 0L : longValue2, longValue2);
                }
            } else {
                int i2 = this.f15268Q.f16942c.f16663a;
                long j2 = this.f15268Q.f16944e;
                if (!acVar.m23665a()) {
                    MediaPeriodHolder e = this.f15266O.m22276e();
                    int a4 = acVar2.mo21567a(e == null ? acVar.mo21569a(i2, this.f15259H, true).f13288b : e.f15524b);
                    if (a4 == -1) {
                        int a5 = m22696a(i2, acVar, acVar2);
                        if (a5 == -1) {
                            m22636o();
                            return;
                        }
                        Pair<Integer, Long> b2 = m22667b(acVar2, acVar2.m23664a(a5, this.f15259H).f13289c, C2061C.f13111b);
                        int intValue3 = ((Integer) b2.first).intValue();
                        long longValue3 = ((Long) b2.second).longValue();
                        MediaSource.C2367a a6 = this.f15266O.m22300a(intValue3, longValue3);
                        acVar2.mo21569a(intValue3, this.f15259H, true);
                        if (e != null) {
                            Object obj2 = this.f15259H.f13288b;
                            e.f15530h = e.f15530h.m22305a(-1);
                            while (e.f15531i != null) {
                                e = e.f15531i;
                                if (e.f15524b.equals(obj2)) {
                                    e.f15530h = this.f15266O.m22292a(e.f15530h, intValue3);
                                } else {
                                    e.f15530h = e.f15530h.m22305a(-1);
                                }
                            }
                        }
                        if (!a6.m21547a()) {
                            j = longValue3;
                        }
                        this.f15268Q = this.f15268Q.m21329a(a6, m22682a(a6, j), longValue3);
                        return;
                    }
                    if (a4 != i2) {
                        this.f15268Q = this.f15268Q.m21332a(a4);
                    }
                    MediaSource.C2367a aVar2 = this.f15268Q.f16942c;
                    if (aVar2.m21547a()) {
                        MediaSource.C2367a a7 = this.f15266O.m22300a(a4, j2);
                        if (!a7.equals(aVar2)) {
                            if (!a7.m21547a()) {
                                j = j2;
                            }
                            this.f15268Q = this.f15268Q.m21329a(a7, m22682a(a7, j), j2);
                            return;
                        }
                    }
                    if (!this.f15266O.m22289a(aVar2, this.f15278aa)) {
                        m22645g(false);
                    }
                } else if (!acVar2.m23665a()) {
                    MediaSource.C2367a a8 = this.f15266O.m22300a(i2, j2);
                    PlaybackInfo tVar = this.f15268Q;
                    if (!a8.m21547a()) {
                        j = j2;
                    }
                    this.f15268Q = tVar.m21329a(a8, j, j2);
                }
            }
        }
    }

    /* renamed from: o */
    private void m22636o() {
        m22671b(4);
        m22674a(false, true, false);
    }

    /* renamed from: a */
    private int m22696a(int i, Timeline acVar, Timeline acVar2) {
        int c = acVar.mo21556c();
        int i2 = i;
        int i3 = -1;
        for (int i4 = 0; i4 < c && i3 == -1; i4++) {
            i2 = acVar.m23663a(i2, this.f15259H, this.f15258G, this.f15274W, this.f15275X);
            if (i2 == -1) {
                break;
            }
            i3 = acVar2.mo21567a(acVar.mo21569a(i2, this.f15259H, true).f13288b);
        }
        return i3;
    }

    /* renamed from: a */
    private Pair<Integer, Long> m22686a(C2213d dVar, boolean z) {
        int a;
        Timeline acVar = this.f15268Q.f16940a;
        Timeline acVar2 = dVar.f15296a;
        if (acVar.m23665a()) {
            return null;
        }
        if (acVar2.m23665a()) {
            acVar2 = acVar;
        }
        try {
            Pair<Integer, Long> a2 = acVar2.m23660a(this.f15258G, this.f15259H, dVar.f15297b, dVar.f15298c);
            if (acVar == acVar2) {
                return a2;
            }
            int a3 = acVar.mo21567a(acVar2.mo21569a(((Integer) a2.first).intValue(), this.f15259H, true).f13288b);
            if (a3 != -1) {
                return Pair.create(Integer.valueOf(a3), a2.second);
            }
            if (!z || (a = m22696a(((Integer) a2.first).intValue(), acVar2, acVar)) == -1) {
                return null;
            }
            return m22667b(acVar, acVar.m23664a(a, this.f15259H).f13289c, C2061C.f13111b);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalSeekPositionException(acVar, dVar.f15297b, dVar.f15298c);
        }
    }

    /* renamed from: b */
    private Pair<Integer, Long> m22667b(Timeline acVar, int i, long j) {
        return acVar.m23660a(this.f15258G, this.f15259H, i, j);
    }

    /* renamed from: p */
    private void m22635p() throws ExoPlaybackException, IOException {
        MediaSource sVar = this.f15269R;
        if (sVar != null) {
            if (this.f15276Y > 0) {
                sVar.mo21498b();
                return;
            }
            m22634q();
            MediaPeriodHolder b = this.f15266O.m22283b();
            int i = 0;
            if (b == null || b.m22432b()) {
                m22652d(false);
            } else if (!this.f15268Q.f16946g) {
                m22633r();
            }
            if (this.f15266O.m22275f()) {
                MediaPeriodHolder c = this.f15266O.m22278c();
                MediaPeriodHolder d = this.f15266O.m22277d();
                boolean z = false;
                while (this.f15272U && c != d && this.f15278aa >= c.f15531i.f15527e) {
                    if (z) {
                        m22655d();
                    }
                    int i2 = c.f15530h.f15678f ? 0 : 3;
                    MediaPeriodHolder h = this.f15266O.m22273h();
                    m22684a(c);
                    this.f15268Q = this.f15268Q.m21329a(h.f15530h.f15673a, h.f15530h.f15674b, h.f15530h.f15676d);
                    this.f15263L.m22627b(i2);
                    m22646g();
                    c = h;
                    z = true;
                }
                if (d.f15530h.f15679g) {
                    while (true) {
                        Renderer[] rendererArr = this.f15280x;
                        if (i < rendererArr.length) {
                            Renderer renderer = rendererArr[i];
                            SampleStream xVar = d.f15525c[i];
                            if (xVar != null && renderer.mo22262f() == xVar && renderer.mo22261g()) {
                                renderer.mo22260h();
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                } else if (d.f15531i != null && d.f15531i.f15528f) {
                    int i3 = 0;
                    while (true) {
                        Renderer[] rendererArr2 = this.f15280x;
                        if (i3 < rendererArr2.length) {
                            Renderer renderer2 = rendererArr2[i3];
                            SampleStream xVar2 = d.f15525c[i3];
                            if (renderer2.mo22262f() != xVar2) {
                                return;
                            }
                            if (xVar2 == null || renderer2.mo22261g()) {
                                i3++;
                            } else {
                                return;
                            }
                        } else {
                            TrackSelectorResult iVar = d.f15533k;
                            MediaPeriodHolder g = this.f15266O.m22274g();
                            TrackSelectorResult iVar2 = g.f15533k;
                            boolean z2 = g.f15523a.mo21419c() != C2061C.f13111b;
                            int i4 = 0;
                            while (true) {
                                Renderer[] rendererArr3 = this.f15280x;
                                if (i4 < rendererArr3.length) {
                                    Renderer renderer3 = rendererArr3[i4];
                                    if (iVar.m20890a(i4)) {
                                        if (z2) {
                                            renderer3.mo22260h();
                                        } else if (!renderer3.mo22258i()) {
                                            TrackSelection a = iVar2.f17702c.m20896a(i4);
                                            boolean a2 = iVar2.m20890a(i4);
                                            boolean z3 = this.f15281y[i4].mo19997a() == 5;
                                            RendererConfiguration yVar = iVar.f17701b[i4];
                                            RendererConfiguration yVar2 = iVar2.f17701b[i4];
                                            if (!a2 || !yVar2.equals(yVar) || z3) {
                                                renderer3.mo22260h();
                                            } else {
                                                renderer3.mo22266a(m22678a(a), g.f15525c[i4], g.m22440a());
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
    private void m22634q() throws IOException {
        this.f15266O.m22298a(this.f15278aa);
        if (this.f15266O.m22303a()) {
            MediaPeriodInfo a = this.f15266O.m22297a(this.f15278aa, this.f15268Q);
            if (a == null) {
                this.f15269R.mo21498b();
                return;
            }
            this.f15266O.m22284a(this.f15281y, this.f15282z, this.f15253B.mo22443d(), this.f15269R, this.f15268Q.f16940a.mo21569a(a.f15673a.f16663a, this.f15259H, true).f13288b, a).mo21425a(this, a.f15674b);
            m22652d(true);
        }
    }

    /* renamed from: c */
    private void m22659c(MediaPeriod rVar) throws ExoPlaybackException {
        if (this.f15266O.m22290a(rVar)) {
            MediaPeriodHolder b = this.f15266O.m22283b();
            b.m22439a(this.f15262K.mo20138e().f17705b);
            m22683a(b.f15532j, b.f15533k);
            if (!this.f15266O.m22275f()) {
                m22694a(this.f15266O.m22273h().f15530h.f15674b);
                m22684a((MediaPeriodHolder) null);
            }
            m22633r();
        }
    }

    /* renamed from: d */
    private void m22654d(MediaPeriod rVar) {
        if (this.f15266O.m22290a(rVar)) {
            this.f15266O.m22298a(this.f15278aa);
            m22633r();
        }
    }

    /* renamed from: r */
    private void m22633r() {
        MediaPeriodHolder b = this.f15266O.m22283b();
        long d = b.m22424d();
        if (d == Long.MIN_VALUE) {
            m22652d(false);
            return;
        }
        boolean a = this.f15253B.mo22448a(d - b.m22430b(this.f15278aa), this.f15262K.mo20138e().f17705b);
        m22652d(a);
        if (a) {
            b.m22423d(this.f15278aa);
        }
    }

    /* renamed from: a */
    private void m22684a(@Nullable MediaPeriodHolder oVar) throws ExoPlaybackException {
        MediaPeriodHolder c = this.f15266O.m22278c();
        if (c != null && oVar != c) {
            boolean[] zArr = new boolean[this.f15280x.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                Renderer[] rendererArr = this.f15280x;
                if (i < rendererArr.length) {
                    Renderer renderer = rendererArr[i];
                    zArr[i] = renderer.mo22259h_() != 0;
                    if (c.f15533k.m20890a(i)) {
                        i2++;
                    }
                    if (zArr[i] && (!c.f15533k.m20890a(i) || (renderer.mo22258i() && renderer.mo22262f() == oVar.f15525c[i]))) {
                        m22669b(renderer);
                    }
                    i++;
                } else {
                    this.f15268Q = this.f15268Q.m21330a(c.f15532j, c.f15533k);
                    m22673a(zArr, i2);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private void m22673a(boolean[] zArr, int i) throws ExoPlaybackException {
        this.f15270S = new Renderer[i];
        MediaPeriodHolder c = this.f15266O.m22278c();
        int i2 = 0;
        for (int i3 = 0; i3 < this.f15280x.length; i3++) {
            if (c.f15533k.m20890a(i3)) {
                i2++;
                m22695a(i3, zArr[i3], i2);
            }
        }
    }

    /* renamed from: a */
    private void m22695a(int i, boolean z, int i2) throws ExoPlaybackException {
        MediaPeriodHolder c = this.f15266O.m22278c();
        Renderer renderer = this.f15280x[i];
        this.f15270S[i2] = renderer;
        if (renderer.mo22259h_() == 0) {
            RendererConfiguration yVar = c.f15533k.f17701b[i];
            Format[] a = m22678a(c.f15533k.f17702c.m20896a(i));
            boolean z2 = this.f15272U && this.f15268Q.f16945f == 3;
            renderer.mo22268a(yVar, a, c.f15525c[i], this.f15278aa, !z && z2, c.m22440a());
            this.f15262K.m22774a(renderer);
            if (z2) {
                renderer.mo22257i_();
            }
        }
    }

    /* renamed from: c */
    private boolean m22660c(Renderer renderer) {
        MediaPeriodHolder d = this.f15266O.m22277d();
        return d.f15531i != null && d.f15531i.f15528f && renderer.mo22261g();
    }

    @NonNull
    /* renamed from: a */
    private static Format[] m22678a(TrackSelection fVar) {
        int g = fVar != null ? fVar.mo20901g() : 0;
        Format[] formatArr = new Format[g];
        for (int i = 0; i < g; i++) {
            formatArr[i] = fVar.mo20913a(i);
        }
        return formatArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: com.google.android.exoplayer2.k$d */
    /* loaded from: classes.dex */
    public static final class C2213d {

        /* renamed from: a */
        public final Timeline f15296a;

        /* renamed from: b */
        public final int f15297b;

        /* renamed from: c */
        public final long f15298c;

        public C2213d(Timeline acVar, int i, long j) {
            this.f15296a = acVar;
            this.f15297b = i;
            this.f15298c = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: com.google.android.exoplayer2.k$b */
    /* loaded from: classes.dex */
    public static final class C2211b implements Comparable<C2211b> {

        /* renamed from: a */
        public final PlayerMessage f15288a;

        /* renamed from: b */
        public int f15289b;

        /* renamed from: c */
        public long f15290c;
        @Nullable

        /* renamed from: d */
        public Object f15291d;

        public C2211b(PlayerMessage wVar) {
            this.f15288a = wVar;
        }

        /* renamed from: a */
        public void m22632a(int i, long j, Object obj) {
            this.f15289b = i;
            this.f15290c = j;
            this.f15291d = obj;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2211b bVar) {
            if ((this.f15291d == null) != (bVar.f15291d == null)) {
                return this.f15291d != null ? -1 : 1;
            }
            if (this.f15291d == null) {
                return 0;
            }
            int i = this.f15289b - bVar.f15289b;
            return i != 0 ? i : C2493ab.m20347b(this.f15290c, bVar.f15290c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: com.google.android.exoplayer2.k$a */
    /* loaded from: classes.dex */
    public static final class C2210a {

        /* renamed from: a */
        public final MediaSource f15285a;

        /* renamed from: b */
        public final Timeline f15286b;

        /* renamed from: c */
        public final Object f15287c;

        public C2210a(MediaSource sVar, Timeline acVar, Object obj) {
            this.f15285a = sVar;
            this.f15286b = acVar;
            this.f15287c = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: com.google.android.exoplayer2.k$c */
    /* loaded from: classes.dex */
    public static final class C2212c {

        /* renamed from: a */
        private PlaybackInfo f15292a;

        /* renamed from: b */
        private int f15293b;

        /* renamed from: c */
        private boolean f15294c;

        /* renamed from: d */
        private int f15295d;

        private C2212c() {
        }

        /* renamed from: a */
        public boolean m22628a(PlaybackInfo tVar) {
            return tVar != this.f15292a || this.f15293b > 0 || this.f15294c;
        }

        /* renamed from: b */
        public void m22625b(PlaybackInfo tVar) {
            this.f15292a = tVar;
            this.f15293b = 0;
            this.f15294c = false;
        }

        /* renamed from: a */
        public void m22630a(int i) {
            this.f15293b += i;
        }

        /* renamed from: b */
        public void m22627b(int i) {
            boolean z = true;
            if (!this.f15294c || this.f15295d == 4) {
                this.f15294c = true;
                this.f15295d = i;
                return;
            }
            if (i != 4) {
                z = false;
            }
            Assertions.m20402a(z);
        }
    }
}
