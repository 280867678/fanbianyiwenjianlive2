package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.trackselection.g;
import com.google.android.exoplayer2.trackselection.h;
import com.google.android.exoplayer2.u;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: ExoPlayerImpl.java */
/* loaded from: classes.dex */
final class i implements g {
    private static final String S = "ExoPlayerImpl";
    private final j A;
    private final Handler B;
    private final CopyOnWriteArraySet<Player.b> C;
    private final a0.c D;
    private final a0.b E;
    private final ArrayDeque<b> F;
    private boolean G;
    private int H;
    private boolean I;
    private int J;
    private boolean K;
    private boolean L;
    private s M;
    @Nullable
    private ExoPlaybackException N;
    private PlaybackInfo O;
    private int P;
    private int Q;
    private long R;
    private final Renderer[] w;
    private final h x;
    private final com.google.android.exoplayer2.trackselection.i y;
    private final Handler z;

    /* compiled from: ExoPlayerImpl.java */
    /* loaded from: classes.dex */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            i.this.a(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExoPlayerImpl.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final PlaybackInfo f4929a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<Player.b> f4930b;

        /* renamed from: c  reason: collision with root package name */
        private final h f4931c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f4932d;
        private final int e;
        private final int f;
        private final boolean g;
        private final boolean h;
        private final boolean i;
        private final boolean j;
        private final boolean k;
        private final boolean l;

        public b(PlaybackInfo rVar, PlaybackInfo rVar2, Set<Player.b> set, h hVar, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            this.f4929a = rVar;
            this.f4930b = set;
            this.f4931c = hVar;
            this.f4932d = z;
            this.e = i;
            this.f = i2;
            this.g = z2;
            this.h = z3;
            boolean z5 = false;
            this.i = z4 || rVar2.f != rVar.f;
            this.j = (rVar2.f5037a == rVar.f5037a && rVar2.f5038b == rVar.f5038b) ? false : true;
            this.k = rVar2.g != rVar.g;
            this.l = rVar2.i != rVar.i ? true : z5;
        }

        public void a() {
            if (this.j || this.f == 0) {
                for (Player.b bVar : this.f4930b) {
                    PlaybackInfo rVar = this.f4929a;
                    bVar.a(rVar.f5037a, rVar.f5038b, this.f);
                }
            }
            if (this.f4932d) {
                for (Player.b bVar2 : this.f4930b) {
                    bVar2.b(this.e);
                }
            }
            if (this.l) {
                this.f4931c.a(this.f4929a.i.f5471d);
                for (Player.b bVar3 : this.f4930b) {
                    PlaybackInfo rVar2 = this.f4929a;
                    bVar3.a(rVar2.h, rVar2.i.f5470c);
                }
            }
            if (this.k) {
                for (Player.b bVar4 : this.f4930b) {
                    bVar4.a(this.f4929a.g);
                }
            }
            if (this.i) {
                for (Player.b bVar5 : this.f4930b) {
                    bVar5.a(this.h, this.f4929a.f);
                }
            }
            if (this.g) {
                for (Player.b bVar6 : this.f4930b) {
                    bVar6.e();
                }
            }
        }
    }

