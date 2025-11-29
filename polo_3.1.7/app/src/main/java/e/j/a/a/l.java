package e.j.a.a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import e.j.a.a.g0;
import e.j.a.a.r0.z;
import e.j.a.a.t0.f;
import e.j.a.a.t0.h;
import e.j.a.a.t0.i;
import e.j.a.a.v0.e;
import e.j.a.a.w;
import e.j.a.a.w0.g;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.y;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: ExoPlayerImpl.java */
/* loaded from: classes.dex */
public final class l extends e.j.a.a.b implements j {

    /* renamed from: b  reason: collision with root package name */
    public final i f9132b;

    /* renamed from: c  reason: collision with root package name */
    public final a0[] f9133c;

    /* renamed from: d  reason: collision with root package name */
    public final h f9134d;

    /* renamed from: e  reason: collision with root package name */
    public final Handler f9135e;

    /* renamed from: f  reason: collision with root package name */
    public final m f9136f;

    /* renamed from: g  reason: collision with root package name */
    public final Handler f9137g;

    /* renamed from: h  reason: collision with root package name */
    public final CopyOnWriteArraySet<w.b> f9138h;

    /* renamed from: i  reason: collision with root package name */
    public final g0.b f9139i;
    public final ArrayDeque<b> j;
    public boolean k;
    public boolean l;
    public int m;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public u r;
    @Nullable
    public ExoPlaybackException s;
    public t t;
    public int u;
    public int v;
    public long w;

    /* compiled from: ExoPlayerImpl.java */
    /* loaded from: classes.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            l.this.a(message);
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final t f9141a;

        /* renamed from: b  reason: collision with root package name */
        public final Set<w.b> f9142b;

        /* renamed from: c  reason: collision with root package name */
        public final h f9143c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f9144d;

        /* renamed from: e  reason: collision with root package name */
        public final int f9145e;

        /* renamed from: f  reason: collision with root package name */
        public final int f9146f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f9147g;

        /* renamed from: h  reason: collision with root package name */
        public final boolean f9148h;

        /* renamed from: i  reason: collision with root package name */
        public final boolean f9149i;
        public final boolean j;
        public final boolean k;
        public final boolean l;

        public b(t tVar, t tVar2, Set<w.b> set, h hVar, boolean z, int i2, int i3, boolean z2, boolean z3, boolean z4) {
            this.f9141a = tVar;
            this.f9142b = set;
            this.f9143c = hVar;
            this.f9144d = z;
            this.f9145e = i2;
            this.f9146f = i3;
            this.f9147g = z2;
            this.f9148h = z3;
            boolean z5 = false;
            this.f9149i = z4 || tVar2.f10581f != tVar.f10581f;
            this.j = (tVar2.f10576a == tVar.f10576a && tVar2.f10577b == tVar.f10577b) ? false : true;
            this.k = tVar2.f10582g != tVar.f10582g;
            this.l = tVar2.f10584i != tVar.f10584i ? true : z5;
        }

