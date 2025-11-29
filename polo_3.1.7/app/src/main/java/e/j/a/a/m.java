package e.j.a.a;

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
import e.j.a.a.g0;
import e.j.a.a.h;
import e.j.a.a.r0.d0;
import e.j.a.a.r0.y;
import e.j.a.a.r0.z;
import e.j.a.a.t0.f;
import e.j.a.a.t0.h;
import e.j.a.a.t0.i;
import e.j.a.a.w0.g;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.n;
import e.j.a.a.w0.o;
import e.j.a.a.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: ExoPlayerImplInternal.java */
/* loaded from: classes.dex */
public final class m implements Handler.Callback, y.a, h.a, z.b, h.a, y.a {
    public boolean A;
    public int B;
    public boolean C;
    public int D;
    public e E;
    public long F;
    public int G;

    /* renamed from: b  reason: collision with root package name */
    public final a0[] f9153b;

    /* renamed from: c  reason: collision with root package name */
    public final b0[] f9154c;

    /* renamed from: d  reason: collision with root package name */
    public final e.j.a.a.t0.h f9155d;

    /* renamed from: e  reason: collision with root package name */
    public final i f9156e;

    /* renamed from: f  reason: collision with root package name */
    public final p f9157f;

    /* renamed from: g  reason: collision with root package name */
    public final e.j.a.a.v0.e f9158g;

    /* renamed from: h  reason: collision with root package name */
    public final n f9159h;

    /* renamed from: i  reason: collision with root package name */
    public final HandlerThread f9160i;
    public final Handler j;
    public final j k;
    public final g0.c l;
    public final g0.b m;
    public final long n;
    public final boolean o;
    public final h p;
    public final ArrayList<c> r;
    public final g s;
    public t v;
    public z w;
    public a0[] x;
    public boolean y;
    public boolean z;
    public final s t = new s();
    public e0 u = e0.f8884d;
    public final d q = new d();

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final z f9161a;

        /* renamed from: b  reason: collision with root package name */
        public final g0 f9162b;

        /* renamed from: c  reason: collision with root package name */
        public final Object f9163c;

