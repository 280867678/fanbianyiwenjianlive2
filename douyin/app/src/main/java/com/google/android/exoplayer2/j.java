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
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.f;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.trackselection.h;
import com.google.android.exoplayer2.trackselection.i;
import com.google.android.exoplayer2.u;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ExoPlayerImplInternal.java */
/* loaded from: classes.dex */
public final class j implements Handler.Callback, r.a, h.a, s.b, f.a, u.a {
    private static final String T0 = "ExoPlayerImplInternal";
    public static final int U0 = 0;
    public static final int V0 = 1;
    public static final int W0 = 2;
    private static final int X0 = 0;
    private static final int Y0 = 1;
    private static final int Z0 = 2;
    private static final int a1 = 3;
    private static final int b1 = 4;
    private static final int c1 = 5;
    private static final int d1 = 6;
    private static final int e1 = 7;
    private static final int f1 = 8;
    private static final int g1 = 9;
    private static final int h1 = 10;
    private static final int i1 = 11;
    private static final int j1 = 12;
    private static final int k1 = 13;
    private static final int l1 = 14;
    private static final int m1 = 15;
    private static final int n1 = 10;
    private static final int o1 = 10;
    private static final int p1 = 1000;
    private final boolean A0;
    private final f B0;
    private final ArrayList<c> D0;
    private final com.google.android.exoplayer2.util.c E0;
    private PlaybackInfo H0;
    private s I0;
    private Renderer[] J0;
    private boolean K0;
    private boolean L0;
    private boolean M0;
    private int N0;
    private boolean O0;
    private int P0;
    private e Q0;
    private long R0;
    private int S0;
    private final Renderer[] o0;
    private final v[] p0;
    private final h q0;
    private final i r0;
    private final m s0;
    private final com.google.android.exoplayer2.util.j t0;
    private final HandlerThread u0;
    private final Handler v0;
    private final g w0;
    private final a0.c x0;
    private final a0.b y0;
    private final long z0;
    private final p F0 = new p();
    private y G0 = y.g;
    private final d C0 = new d(null);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ u o0;