        public void a() {
            if (this.j || this.f9146f == 0) {
                for (w.b bVar : this.f9142b) {
                    t tVar = this.f9141a;
                    bVar.onTimelineChanged(tVar.f10576a, tVar.f10577b, this.f9146f);
                }
            }
            if (this.f9144d) {
                for (w.b bVar2 : this.f9142b) {
                    bVar2.onPositionDiscontinuity(this.f9145e);
                }
            }
            if (this.l) {
                this.f9143c.a(this.f9141a.f10584i.f10619d);
                for (w.b bVar3 : this.f9142b) {
                    t tVar2 = this.f9141a;
                    bVar3.onTracksChanged(tVar2.f10583h, tVar2.f10584i.f10618c);
                }
            }
            if (this.k) {
                for (w.b bVar4 : this.f9142b) {
                    bVar4.onLoadingChanged(this.f9141a.f10582g);
                }
            }
            if (this.f9149i) {
                for (w.b bVar5 : this.f9142b) {
                    bVar5.onPlayerStateChanged(this.f9148h, this.f9141a.f10581f);
                }
            }
            if (this.f9147g) {
                for (w.b bVar6 : this.f9142b) {
                    bVar6.onSeekProcessed();
                }
            }
        }
    }

    @SuppressLint({"HandlerLeak"})
    public l(a0[] a0VarArr, h hVar, p pVar, e eVar, g gVar, Looper looper) {
        o.c("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.9.3] [" + i0.f10864e + "]");
        e.j.a.a.w0.e.b(a0VarArr.length > 0);
        e.j.a.a.w0.e.a(a0VarArr);
        this.f9133c = a0VarArr;
        e.j.a.a.w0.e.a(hVar);
        this.f9134d = hVar;
        this.k = false;
        this.m = 0;
        this.n = false;
        this.f9138h = new CopyOnWriteArraySet<>();
        this.f9132b = new i(new c0[a0VarArr.length], new f[a0VarArr.length], null);
        this.f9139i = new g0.b();
        this.r = u.f10620e;
        e0 e0Var = e0.f8884d;
        this.f9135e = new a(looper);
        this.t = t.a(0L, this.f9132b);
        this.j = new ArrayDeque<>();
        this.f9136f = new m(a0VarArr, hVar, this.f9132b, pVar, eVar, this.k, this.m, this.n, this.f9135e, this, gVar);
        this.f9137g = new Handler(this.f9136f.b());
    }

    public void A() {
        o.c("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.9.3] [" + i0.f10864e + "] [" + n.a() + "]");
        this.f9136f.k();
        this.f9135e.removeCallbacksAndMessages(null);
    }

    public final boolean B() {
        return this.t.f10576a.c() || this.o > 0;
    }

    @Override // e.j.a.a.w
    public void a(w.b bVar) {
        this.f9138h.add(bVar);
    }

    @Override // e.j.a.a.w
    public void b(w.b bVar) {
        this.f9138h.remove(bVar);
    }

    @Override // e.j.a.a.w
    public void c(boolean z) {
        a(z, false);
    }

    @Override // e.j.a.a.w
    public long d() {
        return Math.max(0L, d.b(this.t.l));
    }

    @Override // e.j.a.a.w
    public boolean e() {
        return this.k;
    }

    @Override // e.j.a.a.w
    @Nullable
    public ExoPlaybackException f() {
        return this.s;
    }

    @Override // e.j.a.a.w
    public int g() {
        if (c()) {
            return this.t.f10578c.f10364c;
        }
        return -1;
    }

    @Override // e.j.a.a.w
    public long getCurrentPosition() {
        if (B()) {
            return this.w;
        }
        if (this.t.f10578c.a()) {
            return d.b(this.t.m);
        }
        t tVar = this.t;
        return a(tVar.f10578c, tVar.m);
    }

    @Override // e.j.a.a.w
    public long getDuration() {
        if (!c()) {
            return v();
        }
        t tVar = this.t;
        z.a aVar = tVar.f10578c;
        tVar.f10576a.a(aVar.f10362a, this.f9139i);
        return d.b(this.f9139i.a(aVar.f10363b, aVar.f10364c));
    }

    @Override // e.j.a.a.w
    public int getPlaybackState() {
        return this.t.f10581f;
    }

    @Override // e.j.a.a.w
    public int getRepeatMode() {
        return this.m;
    }

    @Override // e.j.a.a.w
    public int h() {
        if (B()) {
            return this.u;
        }
        t tVar = this.t;
        return tVar.f10576a.a(tVar.f10578c.f10362a, this.f9139i).f8907b;
    }

    @Override // e.j.a.a.w
    @Nullable
    public w.e i() {
        return null;
    }

    @Override // e.j.a.a.w
    public long j() {
        if (!c()) {
            return getCurrentPosition();
        }
        t tVar = this.t;
        tVar.f10576a.a(tVar.f10578c.f10362a, this.f9139i);
        return this.f9139i.e() + d.b(this.t.f10580e);
    }

    @Override // e.j.a.a.w
    public long l() {
        if (!c()) {
            return s();
        }
        t tVar = this.t;
        if (tVar.j.equals(tVar.f10578c)) {
            return d.b(this.t.k);
        }
        return getDuration();
    }

    @Override // e.j.a.a.w
    public int m() {
        if (c()) {
            return this.t.f10578c.f10363b;
        }
        return -1;
    }

    @Override // e.j.a.a.w
    public TrackGroupArray o() {
        return this.t.f10583h;
    }

    @Override // e.j.a.a.w
    public g0 p() {
        return this.t.f10576a;
    }

    @Override // e.j.a.a.w
    public Looper q() {
        return this.f9135e.getLooper();
    }

    @Override // e.j.a.a.w
    public boolean r() {
        return this.n;
    }

    @Override // e.j.a.a.w
    public long s() {
        if (B()) {
            return this.w;
        }
        t tVar = this.t;
        if (tVar.j.f10365d != tVar.f10578c.f10365d) {
            return tVar.f10576a.a(h(), this.f8867a).c();
        }
        long j = tVar.k;
        if (this.t.j.a()) {
            t tVar2 = this.t;
            g0.b a2 = tVar2.f10576a.a(tVar2.j.f10362a, this.f9139i);
            long b2 = a2.b(this.t.j.f10363b);
            j = b2 == Long.MIN_VALUE ? a2.f8908c : b2;
        }
        return a(this.t.j, j);
    }

    @Override // e.j.a.a.w
    public void setRepeatMode(int i2) {
        if (this.m != i2) {
            this.m = i2;
            this.f9136f.a(i2);
            Iterator<w.b> it = this.f9138h.iterator();
            while (it.hasNext()) {
                it.next().onRepeatModeChanged(i2);
            }
        }
    }

    @Override // e.j.a.a.w
    public e.j.a.a.t0.g t() {
        return this.t.f10584i.f10618c;
    }

    @Override // e.j.a.a.w
    @Nullable
    public w.d u() {
        return null;
    }

    public int y() {
        if (B()) {
            return this.v;
        }
        t tVar = this.t;
        return tVar.f10576a.a(tVar.f10578c.f10362a);
    }

    public int z() {
        return this.f9133c.length;
    }

    public void a(z zVar, boolean z, boolean z2) {
        this.s = null;
        t a2 = a(z, z2, 2);
        this.p = true;
        this.o++;
        this.f9136f.a(zVar, z, z2);
        a(a2, false, 4, 1, false, false);
    }

    @Override // e.j.a.a.w
    public u b() {
        return this.r;
    }

    @Override // e.j.a.a.w
    public boolean c() {
        return !B() && this.t.f10578c.a();
    }

    @Override // e.j.a.a.w
    public void b(boolean z) {
        if (z) {
            this.s = null;
        }
        t a2 = a(z, z, 1);
        this.o++;
        this.f9136f.i(z);
        a(a2, false, 4, 1, false, false);
    }

    public void a(boolean z, boolean z2) {
        boolean z3 = z && !z2;
        if (this.l != z3) {
            this.l = z3;
            this.f9136f.d(z3);
        }
        if (this.k != z) {
            this.k = z;
            a(this.t, false, 4, 1, false, true);
        }
    }

    @Override // e.j.a.a.w
    public void a(boolean z) {
        if (this.n != z) {
            this.n = z;
            this.f9136f.f(z);
            Iterator<w.b> it = this.f9138h.iterator();
            while (it.hasNext()) {
                it.next().onShuffleModeEnabledChanged(z);
            }
        }
    }

    @Override // e.j.a.a.w
    public void a(int i2, long j) {
        g0 g0Var = this.t.f10576a;
        if (i2 < 0 || (!g0Var.c() && i2 >= g0Var.b())) {
            throw new IllegalSeekPositionException(g0Var, i2, j);
        }
        this.q = true;
        this.o++;
        if (c()) {
            o.d("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            this.f9135e.obtainMessage(0, 1, -1, this.t).sendToTarget();
            return;
        }
        this.u = i2;
        if (g0Var.c()) {
            this.w = j == -9223372036854775807L ? 0L : j;
            this.v = 0;
        } else {
            long b2 = j == -9223372036854775807L ? g0Var.a(i2, this.f8867a).b() : d.a(j);
            Pair<Object, Long> a2 = g0Var.a(this.f8867a, this.f9139i, i2, b2);
            this.w = d.b(b2);
            this.v = g0Var.a(a2.first);
        }
        this.f9136f.b(g0Var, i2, d.a(j));
        Iterator<w.b> it = this.f9138h.iterator();
        while (it.hasNext()) {
            it.next().onPositionDiscontinuity(1);
        }
    }

    public void a(@Nullable u uVar) {
        if (uVar == null) {
            uVar = u.f10620e;
        }
        this.f9136f.b(uVar);
    }

    public y a(y.b bVar) {
        return new y(this.f9136f, bVar, this.t.f10576a, h(), this.f9137g);
    }

    @Override // e.j.a.a.w
    public int a(int i2) {
        return this.f9133c[i2].getTrackType();
    }

    public void a(Message message) {
        int i2 = message.what;
        boolean z = true;
        if (i2 == 0) {
            t tVar = (t) message.obj;
            int i3 = message.arg1;
            if (message.arg2 == -1) {
                z = false;
            }
            a(tVar, i3, z, message.arg2);
        } else if (i2 == 1) {
            u uVar = (u) message.obj;
            if (!this.r.equals(uVar)) {
                this.r = uVar;
                Iterator<w.b> it = this.f9138h.iterator();
                while (it.hasNext()) {
                    it.next().onPlaybackParametersChanged(uVar);
                }
            }
        } else if (i2 == 2) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) message.obj;
            this.s = exoPlaybackException;
            Iterator<w.b> it2 = this.f9138h.iterator();
            while (it2.hasNext()) {
                it2.next().onPlayerError(exoPlaybackException);
            }
        } else {
            throw new IllegalStateException();
        }
    }

    public final void a(t tVar, int i2, boolean z, int i3) {
        this.o -= i2;
        if (this.o == 0) {
            if (tVar.f10579d == -9223372036854775807L) {
                tVar = tVar.a(tVar.f10578c, 0L, tVar.f10580e);
            }
            if ((!this.t.f10576a.c() || this.p) && tVar.f10576a.c()) {
                this.v = 0;
                this.u = 0;
                this.w = 0L;
            }
            int i4 = this.p ? 0 : 2;
            boolean z2 = this.q;
            this.p = false;
            this.q = false;
            a(tVar, z, i3, i4, z2, false);
        }
    }

    public final t a(boolean z, boolean z2, int i2) {
        z.a aVar;
        long j = 0;
        if (z) {
            this.u = 0;
            this.v = 0;
            this.w = 0L;
        } else {
            this.u = h();
            this.v = y();
            this.w = getCurrentPosition();
        }
        if (z) {
            aVar = this.t.a(this.n, this.f8867a);
        } else {
            aVar = this.t.f10578c;
        }
        if (!z) {
            j = this.t.m;
        }
        return new t(z2 ? g0.f8905a : this.t.f10576a, z2 ? null : this.t.f10577b, aVar, j, z ? -9223372036854775807L : this.t.f10580e, i2, false, z2 ? TrackGroupArray.f2521e : this.t.f10583h, z2 ? this.f9132b : this.t.f10584i, aVar, j, 0L, j);
    }

    public final void a(t tVar, boolean z, int i2, int i3, boolean z2, boolean z3) {
        boolean z4 = !this.j.isEmpty();
        this.j.addLast(new b(tVar, this.t, this.f9138h, this.f9134d, z, i2, i3, z2, this.k, z3));
        this.t = tVar;
        if (!z4) {
            while (!this.j.isEmpty()) {
                this.j.peekFirst().a();
                this.j.removeFirst();
            }
        }
    }

    public final long a(z.a aVar, long j) {
        long b2 = d.b(j);
        this.t.f10576a.a(aVar.f10362a, this.f9139i);
        return b2 + this.f9139i.e();
    }
}