        public b(z zVar, g0 g0Var, Object obj) {
            this.f9161a = zVar;
            this.f9162b = g0Var;
            this.f9163c = obj;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public t f9168a;

        /* renamed from: b  reason: collision with root package name */
        public int f9169b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f9170c;

        /* renamed from: d  reason: collision with root package name */
        public int f9171d;

        public d() {
        }

        public boolean a(t tVar) {
            return tVar != this.f9168a || this.f9169b > 0 || this.f9170c;
        }

        public void b(t tVar) {
            this.f9168a = tVar;
            this.f9169b = 0;
            this.f9170c = false;
        }

        public void a(int i2) {
            this.f9169b += i2;
        }

        public void b(int i2) {
            boolean z = true;
            if (!this.f9170c || this.f9171d == 4) {
                this.f9170c = true;
                this.f9171d = i2;
                return;
            }
            if (i2 != 4) {
                z = false;
            }
            e.j.a.a.w0.e.a(z);
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final g0 f9172a;

        /* renamed from: b  reason: collision with root package name */
        public final int f9173b;

        /* renamed from: c  reason: collision with root package name */
        public final long f9174c;

        public e(g0 g0Var, int i2, long j) {
            this.f9172a = g0Var;
            this.f9173b = i2;
            this.f9174c = j;
        }
    }

    public m(a0[] a0VarArr, e.j.a.a.t0.h hVar, i iVar, p pVar, e.j.a.a.v0.e eVar, boolean z, int i2, boolean z2, Handler handler, j jVar, g gVar) {
        this.f9153b = a0VarArr;
        this.f9155d = hVar;
        this.f9156e = iVar;
        this.f9157f = pVar;
        this.f9158g = eVar;
        this.z = z;
        this.B = i2;
        this.C = z2;
        this.j = handler;
        this.k = jVar;
        this.s = gVar;
        this.n = pVar.b();
        this.o = pVar.a();
        this.v = t.a(-9223372036854775807L, iVar);
        this.f9154c = new b0[a0VarArr.length];
        for (int i3 = 0; i3 < a0VarArr.length; i3++) {
            a0VarArr[i3].a(i3);
            this.f9154c[i3] = a0VarArr[i3].g();
        }
        this.p = new h(this, gVar);
        this.r = new ArrayList<>();
        this.x = new a0[0];
        this.l = new g0.c();
        this.m = new g0.b();
        hVar.a(this, eVar);
        this.f9160i = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f9160i.start();
        this.f9159h = gVar.a(this.f9160i.getLooper(), this);
    }

    public void b(g0 g0Var, int i2, long j) {
        this.f9159h.a(3, new e(g0Var, i2, j)).sendToTarget();
    }

    public final void c(int i2) {
        t tVar = this.v;
        if (tVar.f10581f != i2) {
            this.v = tVar.a(i2);
        }
    }

    public void d(boolean z) {
        this.f9159h.a(1, z ? 1 : 0, 0).sendToTarget();
    }

    public final void e(boolean z) throws ExoPlaybackException {
        this.A = false;
        this.z = z;
        if (!z) {
            p();
            r();
            return;
        }
        int i2 = this.v.f10581f;
        if (i2 == 3) {
            o();
            this.f9159h.a(2);
        } else if (i2 == 2) {
            this.f9159h.a(2);
        }
    }

    public void f(boolean z) {
        this.f9159h.a(13, z ? 1 : 0, 0).sendToTarget();
    }

    public final void g() {
        if (this.q.a(this.v)) {
            this.j.obtainMessage(0, this.q.f9169b, this.q.f9170c ? this.q.f9171d : -1, this.v).sendToTarget();
            this.q.b(this.v);
        }
    }

    public final boolean h(boolean z) {
        if (this.x.length == 0) {
            return e();
        }
        if (!z) {
            return false;
        }
        if (!this.v.f10582g) {
            return true;
        }
        q d2 = this.t.d();
        return (d2.e() && d2.f9822g.f9831f) || this.f9157f.a(c(), this.p.b().f10621a, this.A);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    b((z) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    e(message.arg1 != 0);
                    break;
                case 2:
                    a();
                    break;
                case 3:
                    a((e) message.obj);
                    break;
                case 4:
                    c((u) message.obj);
                    break;
                case 5:
                    a((e0) message.obj);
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
                    c((e.j.a.a.r0.y) message.obj);
                    break;
                case 10:
                    b((e.j.a.a.r0.y) message.obj);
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
                    d((y) message.obj);
                    break;
                case 15:
                    f((y) message.obj);
                    break;
                case 16:
                    a((u) message.obj);
                    break;
                default:
                    return false;
            }
            g();
        } catch (ExoPlaybackException e2) {
            o.a("ExoPlayerImplInternal", "Playback error.", e2);
            a(false, false);
            this.j.obtainMessage(2, e2).sendToTarget();
            g();
        } catch (IOException e3) {
            o.a("ExoPlayerImplInternal", "Source error.", e3);
            a(false, false);
            this.j.obtainMessage(2, ExoPlaybackException.createForSource(e3)).sendToTarget();
            g();
        } catch (RuntimeException e4) {
            o.a("ExoPlayerImplInternal", "Internal runtime error.", e4);
            a(false, false);
            this.j.obtainMessage(2, ExoPlaybackException.createForUnexpected(e4)).sendToTarget();
            g();
        }
        return true;
    }

    public void i(boolean z) {
        this.f9159h.a(6, z ? 1 : 0, 0).sendToTarget();
    }

    public final void j() throws IOException {
        this.t.a(this.F);
        if (this.t.h()) {
            r a2 = this.t.a(this.F, this.v);
            if (a2 == null) {
                i();
                return;
            }
            this.t.a(this.f9154c, this.f9155d, this.f9157f.d(), this.w, a2).a(this, a2.f9827b);
            c(true);
            a(false);
        }
    }

