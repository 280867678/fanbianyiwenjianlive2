package p067e.p170j.p171a.p172a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import p067e.p170j.p171a.p172a.DefaultMediaClock;
import p067e.p170j.p171a.p172a.PlayerMessage;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p196r0.MediaPeriod;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p214t0.TrackSelector;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectorResult;
import p067e.p170j.p171a.p172a.p217v0.BandwidthMeter;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.Clock;
import p067e.p170j.p171a.p172a.p219w0.HandlerWrapper;
import p067e.p170j.p171a.p172a.p219w0.TraceUtil;

/* renamed from: e.j.a.a.m */
/* loaded from: classes.dex */
public final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.AbstractC4573a, TrackSelector.AbstractC4606a, MediaSource.AbstractC4575b, DefaultMediaClock.AbstractC4354a, PlayerMessage.AbstractC4667a {

    /* renamed from: A */
    public boolean f13757A;

    /* renamed from: B */
    public int f13758B;

    /* renamed from: C */
    public boolean f13759C;

    /* renamed from: D */
    public int f13760D;

    /* renamed from: E */
    public C4401e f13761E;

    /* renamed from: F */
    public long f13762F;

    /* renamed from: G */
    public int f13763G;

    /* renamed from: b */
    public final Renderer[] f13764b;

    /* renamed from: c */
    public final RendererCapabilities[] f13765c;

    /* renamed from: d */
    public final TrackSelector f13766d;

    /* renamed from: e */
    public final TrackSelectorResult f13767e;

    /* renamed from: f */
    public final LoadControl f13768f;

    /* renamed from: g */
    public final BandwidthMeter f13769g;

    /* renamed from: h */
    public final HandlerWrapper f13770h;

    /* renamed from: i */
    public final HandlerThread f13771i;

    /* renamed from: j */
    public final Handler f13772j;

    /* renamed from: k */
    public final ExoPlayer f13773k;

    /* renamed from: l */
    public final Timeline.C4353c f13774l;

    /* renamed from: m */
    public final Timeline.C4352b f13775m;

    /* renamed from: n */
    public final long f13776n;

    /* renamed from: o */
    public final boolean f13777o;

    /* renamed from: p */
    public final DefaultMediaClock f13778p;

    /* renamed from: r */
    public final ArrayList<C4399c> f13780r;

    /* renamed from: s */
    public final Clock f13781s;

    /* renamed from: v */
    public PlaybackInfo f13784v;

    /* renamed from: w */
    public MediaSource f13785w;

    /* renamed from: x */
    public Renderer[] f13786x;

    /* renamed from: y */
    public boolean f13787y;

    /* renamed from: z */
    public boolean f13788z;

    /* renamed from: t */
    public final MediaPeriodQueue f13782t = new MediaPeriodQueue();

    /* renamed from: u */
    public SeekParameters f13783u = SeekParameters.f13366d;

    /* renamed from: q */
    public final C4400d f13779q = new C4400d();

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: e.j.a.a.m$b */
    /* loaded from: classes.dex */
    public static final class C4398b {

        /* renamed from: a */
        public final MediaSource f13789a;

        /* renamed from: b */
        public final Timeline f13790b;

        /* renamed from: c */
        public final Object f13791c;

        public C4398b(MediaSource zVar, Timeline g0Var, Object obj) {
            this.f13789a = zVar;
            this.f13790b = g0Var;
            this.f13791c = obj;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: e.j.a.a.m$d */
    /* loaded from: classes.dex */
    public static final class C4400d {

        /* renamed from: a */
        public PlaybackInfo f13796a;

        /* renamed from: b */
        public int f13797b;

        /* renamed from: c */
        public boolean f13798c;

        /* renamed from: d */
        public int f13799d;

        public C4400d() {
        }

        /* renamed from: a */
        public boolean m8352a(PlaybackInfo tVar) {
            return tVar != this.f13796a || this.f13797b > 0 || this.f13798c;
        }

        /* renamed from: b */
        public void m8349b(PlaybackInfo tVar) {
            this.f13796a = tVar;
            this.f13797b = 0;
            this.f13798c = false;
        }

        /* renamed from: a */
        public void m8354a(int i) {
            this.f13797b += i;
        }

        /* renamed from: b */
        public void m8351b(int i) {
            boolean z = true;
            if (!this.f13798c || this.f13799d == 4) {
                this.f13798c = true;
                this.f13799d = i;
                return;
            }
            if (i != 4) {
                z = false;
            }
            Assertions.m6343a(z);
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: e.j.a.a.m$e */
    /* loaded from: classes.dex */
    public static final class C4401e {

        /* renamed from: a */
        public final Timeline f13800a;

        /* renamed from: b */
        public final int f13801b;

        /* renamed from: c */
        public final long f13802c;

        public C4401e(Timeline g0Var, int i, long j) {
            this.f13800a = g0Var;
            this.f13801b = i;
            this.f13802c = j;
        }
    }

    public ExoPlayerImplInternal(Renderer[] a0VarArr, TrackSelector hVar, TrackSelectorResult iVar, LoadControl pVar, BandwidthMeter eVar, boolean z, int i, boolean z2, Handler handler, ExoPlayer jVar, Clock gVar) {
        this.f13764b = a0VarArr;
        this.f13766d = hVar;
        this.f13767e = iVar;
        this.f13768f = pVar;
        this.f13769g = eVar;
        this.f13788z = z;
        this.f13758B = i;
        this.f13759C = z2;
        this.f13772j = handler;
        this.f13773k = jVar;
        this.f13781s = gVar;
        this.f13776n = pVar.mo7717b();
        this.f13777o = pVar.mo7721a();
        this.f13784v = PlaybackInfo.m6682a(-9223372036854775807L, iVar);
        this.f13765c = new RendererCapabilities[a0VarArr.length];
        for (int i2 = 0; i2 < a0VarArr.length; i2++) {
            a0VarArr[i2].mo8826a(i2);
            this.f13765c[i2] = a0VarArr[i2].mo8816g();
        }
        this.f13778p = new DefaultMediaClock(this, gVar);
        this.f13780r = new ArrayList<>();
        this.f13786x = new Renderer[0];
        this.f13774l = new Timeline.C4353c();
        this.f13775m = new Timeline.C4352b();
        hVar.m6633a(this, eVar);
        this.f13771i = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f13771i.start();
        this.f13770h = gVar.mo6314a(this.f13771i.getLooper(), this);
    }

    /* renamed from: b */
    public void m8394b(Timeline g0Var, int i, long j) {
        this.f13770h.mo6190a(3, new C4401e(g0Var, i, j)).sendToTarget();
    }

    /* renamed from: c */
    public final void m8387c(int i) {
        PlaybackInfo tVar = this.f13784v;
        if (tVar.f16060f != i) {
            this.f13784v = tVar.m6683a(i);
        }
    }

    /* renamed from: d */
    public void m8378d(boolean z) {
        this.f13770h.mo6193a(1, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: e */
    public final void m8375e(boolean z) throws ExoPlaybackException {
        this.f13757A = false;
        this.f13788z = z;
        if (!z) {
            m8359p();
            m8357r();
            return;
        }
        int i = this.f13784v.f16060f;
        if (i == 3) {
            m8360o();
            this.f13770h.mo6194a(2);
        } else if (i == 2) {
            this.f13770h.mo6194a(2);
        }
    }

    /* renamed from: f */
    public void m8372f(boolean z) {
        this.f13770h.mo6193a(13, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: g */
    public final void m8371g() {
        if (this.f13779q.m8352a(this.f13784v)) {
            this.f13772j.obtainMessage(0, this.f13779q.f13797b, this.f13779q.f13798c ? this.f13779q.f13799d : -1, this.f13784v).sendToTarget();
            this.f13779q.m8349b(this.f13784v);
        }
    }

    /* renamed from: h */
    public final boolean m8368h(boolean z) {
        if (this.f13786x.length == 0) {
            return m8377e();
        }
        if (!z) {
            return false;
        }
        if (!this.f13784v.f16061g) {
            return true;
        }
        MediaPeriodHolder d = this.f13782t.m6980d();
        return (d.m7690e() && d.f14853g.f14868f) || this.f13768f.mo7719a(m8388c(), this.f13778p.mo6176b().f16113a, this.f13757A);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    m8392b((MediaSource) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    m8375e(message.arg1 != 0);
                    break;
                case 2:
                    m8424a();
                    break;
                case 3:
                    m8412a((C4401e) message.obj);
                    break;
                case 4:
                    m8384c((PlaybackParameters) message.obj);
                    break;
                case 5:
                    m8416a((SeekParameters) message.obj);
                    break;
                case 6:
                    m8402a(message.arg1 != 0, true);
                    break;
                case 7:
                    m8363l();
                    return true;
                case 8:
                    m8414a((C4398b) message.obj);
                    break;
                case 9:
                    m8385c((MediaPeriod) message.obj);
                    break;
                case 10:
                    m8393b((MediaPeriod) message.obj);
                    break;
                case 11:
                    m8362m();
                    break;
                case 12:
                    m8398b(message.arg1);
                    break;
                case 13:
                    m8370g(message.arg1 != 0);
                    break;
                case 14:
                    m8379d((PlayerMessage) message.obj);
                    break;
                case 15:
                    m8373f((PlayerMessage) message.obj);
                    break;
                case 16:
                    m8405a((PlaybackParameters) message.obj);
                    break;
                default:
                    return false;
            }
            m8371g();
        } catch (ExoPlaybackException e) {
            C4646o.m6187a("ExoPlayerImplInternal", "Playback error.", e);
            m8402a(false, false);
            this.f13772j.obtainMessage(2, e).sendToTarget();
            m8371g();
        } catch (IOException e2) {
            C4646o.m6187a("ExoPlayerImplInternal", "Source error.", e2);
            m8402a(false, false);
            this.f13772j.obtainMessage(2, ExoPlaybackException.createForSource(e2)).sendToTarget();
            m8371g();
        } catch (RuntimeException e3) {
            C4646o.m6187a("ExoPlayerImplInternal", "Internal runtime error.", e3);
            m8402a(false, false);
            this.f13772j.obtainMessage(2, ExoPlaybackException.createForUnexpected(e3)).sendToTarget();
            m8371g();
        }
        return true;
    }

    /* renamed from: i */
    public void m8366i(boolean z) {
        this.f13770h.mo6193a(6, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: j */
    public final void m8365j() throws IOException {
        this.f13782t.m7003a(this.f13762F);
        if (this.f13782t.m6976h()) {
            MediaPeriodInfo a = this.f13782t.m7002a(this.f13762F, this.f13784v);
            if (a == null) {
                m8367i();
                return;
            }
            this.f13782t.m6985a(this.f13765c, this.f13766d, this.f13768f.mo7715d(), this.f13785w, a).mo7025a(this, a.f14864b);
            m8382c(true);
            m8403a(false);
        }
    }

    /* renamed from: k */
    public synchronized void m8364k() {
        if (!this.f13787y) {
            this.f13770h.mo6194a(7);
            boolean z = false;
            while (!this.f13787y) {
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

    /* renamed from: l */
    public final void m8363l() {
        m8401a(true, true, true);
        this.f13768f.mo7716c();
        m8387c(1);
        this.f13771i.quit();
        synchronized (this) {
            this.f13787y = true;
            notifyAll();
        }
    }

    /* renamed from: m */
    public final void m8362m() throws ExoPlaybackException {
        if (this.f13782t.m6977g()) {
            float f = this.f13778p.mo6176b().f16113a;
            MediaPeriodHolder f2 = this.f13782t.m6978f();
            boolean z = true;
            for (MediaPeriodHolder e = this.f13782t.m6979e(); e != null && e.f14851e; e = e.f14854h) {
                if (e.m7699b(f)) {
                    if (z) {
                        MediaPeriodHolder e2 = this.f13782t.m6979e();
                        boolean a = this.f13782t.m7000a(e2);
                        boolean[] zArr = new boolean[this.f13764b.length];
                        long a2 = e2.m7703a(this.f13784v.f16067m, a, zArr);
                        PlaybackInfo tVar = this.f13784v;
                        if (!(tVar.f16060f == 4 || a2 == tVar.f16067m)) {
                            PlaybackInfo tVar2 = this.f13784v;
                            this.f13784v = tVar2.m6677a(tVar2.f16057c, a2, tVar2.f16059e, m8388c());
                            this.f13779q.m8351b(4);
                            m8397b(a2);
                        }
                        boolean[] zArr2 = new boolean[this.f13764b.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            Renderer[] a0VarArr = this.f13764b;
                            if (i >= a0VarArr.length) {
                                break;
                            }
                            Renderer a0Var = a0VarArr[i];
                            zArr2[i] = a0Var.getState() != 0;
                            SampleStream d0Var = e2.f14849c[i];
                            if (d0Var != null) {
                                i2++;
                            }
                            if (zArr2[i]) {
                                if (d0Var != a0Var.mo8815h()) {
                                    m8417a(a0Var);
                                } else if (zArr[i]) {
                                    a0Var.mo8825a(this.f13762F);
                                }
                            }
                            i++;
                        }
                        this.f13784v = this.f13784v.m6681a(e2.f14855i, e2.f14856j);
                        m8400a(zArr2, i2);
                    } else {
                        this.f13782t.m7000a(e);
                        if (e.f14851e) {
                            e.m7704a(Math.max(e.f14853g.f14864b, e.m7694c(this.f13762F)), false);
                        }
                    }
                    m8403a(true);
                    if (this.f13784v.f16060f != 4) {
                        m8374f();
                        m8357r();
                        this.f13770h.mo6194a(2);
                        return;
                    }
                    return;
                }
                if (e == f2) {
                    z = false;
                }
            }
        }
    }

    /* renamed from: n */
    public final void m8361n() {
        for (int size = this.f13780r.size() - 1; size >= 0; size--) {
            if (!m8413a(this.f13780r.get(size))) {
                this.f13780r.get(size).f13792b.m5951a(false);
                this.f13780r.remove(size);
            }
        }
        Collections.sort(this.f13780r);
    }

    /* renamed from: o */
    public final void m8360o() throws ExoPlaybackException {
        this.f13757A = false;
        this.f13778p.m8729e();
        for (Renderer a0Var : this.f13786x) {
            a0Var.start();
        }
    }

    @Override // p067e.p170j.p171a.p172a.DefaultMediaClock.AbstractC4354a
    public void onPlaybackParametersChanged(PlaybackParameters uVar) {
        this.f13770h.mo6190a(16, uVar).sendToTarget();
    }

    /* renamed from: p */
    public final void m8359p() throws ExoPlaybackException {
        this.f13778p.m8728f();
        for (Renderer a0Var : this.f13786x) {
            m8395b(a0Var);
        }
    }

    /* renamed from: q */
    public final void m8358q() throws ExoPlaybackException, IOException {
        MediaSource zVar = this.f13785w;
        if (zVar != null) {
            if (this.f13760D > 0) {
                zVar.mo7015a();
                return;
            }
            m8365j();
            MediaPeriodHolder d = this.f13782t.m6980d();
            int i = 0;
            if (d == null || d.m7690e()) {
                m8382c(false);
            } else if (!this.f13784v.f16061g) {
                m8374f();
            }
            if (this.f13782t.m6977g()) {
                MediaPeriodHolder e = this.f13782t.m6979e();
                MediaPeriodHolder f = this.f13782t.m6978f();
                boolean z = false;
                while (this.f13788z && e != f && this.f13762F >= e.f14854h.m7692d()) {
                    if (z) {
                        m8371g();
                    }
                    int i2 = e.f14853g.f14867e ? 0 : 3;
                    MediaPeriodHolder a = this.f13782t.m7005a();
                    m8410a(e);
                    PlaybackInfo tVar = this.f13784v;
                    MediaPeriodInfo rVar = a.f14853g;
                    this.f13784v = tVar.m6677a(rVar.f14863a, rVar.f14864b, rVar.f14865c, m8388c());
                    this.f13779q.m8351b(i2);
                    m8357r();
                    e = a;
                    z = true;
                }
                if (f.f14853g.f14868f) {
                    while (true) {
                        Renderer[] a0VarArr = this.f13764b;
                        if (i < a0VarArr.length) {
                            Renderer a0Var = a0VarArr[i];
                            SampleStream d0Var = f.f14849c[i];
                            if (d0Var != null && a0Var.mo8815h() == d0Var && a0Var.mo8818e()) {
                                a0Var.mo8817f();
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                } else if (f.f14854h != null) {
                    int i3 = 0;
                    while (true) {
                        Renderer[] a0VarArr2 = this.f13764b;
                        if (i3 < a0VarArr2.length) {
                            Renderer a0Var2 = a0VarArr2[i3];
                            SampleStream d0Var2 = f.f14849c[i3];
                            if (a0Var2.mo8815h() != d0Var2) {
                                return;
                            }
                            if (d0Var2 == null || a0Var2.mo8818e()) {
                                i3++;
                            } else {
                                return;
                            }
                        } else if (!f.f14854h.f14851e) {
                            m8369h();
                            return;
                        } else {
                            TrackSelectorResult iVar = f.f14856j;
                            MediaPeriodHolder b = this.f13782t.m6984b();
                            TrackSelectorResult iVar2 = b.f14856j;
                            boolean z2 = b.f14847a.mo7019d() != -9223372036854775807L;
                            int i4 = 0;
                            while (true) {
                                Renderer[] a0VarArr3 = this.f13764b;
                                if (i4 < a0VarArr3.length) {
                                    Renderer a0Var3 = a0VarArr3[i4];
                                    if (iVar.m6630a(i4)) {
                                        if (z2) {
                                            a0Var3.mo8817f();
                                        } else if (!a0Var3.mo8813j()) {
                                            AbstractC4604f a2 = iVar2.f16110c.m6635a(i4);
                                            boolean a3 = iVar2.m6630a(i4);
                                            boolean z3 = this.f13765c[i4].getTrackType() == 6;
                                            RendererConfiguration c0Var = iVar.f16109b[i4];
                                            RendererConfiguration c0Var2 = iVar2.f16109b[i4];
                                            if (!a3 || !c0Var2.equals(c0Var) || z3) {
                                                a0Var3.mo8817f();
                                            } else {
                                                a0Var3.mo8821a(m8406a(a2), b.f14849c[i4], b.m7695c());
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

    /* renamed from: r */
    public final void m8357r() throws ExoPlaybackException {
        if (this.f13782t.m6977g()) {
            MediaPeriodHolder e = this.f13782t.m6979e();
            long d = e.f14847a.mo7019d();
            if (d != -9223372036854775807L) {
                m8397b(d);
                if (d != this.f13784v.f16067m) {
                    PlaybackInfo tVar = this.f13784v;
                    this.f13784v = tVar.m6677a(tVar.f16057c, d, tVar.f16059e, m8388c());
                    this.f13779q.m8351b(4);
                }
            } else {
                this.f13762F = this.f13778p.m8727g();
                long c = e.m7694c(this.f13762F);
                m8419a(this.f13784v.f16067m, c);
                this.f13784v.f16067m = c;
            }
            MediaPeriodHolder d2 = this.f13782t.m6980d();
            this.f13784v.f16065k = d2.m7707a();
            this.f13784v.f16066l = m8388c();
        }
    }

    /* renamed from: a */
    public void m8407a(MediaSource zVar, boolean z, boolean z2) {
        this.f13770h.mo6192a(0, z ? 1 : 0, z2 ? 1 : 0, zVar).sendToTarget();
    }

    /* renamed from: d */
    public void mo7111a(MediaPeriod yVar) {
        this.f13770h.mo6190a(10, yVar).sendToTarget();
    }

    /* renamed from: f */
    public final void m8373f(final PlayerMessage yVar) {
        yVar.m5949c().post(new Runnable() { // from class: e.j.a.a.a
            @Override // java.lang.Runnable
            public final void run() {
                ExoPlayerImplInternal.this.m8383c(yVar);
            }
        });
    }

    /* renamed from: i */
    public final void m8367i() throws IOException {
        if (this.f13782t.m6980d() != null) {
            for (Renderer a0Var : this.f13786x) {
                if (!a0Var.mo8818e()) {
                    return;
                }
            }
        }
        this.f13785w.mo7015a();
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: e.j.a.a.m$c */
    /* loaded from: classes.dex */
    public static final class C4399c implements Comparable<C4399c> {

        /* renamed from: b */
        public final PlayerMessage f13792b;

        /* renamed from: c */
        public int f13793c;

        /* renamed from: d */
        public long f13794d;
        @Nullable

        /* renamed from: e */
        public Object f13795e;

        public C4399c(PlayerMessage yVar) {
            this.f13792b = yVar;
        }

        /* renamed from: a */
        public void m8356a(int i, long j, Object obj) {
            this.f13793c = i;
            this.f13794d = j;
            this.f13795e = obj;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C4399c cVar) {
            if ((this.f13795e == null) != (cVar.f13795e == null)) {
                return this.f13795e != null ? -1 : 1;
            }
            if (this.f13795e == null) {
                return 0;
            }
            int i = this.f13793c - cVar.f13793c;
            return i != 0 ? i : C4643i0.m6242b(this.f13794d, cVar.f13794d);
        }
    }

    /* renamed from: b */
    public void m8391b(PlaybackParameters uVar) {
        this.f13770h.mo6190a(4, uVar).sendToTarget();
    }

    /* renamed from: c */
    public final void m8382c(boolean z) {
        PlaybackInfo tVar = this.f13784v;
        if (tVar.f16061g != z) {
            this.f13784v = tVar.m6676a(z);
        }
    }

    /* renamed from: d */
    public final void m8379d(PlayerMessage yVar) throws ExoPlaybackException {
        if (yVar.m5947e() == -9223372036854775807L) {
            m8376e(yVar);
        } else if (this.f13785w == null || this.f13760D > 0) {
            this.f13780r.add(new C4399c(yVar));
        } else {
            C4399c cVar = new C4399c(yVar);
            if (m8413a(cVar)) {
                this.f13780r.add(cVar);
                Collections.sort(this.f13780r);
                return;
            }
            yVar.m5951a(false);
        }
    }

    /* renamed from: b */
    public Looper m8399b() {
        return this.f13771i.getLooper();
    }

    /* renamed from: f */
    public final void m8374f() {
        MediaPeriodHolder d = this.f13782t.m6980d();
        long b = d.m7700b();
        if (b == Long.MIN_VALUE) {
            m8382c(false);
            return;
        }
        boolean a = this.f13768f.mo7720a(m8420a(b), this.f13778p.mo6176b().f16113a);
        m8382c(a);
        if (a) {
            d.m7705a(this.f13762F);
        }
    }

    /* renamed from: a */
    public void m8422a(int i) {
        this.f13770h.mo6193a(12, i, 0).sendToTarget();
    }

    /* renamed from: b */
    public final void m8392b(MediaSource zVar, boolean z, boolean z2) {
        this.f13760D++;
        m8401a(true, z, z2);
        this.f13768f.onPrepared();
        this.f13785w = zVar;
        m8387c(2);
        zVar.mo7013a(this.f13773k, true, this, this.f13769g.mo6449a());
        this.f13770h.mo6194a(2);
    }

    /* renamed from: c */
    public final void m8384c(PlaybackParameters uVar) {
        this.f13778p.mo6177a(uVar);
    }

    @Override // p067e.p170j.p171a.p172a.PlayerMessage.AbstractC4667a
    /* renamed from: a */
    public synchronized void mo5940a(PlayerMessage yVar) {
        if (this.f13787y) {
            C4646o.m6182d("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            yVar.m5951a(false);
            return;
        }
        this.f13770h.mo6190a(14, yVar).sendToTarget();
    }

    /* renamed from: c */
    public /* synthetic */ void m8383c(PlayerMessage yVar) {
        try {
            m8390b(yVar);
        } catch (ExoPlaybackException e) {
            C4646o.m6187a("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public final void m8385c(MediaPeriod yVar) throws ExoPlaybackException {
        if (this.f13782t.m6997a(yVar)) {
            MediaPeriodHolder d = this.f13782t.m6980d();
            d.m7706a(this.f13778p.mo6176b().f16113a);
            m8418a(d.f14855i, d.f14856j);
            if (!this.f13782t.m6977g()) {
                m8397b(this.f13782t.m7005a().f14853g.f14864b);
                m8410a((MediaPeriodHolder) null);
            }
            m8374f();
        }
    }

    /* renamed from: e */
    public final void m8376e(PlayerMessage yVar) throws ExoPlaybackException {
        if (yVar.m5949c().getLooper() == this.f13770h.getLooper()) {
            m8390b(yVar);
            int i = this.f13784v.f16060f;
            if (i == 3 || i == 2) {
                this.f13770h.mo6194a(2);
                return;
            }
            return;
        }
        this.f13770h.mo6190a(15, yVar).sendToTarget();
    }

    /* renamed from: g */
    public final void m8370g(boolean z) throws ExoPlaybackException {
        this.f13759C = z;
        if (!this.f13782t.m6982b(z)) {
            m8389b(true);
        }
        m8403a(false);
    }

    /* renamed from: h */
    public final void m8369h() throws IOException {
        MediaPeriodHolder d = this.f13782t.m6980d();
        MediaPeriodHolder f = this.f13782t.m6978f();
        if (!(d == null || d.f14851e)) {
            if (f == null || f.f14854h == d) {
                for (Renderer a0Var : this.f13786x) {
                    if (!a0Var.mo8818e()) {
                        return;
                    }
                }
                d.f14847a.mo7021c();
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource.AbstractC4575b
    /* renamed from: a */
    public void mo7006a(MediaSource zVar, Timeline g0Var, Object obj) {
        this.f13770h.mo6190a(8, new C4398b(zVar, g0Var, obj)).sendToTarget();
    }

    /* renamed from: d */
    public final void m8381d() {
        m8387c(4);
        m8401a(false, true, false);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaPeriod.AbstractC4573a
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7016a(MediaPeriod yVar) {
        this.f13770h.mo6190a(9, yVar).sendToTarget();
    }

    /* renamed from: b */
    public final void m8398b(int i) throws ExoPlaybackException {
        this.f13758B = i;
        if (!this.f13782t.m7004a(i)) {
            m8389b(true);
        }
        m8403a(false);
    }

    /* renamed from: e */
    public final boolean m8377e() {
        MediaPeriodHolder qVar;
        MediaPeriodHolder e = this.f13782t.m6979e();
        long j = e.f14853g.f14866d;
        return j == -9223372036854775807L || this.f13784v.f16067m < j || ((qVar = e.f14854h) != null && (qVar.f14851e || qVar.f14853g.f14863a.m7008a()));
    }

    /* renamed from: a */
    public final void m8424a() throws ExoPlaybackException, IOException {
        Renderer[] a0VarArr;
        int i;
        long a = this.f13781s.mo6315a();
        m8358q();
        if (!this.f13782t.m6977g()) {
            m8369h();
            m8396b(a, 10L);
            return;
        }
        MediaPeriodHolder e = this.f13782t.m6979e();
        TraceUtil.m6311a("doSomeWork");
        m8357r();
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        e.f14847a.mo7026a(this.f13784v.f16067m - this.f13776n, this.f13777o);
        boolean z = true;
        boolean z2 = true;
        for (Renderer a0Var : this.f13786x) {
            a0Var.mo5978a(this.f13762F, elapsedRealtime);
            z2 = z2 && a0Var.mo5979a();
            boolean z3 = a0Var.isReady() || a0Var.mo5979a() || m8386c(a0Var);
            if (!z3) {
                a0Var.mo8814i();
            }
            z = z && z3;
        }
        if (!z) {
            m8369h();
        }
        long j = e.f14853g.f14866d;
        if (z2 && ((j == -9223372036854775807L || j <= this.f13784v.f16067m) && e.f14853g.f14868f)) {
            m8387c(4);
            m8359p();
        } else if (this.f13784v.f16060f == 2 && m8368h(z)) {
            m8387c(3);
            if (this.f13788z) {
                m8360o();
            }
        } else if (this.f13784v.f16060f == 3 && (this.f13786x.length != 0 ? !z : !m8377e())) {
            this.f13757A = this.f13788z;
            m8387c(2);
            m8359p();
        }
        if (this.f13784v.f16060f == 2) {
            for (Renderer a0Var2 : this.f13786x) {
                a0Var2.mo8814i();
            }
        }
        if ((this.f13788z && this.f13784v.f16060f == 3) || (i = this.f13784v.f16060f) == 2) {
            m8396b(a, 10L);
        } else if (this.f13786x.length == 0 || i == 4) {
            this.f13770h.mo6189b(2);
        } else {
            m8396b(a, 1000L);
        }
        TraceUtil.m6312a();
    }

    /* renamed from: b */
    public final void m8389b(boolean z) throws ExoPlaybackException {
        MediaSource.C4574a aVar = this.f13782t.m6979e().f14853g.f14863a;
        long a = m8408a(aVar, this.f13784v.f16067m, true);
        if (a != this.f13784v.f16067m) {
            PlaybackInfo tVar = this.f13784v;
            this.f13784v = tVar.m6677a(aVar, a, tVar.f16059e, m8388c());
            if (z) {
                this.f13779q.m8351b(4);
            }
        }
    }

    /* renamed from: c */
    public final boolean m8386c(Renderer a0Var) {
        MediaPeriodHolder qVar = this.f13782t.m6978f().f14854h;
        return qVar != null && qVar.f14851e && a0Var.mo8818e();
    }

    /* renamed from: c */
    public final long m8388c() {
        return m8420a(this.f13784v.f16065k);
    }

    /* renamed from: b */
    public final void m8396b(long j, long j2) {
        this.f13770h.mo6189b(2);
        this.f13770h.mo6191a(2, j + j2);
    }

    /* renamed from: b */
    public final void m8397b(long j) throws ExoPlaybackException {
        if (this.f13782t.m6977g()) {
            j = this.f13782t.m6979e().m7691d(j);
        }
        this.f13762F = j;
        this.f13778p.m8733a(this.f13762F);
        for (Renderer a0Var : this.f13786x) {
            a0Var.mo8825a(this.f13762F);
        }
    }

    /* renamed from: b */
    public final void m8390b(PlayerMessage yVar) throws ExoPlaybackException {
        if (!yVar.m5942j()) {
            try {
                yVar.m5946f().mo5939a(yVar.m5944h(), yVar.m5948d());
            } finally {
                yVar.m5951a(true);
            }
        }
    }

    /* renamed from: b */
    public final void m8395b(Renderer a0Var) throws ExoPlaybackException {
        if (a0Var.getState() == 2) {
            a0Var.stop();
        }
    }

    /* renamed from: b */
    public final void m8393b(MediaPeriod yVar) {
        if (this.f13782t.m6997a(yVar)) {
            this.f13782t.m7003a(this.f13762F);
            m8374f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[Catch: all -> 0x00de, TryCatch #0 {all -> 0x00de, blocks: (B:15:0x0058, B:17:0x005c, B:22:0x0065, B:23:0x006d, B:25:0x0077, B:29:0x0083, B:31:0x008d, B:33:0x009d, B:39:0x00b8, B:43:0x00c2, B:44:0x00c6), top: B:55:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d A[Catch: all -> 0x00de, TryCatch #0 {all -> 0x00de, blocks: (B:15:0x0058, B:17:0x005c, B:22:0x0065, B:23:0x006d, B:25:0x0077, B:29:0x0083, B:31:0x008d, B:33:0x009d, B:39:0x00b8, B:43:0x00c2, B:44:0x00c6), top: B:55:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8412a(C4401e eVar) throws ExoPlaybackException {
        long j;
        MediaSource.C4574a aVar;
        long j2;
        boolean z;
        long j3;
        long j4;
        boolean z2 = true;
        this.f13779q.m8354a(1);
        Pair<Object, Long> a = m8411a(eVar, true);
        try {
            if (a == null) {
                aVar = this.f13784v.m6675a(this.f13759C, this.f13774l);
                j2 = -9223372036854775807L;
                j = -9223372036854775807L;
            } else {
                Object obj = a.first;
                long longValue = ((Long) a.second).longValue();
                MediaSource.C4574a a2 = this.f13782t.m6988a(obj, longValue);
                if (a2.m7008a()) {
                    j2 = 0;
                    aVar = a2;
                    j = longValue;
                } else {
                    j2 = ((Long) a.second).longValue();
                    z = eVar.f13802c == -9223372036854775807L;
                    aVar = a2;
                    j = longValue;
                    if (this.f13785w != null && this.f13760D <= 0) {
                        if (j2 != -9223372036854775807L) {
                            m8387c(4);
                            m8401a(false, true, false);
                            j3 = j2;
                            this.f13784v = this.f13784v.m6677a(aVar, j3, j, m8388c());
                            if (!z) {
                                this.f13779q.m8351b(2);
                                return;
                            }
                            return;
                        }
                        if (aVar.equals(this.f13784v.f16057c)) {
                            MediaPeriodHolder e = this.f13782t.m6979e();
                            j4 = (e == null || j2 == 0) ? j2 : e.f14847a.mo7027a(j2, this.f13783u);
                            if (C.m8806b(j4) == C.m8806b(this.f13784v.f16067m)) {
                                j2 = this.f13784v.f16067m;
                                if (!z) {
                                    return;
                                }
                                return;
                            }
                        } else {
                            j4 = j2;
                        }
                        long a3 = m8409a(aVar, j4);
                        if (j2 == a3) {
                            z2 = false;
                        }
                        z |= z2;
                        j3 = a3;
                        this.f13784v = this.f13784v.m6677a(aVar, j3, j, m8388c());
                        if (!z) {
                        }
                    }
                    this.f13761E = eVar;
                    j3 = j2;
                    this.f13784v = this.f13784v.m6677a(aVar, j3, j, m8388c());
                    if (!z) {
                    }
                }
            }
            if (this.f13785w != null) {
                if (j2 != -9223372036854775807L) {
                }
            }
            this.f13761E = eVar;
            j3 = j2;
            this.f13784v = this.f13784v.m6677a(aVar, j3, j, m8388c());
            if (!z) {
            }
        } finally {
            this.f13784v = this.f13784v.m6677a(aVar, j2, j, m8388c());
            if (z) {
                this.f13779q.m8351b(2);
            }
        }
        z = true;
    }

    /* renamed from: a */
    public final long m8409a(MediaSource.C4574a aVar, long j) throws ExoPlaybackException {
        return m8408a(aVar, j, this.f13782t.m6979e() != this.f13782t.m6978f());
    }

    /* renamed from: a */
    public final long m8408a(MediaSource.C4574a aVar, long j, boolean z) throws ExoPlaybackException {
        m8359p();
        this.f13757A = false;
        m8387c(2);
        MediaPeriodHolder e = this.f13782t.m6979e();
        MediaPeriodHolder qVar = e;
        while (true) {
            if (qVar == null) {
                break;
            }
            if (aVar.equals(qVar.f14853g.f14863a) && qVar.f14851e) {
                this.f13782t.m7000a(qVar);
                break;
            }
            qVar = this.f13782t.m7005a();
        }
        if (e != qVar || z) {
            for (Renderer a0Var : this.f13786x) {
                m8417a(a0Var);
            }
            this.f13786x = new Renderer[0];
            e = null;
        }
        if (qVar != null) {
            m8410a(e);
            if (qVar.f14852f) {
                long a = qVar.f14847a.mo7028a(j);
                qVar.f14847a.mo7026a(a - this.f13776n, this.f13777o);
                j = a;
            }
            m8397b(j);
            m8374f();
        } else {
            this.f13782t.m6986a(true);
            this.f13784v = this.f13784v.m6681a(TrackGroupArray.f3517e, this.f13767e);
            m8397b(j);
        }
        m8403a(false);
        this.f13770h.mo6194a(2);
        return j;
    }

    /* renamed from: a */
    public final void m8416a(SeekParameters e0Var) {
        this.f13783u = e0Var;
    }

    /* renamed from: a */
    public final void m8402a(boolean z, boolean z2) {
        m8401a(true, z, z);
        this.f13779q.m8354a(this.f13760D + (z2 ? 1 : 0));
        this.f13760D = 0;
        this.f13768f.mo7714e();
        m8387c(1);
    }

    /* renamed from: a */
    public final void m8401a(boolean z, boolean z2, boolean z3) {
        MediaSource.C4574a aVar;
        MediaSource zVar;
        this.f13770h.mo6189b(2);
        this.f13757A = false;
        this.f13778p.m8728f();
        this.f13762F = 0L;
        for (Renderer a0Var : this.f13786x) {
            try {
                m8417a(a0Var);
            } catch (ExoPlaybackException | RuntimeException e) {
                C4646o.m6187a("ExoPlayerImplInternal", "Stop failed.", e);
            }
        }
        this.f13786x = new Renderer[0];
        this.f13782t.m6986a(!z2);
        m8382c(false);
        if (z2) {
            this.f13761E = null;
        }
        if (z3) {
            this.f13782t.m7001a(Timeline.f13412a);
            Iterator<C4399c> it = this.f13780r.iterator();
            while (it.hasNext()) {
                it.next().f13792b.m5951a(false);
            }
            this.f13780r.clear();
            this.f13763G = 0;
        }
        if (z2) {
            aVar = this.f13784v.m6675a(this.f13759C, this.f13774l);
        } else {
            aVar = this.f13784v.f16057c;
        }
        long j = -9223372036854775807L;
        long j2 = z2 ? -9223372036854775807L : this.f13784v.f16067m;
        if (!z2) {
            j = this.f13784v.f16059e;
        }
        Timeline g0Var = z3 ? Timeline.f13412a : this.f13784v.f16055a;
        Object obj = z3 ? null : this.f13784v.f16056b;
        PlaybackInfo tVar = this.f13784v;
        this.f13784v = new PlaybackInfo(g0Var, obj, aVar, j2, j, tVar.f16060f, false, z3 ? TrackGroupArray.f3517e : tVar.f16062h, z3 ? this.f13767e : this.f13784v.f16063i, aVar, j2, 0L, j2);
        if (z && (zVar = this.f13785w) != null) {
            zVar.mo7009a(this);
            this.f13785w = null;
        }
    }

    /* renamed from: a */
    public final boolean m8413a(C4399c cVar) {
        Object obj = cVar.f13795e;
        if (obj == null) {
            Pair<Object, Long> a = m8411a(new C4401e(cVar.f13792b.m5945g(), cVar.f13792b.m5943i(), C.m8807a(cVar.f13792b.m5947e())), false);
            if (a == null) {
                return false;
            }
            cVar.m8356a(this.f13784v.f16055a.mo7047a(a.first), ((Long) a.second).longValue(), a.first);
            return true;
        }
        int a2 = this.f13784v.f16055a.mo7047a(obj);
        if (a2 == -1) {
            return false;
        }
        cVar.f13793c = a2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[LOOP:1: B:26:0x0075->B:36:0x0097, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003b -> B:13:0x003c). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0074 -> B:26:0x0075). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8419a(long j, long j2) throws ExoPlaybackException {
        C4399c cVar;
        C4399c cVar2;
        long j3;
        int i;
        if (!this.f13780r.isEmpty() && !this.f13784v.f16057c.m7008a()) {
            if (this.f13784v.f16058d == j) {
                j--;
            }
            PlaybackInfo tVar = this.f13784v;
            int a = tVar.f16055a.mo7047a(tVar.f16057c.f15708a);
            int i2 = this.f13763G;
            if (i2 > 0) {
                cVar = this.f13780r.get(i2 - 1);
                while (cVar != null) {
                    int i3 = cVar.f13793c;
                    if (i3 <= a && (i3 != a || cVar.f13794d <= j)) {
                        break;
                    }
                    this.f13763G--;
                    int i4 = this.f13763G;
                    if (i4 > 0) {
                        cVar = this.f13780r.get(i4 - 1);
                    }
                }
                if (this.f13763G < this.f13780r.size()) {
                    cVar2 = this.f13780r.get(this.f13763G);
                    while (cVar2 != null && cVar2.f13795e != null) {
                        i = cVar2.f13793c;
                        if (i < a && (i != a || cVar2.f13794d > j)) {
                            break;
                        }
                        this.f13763G++;
                        if (this.f13763G >= this.f13780r.size()) {
                            cVar2 = this.f13780r.get(this.f13763G);
                        }
                    }
                    while (cVar2 != null && cVar2.f13795e != null && cVar2.f13793c == a) {
                        j3 = cVar2.f13794d;
                        if (j3 > j && j3 <= j2) {
                            m8376e(cVar2.f13792b);
                            if (cVar2.f13792b.m5950b() || cVar2.f13792b.m5942j()) {
                                this.f13780r.remove(this.f13763G);
                            } else {
                                this.f13763G++;
                            }
                            cVar2 = this.f13763G < this.f13780r.size() ? this.f13780r.get(this.f13763G) : null;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                cVar2 = null;
                while (cVar2 != null) {
                    i = cVar2.f13793c;
                    if (i < a) {
                    }
                    this.f13763G++;
                    if (this.f13763G >= this.f13780r.size()) {
                    }
                }
                while (cVar2 != null) {
                    j3 = cVar2.f13794d;
                    if (j3 > j) {
                        return;
                    }
                    return;
                }
            }
            cVar = null;
            while (cVar != null) {
            }
            if (this.f13763G < this.f13780r.size()) {
            }
            cVar2 = null;
            while (cVar2 != null) {
            }
            while (cVar2 != null) {
            }
        }
    }

    /* renamed from: a */
    public final void m8417a(Renderer a0Var) throws ExoPlaybackException {
        this.f13778p.m8732a(a0Var);
        m8395b(a0Var);
        a0Var.mo8819c();
    }

    /* renamed from: a */
    public final void m8423a(float f) {
        AbstractC4604f[] a;
        for (MediaPeriodHolder c = this.f13782t.m6981c(); c != null; c = c.f14854h) {
            TrackSelectorResult iVar = c.f14856j;
            if (iVar != null) {
                for (AbstractC4604f fVar : iVar.f16110c.m6636a()) {
                    if (fVar != null) {
                        fVar.mo6653a(f);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final void m8414a(C4398b bVar) throws ExoPlaybackException {
        if (bVar.f13789a == this.f13785w) {
            Timeline g0Var = this.f13784v.f16055a;
            Timeline g0Var2 = bVar.f13790b;
            Object obj = bVar.f13791c;
            this.f13782t.m7001a(g0Var2);
            this.f13784v = this.f13784v.m6680a(g0Var2, obj);
            m8361n();
            int i = this.f13760D;
            long j = 0;
            if (i > 0) {
                this.f13779q.m8354a(i);
                this.f13760D = 0;
                C4401e eVar = this.f13761E;
                if (eVar != null) {
                    try {
                        Pair<Object, Long> a = m8411a(eVar, true);
                        this.f13761E = null;
                        if (a == null) {
                            m8381d();
                            return;
                        }
                        Object obj2 = a.first;
                        long longValue = ((Long) a.second).longValue();
                        MediaSource.C4574a a2 = this.f13782t.m6988a(obj2, longValue);
                        this.f13784v = this.f13784v.m6678a(a2, a2.m7008a() ? 0L : longValue, longValue);
                    } catch (IllegalSeekPositionException e) {
                        this.f13784v = this.f13784v.m6678a(this.f13784v.m6675a(this.f13759C, this.f13774l), -9223372036854775807L, -9223372036854775807L);
                        throw e;
                    }
                } else if (this.f13784v.f16058d != -9223372036854775807L) {
                } else {
                    if (g0Var2.m8757c()) {
                        m8381d();
                        return;
                    }
                    Pair<Object, Long> a3 = m8415a(g0Var2, g0Var2.mo7046a(this.f13759C), -9223372036854775807L);
                    Object obj3 = a3.first;
                    long longValue2 = ((Long) a3.second).longValue();
                    MediaSource.C4574a a4 = this.f13782t.m6988a(obj3, longValue2);
                    this.f13784v = this.f13784v.m6678a(a4, a4.m7008a() ? 0L : longValue2, longValue2);
                }
            } else if (!g0Var.m8757c()) {
                MediaPeriodHolder c = this.f13782t.m6981c();
                PlaybackInfo tVar = this.f13784v;
                long j2 = tVar.f16059e;
                Object obj4 = c == null ? tVar.f16057c.f15708a : c.f14848b;
                if (g0Var2.mo7047a(obj4) == -1) {
                    Object a5 = m8404a(obj4, g0Var, g0Var2);
                    if (a5 == null) {
                        m8381d();
                        return;
                    }
                    Pair<Object, Long> a6 = m8415a(g0Var2, g0Var2.mo7122a(a5, this.f13775m).f13414b, -9223372036854775807L);
                    Object obj5 = a6.first;
                    long longValue3 = ((Long) a6.second).longValue();
                    MediaSource.C4574a a7 = this.f13782t.m6988a(obj5, longValue3);
                    if (c != null) {
                        while (true) {
                            c = c.f14854h;
                            if (c == null) {
                                break;
                            } else if (c.f14853g.f14863a.equals(a7)) {
                                c.f14853g = this.f13782t.m6992a(c.f14853g);
                            }
                        }
                    }
                    if (!a7.m7008a()) {
                        j = longValue3;
                    }
                    this.f13784v = this.f13784v.m6677a(a7, m8409a(a7, j), longValue3, m8388c());
                    return;
                }
                MediaSource.C4574a aVar = this.f13784v.f16057c;
                if (aVar.m7008a()) {
                    MediaSource.C4574a a8 = this.f13782t.m6988a(obj4, j2);
                    if (!a8.equals(aVar)) {
                        if (!a8.m7008a()) {
                            j = j2;
                        }
                        this.f13784v = this.f13784v.m6677a(a8, m8409a(a8, j), j2, m8388c());
                        return;
                    }
                }
                if (!this.f13782t.m6995a(aVar, this.f13762F)) {
                    m8389b(false);
                }
                m8403a(false);
            } else if (!g0Var2.m8757c()) {
                Pair<Object, Long> a9 = m8415a(g0Var2, g0Var2.mo7046a(this.f13759C), -9223372036854775807L);
                Object obj6 = a9.first;
                long longValue4 = ((Long) a9.second).longValue();
                MediaSource.C4574a a10 = this.f13782t.m6988a(obj6, longValue4);
                this.f13784v = this.f13784v.m6678a(a10, a10.m7008a() ? 0L : longValue4, longValue4);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public final Object m8404a(Object obj, Timeline g0Var, Timeline g0Var2) {
        int a = g0Var.mo7047a(obj);
        int a2 = g0Var.mo7037a();
        int i = a;
        int i2 = -1;
        for (int i3 = 0; i3 < a2 && i2 == -1; i3++) {
            i = g0Var.m8763a(i, this.f13775m, this.f13774l, this.f13758B, this.f13759C);
            if (i == -1) {
                break;
            }
            i2 = g0Var2.mo7047a(g0Var.mo7050a(i));
        }
        if (i2 == -1) {
            return null;
        }
        return g0Var2.mo7050a(i2);
    }

    /* renamed from: a */
    public final Pair<Object, Long> m8411a(C4401e eVar, boolean z) {
        int a;
        Timeline g0Var = this.f13784v.f16055a;
        Timeline g0Var2 = eVar.f13800a;
        if (g0Var.m8757c()) {
            return null;
        }
        if (g0Var2.m8757c()) {
            g0Var2 = g0Var;
        }
        try {
            Pair<Object, Long> a2 = g0Var2.m8760a(this.f13774l, this.f13775m, eVar.f13801b, eVar.f13802c);
            if (g0Var == g0Var2 || (a = g0Var.mo7047a(a2.first)) != -1) {
                return a2;
            }
            if (!z || m8404a(a2.first, g0Var2, g0Var) == null) {
                return null;
            }
            return m8415a(g0Var, g0Var.m8764a(a, this.f13775m).f13414b, -9223372036854775807L);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalSeekPositionException(g0Var, eVar.f13801b, eVar.f13802c);
        }
    }

    /* renamed from: a */
    public final Pair<Object, Long> m8415a(Timeline g0Var, int i, long j) {
        return g0Var.m8760a(this.f13774l, this.f13775m, i, j);
    }

    /* renamed from: a */
    public final void m8405a(PlaybackParameters uVar) throws ExoPlaybackException {
        Renderer[] a0VarArr;
        this.f13772j.obtainMessage(1, uVar).sendToTarget();
        m8423a(uVar.f16113a);
        for (Renderer a0Var : this.f13764b) {
            if (a0Var != null) {
                a0Var.mo8827a(uVar.f16113a);
            }
        }
    }

    /* renamed from: a */
    public final void m8410a(@Nullable MediaPeriodHolder qVar) throws ExoPlaybackException {
        MediaPeriodHolder e = this.f13782t.m6979e();
        if (e != null && qVar != e) {
            boolean[] zArr = new boolean[this.f13764b.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                Renderer[] a0VarArr = this.f13764b;
                if (i < a0VarArr.length) {
                    Renderer a0Var = a0VarArr[i];
                    zArr[i] = a0Var.getState() != 0;
                    if (e.f14856j.m6630a(i)) {
                        i2++;
                    }
                    if (zArr[i] && (!e.f14856j.m6630a(i) || (a0Var.mo8813j() && a0Var.mo8815h() == qVar.f14849c[i]))) {
                        m8417a(a0Var);
                    }
                    i++;
                } else {
                    this.f13784v = this.f13784v.m6681a(e.f14855i, e.f14856j);
                    m8400a(zArr, i2);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public final void m8400a(boolean[] zArr, int i) throws ExoPlaybackException {
        this.f13786x = new Renderer[i];
        MediaPeriodHolder e = this.f13782t.m6979e();
        int i2 = 0;
        for (int i3 = 0; i3 < this.f13764b.length; i3++) {
            if (e.f14856j.m6630a(i3)) {
                i2++;
                m8421a(i3, zArr[i3], i2);
            }
        }
    }

    /* renamed from: a */
    public final void m8421a(int i, boolean z, int i2) throws ExoPlaybackException {
        MediaPeriodHolder e = this.f13782t.m6979e();
        Renderer a0Var = this.f13764b[i];
        this.f13786x[i2] = a0Var;
        if (a0Var.getState() == 0) {
            TrackSelectorResult iVar = e.f14856j;
            RendererConfiguration c0Var = iVar.f16109b[i];
            Format[] a = m8406a(iVar.f16110c.m6635a(i));
            boolean z2 = this.f13788z && this.f13784v.f16060f == 3;
            a0Var.mo8824a(c0Var, a, e.f14849c[i], this.f13762F, !z && z2, e.m7695c());
            this.f13778p.m8731b(a0Var);
            if (z2) {
                a0Var.start();
            }
        }
    }

    /* renamed from: a */
    public final void m8403a(boolean z) {
        MediaPeriodHolder d = this.f13782t.m6980d();
        MediaSource.C4574a aVar = d == null ? this.f13784v.f16057c : d.f14853g.f14863a;
        boolean z2 = !this.f13784v.f16064j.equals(aVar);
        if (z2) {
            this.f13784v = this.f13784v.m6679a(aVar);
        }
        PlaybackInfo tVar = this.f13784v;
        tVar.f16065k = d == null ? tVar.f16067m : d.m7707a();
        this.f13784v.f16066l = m8388c();
        if ((z2 || z) && d != null && d.f14851e) {
            m8418a(d.f14855i, d.f14856j);
        }
    }

    /* renamed from: a */
    public final long m8420a(long j) {
        MediaPeriodHolder d = this.f13782t.m6980d();
        if (d == null) {
            return 0L;
        }
        return j - d.m7694c(this.f13762F);
    }

    /* renamed from: a */
    public final void m8418a(TrackGroupArray trackGroupArray, TrackSelectorResult iVar) {
        this.f13768f.mo7718a(this.f13764b, trackGroupArray, iVar.f16110c);
    }

    /* renamed from: a */
    public static Format[] m8406a(AbstractC4604f fVar) {
        int length = fVar != null ? fVar.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i = 0; i < length; i++) {
            formatArr[i] = fVar.mo6652a(i);
        }
        return formatArr;
    }
}
