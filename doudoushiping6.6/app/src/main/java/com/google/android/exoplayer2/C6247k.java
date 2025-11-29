package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C6881y;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.trackselection.AbstractC6690h;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.trackselection.C6692i;
import com.google.android.exoplayer2.util.AbstractC6817c;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.google.android.exoplayer2.k */
/* loaded from: classes4.dex */
final class C6247k implements AbstractC6242i {

    /* renamed from: w */
    private static final String f19347w = "ExoPlayerImpl";

    /* renamed from: A */
    private final Handler f19348A;

    /* renamed from: B */
    private final C6250l f19349B;

    /* renamed from: C */
    private final Handler f19350C;

    /* renamed from: D */
    private final CopyOnWriteArraySet<AbstractC6873x.AbstractC6876c> f19351D;

    /* renamed from: E */
    private final AbstractC5959af.C5962b f19352E;

    /* renamed from: F */
    private final AbstractC5959af.C5961a f19353F;

    /* renamed from: G */
    private final ArrayDeque<C6249a> f19354G;

    /* renamed from: H */
    private boolean f19355H;

    /* renamed from: I */
    private int f19356I;

    /* renamed from: J */
    private boolean f19357J;

    /* renamed from: K */
    private int f19358K;

    /* renamed from: L */
    private boolean f19359L;

    /* renamed from: M */
    private boolean f19360M;

    /* renamed from: N */
    private C6849v f19361N;
    @AbstractC0209ag

    /* renamed from: O */
    private ExoPlaybackException f19362O;

    /* renamed from: P */
    private C6693u f19363P;

    /* renamed from: Q */
    private int f19364Q;

    /* renamed from: R */
    private int f19365R;

    /* renamed from: S */
    private long f19366S;

    /* renamed from: x */
    private final AbstractC6884z[] f19367x;

    /* renamed from: y */
    private final AbstractC6690h f19368y;