        a(u uVar) {
            this.o0 = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j.this.b(this.o0);
            } catch (ExoPlaybackException e) {
                Log.e(j.T0, "Unexpected error delivering message on external thread.", e);
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final s f4933a;

        /* renamed from: b  reason: collision with root package name */
        public final a0 f4934b;

        /* renamed from: c  reason: collision with root package name */
        public final Object f4935c;

        public b(s sVar, a0 a0Var, Object obj) {
            this.f4933a = sVar;
            this.f4934b = a0Var;
            this.f4935c = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private PlaybackInfo f4936a;

        /* renamed from: b  reason: collision with root package name */
        private int f4937b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f4938c;

        /* renamed from: d  reason: collision with root package name */
        private int f4939d;

        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        public boolean a(PlaybackInfo rVar) {
            return rVar != this.f4936a || this.f4937b > 0 || this.f4938c;
        }

        public void b(PlaybackInfo rVar) {
            this.f4936a = rVar;
            this.f4937b = 0;
            this.f4938c = false;
        }

        public void a(int i) {
            this.f4937b += i;
        }

        public void b(int i) {
            boolean z = true;
            if (!this.f4938c || this.f4939d == 4) {
                this.f4938c = true;
                this.f4939d = i;
                return;
            }
            if (i != 4) {
                z = false;
            }
            com.google.android.exoplayer2.util.a.a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final a0 f4940a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4941b;

        /* renamed from: c  reason: collision with root package name */
        public final long f4942c;

        public e(a0 a0Var, int i, long j) {
            this.f4940a = a0Var;
            this.f4941b = i;
            this.f4942c = j;
        }
    }

    public j(Renderer[] rendererArr, h hVar, i iVar, m mVar, boolean z, int i, boolean z2, Handler handler, g gVar, com.google.android.exoplayer2.util.c cVar) {
        this.o0 = rendererArr;
        this.q0 = hVar;
        this.r0 = iVar;
        this.s0 = mVar;
        this.L0 = z;
        this.N0 = i;
        this.O0 = z2;
        this.v0 = handler;
        this.w0 = gVar;
        this.E0 = cVar;
        this.z0 = mVar.c();
        this.A0 = mVar.b();
        this.H0 = new PlaybackInfo(a0.f4443a, C.f4435b, TrackGroupArray.r0, iVar);
        this.p0 = new v[rendererArr.length];
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            rendererArr[i2].a(i2);
            this.p0[i2] = rendererArr[i2].h();
        }
        this.B0 = new f(this, cVar);
        this.D0 = new ArrayList<>();
        this.J0 = new Renderer[0];
        this.x0 = new a0.c();
        this.y0 = new a0.b();
        hVar.a((h.a) this);
        this.u0 = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.u0.start();
        this.t0 = cVar.a(this.u0.getLooper(), this);
    }

    private void d(boolean z) throws ExoPlaybackException {
        s.a aVar = this.F0.e().h.f4988a;
        long a2 = a(aVar, this.H0.j, true);
        if (a2 != this.H0.j) {
            PlaybackInfo rVar = this.H0;
            this.H0 = rVar.a(aVar, a2, rVar.e);
            if (z) {
                this.C0.b(4);
            }
        }
    }

    private void e(boolean z) {
        PlaybackInfo rVar = this.H0;
        if (rVar.g != z) {
            this.H0 = rVar.a(z);
        }
    }

    private void f(boolean z) throws ExoPlaybackException {
        this.M0 = false;
        this.L0 = z;
        if (!z) {
            p();
            r();
            return;
        }
        int i = this.H0.f;
        if (i == 3) {
            o();
            this.t0.b(2);
        } else if (i == 2) {
            this.t0.b(2);
        }
    }

    private void g(boolean z) throws ExoPlaybackException {
        this.O0 = z;
        if (!this.F0.b(z)) {
            d(true);
        }
    }

    private boolean h(boolean z) {
        if (this.J0.length == 0) {
            return g();
        }
        if (!z) {
            return false;
        }
        if (!this.H0.g) {
            return true;
        }
        n d2 = this.F0.d();
        long a2 = d2.a(!d2.h.g);
        return a2 == Long.MIN_VALUE || this.s0.a(a2 - d2.c(this.R0), this.B0.c().f5041a, this.M0);
    }

    private void i() {
        if (this.C0.a(this.H0)) {
            this.v0.obtainMessage(0, this.C0.f4937b, this.C0.f4938c ? this.C0.f4939d : -1, this.H0).sendToTarget();
            this.C0.b(this.H0);
        }
    }

    private void j() throws IOException {
        n d2 = this.F0.d();
        n f = this.F0.f();
        if (!(d2 == null || d2.f)) {
            if (f == null || f.i == d2) {
                for (Renderer renderer : this.J0) {
                    if (!renderer.f()) {
                        return;
                    }
                }
                d2.f4984a.c();
            }
        }
    }

    private void k() throws IOException {
        this.F0.a(this.R0);
        if (this.F0.h()) {
            o a2 = this.F0.a(this.R0, this.H0);
            if (a2 == null) {
                this.I0.a();
                return;
            }
            this.F0.a(this.p0, this.q0, this.s0.e(), this.I0, this.H0.f5037a.a(a2.f4988a.f5281a, this.y0, true).f4445b, a2).a(this, a2.f4989b);
            e(true);
        }
    }

    private void l() {
        a(true, true, true);
        this.s0.d();
        c(1);
        this.u0.quit();
        synchronized (this) {
            this.K0 = true;
            notifyAll();
        }
    }

    private void m() throws ExoPlaybackException {
        if (this.F0.g()) {
            float f = this.B0.c().f5041a;
            n f2 = this.F0.f();
            boolean z = true;
            for (n e2 = this.F0.e(); e2 != null && e2.f; e2 = e2.i) {
                if (e2.b(f)) {
                    if (z) {
                        n e3 = this.F0.e();
                        boolean a2 = this.F0.a(e3);
                        boolean[] zArr = new boolean[this.o0.length];
                        long a3 = e3.a(this.H0.j, a2, zArr);
                        a(e3.j, e3.k);
                        PlaybackInfo rVar = this.H0;
                        if (!(rVar.f == 4 || a3 == rVar.j)) {
                            PlaybackInfo rVar2 = this.H0;
                            this.H0 = rVar2.a(rVar2.f5039c, a3, rVar2.e);
                            this.C0.b(4);
                            a(a3);
                        }
                        boolean[] zArr2 = new boolean[this.o0.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            Renderer[] rendererArr = this.o0;
                            if (i >= rendererArr.length) {
                                break;
                            }
                            Renderer renderer = rendererArr[i];
                            zArr2[i] = renderer.getState() != 0;
                            x xVar = e3.f4986c[i];
                            if (xVar != null) {
                                i2++;
                            }
                            if (zArr2[i]) {
                                if (xVar != renderer.i()) {
                                    a(renderer);
                                } else if (zArr[i]) {
                                    renderer.a(this.R0);
                                }
                            }
                            i++;
                        }
                        this.H0 = this.H0.a(e3.j, e3.k);
                        a(zArr2, i2);
                    } else {
                        this.F0.a(e2);
                        if (e2.f) {
                            e2.a(Math.max(e2.h.f4989b, e2.c(this.R0)), false);
                            a(e2.j, e2.k);
                        }
                    }
                    if (this.H0.f != 4) {
                        h();
                        r();
                        this.t0.b(2);
                        return;
                    }
                    return;
                }
                if (e2 == f2) {
                    z = false;
                }
            }
        }
    }

    private void n() {
        for (int size = this.D0.size() - 1; size >= 0; size--) {
            if (!a(this.D0.get(size))) {
                this.D0.get(size).o0.a(false);
                this.D0.remove(size);
            }
        }
        Collections.sort(this.D0);
    }

    private void o() throws ExoPlaybackException {
        this.M0 = false;
        this.B0.b();
        for (Renderer renderer : this.J0) {
            renderer.start();
        }
    }

    private void p() throws ExoPlaybackException {
        this.B0.d();
        for (Renderer renderer : this.J0) {
            b(renderer);
        }
    }

    private void q() throws ExoPlaybackException, IOException {
        s sVar = this.I0;
        if (sVar != null) {
            if (this.P0 > 0) {
                sVar.a();
                return;
            }
            k();
            n d2 = this.F0.d();
            int i = 0;
            if (d2 == null || d2.d()) {
                e(false);
            } else if (!this.H0.g) {
                h();
            }
            if (this.F0.g()) {
                n e2 = this.F0.e();
                n f = this.F0.f();
                boolean z = false;
                while (this.L0 && e2 != f && this.R0 >= e2.i.e) {
                    if (z) {
                        i();
                    }
                    int i2 = e2.h.f ? 0 : 3;
                    n a2 = this.F0.a();
                    a(e2);
                    PlaybackInfo rVar = this.H0;
                    o oVar = a2.h;
                    this.H0 = rVar.a(oVar.f4988a, oVar.f4989b, oVar.f4991d);
                    this.C0.b(i2);
                    r();
                    e2 = a2;
                    z = true;
                }
                if (f.h.g) {
                    while (true) {
                        Renderer[] rendererArr = this.o0;
                        if (i < rendererArr.length) {
                            Renderer renderer = rendererArr[i];
                            x xVar = f.f4986c[i];
                            if (xVar != null && renderer.i() == xVar && renderer.f()) {
                                renderer.g();
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    n nVar = f.i;
                    if (nVar != null && nVar.f) {
                        int i3 = 0;
                        while (true) {
                            Renderer[] rendererArr2 = this.o0;
                            if (i3 < rendererArr2.length) {
                                Renderer renderer2 = rendererArr2[i3];
                                x xVar2 = f.f4986c[i3];
                                if (renderer2.i() != xVar2) {
                                    return;
                                }
                                if (xVar2 == null || renderer2.f()) {
                                    i3++;
                                } else {
                                    return;
                                }
                            } else {
                                i iVar = f.k;
                                n b2 = this.F0.b();
                                i iVar2 = b2.k;
                                boolean z2 = b2.f4984a.d() != C.f4435b;
                                int i4 = 0;
                                while (true) {
                                    Renderer[] rendererArr3 = this.o0;
                                    if (i4 < rendererArr3.length) {
                                        Renderer renderer3 = rendererArr3[i4];
                                        if (iVar.a(i4)) {
                                            if (z2) {
                                                renderer3.g();
                                            } else if (!renderer3.k()) {
                                                com.google.android.exoplayer2.trackselection.f a3 = iVar2.f5470c.a(i4);
                                                boolean a4 = iVar2.a(i4);
                                                boolean z3 = this.p0[i4].d() == 5;
                                                w wVar = iVar.f5469b[i4];
                                                w wVar2 = iVar2.f5469b[i4];
                                                if (!a4 || !wVar2.equals(wVar) || z3) {
                                                    renderer3.g();
                                                } else {
                                                    renderer3.a(a(a3), b2.f4986c[i4], b2.c());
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
    }

    private void r() throws ExoPlaybackException {
        if (this.F0.g()) {
            n e2 = this.F0.e();
            long d2 = e2.f4984a.d();
            if (d2 != C.f4435b) {
                a(d2);
                if (d2 != this.H0.j) {
                    PlaybackInfo rVar = this.H0;
                    this.H0 = rVar.a(rVar.f5039c, d2, rVar.e);
                    this.C0.b(4);
                }
            } else {
                this.R0 = this.B0.e();
                long c2 = e2.c(this.R0);
                a(this.H0.j, c2);
                this.H0.j = c2;
            }
            this.H0.k = this.J0.length == 0 ? e2.h.e : e2.a(true);
        }
    }

    public void b(boolean z) {
        this.t0.a(13, z ? 1 : 0, 0).sendToTarget();
    }

    public void c(boolean z) {
        this.t0.a(6, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    b((s) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    f(message.arg1 != 0);
                    break;
                case 2:
                    d();
                    break;
                case 3:
                    a((e) message.obj);
                    break;
                case 4:
                    c((s) message.obj);
                    break;
                case 5:
                    b((y) message.obj);
                    break;
                case 6:
                    a(message.arg1 != 0, true);
                    break;
                case 7:
                    l();
                    return true;
                case 8:
                    a((b) message.obj);
                    break;
                case 9:
                    d((r) message.obj);
                    break;
                case 10:
                    c((r) message.obj);
                    break;
                case 11:
                    m();
                    break;
                case 12:
                    b(message.arg1);
                    break;
                case 13:
                    g(message.arg1 != 0);
                    break;
                case 14:
                    c((u) message.obj);
                    break;
                case 15:
                    e((u) message.obj);
                    break;
                default:
                    return false;
            }
            i();
        } catch (ExoPlaybackException e2) {
            Log.e(T0, "Playback error.", e2);
            a(false, false);
            this.v0.obtainMessage(2, e2).sendToTarget();
            i();
        } catch (IOException e3) {
            Log.e(T0, "Source error.", e3);
            a(false, false);
            this.v0.obtainMessage(2, ExoPlaybackException.createForSource(e3)).sendToTarget();
            i();
        } catch (RuntimeException e4) {
            Log.e(T0, "Internal runtime error.", e4);
            a(false, false);
            this.v0.obtainMessage(2, ExoPlaybackException.a(e4)).sendToTarget();
            i();
        }
        return true;
    }

    public void b(s sVar) {
        this.t0.a(4, sVar).sendToTarget();
    }

    public synchronized void c() {
        if (!this.K0) {
            this.t0.b(7);
            boolean z = false;
            while (!this.K0) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class c implements Comparable<c> {
        public final u o0;
        public int p0;
        public long q0;
        @Nullable
        public Object r0;

        public c(u uVar) {
            this.o0 = uVar;
        }

        public void a(int i, long j, Object obj) {
            this.p0 = i;
            this.q0 = j;
            this.r0 = obj;
        }

        /* renamed from: a */
        public int compareTo(@NonNull c cVar) {
            if ((this.r0 == null) != (cVar.r0 == null)) {
                return this.r0 != null ? -1 : 1;
            }
            if (this.r0 == null) {
                return 0;
            }
            int i = this.p0 - cVar.p0;
            return i != 0 ? i : b0.b(this.q0, cVar.q0);
        }
    }

    private int e() {
        a0 a0Var = this.H0.f5037a;
        if (a0Var.c()) {
            return 0;
        }
        return a0Var.a(a0Var.a(this.O0), this.x0).f;
    }

    public void a(s sVar, boolean z, boolean z2) {
        this.t0.a(0, z ? 1 : 0, z2 ? 1 : 0, sVar).sendToTarget();
    }

    public Looper b() {
        return this.u0.getLooper();
    }

    private boolean g() {
        n nVar;
        n e2 = this.F0.e();
        long j = e2.h.e;
        return j == C.f4435b || this.H0.j < j || ((nVar = e2.i) != null && (nVar.f || nVar.h.f4988a.a()));
    }

    /* renamed from: b */
    public void a(r rVar) {
        this.t0.a(10, rVar).sendToTarget();
    }

    private void b(s sVar, boolean z, boolean z2) {
        this.P0++;
        a(true, z, z2);
        this.s0.a();
        this.I0 = sVar;
        c(2);
        sVar.a(this.w0, true, this);
        this.t0.b(2);
    }

    private void e(u uVar) {
        uVar.d().post(new a(uVar));
    }

    public void a(boolean z) {
        this.t0.a(1, z ? 1 : 0, 0).sendToTarget();
    }

    public void a(int i) {
        this.t0.a(12, i, 0).sendToTarget();
    }

    private void d() throws ExoPlaybackException, IOException {
        Renderer[] rendererArr;
        int i;
        long b2 = this.E0.b();
        q();
        if (!this.F0.g()) {
            j();
            b(b2, 10L);
            return;
        }
        n e2 = this.F0.e();
        z.a("doSomeWork");
        r();
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        e2.f4984a.a(this.H0.j - this.z0, this.A0);
        boolean z = true;
        boolean z2 = true;
        for (Renderer renderer : this.J0) {
            renderer.a(this.R0, elapsedRealtime);
            z2 = z2 && renderer.b();
            boolean z3 = renderer.isReady() || renderer.b() || c(renderer);
            if (!z3) {
                renderer.j();
            }
            z = z && z3;
        }
        if (!z) {
            j();
        }
        long j = e2.h.e;
        if (z2 && ((j == C.f4435b || j <= this.H0.j) && e2.h.g)) {
            c(4);
            p();
        } else if (this.H0.f == 2 && h(z)) {
            c(3);
            if (this.L0) {
                o();
            }
        } else if (this.H0.f == 3 && (this.J0.length != 0 ? !z : !g())) {
            this.M0 = this.L0;
            c(2);
            p();
        }
        if (this.H0.f == 2) {
            for (Renderer renderer2 : this.J0) {
                renderer2.j();
            }
        }
        if ((this.L0 && this.H0.f == 3) || (i = this.H0.f) == 2) {
            b(b2, 10L);
        } else if (this.J0.length == 0 || i == 4) {
            this.t0.c(2);
        } else {
            b(b2, 1000L);
        }
        z.a();
    }

    public void a(a0 a0Var, int i, long j) {
        this.t0.a(3, new e(a0Var, i, j)).sendToTarget();
    }

    private void c(int i) {
        PlaybackInfo rVar = this.H0;
        if (rVar.f != i) {
            this.H0 = rVar.b(i);
        }
    }

    private void f() {
        c(4);
        a(false, true, false);
    }

    private void h() {
        n d2 = this.F0.d();
        long b2 = d2.b();
        if (b2 == Long.MIN_VALUE) {
            e(false);
            return;
        }
        boolean a2 = this.s0.a(b2 - d2.c(this.R0), this.B0.c().f5041a);
        e(a2);
        if (a2) {
            d2.a(this.R0);
        }
    }

    public void a(y yVar) {
        this.t0.a(5, yVar).sendToTarget();
    }

    private void c(s sVar) {
        this.B0.a(sVar);
    }

    @Override // com.google.android.exoplayer2.u.a
    public synchronized void a(u uVar) {
        if (this.K0) {
            Log.w(T0, "Ignoring messages sent after release.");
            uVar.a(false);
            return;
        }
        this.t0.a(14, uVar).sendToTarget();
    }

    private void b(int i) throws ExoPlaybackException {
        this.N0 = i;
        if (!this.F0.a(i)) {
            d(true);
        }
    }

    private void c(u uVar) throws ExoPlaybackException {
        if (uVar.f() == C.f4435b) {
            d(uVar);
        } else if (this.I0 == null || this.P0 > 0) {
            this.D0.add(new c(uVar));
        } else {
            c cVar = new c(uVar);
            if (a(cVar)) {
                this.D0.add(cVar);
                Collections.sort(this.D0);
                return;
            }
            uVar.a(false);
        }
    }

    private void b(long j, long j2) {
        this.t0.c(2);
        this.t0.a(2, j + j2);
    }

    private void b(y yVar) {
        this.G0 = yVar;
    }

    @Override // com.google.android.exoplayer2.source.s.b
    public void a(s sVar, a0 a0Var, Object obj) {
        this.t0.a(8, new b(sVar, a0Var, obj)).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(u uVar) throws ExoPlaybackException {
        if (!uVar.k()) {
            try {
                uVar.g().a(uVar.i(), uVar.e());
            } finally {
                uVar.a(true);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.r.a
    public void a(r rVar) {
        this.t0.a(9, rVar).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.trackselection.h.a
    public void a() {
        this.t0.b(11);
    }

    private void b(Renderer renderer) throws ExoPlaybackException {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    private void c(r rVar) {
        if (this.F0.a(rVar)) {
            this.F0.a(this.R0);
            h();
        }
    }

    @Override // com.google.android.exoplayer2.f.a
    public void a(s sVar) {
        this.v0.obtainMessage(1, sVar).sendToTarget();
        a(sVar.f5041a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[Catch: all -> 0x00db, TryCatch #0 {all -> 0x00db, blocks: (B:15:0x005d, B:17:0x0061, B:22:0x006a, B:23:0x0072, B:25:0x007c, B:29:0x0088, B:31:0x0092, B:33:0x00a2, B:39:0x00b9, B:43:0x00c3, B:44:0x00c7), top: B:55:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072 A[Catch: all -> 0x00db, TryCatch #0 {all -> 0x00db, blocks: (B:15:0x005d, B:17:0x0061, B:22:0x006a, B:23:0x0072, B:25:0x007c, B:29:0x0088, B:31:0x0092, B:33:0x00a2, B:39:0x00b9, B:43:0x00c3, B:44:0x00c7), top: B:55:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.google.android.exoplayer2.j.e r21) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.j.a(com.google.android.exoplayer2.j$e):void");
    }

    private Pair<Integer, Long> b(a0 a0Var, int i, long j) {
        return a0Var.a(this.x0, this.y0, i, j);
    }

    private boolean c(Renderer renderer) {
        n nVar = this.F0.f().i;
        return nVar != null && nVar.f && renderer.f();
    }

    private void d(u uVar) throws ExoPlaybackException {
        if (uVar.d().getLooper() == this.t0.a()) {
            b(uVar);
            int i = this.H0.f;
            if (i == 3 || i == 2) {
                this.t0.b(2);
                return;
            }
            return;
        }
        this.t0.a(15, uVar).sendToTarget();
    }

    private long a(s.a aVar, long j) throws ExoPlaybackException {
        return a(aVar, j, this.F0.e() != this.F0.f());
    }

    private long a(s.a aVar, long j, boolean z) throws ExoPlaybackException {
        p();
        this.M0 = false;
        c(2);
        n e2 = this.F0.e();
        n nVar = e2;
        while (true) {
            if (nVar == null) {
                break;
            } else if (a(aVar, j, nVar)) {
                this.F0.a(nVar);
                break;
            } else {
                nVar = this.F0.a();
            }
        }
        if (e2 != nVar || z) {
            for (Renderer renderer : this.J0) {
                a(renderer);
            }
            this.J0 = new Renderer[0];
            e2 = null;
        }
        if (nVar != null) {
            a(e2);
            if (nVar.g) {
                long a2 = nVar.f4984a.a(j);
                nVar.f4984a.a(a2 - this.z0, this.A0);
                j = a2;
            }
            a(j);
            h();
        } else {
            this.F0.a(true);
            a(j);
        }
        this.t0.b(2);
        return j;
    }

    private void d(r rVar) throws ExoPlaybackException {
        if (this.F0.a(rVar)) {
            n d2 = this.F0.d();
            d2.a(this.B0.c().f5041a);
            a(d2.j, d2.k);
            if (!this.F0.g()) {
                a(this.F0.a().h.f4989b);
                a((n) null);
            }
            h();
        }
    }

    private boolean a(s.a aVar, long j, n nVar) {
        if (!aVar.equals(nVar.h.f4988a) || !nVar.f) {
            return false;
        }
        this.H0.f5037a.a(nVar.h.f4988a.f5281a, this.y0);
        int a2 = this.y0.a(j);
        return a2 == -1 || this.y0.b(a2) == nVar.h.f4990c;
    }

    private void a(long j) throws ExoPlaybackException {
        if (this.F0.g()) {
            j = this.F0.e().d(j);
        }
        this.R0 = j;
        this.B0.a(this.R0);
        for (Renderer renderer : this.J0) {
            renderer.a(this.R0);
        }
    }

    private void a(boolean z, boolean z2) {
        a(true, z, z);
        this.C0.a(this.P0 + (z2 ? 1 : 0));
        this.P0 = 0;
        this.s0.f();
        c(1);
    }

    private void a(boolean z, boolean z2, boolean z3) {
        s.a aVar;
        s sVar;
        this.t0.c(2);
        this.M0 = false;
        this.B0.d();
        this.R0 = 0L;
        for (Renderer renderer : this.J0) {
            try {
                a(renderer);
            } catch (ExoPlaybackException | RuntimeException e2) {
                Log.e(T0, "Stop failed.", e2);
            }
        }
        this.J0 = new Renderer[0];
        this.F0.a(!z2);
        e(false);
        if (z2) {
            this.Q0 = null;
        }
        if (z3) {
            this.F0.a(a0.f4443a);
            Iterator<c> it = this.D0.iterator();
            while (it.hasNext()) {
                it.next().o0.a(false);
            }
            this.D0.clear();
            this.S0 = 0;
        }
        a0 a0Var = z3 ? a0.f4443a : this.H0.f5037a;
        Object obj = z3 ? null : this.H0.f5038b;
        if (z2) {
            aVar = new s.a(e());
        } else {
            aVar = this.H0.f5039c;
        }
        long j = C.f4435b;
        long j2 = z2 ? -9223372036854775807L : this.H0.j;
        if (!z2) {
            j = this.H0.e;
        }
        PlaybackInfo rVar = this.H0;
        this.H0 = new PlaybackInfo(a0Var, obj, aVar, j2, j, rVar.f, false, z3 ? TrackGroupArray.r0 : rVar.h, z3 ? this.r0 : this.H0.i);
        if (z && (sVar = this.I0) != null) {
            sVar.a(this);
            this.I0 = null;
        }
    }

    private boolean a(c cVar) {
        Object obj = cVar.r0;
        if (obj == null) {
            Pair<Integer, Long> a2 = a(new e(cVar.o0.h(), cVar.o0.j(), C.a(cVar.o0.f())), false);
            if (a2 == null) {
                return false;
            }
            cVar.a(((Integer) a2.first).intValue(), ((Long) a2.second).longValue(), this.H0.f5037a.a(((Integer) a2.first).intValue(), this.y0, true).f4445b);
        } else {
            int a3 = this.H0.f5037a.a(obj);
            if (a3 == -1) {
                return false;
            }
            cVar.p0 = a3;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091 A[LOOP:1: B:26:0x006f->B:36:0x0091, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006e A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0035 -> B:13:0x0036). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006e -> B:26:0x006f). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(long r7, long r9) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.j.a(long, long):void");
    }

    private void a(Renderer renderer) throws ExoPlaybackException {
        this.B0.a(renderer);
        b(renderer);
        renderer.e();
    }

    private void a(TrackGroupArray trackGroupArray, i iVar) {
        this.s0.a(this.o0, trackGroupArray, iVar.f5470c);
    }

    private void a(float f) {
        com.google.android.exoplayer2.trackselection.f[] a2;
        for (n c2 = this.F0.c(); c2 != null; c2 = c2.i) {
            i iVar = c2.k;
            if (iVar != null) {
                for (com.google.android.exoplayer2.trackselection.f fVar : iVar.f5470c.a()) {
                    if (fVar != null) {
                        fVar.a(f);
                    }
                }
            }
        }
    }

    private void a(b bVar) throws ExoPlaybackException {
        if (bVar.f4933a == this.I0) {
            a0 a0Var = this.H0.f5037a;
            a0 a0Var2 = bVar.f4934b;
            Object obj = bVar.f4935c;
            this.F0.a(a0Var2);
            this.H0 = this.H0.a(a0Var2, obj);
            n();
            int i = this.P0;
            long j = 0;
            if (i > 0) {
                this.C0.a(i);
                this.P0 = 0;
                e eVar = this.Q0;
                if (eVar != null) {
                    Pair<Integer, Long> a2 = a(eVar, true);
                    this.Q0 = null;
                    if (a2 == null) {
                        f();
                        return;
                    }
                    int intValue = ((Integer) a2.first).intValue();
                    long longValue = ((Long) a2.second).longValue();
                    s.a a3 = this.F0.a(intValue, longValue);
                    this.H0 = this.H0.a(a3, a3.a() ? 0L : longValue, longValue);
                } else if (this.H0.f5040d != C.f4435b) {
                } else {
                    if (a0Var2.c()) {
                        f();
                        return;
                    }
                    Pair<Integer, Long> b2 = b(a0Var2, a0Var2.a(this.O0), C.f4435b);
                    int intValue2 = ((Integer) b2.first).intValue();
                    long longValue2 = ((Long) b2.second).longValue();
                    s.a a4 = this.F0.a(intValue2, longValue2);
                    this.H0 = this.H0.a(a4, a4.a() ? 0L : longValue2, longValue2);
                }
            } else {
                PlaybackInfo rVar = this.H0;
                int i2 = rVar.f5039c.f5281a;
                long j2 = rVar.e;
                if (!a0Var.c()) {
                    n c2 = this.F0.c();
                    int a5 = a0Var2.a(c2 == null ? a0Var.a(i2, this.y0, true).f4445b : c2.f4985b);
                    if (a5 == -1) {
                        int a6 = a(i2, a0Var, a0Var2);
                        if (a6 == -1) {
                            f();
                            return;
                        }
                        Pair<Integer, Long> b3 = b(a0Var2, a0Var2.a(a6, this.y0).f4446c, C.f4435b);
                        int intValue3 = ((Integer) b3.first).intValue();
                        long longValue3 = ((Long) b3.second).longValue();
                        s.a a7 = this.F0.a(intValue3, longValue3);
                        a0Var2.a(intValue3, this.y0, true);
                        if (c2 != null) {
                            Object obj2 = this.y0.f4445b;
                            c2.h = c2.h.a(-1);
                            while (true) {
                                c2 = c2.i;
                                if (c2 == null) {
                                    break;
                                } else if (c2.f4985b.equals(obj2)) {
                                    c2.h = this.F0.a(c2.h, intValue3);
                                } else {
                                    c2.h = c2.h.a(-1);
                                }
                            }
                        }
                        if (!a7.a()) {
                            j = longValue3;
                        }
                        this.H0 = this.H0.a(a7, a(a7, j), longValue3);
                        return;
                    }
                    if (a5 != i2) {
                        this.H0 = this.H0.a(a5);
                    }
                    s.a aVar = this.H0.f5039c;
                    if (aVar.a()) {
                        s.a a8 = this.F0.a(a5, j2);
                        if (!a8.equals(aVar)) {
                            if (!a8.a()) {
                                j = j2;
                            }
                            this.H0 = this.H0.a(a8, a(a8, j), j2);
                            return;
                        }
                    }
                    if (!this.F0.a(aVar, this.R0)) {
                        d(false);
                    }
                } else if (!a0Var2.c()) {
                    s.a a9 = this.F0.a(i2, j2);
                    PlaybackInfo rVar2 = this.H0;
                    if (!a9.a()) {
                        j = j2;
                    }
                    this.H0 = rVar2.a(a9, j, j2);
                }
            }
        }
    }

    private int a(int i, a0 a0Var, a0 a0Var2) {
        int a2 = a0Var.a();
        int i2 = i;
        int i3 = -1;
        for (int i4 = 0; i4 < a2 && i3 == -1; i4++) {
            i2 = a0Var.a(i2, this.y0, this.x0, this.N0, this.O0);
            if (i2 == -1) {
                break;
            }
            i3 = a0Var2.a(a0Var.a(i2, this.y0, true).f4445b);
        }
        return i3;
    }

    private Pair<Integer, Long> a(e eVar, boolean z) {
        int a2;
        a0 a0Var = this.H0.f5037a;
        a0 a0Var2 = eVar.f4940a;
        if (a0Var.c()) {
            return null;
        }
        if (a0Var2.c()) {
            a0Var2 = a0Var;
        }
        try {
            Pair<Integer, Long> a3 = a0Var2.a(this.x0, this.y0, eVar.f4941b, eVar.f4942c);
            if (a0Var == a0Var2) {
                return a3;
            }
            int a4 = a0Var.a(a0Var2.a(((Integer) a3.first).intValue(), this.y0, true).f4445b);
            if (a4 != -1) {
                return Pair.create(Integer.valueOf(a4), a3.second);
            }
            if (!z || (a2 = a(((Integer) a3.first).intValue(), a0Var2, a0Var)) == -1) {
                return null;
            }
            return b(a0Var, a0Var.a(a2, this.y0).f4446c, C.f4435b);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalSeekPositionException(a0Var, eVar.f4941b, eVar.f4942c);
        }
    }

    private void a(@Nullable n nVar) throws ExoPlaybackException {
        n e2 = this.F0.e();
        if (e2 != null && nVar != e2) {
            boolean[] zArr = new boolean[this.o0.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                Renderer[] rendererArr = this.o0;
                if (i < rendererArr.length) {
                    Renderer renderer = rendererArr[i];
                    zArr[i] = renderer.getState() != 0;
                    if (e2.k.a(i)) {
                        i2++;
                    }
                    if (zArr[i] && (!e2.k.a(i) || (renderer.k() && renderer.i() == nVar.f4986c[i]))) {
                        a(renderer);
                    }
                    i++;
                } else {
                    this.H0 = this.H0.a(e2.j, e2.k);
                    a(zArr, i2);
                    return;
                }
            }
        }
    }

    private void a(boolean[] zArr, int i) throws ExoPlaybackException {
        this.J0 = new Renderer[i];
        n e2 = this.F0.e();
        int i2 = 0;
        for (int i3 = 0; i3 < this.o0.length; i3++) {
            if (e2.k.a(i3)) {
                i2++;
                a(i3, zArr[i3], i2);
            }
        }
    }

    private void a(int i, boolean z, int i2) throws ExoPlaybackException {
        n e2 = this.F0.e();
        Renderer renderer = this.o0[i];
        this.J0[i2] = renderer;
        if (renderer.getState() == 0) {
            i iVar = e2.k;
            w wVar = iVar.f5469b[i];
            Format[] a2 = a(iVar.f5470c.a(i));
            boolean z2 = this.L0 && this.H0.f == 3;
            renderer.a(wVar, a2, e2.f4986c[i], this.R0, !z && z2, e2.c());
            this.B0.b(renderer);
            if (z2) {
                renderer.start();
            }
        }
    }

    @NonNull
    private static Format[] a(com.google.android.exoplayer2.trackselection.f fVar) {
        int length = fVar != null ? fVar.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i = 0; i < length; i++) {
            formatArr[i] = fVar.a(i);
        }
        return formatArr;
    }
}