    public synchronized void k() {
        if (!this.y) {
            this.f9159h.a(7);
            boolean z = false;
            while (!this.y) {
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

    public final void l() {
        a(true, true, true);
        this.f9157f.c();
        c(1);
        this.f9160i.quit();
        synchronized (this) {
            this.y = true;
            notifyAll();
        }
    }

    public final void m() throws ExoPlaybackException {
        if (this.t.g()) {
            float f2 = this.p.b().f10621a;
            q f3 = this.t.f();
            boolean z = true;
            for (q e2 = this.t.e(); e2 != null && e2.f9820e; e2 = e2.f9823h) {
                if (e2.b(f2)) {
                    if (z) {
                        q e3 = this.t.e();
                        boolean a2 = this.t.a(e3);
                        boolean[] zArr = new boolean[this.f9153b.length];
                        long a3 = e3.a(this.v.m, a2, zArr);
                        t tVar = this.v;
                        if (!(tVar.f10581f == 4 || a3 == tVar.m)) {
                            t tVar2 = this.v;
                            this.v = tVar2.a(tVar2.f10578c, a3, tVar2.f10580e, c());
                            this.q.b(4);
                            b(a3);
                        }
                        boolean[] zArr2 = new boolean[this.f9153b.length];
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            a0[] a0VarArr = this.f9153b;
                            if (i2 >= a0VarArr.length) {
                                break;
                            }
                            a0 a0Var = a0VarArr[i2];
                            zArr2[i2] = a0Var.getState() != 0;
                            d0 d0Var = e3.f9818c[i2];
                            if (d0Var != null) {
                                i3++;
                            }
                            if (zArr2[i2]) {
                                if (d0Var != a0Var.h()) {
                                    a(a0Var);
                                } else if (zArr[i2]) {
                                    a0Var.a(this.F);
                                }
                            }
                            i2++;
                        }
                        this.v = this.v.a(e3.f9824i, e3.j);
                        a(zArr2, i3);
                    } else {
                        this.t.a(e2);
                        if (e2.f9820e) {
                            e2.a(Math.max(e2.f9822g.f9827b, e2.c(this.F)), false);
                        }
                    }
                    a(true);
                    if (this.v.f10581f != 4) {
                        f();
                        r();
                        this.f9159h.a(2);
                        return;
                    }
                    return;
                }
                if (e2 == f3) {
                    z = false;
                }
            }
        }
    }

    public final void n() {
        for (int size = this.r.size() - 1; size >= 0; size--) {
            if (!a(this.r.get(size))) {
                this.r.get(size).f9164b.a(false);
                this.r.remove(size);
            }
        }
        Collections.sort(this.r);
    }

    public final void o() throws ExoPlaybackException {
        this.A = false;
        this.p.e();
        for (a0 a0Var : this.x) {
            a0Var.start();
        }
    }

    @Override // e.j.a.a.h.a
    public void onPlaybackParametersChanged(u uVar) {
        this.f9159h.a(16, uVar).sendToTarget();
    }

    public final void p() throws ExoPlaybackException {
        this.p.f();
        for (a0 a0Var : this.x) {
            b(a0Var);
        }
    }

    public final void q() throws ExoPlaybackException, IOException {
        z zVar = this.w;
        if (zVar != null) {
            if (this.D > 0) {
                zVar.a();
                return;
            }
            j();
            q d2 = this.t.d();
            int i2 = 0;
            if (d2 == null || d2.e()) {
                c(false);
            } else if (!this.v.f10582g) {
                f();
            }
            if (this.t.g()) {
                q e2 = this.t.e();
                q f2 = this.t.f();
                boolean z = false;
                while (this.z && e2 != f2 && this.F >= e2.f9823h.d()) {
                    if (z) {
                        g();
                    }
                    int i3 = e2.f9822g.f9830e ? 0 : 3;
                    q a2 = this.t.a();
                    a(e2);
                    t tVar = this.v;
                    r rVar = a2.f9822g;
                    this.v = tVar.a(rVar.f9826a, rVar.f9827b, rVar.f9828c, c());
                    this.q.b(i3);
                    r();
                    e2 = a2;
                    z = true;
                }
                if (f2.f9822g.f9831f) {
                    while (true) {
                        a0[] a0VarArr = this.f9153b;
                        if (i2 < a0VarArr.length) {
                            a0 a0Var = a0VarArr[i2];
                            d0 d0Var = f2.f9818c[i2];
                            if (d0Var != null && a0Var.h() == d0Var && a0Var.e()) {
                                a0Var.f();
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                } else if (f2.f9823h != null) {
                    int i4 = 0;
                    while (true) {
                        a0[] a0VarArr2 = this.f9153b;
                        if (i4 < a0VarArr2.length) {
                            a0 a0Var2 = a0VarArr2[i4];
                            d0 d0Var2 = f2.f9818c[i4];
                            if (a0Var2.h() != d0Var2) {
                                return;
                            }
                            if (d0Var2 == null || a0Var2.e()) {
                                i4++;
                            } else {
                                return;
                            }
                        } else if (!f2.f9823h.f9820e) {
                            h();
                            return;
                        } else {
                            i iVar = f2.j;
                            q b2 = this.t.b();
                            i iVar2 = b2.j;
                            boolean z2 = b2.f9816a.d() != -9223372036854775807L;
                            int i5 = 0;
                            while (true) {
                                a0[] a0VarArr3 = this.f9153b;
                                if (i5 < a0VarArr3.length) {
                                    a0 a0Var3 = a0VarArr3[i5];
                                    if (iVar.a(i5)) {
                                        if (z2) {
                                            a0Var3.f();
                                        } else if (!a0Var3.j()) {
                                            f a3 = iVar2.f10618c.a(i5);
                                            boolean a4 = iVar2.a(i5);
                                            boolean z3 = this.f9154c[i5].getTrackType() == 6;
                                            c0 c0Var = iVar.f10617b[i5];
                                            c0 c0Var2 = iVar2.f10617b[i5];
                                            if (!a4 || !c0Var2.equals(c0Var) || z3) {
                                                a0Var3.f();
                                            } else {
                                                a0Var3.a(a(a3), b2.f9818c[i5], b2.c());
                                            }
                                        }
                                    }
                                    i5++;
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

    public final void r() throws ExoPlaybackException {
        if (this.t.g()) {
            q e2 = this.t.e();
            long d2 = e2.f9816a.d();
            if (d2 != -9223372036854775807L) {
                b(d2);
                if (d2 != this.v.m) {
                    t tVar = this.v;
                    this.v = tVar.a(tVar.f10578c, d2, tVar.f10580e, c());
                    this.q.b(4);
                }
            } else {
                this.F = this.p.g();
                long c2 = e2.c(this.F);
                a(this.v.m, c2);
                this.v.m = c2;
            }
            q d3 = this.t.d();
            this.v.k = d3.a();
            this.v.l = c();
        }
    }

    public void a(z zVar, boolean z, boolean z2) {
        this.f9159h.a(0, z ? 1 : 0, z2 ? 1 : 0, zVar).sendToTarget();
    }

    /* renamed from: d */
    public void a(e.j.a.a.r0.y yVar) {
        this.f9159h.a(10, yVar).sendToTarget();
    }

    public final void f(final y yVar) {
        yVar.c().post(new Runnable() { // from class: e.j.a.a.a
            @Override // java.lang.Runnable
            public final void run() {
                m.this.c(yVar);
            }
        });
    }

    public final void i() throws IOException {
        if (this.t.d() != null) {
            for (a0 a0Var : this.x) {
                if (!a0Var.e()) {
                    return;
                }
            }
        }
        this.w.a();
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class c implements Comparable<c> {

        /* renamed from: b  reason: collision with root package name */
        public final y f9164b;

        /* renamed from: c  reason: collision with root package name */
        public int f9165c;

        /* renamed from: d  reason: collision with root package name */
        public long f9166d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public Object f9167e;

        public c(y yVar) {
            this.f9164b = yVar;
        }

        public void a(int i2, long j, Object obj) {
            this.f9165c = i2;
            this.f9166d = j;
            this.f9167e = obj;
        }

        /* renamed from: a */
        public int compareTo(@NonNull c cVar) {
            if ((this.f9167e == null) != (cVar.f9167e == null)) {
                return this.f9167e != null ? -1 : 1;
            }
            if (this.f9167e == null) {
                return 0;
            }
            int i2 = this.f9165c - cVar.f9165c;
            return i2 != 0 ? i2 : i0.b(this.f9166d, cVar.f9166d);
        }
    }

    public void b(u uVar) {
        this.f9159h.a(4, uVar).sendToTarget();
    }

    public final void c(boolean z) {
        t tVar = this.v;
        if (tVar.f10582g != z) {
            this.v = tVar.a(z);
        }
    }

    public final void d(y yVar) throws ExoPlaybackException {
        if (yVar.e() == -9223372036854775807L) {
            e(yVar);
        } else if (this.w == null || this.D > 0) {
            this.r.add(new c(yVar));
        } else {
            c cVar = new c(yVar);
            if (a(cVar)) {
                this.r.add(cVar);
                Collections.sort(this.r);
                return;
            }
            yVar.a(false);
        }
    }

    public Looper b() {
        return this.f9160i.getLooper();
    }

    public final void f() {
        q d2 = this.t.d();
        long b2 = d2.b();
        if (b2 == Long.MIN_VALUE) {
            c(false);
            return;
        }
        boolean a2 = this.f9157f.a(a(b2), this.p.b().f10621a);
        c(a2);
        if (a2) {
            d2.a(this.F);
        }
    }

    public void a(int i2) {
        this.f9159h.a(12, i2, 0).sendToTarget();
    }

    public final void b(z zVar, boolean z, boolean z2) {
        this.D++;
        a(true, z, z2);
        this.f9157f.onPrepared();
        this.w = zVar;
        c(2);
        zVar.a(this.k, true, this, this.f9158g.a());
        this.f9159h.a(2);
    }

    public final void c(u uVar) {
        this.p.a(uVar);
    }

    @Override // e.j.a.a.y.a
    public synchronized void a(y yVar) {
        if (this.y) {
            o.d("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            yVar.a(false);
            return;
        }
        this.f9159h.a(14, yVar).sendToTarget();
    }

    public /* synthetic */ void c(y yVar) {
        try {
            b(yVar);
        } catch (ExoPlaybackException e2) {
            o.a("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException(e2);
        }
    }

    public final void c(e.j.a.a.r0.y yVar) throws ExoPlaybackException {
        if (this.t.a(yVar)) {
            q d2 = this.t.d();
            d2.a(this.p.b().f10621a);
            a(d2.f9824i, d2.j);
            if (!this.t.g()) {
                b(this.t.a().f9822g.f9827b);
                a((q) null);
            }
            f();
        }
    }

    public final void e(y yVar) throws ExoPlaybackException {
        if (yVar.c().getLooper() == this.f9159h.getLooper()) {
            b(yVar);
            int i2 = this.v.f10581f;
            if (i2 == 3 || i2 == 2) {
                this.f9159h.a(2);
                return;
            }
            return;
        }
        this.f9159h.a(15, yVar).sendToTarget();
    }

    public final void g(boolean z) throws ExoPlaybackException {
        this.C = z;
        if (!this.t.b(z)) {
            b(true);
        }
        a(false);
    }

    public final void h() throws IOException {
        q d2 = this.t.d();
        q f2 = this.t.f();
        if (!(d2 == null || d2.f9820e)) {
            if (f2 == null || f2.f9823h == d2) {
                for (a0 a0Var : this.x) {
                    if (!a0Var.e()) {
                        return;
                    }
                }
                d2.f9816a.c();
            }
        }
    }

    @Override // e.j.a.a.r0.z.b
    public void a(z zVar, g0 g0Var, Object obj) {
        this.f9159h.a(8, new b(zVar, g0Var, obj)).sendToTarget();
    }

    public final void d() {
        c(4);
        a(false, true, false);
    }

    @Override // e.j.a.a.r0.y.a
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void a2(e.j.a.a.r0.y yVar) {
        this.f9159h.a(9, yVar).sendToTarget();
    }

    public final void b(int i2) throws ExoPlaybackException {
        this.B = i2;
        if (!this.t.a(i2)) {
            b(true);
        }
        a(false);
    }

    public final boolean e() {
        q qVar;
        q e2 = this.t.e();
        long j = e2.f9822g.f9829d;
        return j == -9223372036854775807L || this.v.m < j || ((qVar = e2.f9823h) != null && (qVar.f9820e || qVar.f9822g.f9826a.a()));
    }

    public final void a() throws ExoPlaybackException, IOException {
        a0[] a0VarArr;
        int i2;
        long a2 = this.s.a();
        q();
        if (!this.t.g()) {
            h();
            b(a2, 10L);
            return;
        }
        q e2 = this.t.e();
        e.j.a.a.w0.g0.a("doSomeWork");
        r();
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        e2.f9816a.a(this.v.m - this.n, this.o);
        boolean z = true;
        boolean z2 = true;
        for (a0 a0Var : this.x) {
            a0Var.a(this.F, elapsedRealtime);
            z2 = z2 && a0Var.a();
            boolean z3 = a0Var.isReady() || a0Var.a() || c(a0Var);
            if (!z3) {
                a0Var.i();
            }
            z = z && z3;
        }
        if (!z) {
            h();
        }
        long j = e2.f9822g.f9829d;
        if (z2 && ((j == -9223372036854775807L || j <= this.v.m) && e2.f9822g.f9831f)) {
            c(4);
            p();
        } else if (this.v.f10581f == 2 && h(z)) {
            c(3);
            if (this.z) {
                o();
            }
        } else if (this.v.f10581f == 3 && (this.x.length != 0 ? !z : !e())) {
            this.A = this.z;
            c(2);
            p();
        }
        if (this.v.f10581f == 2) {
            for (a0 a0Var2 : this.x) {
                a0Var2.i();
            }
        }
        if ((this.z && this.v.f10581f == 3) || (i2 = this.v.f10581f) == 2) {
            b(a2, 10L);
        } else if (this.x.length == 0 || i2 == 4) {
            this.f9159h.b(2);
        } else {
            b(a2, 1000L);
        }
        e.j.a.a.w0.g0.a();
    }

    public final void b(boolean z) throws ExoPlaybackException {
        z.a aVar = this.t.e().f9822g.f9826a;
        long a2 = a(aVar, this.v.m, true);
        if (a2 != this.v.m) {
            t tVar = this.v;
            this.v = tVar.a(aVar, a2, tVar.f10580e, c());
            if (z) {
                this.q.b(4);
            }
        }
    }

    public final boolean c(a0 a0Var) {
        q qVar = this.t.f().f9823h;
        return qVar != null && qVar.f9820e && a0Var.e();
    }

    public final long c() {
        return a(this.v.k);
    }

    public final void b(long j, long j2) {
        this.f9159h.b(2);
        this.f9159h.a(2, j + j2);
    }

    public final void b(long j) throws ExoPlaybackException {
        if (this.t.g()) {
            j = this.t.e().d(j);
        }
        this.F = j;
        this.p.a(this.F);
        for (a0 a0Var : this.x) {
            a0Var.a(this.F);
        }
    }

    public final void b(y yVar) throws ExoPlaybackException {
        if (!yVar.j()) {
            try {
                yVar.f().a(yVar.h(), yVar.d());
            } finally {
                yVar.a(true);
            }
        }
    }

    public final void b(a0 a0Var) throws ExoPlaybackException {
        if (a0Var.getState() == 2) {
            a0Var.stop();
        }
    }

    public final void b(e.j.a.a.r0.y yVar) {
        if (this.t.a(yVar)) {
            this.t.a(this.F);
            f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[Catch: all -> 0x00de, TryCatch #0 {all -> 0x00de, blocks: (B:15:0x0058, B:17:0x005c, B:22:0x0065, B:23:0x006d, B:25:0x0077, B:29:0x0083, B:31:0x008d, B:33:0x009d, B:39:0x00b8, B:43:0x00c2, B:44:0x00c6), top: B:55:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d A[Catch: all -> 0x00de, TryCatch #0 {all -> 0x00de, blocks: (B:15:0x0058, B:17:0x005c, B:22:0x0065, B:23:0x006d, B:25:0x0077, B:29:0x0083, B:31:0x008d, B:33:0x009d, B:39:0x00b8, B:43:0x00c2, B:44:0x00c6), top: B:55:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(e.j.a.a.m.e r23) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m.a(e.j.a.a.m$e):void");
    }

    public final long a(z.a aVar, long j) throws ExoPlaybackException {
        return a(aVar, j, this.t.e() != this.t.f());
    }

    public final long a(z.a aVar, long j, boolean z) throws ExoPlaybackException {
        p();
        this.A = false;
        c(2);
        q e2 = this.t.e();
        q qVar = e2;
        while (true) {
            if (qVar == null) {
                break;
            }
            if (aVar.equals(qVar.f9822g.f9826a) && qVar.f9820e) {
                this.t.a(qVar);
                break;
            }
            qVar = this.t.a();
        }
        if (e2 != qVar || z) {
            for (a0 a0Var : this.x) {
                a(a0Var);
            }
            this.x = new a0[0];
            e2 = null;
        }
        if (qVar != null) {
            a(e2);
            if (qVar.f9821f) {
                long a2 = qVar.f9816a.a(j);
                qVar.f9816a.a(a2 - this.n, this.o);
                j = a2;
            }
            b(j);
            f();
        } else {
            this.t.a(true);
            this.v = this.v.a(TrackGroupArray.f2521e, this.f9156e);
            b(j);
        }
        a(false);
        this.f9159h.a(2);
        return j;
    }

    public final void a(e0 e0Var) {
        this.u = e0Var;
    }

    public final void a(boolean z, boolean z2) {
        a(true, z, z);
        this.q.a(this.D + (z2 ? 1 : 0));
        this.D = 0;
        this.f9157f.e();
        c(1);
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        z.a aVar;
        z zVar;
        this.f9159h.b(2);
        this.A = false;
        this.p.f();
        this.F = 0L;
        for (a0 a0Var : this.x) {
            try {
                a(a0Var);
            } catch (ExoPlaybackException | RuntimeException e2) {
                o.a("ExoPlayerImplInternal", "Stop failed.", e2);
            }
        }
        this.x = new a0[0];
        this.t.a(!z2);
        c(false);
        if (z2) {
            this.E = null;
        }
        if (z3) {
            this.t.a(g0.f8905a);
            Iterator<c> it = this.r.iterator();
            while (it.hasNext()) {
                it.next().f9164b.a(false);
            }
            this.r.clear();
            this.G = 0;
        }
        if (z2) {
            aVar = this.v.a(this.C, this.l);
        } else {
            aVar = this.v.f10578c;
        }
        long j = -9223372036854775807L;
        long j2 = z2 ? -9223372036854775807L : this.v.m;
        if (!z2) {
            j = this.v.f10580e;
        }
        g0 g0Var = z3 ? g0.f8905a : this.v.f10576a;
        Object obj = z3 ? null : this.v.f10577b;
        t tVar = this.v;
        this.v = new t(g0Var, obj, aVar, j2, j, tVar.f10581f, false, z3 ? TrackGroupArray.f2521e : tVar.f10583h, z3 ? this.f9156e : this.v.f10584i, aVar, j2, 0L, j2);
        if (z && (zVar = this.w) != null) {
            zVar.a(this);
            this.w = null;
        }
    }

    public final boolean a(c cVar) {
        Object obj = cVar.f9167e;
        if (obj == null) {
            Pair<Object, Long> a2 = a(new e(cVar.f9164b.g(), cVar.f9164b.i(), e.j.a.a.d.a(cVar.f9164b.e())), false);
            if (a2 == null) {
                return false;
            }
            cVar.a(this.v.f10576a.a(a2.first), ((Long) a2.second).longValue(), a2.first);
            return true;
        }
        int a3 = this.v.f10576a.a(obj);
        if (a3 == -1) {
            return false;
        }
        cVar.f9165c = a3;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(long r7, long r9) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m.a(long, long):void");
    }

    public final void a(a0 a0Var) throws ExoPlaybackException {
        this.p.a(a0Var);
        b(a0Var);
        a0Var.c();
    }

    public final void a(float f2) {
        f[] a2;
        for (q c2 = this.t.c(); c2 != null; c2 = c2.f9823h) {
            i iVar = c2.j;
            if (iVar != null) {
                for (f fVar : iVar.f10618c.a()) {
                    if (fVar != null) {
                        fVar.a(f2);
                    }
                }
            }
        }
    }

    public final void a(b bVar) throws ExoPlaybackException {
        if (bVar.f9161a == this.w) {
            g0 g0Var = this.v.f10576a;
            g0 g0Var2 = bVar.f9162b;
            Object obj = bVar.f9163c;
            this.t.a(g0Var2);
            this.v = this.v.a(g0Var2, obj);
            n();
            int i2 = this.D;
            long j = 0;
            if (i2 > 0) {
                this.q.a(i2);
                this.D = 0;
                e eVar = this.E;
                if (eVar != null) {
                    try {
                        Pair<Object, Long> a2 = a(eVar, true);
                        this.E = null;
                        if (a2 == null) {
                            d();
                            return;
                        }
                        Object obj2 = a2.first;
                        long longValue = ((Long) a2.second).longValue();
                        z.a a3 = this.t.a(obj2, longValue);
                        this.v = this.v.a(a3, a3.a() ? 0L : longValue, longValue);
                    } catch (IllegalSeekPositionException e2) {
                        this.v = this.v.a(this.v.a(this.C, this.l), -9223372036854775807L, -9223372036854775807L);
                        throw e2;
                    }
                } else if (this.v.f10579d != -9223372036854775807L) {
                } else {
                    if (g0Var2.c()) {
                        d();
                        return;
                    }
                    Pair<Object, Long> a4 = a(g0Var2, g0Var2.a(this.C), -9223372036854775807L);
                    Object obj3 = a4.first;
                    long longValue2 = ((Long) a4.second).longValue();
                    z.a a5 = this.t.a(obj3, longValue2);
                    this.v = this.v.a(a5, a5.a() ? 0L : longValue2, longValue2);
                }
            } else if (!g0Var.c()) {
                q c2 = this.t.c();
                t tVar = this.v;
                long j2 = tVar.f10580e;
                Object obj4 = c2 == null ? tVar.f10578c.f10362a : c2.f9817b;
                if (g0Var2.a(obj4) == -1) {
                    Object a6 = a(obj4, g0Var, g0Var2);
                    if (a6 == null) {
                        d();
                        return;
                    }
                    Pair<Object, Long> a7 = a(g0Var2, g0Var2.a(a6, this.m).f8907b, -9223372036854775807L);
                    Object obj5 = a7.first;
                    long longValue3 = ((Long) a7.second).longValue();
                    z.a a8 = this.t.a(obj5, longValue3);
                    if (c2 != null) {
                        while (true) {
                            c2 = c2.f9823h;
                            if (c2 == null) {
                                break;
                            } else if (c2.f9822g.f9826a.equals(a8)) {
                                c2.f9822g = this.t.a(c2.f9822g);
                            }
                        }
                    }
                    if (!a8.a()) {
                        j = longValue3;
                    }
                    this.v = this.v.a(a8, a(a8, j), longValue3, c());
                    return;
                }
                z.a aVar = this.v.f10578c;
                if (aVar.a()) {
                    z.a a9 = this.t.a(obj4, j2);
                    if (!a9.equals(aVar)) {
                        if (!a9.a()) {
                            j = j2;
                        }
                        this.v = this.v.a(a9, a(a9, j), j2, c());
                        return;
                    }
                }
                if (!this.t.a(aVar, this.F)) {
                    b(false);
                }
                a(false);
            } else if (!g0Var2.c()) {
                Pair<Object, Long> a10 = a(g0Var2, g0Var2.a(this.C), -9223372036854775807L);
                Object obj6 = a10.first;
                long longValue4 = ((Long) a10.second).longValue();
                z.a a11 = this.t.a(obj6, longValue4);
                this.v = this.v.a(a11, a11.a() ? 0L : longValue4, longValue4);
            }
        }
    }

    @Nullable
    public final Object a(Object obj, g0 g0Var, g0 g0Var2) {
        int a2 = g0Var.a(obj);
        int a3 = g0Var.a();
        int i2 = a2;
        int i3 = -1;
        for (int i4 = 0; i4 < a3 && i3 == -1; i4++) {
            i2 = g0Var.a(i2, this.m, this.l, this.B, this.C);
            if (i2 == -1) {
                break;
            }
            i3 = g0Var2.a(g0Var.a(i2));
        }
        if (i3 == -1) {
            return null;
        }
        return g0Var2.a(i3);
    }

    public final Pair<Object, Long> a(e eVar, boolean z) {
        int a2;
        g0 g0Var = this.v.f10576a;
        g0 g0Var2 = eVar.f9172a;
        if (g0Var.c()) {
            return null;
        }
        if (g0Var2.c()) {
            g0Var2 = g0Var;
        }
        try {
            Pair<Object, Long> a3 = g0Var2.a(this.l, this.m, eVar.f9173b, eVar.f9174c);
            if (g0Var == g0Var2 || (a2 = g0Var.a(a3.first)) != -1) {
                return a3;
            }
            if (!z || a(a3.first, g0Var2, g0Var) == null) {
                return null;
            }
            return a(g0Var, g0Var.a(a2, this.m).f8907b, -9223372036854775807L);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalSeekPositionException(g0Var, eVar.f9173b, eVar.f9174c);
        }
    }

    public final Pair<Object, Long> a(g0 g0Var, int i2, long j) {
        return g0Var.a(this.l, this.m, i2, j);
    }

    public final void a(u uVar) throws ExoPlaybackException {
        a0[] a0VarArr;
        this.j.obtainMessage(1, uVar).sendToTarget();
        a(uVar.f10621a);
        for (a0 a0Var : this.f9153b) {
            if (a0Var != null) {
                a0Var.a(uVar.f10621a);
            }
        }
    }

    public final void a(@Nullable q qVar) throws ExoPlaybackException {
        q e2 = this.t.e();
        if (e2 != null && qVar != e2) {
            boolean[] zArr = new boolean[this.f9153b.length];
            int i2 = 0;
            int i3 = 0;
            while (true) {
                a0[] a0VarArr = this.f9153b;
                if (i2 < a0VarArr.length) {
                    a0 a0Var = a0VarArr[i2];
                    zArr[i2] = a0Var.getState() != 0;
                    if (e2.j.a(i2)) {
                        i3++;
                    }
                    if (zArr[i2] && (!e2.j.a(i2) || (a0Var.j() && a0Var.h() == qVar.f9818c[i2]))) {
                        a(a0Var);
                    }
                    i2++;
                } else {
                    this.v = this.v.a(e2.f9824i, e2.j);
                    a(zArr, i3);
                    return;
                }
            }
        }
    }

    public final void a(boolean[] zArr, int i2) throws ExoPlaybackException {
        this.x = new a0[i2];
        q e2 = this.t.e();
        int i3 = 0;
        for (int i4 = 0; i4 < this.f9153b.length; i4++) {
            if (e2.j.a(i4)) {
                i3++;
                a(i4, zArr[i4], i3);
            }
        }
    }

    public final void a(int i2, boolean z, int i3) throws ExoPlaybackException {
        q e2 = this.t.e();
        a0 a0Var = this.f9153b[i2];
        this.x[i3] = a0Var;
        if (a0Var.getState() == 0) {
            i iVar = e2.j;
            c0 c0Var = iVar.f10617b[i2];
            Format[] a2 = a(iVar.f10618c.a(i2));
            boolean z2 = this.z && this.v.f10581f == 3;
            a0Var.a(c0Var, a2, e2.f9818c[i2], this.F, !z && z2, e2.c());
            this.p.b(a0Var);
            if (z2) {
                a0Var.start();
            }
        }
    }

    public final void a(boolean z) {
        q d2 = this.t.d();
        z.a aVar = d2 == null ? this.v.f10578c : d2.f9822g.f9826a;
        boolean z2 = !this.v.j.equals(aVar);
        if (z2) {
            this.v = this.v.a(aVar);
        }
        t tVar = this.v;
        tVar.k = d2 == null ? tVar.m : d2.a();
        this.v.l = c();
        if ((z2 || z) && d2 != null && d2.f9820e) {
            a(d2.f9824i, d2.j);
        }
    }

    public final long a(long j) {
        q d2 = this.t.d();
        if (d2 == null) {
            return 0L;
        }
        return j - d2.c(this.F);
    }

    public final void a(TrackGroupArray trackGroupArray, i iVar) {
        this.f9157f.a(this.f9153b, trackGroupArray, iVar.f10618c);
    }

    public static Format[] a(f fVar) {
        int length = fVar != null ? fVar.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i2 = 0; i2 < length; i2++) {
            formatArr[i2] = fVar.a(i2);
        }
        return formatArr;
    }
}