    /* renamed from: z */
    private final C6692i f19369z;

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: b */
    public AbstractC6873x.AbstractC6880g mo47425b() {
        return null;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: c */
    public AbstractC6873x.AbstractC6878e mo47421c() {
        return null;
    }

    @SuppressLint({"HandlerLeak"})
    public C6247k(AbstractC6884z[] zVarArr, AbstractC6690h hVar, AbstractC6301o oVar, AbstractC6817c cVar) {
        Log.i(f19347w, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [" + C6256m.f19455c + "] [" + C6812ad.f22483e + "]");
        C6808a.m47822b(zVarArr.length > 0);
        this.f19367x = (AbstractC6884z[]) C6808a.m47828a(zVarArr);
        this.f19368y = (AbstractC6690h) C6808a.m47828a(hVar);
        this.f19355H = false;
        this.f19356I = 0;
        this.f19357J = false;
        this.f19351D = new CopyOnWriteArraySet<>();
        this.f19369z = new C6692i(new C5952ab[zVarArr.length], new AbstractC6687f[zVarArr.length], null);
        this.f19352E = new AbstractC5959af.C5962b();
        this.f19353F = new AbstractC5959af.C5961a();
        this.f19361N = C6849v.f22666a;
        this.f19348A = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()) { // from class: com.google.android.exoplayer2.k.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                C6247k.this.m50112a(message);
            }
        };
        this.f19363P = new C6693u(AbstractC5959af.f17295a, 0L, TrackGroupArray.f19903a, this.f19369z);
        this.f19354G = new ArrayDeque<>();
        this.f19349B = new C6250l(zVarArr, hVar, this.f19369z, oVar, this.f19355H, this.f19356I, this.f19357J, this.f19348A, this, cVar);
        this.f19350C = new Handler(this.f19349B.m50073b());
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public Looper mo50113a() {
        return this.f19349B.m50073b();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47427a(AbstractC6873x.AbstractC6876c cVar) {
        this.f19351D.add(cVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: b */
    public void mo47423b(AbstractC6873x.AbstractC6876c cVar) {
        this.f19351D.remove(cVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: d */
    public int mo47418d() {
        return this.f19363P.f21852f;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    @AbstractC0209ag
    /* renamed from: e */
    public ExoPlaybackException mo47417e() {
        return this.f19362O;
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public void mo50110a(AbstractC6541s sVar) {
        mo50109a(sVar, true, true);
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public void mo50109a(AbstractC6541s sVar, boolean z, boolean z2) {
        this.f19362O = null;
        C6693u a = m50105a(z, z2, 2);
        this.f19359L = true;
        this.f19358K++;
        this.f19349B.m50081a(sVar, z, z2);
        m50107a(a, false, 4, 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47426a(boolean z) {
        if (this.f19355H != z) {
            this.f19355H = z;
            this.f19349B.m50077a(z);
            m50107a(this.f19363P, false, 4, 1, false, true);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: f */
    public boolean mo47416f() {
        return this.f19355H;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47431a(int i) {
        if (this.f19356I != i) {
            this.f19356I = i;
            this.f19349B.m50098a(i);
            Iterator<AbstractC6873x.AbstractC6876c> it2 = this.f19351D.iterator();
            while (it2.hasNext()) {
                it2.next().onRepeatModeChanged(i);
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: g */
    public int mo47415g() {
        return this.f19356I;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: b */
    public void mo47422b(boolean z) {
        if (this.f19357J != z) {
            this.f19357J = z;
            this.f19349B.m50063b(z);
            Iterator<AbstractC6873x.AbstractC6876c> it2 = this.f19351D.iterator();
            while (it2.hasNext()) {
                it2.next().onShuffleModeEnabledChanged(z);
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: h */
    public boolean mo47414h() {
        return this.f19357J;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: i */
    public boolean mo47413i() {
        return this.f19363P.f21853g;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: j */
    public void mo47412j() {
        mo47424b(mo47406p());
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: b */
    public void mo47424b(int i) {
        mo47430a(i, C6011c.f17743b);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47429a(long j) {
        mo47430a(mo47406p(), j);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47430a(int i, long j) {
        AbstractC5959af afVar = this.f19363P.f21847a;
        if (i < 0 || (!afVar.m51031a() && i >= afVar.mo48984b())) {
            throw new IllegalSeekPositionException(afVar, i, j);
        }
        this.f19360M = true;
        this.f19358K++;
        if (mo47397y()) {
            Log.w(f19347w, "seekTo ignored because an ad is playing");
            this.f19348A.obtainMessage(0, 1, -1, this.f19363P).sendToTarget();
            return;
        }
        this.f19364Q = i;
        if (afVar.m51031a()) {
            this.f19366S = j == C6011c.f17743b ? 0L : j;
            this.f19365R = 0;
        } else {
            long b = j == C6011c.f17743b ? afVar.m51028a(i, this.f19352E).m51004b() : C6011c.m50781b(j);
            Pair<Integer, Long> a = afVar.m51026a(this.f19352E, this.f19353F, i, b);
            this.f19366S = C6011c.m50783a(b);
            this.f19365R = ((Integer) a.first).intValue();
        }
        this.f19349B.m50092a(afVar, i, C6011c.m50781b(j));
        Iterator<AbstractC6873x.AbstractC6876c> it2 = this.f19351D.iterator();
        while (it2.hasNext()) {
            it2.next().onPositionDiscontinuity(1);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: a */
    public void mo47428a(@AbstractC0209ag C6849v vVar) {
        if (vVar == null) {
            vVar = C6849v.f22666a;
        }
        this.f19349B.m50066b(vVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: k */
    public C6849v mo47411k() {
        return this.f19361N;
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public void mo50111a(@AbstractC0209ag C5954ad adVar) {
        if (adVar == null) {
            adVar = C5954ad.f17266e;
        }
        this.f19349B.m50093a(adVar);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    @AbstractC0209ag
    /* renamed from: l */
    public Object mo47410l() {
        int p = mo47406p();
        if (p > this.f19363P.f21847a.mo48984b()) {
            return null;
        }
        return this.f19363P.f21847a.m51027a(p, this.f19352E, true).f17302a;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: m */
    public void mo47409m() {
        mo47419c(false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: c */
    public void mo47419c(boolean z) {
        if (z) {
            this.f19362O = null;
        }
        C6693u a = m50105a(z, z, 1);
        this.f19358K++;
        this.f19349B.m50057c(z);
        m50107a(a, false, 4, 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: n */
    public void mo47408n() {
        Log.i(f19347w, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [" + C6256m.f19455c + "] [" + C6812ad.f22483e + "] [" + C6256m.m50024a() + "]");
        this.f19349B.m50100a();
        this.f19348A.removeCallbacksAndMessages(null);
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public void mo50104a(AbstractC6242i.C6245c... cVarArr) {
        for (AbstractC6242i.C6245c cVar : cVarArr) {
            mo50106a(cVar.f19344a).m47378a(cVar.f19345b).m47374a(cVar.f19346c).m47364i();
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: a */
    public C6881y mo50106a(C6881y.AbstractC6883b bVar) {
        return new C6881y(this.f19349B, bVar, this.f19363P.f21847a, mo47406p(), this.f19350C);
    }

    @Override // com.google.android.exoplayer2.AbstractC6242i
    /* renamed from: b */
    public void mo50102b(AbstractC6242i.C6245c... cVarArr) {
        ArrayList<C6881y> arrayList = new ArrayList();
        for (AbstractC6242i.C6245c cVar : cVarArr) {
            arrayList.add(mo50106a(cVar.f19344a).m47378a(cVar.f19345b).m47374a(cVar.f19346c).m47364i());
        }
        boolean z = false;
        for (C6881y yVar : arrayList) {
            boolean z2 = z;
            boolean z3 = true;
            while (z3) {
                try {
                    yVar.m47361l();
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

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: o */
    public int mo47407o() {
        if (m50114H()) {
            return this.f19365R;
        }
        return this.f19363P.f21849c.f20812a;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: p */
    public int mo47406p() {
        if (m50114H()) {
            return this.f19364Q;
        }
        return this.f19363P.f21847a.m51030a(this.f19363P.f21849c.f20812a, this.f19353F).f17298c;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: q */
    public int mo47405q() {
        AbstractC5959af afVar = this.f19363P.f21847a;
        if (afVar.m51031a()) {
            return -1;
        }
        return afVar.mo48987a(mo47406p(), this.f19356I, this.f19357J);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: r */
    public int mo47404r() {
        AbstractC5959af afVar = this.f19363P.f21847a;
        if (afVar.m51031a()) {
            return -1;
        }
        return afVar.mo48986b(mo47406p(), this.f19356I, this.f19357J);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: s */
    public long mo47403s() {
        AbstractC5959af afVar = this.f19363P.f21847a;
        if (afVar.m51031a()) {
            return C6011c.f17743b;
        }
        if (!mo47397y()) {
            return afVar.m51028a(mo47406p(), this.f19352E).m51003c();
        }
        AbstractC6541s.C6542a aVar = this.f19363P.f21849c;
        afVar.m51030a(aVar.f20812a, this.f19353F);
        return C6011c.m50783a(this.f19353F.m51011c(aVar.f20813b, aVar.f20814c));
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: t */
    public long mo47402t() {
        if (m50114H()) {
            return this.f19366S;
        }
        return m50103b(this.f19363P.f21856j);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: u */
    public long mo47401u() {
        if (m50114H()) {
            return this.f19366S;
        }
        return m50103b(this.f19363P.f21857k);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: v */
    public int mo47400v() {
        long u = mo47401u();
        long s = mo47403s();
        if (u == C6011c.f17743b || s == C6011c.f17743b) {
            return 0;
        }
        if (s == 0) {
            return 100;
        }
        return C6812ad.m47797a((int) ((u * 100) / s), 0, 100);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: w */
    public boolean mo47399w() {
        AbstractC5959af afVar = this.f19363P.f21847a;
        return !afVar.m51031a() && afVar.m51028a(mo47406p(), this.f19352E).f17306e;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: x */
    public boolean mo47398x() {
        AbstractC5959af afVar = this.f19363P.f21847a;
        return !afVar.m51031a() && afVar.m51028a(mo47406p(), this.f19352E).f17305d;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: y */
    public boolean mo47397y() {
        return !m50114H() && this.f19363P.f21849c.m48972a();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: z */
    public int mo47396z() {
        if (mo47397y()) {
            return this.f19363P.f21849c.f20813b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: A */
    public int mo47438A() {
        if (mo47397y()) {
            return this.f19363P.f21849c.f20814c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: B */
    public long mo47437B() {
        if (!mo47397y()) {
            return mo47402t();
        }
        this.f19363P.f21847a.m51030a(this.f19363P.f21849c.f20812a, this.f19353F);
        return this.f19353F.m51013c() + C6011c.m50783a(this.f19363P.f21851e);
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: C */
    public int mo47436C() {
        return this.f19367x.length;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: c */
    public int mo47420c(int i) {
        return this.f19367x[i].mo47358a();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: D */
    public TrackGroupArray mo47435D() {
        return this.f19363P.f21854h;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: E */
    public C6689g mo47434E() {
        return this.f19363P.f21855i.f21845c;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: F */
    public AbstractC5959af mo47433F() {
        return this.f19363P.f21847a;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x
    /* renamed from: G */
    public Object mo47432G() {
        return this.f19363P.f21848b;
    }

    /* renamed from: a */
    void m50112a(Message message) {
        int i = message.what;
        boolean z = true;
        if (i == 0) {
            C6693u uVar = (C6693u) message.obj;
            int i2 = message.arg1;
            if (message.arg2 == -1) {
                z = false;
            }
            m50108a(uVar, i2, z, message.arg2);
        } else if (i == 1) {
            C6849v vVar = (C6849v) message.obj;
            if (!this.f19361N.equals(vVar)) {
                this.f19361N = vVar;
                Iterator<AbstractC6873x.AbstractC6876c> it2 = this.f19351D.iterator();
                while (it2.hasNext()) {
                    it2.next().onPlaybackParametersChanged(vVar);
                }
            }
        } else if (i == 2) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) message.obj;
            this.f19362O = exoPlaybackException;
            Iterator<AbstractC6873x.AbstractC6876c> it3 = this.f19351D.iterator();
            while (it3.hasNext()) {
                it3.next().onPlayerError(exoPlaybackException);
            }
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private void m50108a(C6693u uVar, int i, boolean z, int i2) {
        this.f19358K -= i;
        if (this.f19358K == 0) {
            if (uVar.f21850d == C6011c.f17743b) {
                uVar = uVar.m48308a(uVar.f21849c, 0L, uVar.f21851e);
            }
            C6693u uVar2 = uVar;
            if ((!this.f19363P.f21847a.m51031a() || this.f19359L) && uVar2.f21847a.m51031a()) {
                this.f19365R = 0;
                this.f19364Q = 0;
                this.f19366S = 0L;
            }
            int i3 = this.f19359L ? 0 : 2;
            boolean z2 = this.f19360M;
            this.f19359L = false;
            this.f19360M = false;
            m50107a(uVar2, z, i2, i3, z2, false);
        }
    }

    /* renamed from: a */
    private C6693u m50105a(boolean z, boolean z2, int i) {
        if (z) {
            this.f19364Q = 0;
            this.f19365R = 0;
            this.f19366S = 0L;
        } else {
            this.f19364Q = mo47406p();
            this.f19365R = mo47407o();
            this.f19366S = mo47402t();
        }
        return new C6693u(z2 ? AbstractC5959af.f17295a : this.f19363P.f21847a, z2 ? null : this.f19363P.f21848b, this.f19363P.f21849c, this.f19363P.f21850d, this.f19363P.f21851e, i, false, z2 ? TrackGroupArray.f19903a : this.f19363P.f21854h, z2 ? this.f19369z : this.f19363P.f21855i);
    }

    /* renamed from: a */
    private void m50107a(C6693u uVar, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean z4 = !this.f19354G.isEmpty();
        this.f19354G.addLast(new C6249a(uVar, this.f19363P, this.f19351D, this.f19368y, z, i, i2, z2, this.f19355H, z3));
        this.f19363P = uVar;
        if (!z4) {
            while (!this.f19354G.isEmpty()) {
                this.f19354G.peekFirst().m50101a();
                this.f19354G.removeFirst();
            }
        }
    }

    /* renamed from: b */
    private long m50103b(long j) {
        long a = C6011c.m50783a(j);
        if (this.f19363P.f21849c.m48972a()) {
            return a;
        }
        this.f19363P.f21847a.m51030a(this.f19363P.f21849c.f20812a, this.f19353F);
        return a + this.f19353F.m51013c();
    }

    /* renamed from: H */
    private boolean m50114H() {
        return this.f19363P.f21847a.m51031a() || this.f19358K > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.k$a */
    /* loaded from: classes4.dex */
    public static final class C6249a {

        /* renamed from: a */
        private final C6693u f19371a;

        /* renamed from: b */
        private final Set<AbstractC6873x.AbstractC6876c> f19372b;

        /* renamed from: c */
        private final AbstractC6690h f19373c;

        /* renamed from: d */
        private final boolean f19374d;

        /* renamed from: e */
        private final int f19375e;

        /* renamed from: f */
        private final int f19376f;

        /* renamed from: g */
        private final boolean f19377g;

        /* renamed from: h */
        private final boolean f19378h;

        /* renamed from: i */
        private final boolean f19379i;

        /* renamed from: j */
        private final boolean f19380j;

        /* renamed from: k */
        private final boolean f19381k;

        /* renamed from: l */
        private final boolean f19382l;

        public C6249a(C6693u uVar, C6693u uVar2, Set<AbstractC6873x.AbstractC6876c> set, AbstractC6690h hVar, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
            this.f19371a = uVar;
            this.f19372b = set;
            this.f19373c = hVar;
            this.f19374d = z;
            this.f19375e = i;
            this.f19376f = i2;
            this.f19377g = z2;
            this.f19378h = z3;
            boolean z5 = false;
            this.f19379i = z4 || uVar2.f21852f != uVar.f21852f;
            this.f19380j = (uVar2.f21847a == uVar.f21847a && uVar2.f21848b == uVar.f21848b) ? false : true;
            this.f19381k = uVar2.f21853g != uVar.f21853g;
            this.f19382l = uVar2.f21855i != uVar.f21855i ? true : z5;
        }

        /* renamed from: a */
        public void m50101a() {
            if (this.f19380j || this.f19376f == 0) {
                for (AbstractC6873x.AbstractC6876c cVar : this.f19372b) {
                    cVar.onTimelineChanged(this.f19371a.f21847a, this.f19371a.f21848b, this.f19376f);
                }
            }
            if (this.f19374d) {
                for (AbstractC6873x.AbstractC6876c cVar2 : this.f19372b) {
                    cVar2.onPositionDiscontinuity(this.f19375e);
                }
            }
            if (this.f19382l) {
                this.f19373c.mo48318a(this.f19371a.f21855i.f21846d);
                for (AbstractC6873x.AbstractC6876c cVar3 : this.f19372b) {
                    cVar3.onTracksChanged(this.f19371a.f21854h, this.f19371a.f21855i.f21845c);
                }
            }
            if (this.f19381k) {
                for (AbstractC6873x.AbstractC6876c cVar4 : this.f19372b) {
                    cVar4.onLoadingChanged(this.f19371a.f21853g);
                }
            }
            if (this.f19379i) {
                for (AbstractC6873x.AbstractC6876c cVar5 : this.f19372b) {
                    cVar5.onPlayerStateChanged(this.f19378h, this.f19371a.f21852f);
                }
            }
            if (this.f19377g) {
                for (AbstractC6873x.AbstractC6876c cVar6 : this.f19372b) {
                    cVar6.onSeekProcessed();
                }
            }
        }
    }
}