    @SuppressLint({"HandlerLeak"})
    public i(Renderer[] rendererArr, h hVar, m mVar, c cVar) {
        Log.i(S, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [" + k.f4945c + "] [" + b0.e + "]");
        com.google.android.exoplayer2.util.a.b(rendererArr.length > 0);
        this.w = (Renderer[]) com.google.android.exoplayer2.util.a.a(rendererArr);
        this.x = (h) com.google.android.exoplayer2.util.a.a(hVar);
        this.G = false;
        this.H = 0;
        this.I = false;
        this.C = new CopyOnWriteArraySet<>();
        this.y = new com.google.android.exoplayer2.trackselection.i(new w[rendererArr.length], new f[rendererArr.length], null);
        this.D = new a0.c();
        this.E = new a0.b();
        this.M = s.e;
        this.z = new a(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.O = new PlaybackInfo(a0.f4443a, 0L, TrackGroupArray.r0, this.y);
        this.F = new ArrayDeque<>();
        this.A = new j(rendererArr, hVar, this.y, mVar, this.G, this.H, this.I, this.z, this, cVar);
        this.B = new Handler(this.A.b());
    }

    private boolean B() {
        return this.O.f5037a.c() || this.J > 0;
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.c A() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(Player.b bVar) {
        this.C.add(bVar);
    }

    @Override // com.google.android.exoplayer2.g
    public Looper b() {
        return this.A.b();
    }

    @Override // com.google.android.exoplayer2.Player
    public void c(boolean z) {
        if (this.G != z) {
            this.G = z;
            this.A.a(z);
            a(this.O, false, 4, 1, false, true);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean d() {
        return !B() && this.O.f5039c.a();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean e() {
        return this.G;
    }

    @Override // com.google.android.exoplayer2.Player
    public int f() {
        return this.w.length;
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    public ExoPlaybackException g() {
        return this.N;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        if (B()) {
            return this.R;
        }
        return a(this.O.j);
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        a0 a0Var = this.O.f5037a;
        if (a0Var.c()) {
            return C.f4435b;
        }
        if (!d()) {
            return a0Var.a(n(), this.D).c();
        }
        s.a aVar = this.O.f5039c;
        a0Var.a(aVar.f5281a, this.E);
        return C.b(this.E.a(aVar.f5282b, aVar.f5283c));
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.O.f;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        return this.H;
    }

    @Override // com.google.android.exoplayer2.Player
    public int h() {
        if (B()) {
            return this.Q;
        }
        return this.O.f5039c.f5281a;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean i() {
        a0 a0Var = this.O.f5037a;
        return !a0Var.c() && a0Var.a(n(), this.D).f4451d;
    }

    @Override // com.google.android.exoplayer2.Player
    public void j() {
        a(n());
    }

    @Override // com.google.android.exoplayer2.Player
    public int k() {
        if (d()) {
            return this.O.f5039c.f5283c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean l() {
        a0 a0Var = this.O.f5037a;
        return !a0Var.c() && a0Var.a(n(), this.D).e;
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    public Object m() {
        int n = n();
        if (n > this.O.f5037a.b()) {
            return null;
        }
        return this.O.f5037a.a(n, this.D, true).f4448a;
    }

    @Override // com.google.android.exoplayer2.Player
    public int n() {
        if (B()) {
            return this.P;
        }
        PlaybackInfo rVar = this.O;
        return rVar.f5037a.a(rVar.f5039c.f5281a, this.E).f4446c;
    }

    @Override // com.google.android.exoplayer2.Player
    public Player.d o() {
        return null;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean p() {
        return this.O.g;
    }

    @Override // com.google.android.exoplayer2.Player
    public long q() {
        if (!d()) {
            return getCurrentPosition();
        }
        PlaybackInfo rVar = this.O;
        rVar.f5037a.a(rVar.f5039c.f5281a, this.E);
        return this.E.e() + C.b(this.O.e);
    }

    @Override // com.google.android.exoplayer2.Player
    public int r() {
        a0 a0Var = this.O.f5037a;
        if (a0Var.c()) {
            return -1;
        }
        return a0Var.b(n(), this.H, this.I);
    }

    @Override // com.google.android.exoplayer2.Player
    public void release() {
        Log.i(S, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [" + k.f4945c + "] [" + b0.e + "] [" + k.a() + "]");
        this.A.c();
        this.z.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.exoplayer2.Player
    public Object s() {
        return this.O.f5038b;
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(long j) {
        a(n(), j);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(int i) {
        if (this.H != i) {
            this.H = i;
            this.A.a(i);
            Iterator<Player.b> it = this.C.iterator();
            while (it.hasNext()) {
                it.next().onRepeatModeChanged(i);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        b(false);
    }

    @Override // com.google.android.exoplayer2.Player
    public long t() {
        if (B()) {
            return this.R;
        }
        return a(this.O.k);
    }

    @Override // com.google.android.exoplayer2.Player
    public int u() {
        if (d()) {
            return this.O.f5039c.f5282b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public int v() {
        a0 a0Var = this.O.f5037a;
        if (a0Var.c()) {
            return -1;
        }
        return a0Var.a(n(), this.H, this.I);
    }

    @Override // com.google.android.exoplayer2.Player
    public TrackGroupArray w() {
        return this.O.h;
    }

    @Override // com.google.android.exoplayer2.Player
    public a0 x() {
        return this.O.f5037a;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean y() {
        return this.I;
    }

    @Override // com.google.android.exoplayer2.Player
    public g z() {
        return this.O.i.f5470c;
    }

    @Override // com.google.android.exoplayer2.g
    public void a(s sVar) {
        a(sVar, true, true);
    }

    @Override // com.google.android.exoplayer2.Player
    public void b(Player.b bVar) {
        this.C.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.g
    public void a(s sVar, boolean z, boolean z2) {
        this.N = null;
        PlaybackInfo a2 = a(z, z2, 2);
        this.K = true;
        this.J++;
        this.A.a(sVar, z, z2);
        a(a2, false, 4, 1, false, false);
    }

    @Override // com.google.android.exoplayer2.Player
    public void b(boolean z) {
        if (z) {
            this.N = null;
        }
        PlaybackInfo a2 = a(z, z, 1);
        this.J++;
        this.A.c(z);
        a(a2, false, 4, 1, false, false);
    }

    @Override // com.google.android.exoplayer2.Player
    public s c() {
        return this.M;
    }

    @Override // com.google.android.exoplayer2.g
    public void b(g.c... cVarArr) {
        for (g.c cVar : cVarArr) {
            a(cVar.f4925a).a(cVar.f4926b).a(cVar.f4927c).l();
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(boolean z) {
        if (this.I != z) {
            this.I = z;
            this.A.b(z);
            Iterator<Player.b> it = this.C.iterator();
            while (it.hasNext()) {
                it.next().b(z);
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public int b(int i) {
        return this.w[i].d();
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(int i) {
        a(i, C.f4435b);
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(int i, long j) {
        a0 a0Var = this.O.f5037a;
        if (i < 0 || (!a0Var.c() && i >= a0Var.b())) {
            throw new IllegalSeekPositionException(a0Var, i, j);
        }
        this.L = true;
        this.J++;
        if (d()) {
            Log.w(S, "seekTo ignored because an ad is playing");
            this.z.obtainMessage(0, 1, -1, this.O).sendToTarget();
            return;
        }
        this.P = i;
        if (a0Var.c()) {
            this.R = j == C.f4435b ? 0L : j;
            this.Q = 0;
        } else {
            long b2 = j == C.f4435b ? a0Var.a(i, this.D).b() : C.a(j);
            Pair<Integer, Long> a2 = a0Var.a(this.D, this.E, i, b2);
            this.R = C.b(b2);
            this.Q = ((Integer) a2.first).intValue();
        }
        this.A.a(a0Var, i, C.a(j));
        Iterator<Player.b> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().b(1);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void a(@Nullable s sVar) {
        if (sVar == null) {
            sVar = s.e;
        }
        this.A.b(sVar);
    }

    @Override // com.google.android.exoplayer2.g
    public void a(@Nullable y yVar) {
        if (yVar == null) {
            yVar = y.g;
        }
        this.A.a(yVar);
    }

    @Override // com.google.android.exoplayer2.g
    public u a(u.b bVar) {
        return new u(this.A, bVar, this.O.f5037a, n(), this.B);
    }

    @Override // com.google.android.exoplayer2.g
    public void a(g.c... cVarArr) {
        ArrayList<u> arrayList = new ArrayList();
        for (g.c cVar : cVarArr) {
            arrayList.add(a(cVar.f4925a).a(cVar.f4926b).a(cVar.f4927c).l());
        }
        boolean z = false;
        for (u uVar : arrayList) {
            boolean z2 = z;
            boolean z3 = true;
            while (z3) {
                try {
                    uVar.a();
                    z3 = false;
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
            z = z2;
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public int a() {
        long t = t();
        long duration = getDuration();
        if (t == C.f4435b || duration == C.f4435b) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return b0.a((int) ((t * 100) / duration), 0, 100);
    }

    void a(Message message) {
        int i = message.what;
        boolean z = true;
        if (i == 0) {
            PlaybackInfo rVar = (PlaybackInfo) message.obj;
            int i2 = message.arg1;
            if (message.arg2 == -1) {
                z = false;
            }
            a(rVar, i2, z, message.arg2);
        } else if (i == 1) {
            s sVar = (s) message.obj;
            if (!this.M.equals(sVar)) {
                this.M = sVar;
                Iterator<Player.b> it = this.C.iterator();
                while (it.hasNext()) {
                    it.next().a(sVar);
                }
            }
        } else if (i == 2) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) message.obj;
            this.N = exoPlaybackException;
            Iterator<Player.b> it2 = this.C.iterator();
            while (it2.hasNext()) {
                it2.next().a(exoPlaybackException);
            }
        } else {
            throw new IllegalStateException();
        }
    }

    private void a(PlaybackInfo rVar, int i, boolean z, int i2) {
        this.J -= i;
        if (this.J == 0) {
            if (rVar.f5040d == C.f4435b) {
                rVar = rVar.a(rVar.f5039c, 0L, rVar.e);
            }
            if ((!this.O.f5037a.c() || this.K) && rVar.f5037a.c()) {
                this.Q = 0;
                this.P = 0;
                this.R = 0L;
            }
            int i3 = this.K ? 0 : 2;
            boolean z2 = this.L;
            this.K = false;
            this.L = false;
            a(rVar, z, i2, i3, z2, false);
        }
    }

    private PlaybackInfo a(boolean z, boolean z2, int i) {
        if (z) {
            this.P = 0;
            this.Q = 0;
            this.R = 0L;
        } else {
            this.P = n();
            this.Q = h();
            this.R = getCurrentPosition();
        }
        a0 a0Var = z2 ? a0.f4443a : this.O.f5037a;
        Object obj = z2 ? null : this.O.f5038b;
        PlaybackInfo rVar = this.O;
        return new PlaybackInfo(a0Var, obj, rVar.f5039c, rVar.f5040d, rVar.e, i, false, z2 ? TrackGroupArray.r0 : rVar.h, z2 ? this.y : this.O.i);
    }

    private void a(PlaybackInfo rVar, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean z4 = !this.F.isEmpty();
        this.F.addLast(new b(rVar, this.O, this.C, this.x, z, i, i2, z2, this.G, z3));
        this.O = rVar;
        if (!z4) {
            while (!this.F.isEmpty()) {
                this.F.peekFirst().a();
                this.F.removeFirst();
            }
        }
    }

    private long a(long j) {
        long b2 = C.b(j);
        if (this.O.f5039c.a()) {
            return b2;
        }
        PlaybackInfo rVar = this.O;
        rVar.f5037a.a(rVar.f5039c.f5281a, this.E);
        return b2 + this.E.e();
    }
}
