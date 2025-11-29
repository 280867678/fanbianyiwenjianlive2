package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.C6238g;
import com.google.android.exoplayer2.C6881y;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.trackselection.AbstractC6690h;
import com.google.android.exoplayer2.trackselection.C6692i;
import com.google.android.exoplayer2.util.AbstractC6817c;
import com.google.android.exoplayer2.util.AbstractC6824j;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6810ab;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.l */
/* loaded from: classes4.dex */
public final class C6250l implements Handler.Callback, C6238g.AbstractC6239a, AbstractC6539r.AbstractC6540a, AbstractC6541s.AbstractC6543b, AbstractC6690h.AbstractC6691a, C6881y.AbstractC6882a {

    /* renamed from: a */
    public static final int f19383a = 0;

    /* renamed from: b */
    public static final int f19384b = 1;

    /* renamed from: c */
    public static final int f19385c = 2;

    /* renamed from: d */
    private static final String f19386d = "ExoPlayerImplInternal";

    /* renamed from: e */
    private static final int f19387e = 0;

    /* renamed from: f */
    private static final int f19388f = 1;

    /* renamed from: g */
    private static final int f19389g = 2;

    /* renamed from: h */
    private static final int f19390h = 3;

    /* renamed from: i */
    private static final int f19391i = 4;

    /* renamed from: j */
    private static final int f19392j = 5;

    /* renamed from: k */
    private static final int f19393k = 6;

    /* renamed from: l */
    private static final int f19394l = 7;

    /* renamed from: m */
    private static final int f19395m = 8;

    /* renamed from: n */
    private static final int f19396n = 9;

    /* renamed from: o */
    private static final int f19397o = 10;

    /* renamed from: p */
    private static final int f19398p = 11;

    /* renamed from: q */
    private static final int f19399q = 12;

    /* renamed from: r */
    private static final int f19400r = 13;

    /* renamed from: s */
    private static final int f19401s = 14;

    /* renamed from: t */
    private static final int f19402t = 15;

    /* renamed from: u */
    private static final int f19403u = 10;

    /* renamed from: v */
    private static final int f19404v = 10;

    /* renamed from: w */
    private static final int f19405w = 1000;

    /* renamed from: A */
    private final C6692i f19406A;

    /* renamed from: B */
    private final AbstractC6301o f19407B;

    /* renamed from: C */
    private final AbstractC6824j f19408C;

    /* renamed from: D */
    private final HandlerThread f19409D;

    /* renamed from: E */
    private final Handler f19410E;

    /* renamed from: F */
    private final AbstractC6242i f19411F;

    /* renamed from: G */
    private final AbstractC5959af.C5962b f19412G;

    /* renamed from: H */
    private final AbstractC5959af.C5961a f19413H;

    /* renamed from: I */
    private final long f19414I;

    /* renamed from: J */
    private final boolean f19415J;

    /* renamed from: K */
    private final C6238g f19416K;

    /* renamed from: M */
    private final ArrayList<C6253b> f19418M;

    /* renamed from: N */
    private final AbstractC6817c f19419N;

    /* renamed from: Q */
    private C6693u f19422Q;

    /* renamed from: R */
    private AbstractC6541s f19423R;

    /* renamed from: S */
    private AbstractC6884z[] f19424S;

    /* renamed from: T */
    private boolean f19425T;

    /* renamed from: U */
    private boolean f19426U;

    /* renamed from: V */
    private boolean f19427V;

    /* renamed from: W */
    private int f19428W;

    /* renamed from: X */
    private boolean f19429X;

    /* renamed from: Y */
    private int f19430Y;

    /* renamed from: Z */
    private C6255d f19431Z;

    /* renamed from: aa */
    private long f19432aa;

    /* renamed from: ab */
    private int f19433ab;

    /* renamed from: x */
    private final AbstractC6884z[] f19434x;

    /* renamed from: y */
    private final AbstractC5951aa[] f19435y;

    /* renamed from: z */
    private final AbstractC6690h f19436z;

    /* renamed from: O */
    private final C6341s f19420O = new C6341s();

    /* renamed from: P */
    private C5954ad f19421P = C5954ad.f17266e;

    /* renamed from: L */
    private final C6254c f19417L = new C6254c();

    public C6250l(AbstractC6884z[] zVarArr, AbstractC6690h hVar, C6692i iVar, AbstractC6301o oVar, boolean z, int i, boolean z2, Handler handler, AbstractC6242i iVar2, AbstractC6817c cVar) {
        this.f19434x = zVarArr;
        this.f19436z = hVar;
        this.f19406A = iVar;
        this.f19407B = oVar;
        this.f19426U = z;
        this.f19428W = i;
        this.f19429X = z2;
        this.f19410E = handler;
        this.f19411F = iVar2;
        this.f19419N = cVar;
        this.f19414I = oVar.mo49843e();
        this.f19415J = oVar.mo49842f();
        this.f19422Q = new C6693u(AbstractC5959af.f17295a, C6011c.f17743b, TrackGroupArray.f19903a, iVar);
        this.f19435y = new AbstractC5951aa[zVarArr.length];
        for (int i2 = 0; i2 < zVarArr.length; i2++) {
            zVarArr[i2].mo47357a(i2);
            this.f19435y[i2] = zVarArr[i2].mo47352b();
        }
        this.f19416K = new C6238g(this, cVar);
        this.f19418M = new ArrayList<>();
        this.f19424S = new AbstractC6884z[0];
        this.f19412G = new AbstractC5959af.C5962b();
        this.f19413H = new AbstractC5959af.C5961a();
        hVar.m48319a((AbstractC6690h.AbstractC6691a) this);
        this.f19409D = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f19409D.start();
        this.f19408C = cVar.mo47539a(this.f19409D.getLooper(), this);
    }

    /* renamed from: a */
    public void m50081a(AbstractC6541s sVar, boolean z, boolean z2) {
        this.f19408C.mo47534a(0, z ? 1 : 0, z2 ? 1 : 0, sVar).sendToTarget();
    }

    /* renamed from: a */
    public void m50077a(boolean z) {
        this.f19408C.mo47535a(1, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: a */
    public void m50098a(int i) {
        this.f19408C.mo47535a(12, i, 0).sendToTarget();
    }

    /* renamed from: b */
    public void m50063b(boolean z) {
        this.f19408C.mo47535a(13, z ? 1 : 0, 0).sendToTarget();
    }

    /* renamed from: a */
    public void m50092a(AbstractC5959af afVar, int i, long j) {
        this.f19408C.mo47532a(3, new C6255d(afVar, i, j)).sendToTarget();
    }

    /* renamed from: b */
    public void m50066b(C6849v vVar) {
        this.f19408C.mo47532a(4, vVar).sendToTarget();
    }

    /* renamed from: a */
    public void m50093a(C5954ad adVar) {
        this.f19408C.mo47532a(5, adVar).sendToTarget();
    }

    /* renamed from: c */
    public void m50057c(boolean z) {
        this.f19408C.mo47535a(6, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.C6881y.AbstractC6882a
    /* renamed from: a */
    public synchronized void mo47360a(C6881y yVar) {
        if (this.f19425T) {
            Log.w(f19386d, "Ignoring messages sent after release.");
            yVar.m47371b(false);
            return;
        }
        this.f19408C.mo47532a(14, yVar).sendToTarget();
    }

    /* renamed from: a */
    public synchronized void m50100a() {
        if (!this.f19425T) {
            this.f19408C.mo47528b(7);
            boolean z = false;
            while (!this.f19425T) {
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
    public Looper m50073b() {
        return this.f19409D.getLooper();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s.AbstractC6543b
    /* renamed from: a */
    public void mo48970a(AbstractC6541s sVar, AbstractC5959af afVar, Object obj) {
        this.f19408C.mo47532a(8, new C6252a(sVar, afVar, obj)).sendToTarget();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.AbstractC6539r.AbstractC6540a
    /* renamed from: a */
    public void mo48849a(AbstractC6539r rVar) {
        this.f19408C.mo47532a(9, rVar).sendToTarget();
    }

    /* renamed from: b */
    public void mo48767a(AbstractC6539r rVar) {
        this.f19408C.mo47532a(10, rVar).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6690h.AbstractC6691a
    /* renamed from: c */
    public void mo48315c() {
        this.f19408C.mo47528b(11);
    }

    @Override // com.google.android.exoplayer2.C6238g.AbstractC6239a
    /* renamed from: a */
    public void mo50079a(C6849v vVar) {
        this.f19410E.obtainMessage(1, vVar).sendToTarget();
        m50099a(vVar.f22667b);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    m50067b((AbstractC6541s) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    m50050e(message.arg1 != 0);
                    break;
                case 2:
                    m50045h();
                    break;
                case 3:
                    m50089a((C6255d) message.obj);
                    break;
                case 4:
                    m50060c((C6849v) message.obj);
                    break;
                case 5:
                    m50070b((C5954ad) message.obj);
                    break;
                case 6:
                    m50076a(message.arg1 != 0, true);
                    break;
                case 7:
                    m50043i();
                    return true;
                case 8:
                    m50091a((C6252a) message.obj);
                    break;
                case 9:
                    m50061c((AbstractC6539r) message.obj);
                    break;
                case 10:
                    m50055d((AbstractC6539r) message.obj);
                    break;
                case 11:
                    m50040l();
                    break;
                case 12:
                    m50062c(message.arg1);
                    break;
                case 13:
                    m50048f(message.arg1 != 0);
                    break;
                case 14:
                    m50065b((C6881y) message.obj);
                    break;
                case 15:
                    m50054d((C6881y) message.obj);
                    break;
                default:
                    return false;
            }
            m50056d();
        } catch (ExoPlaybackException e) {
            Log.e(f19386d, "Playback error.", e);
            m50076a(false, false);
            this.f19410E.obtainMessage(2, e).sendToTarget();
            m50056d();
        } catch (IOException e2) {
            Log.e(f19386d, "Source error.", e2);
            m50076a(false, false);
            this.f19410E.obtainMessage(2, ExoPlaybackException.createForSource(e2)).sendToTarget();
            m50056d();
        } catch (RuntimeException e3) {
            Log.e(f19386d, "Internal runtime error.", e3);
            m50076a(false, false);
            this.f19410E.obtainMessage(2, ExoPlaybackException.createForUnexpected(e3)).sendToTarget();
            m50056d();
        }
        return true;
    }

    /* renamed from: b */
    private void m50072b(int i) {
        if (this.f19422Q.f21852f != i) {
            this.f19422Q = this.f19422Q.m48305b(i);
        }
    }

    /* renamed from: d */
    private void m50053d(boolean z) {
        if (this.f19422Q.f21853g != z) {
            this.f19422Q = this.f19422Q.m48306a(z);
        }
    }

    /* renamed from: d */
    private void m50056d() {
        if (this.f19417L.m50029a(this.f19422Q)) {
            this.f19410E.obtainMessage(0, this.f19417L.f19447b, this.f19417L.f19448c ? this.f19417L.f19449d : -1, this.f19422Q).sendToTarget();
            this.f19417L.m50026b(this.f19422Q);
        }
    }

    /* renamed from: b */
    private void m50067b(AbstractC6541s sVar, boolean z, boolean z2) {
        this.f19430Y++;
        m50075a(true, z, z2);
        this.f19407B.mo49850a();
        this.f19423R = sVar;
        m50072b(2);
        sVar.mo48975a(this.f19411F, true, this);
        this.f19408C.mo47528b(2);
    }

    /* renamed from: e */
    private void m50050e(boolean z) throws ExoPlaybackException {
        this.f19427V = false;
        this.f19426U = z;
        if (!z) {
            m50049f();
            m50047g();
        } else if (this.f19422Q.f21852f == 3) {
            m50052e();
            this.f19408C.mo47528b(2);
        } else if (this.f19422Q.f21852f == 2) {
            this.f19408C.mo47528b(2);
        }
    }

    /* renamed from: c */
    private void m50062c(int i) throws ExoPlaybackException {
        this.f19428W = i;
        if (!this.f19420O.m49703a(i)) {
            m50046g(true);
        }
    }

    /* renamed from: f */
    private void m50048f(boolean z) throws ExoPlaybackException {
        this.f19429X = z;
        if (!this.f19420O.m49686a(z)) {
            m50046g(true);
        }
    }

    /* renamed from: g */
    private void m50046g(boolean z) throws ExoPlaybackException {
        AbstractC6541s.C6542a aVar = this.f19420O.m49679c().f19819h.f19827a;
        long a = m50082a(aVar, this.f19422Q.f21856j, true);
        if (a != this.f19422Q.f21856j) {
            C6693u uVar = this.f19422Q;
            this.f19422Q = uVar.m48308a(aVar, a, uVar.f21851e);
            if (z) {
                this.f19417L.m50028b(4);
            }
        }
    }

    /* renamed from: e */
    private void m50052e() throws ExoPlaybackException {
        this.f19427V = false;
        this.f19416K.m50141a();
        for (AbstractC6884z zVar : this.f19424S) {
            zVar.mo47340v_();
        }
    }

    /* renamed from: f */
    private void m50049f() throws ExoPlaybackException {
        this.f19416K.m50138b();
        for (AbstractC6884z zVar : this.f19424S) {
            m50078a(zVar);
        }
    }

    /* renamed from: g */
    private void m50047g() throws ExoPlaybackException {
        if (this.f19420O.m49676f()) {
            C6339p c = this.f19420O.m49679c();
            long c2 = c.f19812a.mo48844c();
            if (c2 != C6011c.f17743b) {
                m50095a(c2);
                if (c2 != this.f19422Q.f21856j) {
                    C6693u uVar = this.f19422Q;
                    this.f19422Q = uVar.m48308a(uVar.f21849c, c2, this.f19422Q.f21851e);
                    this.f19417L.m50028b(4);
                }
            } else {
                this.f19432aa = this.f19416K.m50136c();
                long b = c.m49715b(this.f19432aa);
                m50071b(this.f19422Q.f21856j, b);
                this.f19422Q.f21856j = b;
            }
            this.f19422Q.f21857k = this.f19424S.length == 0 ? c.f19819h.f19831e : c.m49719a(true);
        }
    }

    /* renamed from: h */
    private void m50045h() throws ExoPlaybackException, IOException {
        AbstractC6884z[] zVarArr;
        long b = this.f19419N.mo47538b();
        m50036p();
        if (!this.f19420O.m49676f()) {
            m50038n();
            m50094a(b, 10L);
            return;
        }
        C6339p c = this.f19420O.m49679c();
        C6810ab.m47809a("doSomeWork");
        m50047g();
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        c.f19812a.mo48851a(this.f19422Q.f21856j - this.f19414I, this.f19415J);
        boolean z = true;
        boolean z2 = true;
        for (AbstractC6884z zVar : this.f19424S) {
            zVar.mo47355a(this.f19432aa, elapsedRealtime);
            z2 = z2 && zVar.mo47342o();
            boolean z3 = zVar.mo47343n() || zVar.mo47342o() || m50058c(zVar);
            if (!z3) {
                zVar.mo47346j();
            }
            z = z && z3;
        }
        if (!z) {
            m50038n();
        }
        long j = c.f19819h.f19831e;
        if (z2 && ((j == C6011c.f17743b || j <= this.f19422Q.f21856j) && c.f19819h.f19833g)) {
            m50072b(4);
            m50049f();
        } else if (this.f19422Q.f21852f == 2 && m50044h(z)) {
            m50072b(3);
            if (this.f19426U) {
                m50052e();
            }
        } else if (this.f19422Q.f21852f == 3 && (this.f19424S.length != 0 ? !z : !m50039m())) {
            this.f19427V = this.f19426U;
            m50072b(2);
            m50049f();
        }
        if (this.f19422Q.f21852f == 2) {
            for (AbstractC6884z zVar2 : this.f19424S) {
                zVar2.mo47346j();
            }
        }
        if ((this.f19426U && this.f19422Q.f21852f == 3) || this.f19422Q.f21852f == 2) {
            m50094a(b, 10L);
        } else if (this.f19424S.length == 0 || this.f19422Q.f21852f == 4) {
            this.f19408C.mo47527c(2);
        } else {
            m50094a(b, 1000L);
        }
        C6810ab.m47810a();
    }

    /* renamed from: a */
    private void m50094a(long j, long j2) {
        this.f19408C.mo47527c(2);
        this.f19408C.mo47533a(2, j + j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[Catch: all -> 0x00db, TryCatch #0 {all -> 0x00db, blocks: (B:15:0x005d, B:17:0x0061, B:22:0x006a, B:23:0x0072, B:25:0x007c, B:29:0x0088, B:31:0x0092, B:33:0x00a2, B:39:0x00b9, B:43:0x00c3, B:44:0x00c7), top: B:55:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072 A[Catch: all -> 0x00db, TryCatch #0 {all -> 0x00db, blocks: (B:15:0x005d, B:17:0x0061, B:22:0x006a, B:23:0x0072, B:25:0x007c, B:29:0x0088, B:31:0x0092, B:33:0x00a2, B:39:0x00b9, B:43:0x00c3, B:44:0x00c7), top: B:55:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m50089a(com.google.android.exoplayer2.C6250l.C6255d r21) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C6250l.m50089a(com.google.android.exoplayer2.l$d):void");
    }

    /* renamed from: a */
    private long m50084a(AbstractC6541s.C6542a aVar, long j) throws ExoPlaybackException {
        return m50082a(aVar, j, this.f19420O.m49679c() != this.f19420O.m49678d());
    }

    /* renamed from: a */
    private long m50082a(AbstractC6541s.C6542a aVar, long j, boolean z) throws ExoPlaybackException {
        m50049f();
        this.f19427V = false;
        m50072b(2);
        C6339p c = this.f19420O.m49679c();
        C6339p pVar = c;
        while (true) {
            if (pVar == null) {
                break;
            } else if (m50083a(aVar, j, pVar)) {
                this.f19420O.m49696a(pVar);
                break;
            } else {
                pVar = this.f19420O.m49674h();
            }
        }
        if (c != pVar || z) {
            for (AbstractC6884z zVar : this.f19424S) {
                m50064b(zVar);
            }
            this.f19424S = new AbstractC6884z[0];
            c = null;
        }
        if (pVar != null) {
            m50086a(c);
            if (pVar.f19818g) {
                long b = pVar.f19812a.mo48846b(j);
                pVar.f19812a.mo48851a(b - this.f19414I, this.f19415J);
                j = b;
            }
            m50095a(j);
            m50034r();
        } else {
            this.f19420O.m49680b(true);
            m50095a(j);
        }
        this.f19408C.mo47528b(2);
        return j;
    }

    /* renamed from: a */
    private boolean m50083a(AbstractC6541s.C6542a aVar, long j, C6339p pVar) {
        if (!aVar.equals(pVar.f19819h.f19827a) || !pVar.f19817f) {
            return false;
        }
        this.f19422Q.f21847a.m51030a(pVar.f19819h.f19827a.f20812a, this.f19413H);
        int b = this.f19413H.m51014b(j);
        return b == -1 || this.f19413H.m51022a(b) == pVar.f19819h.f19829c;
    }

    /* renamed from: a */
    private void m50095a(long j) throws ExoPlaybackException {
        if (this.f19420O.m49676f()) {
            j = this.f19420O.m49679c().m49723a(j);
        }
        this.f19432aa = j;
        this.f19416K.m50140a(this.f19432aa);
        for (AbstractC6884z zVar : this.f19424S) {
            zVar.mo47356a(this.f19432aa);
        }
    }

    /* renamed from: c */
    private void m50060c(C6849v vVar) {
        this.f19416K.mo47545a(vVar);
    }

    /* renamed from: b */
    private void m50070b(C5954ad adVar) {
        this.f19421P = adVar;
    }

    /* renamed from: a */
    private void m50076a(boolean z, boolean z2) {
        m50075a(true, z, z);
        this.f19417L.m50031a(this.f19430Y + (z2 ? 1 : 0));
        this.f19430Y = 0;
        this.f19407B.mo49846b();
        m50072b(1);
    }

    /* renamed from: i */
    private void m50043i() {
        m50075a(true, true, true);
        this.f19407B.mo49845c();
        m50072b(1);
        this.f19409D.quit();
        synchronized (this) {
            this.f19425T = true;
            notifyAll();
        }
    }

    /* renamed from: j */
    private int m50042j() {
        AbstractC5959af afVar = this.f19422Q.f21847a;
        if (afVar.m51031a()) {
            return 0;
        }
        return afVar.m51028a(afVar.mo48990b(this.f19429X), this.f19412G).f17307f;
    }

    /* renamed from: a */
    private void m50075a(boolean z, boolean z2, boolean z3) {
        AbstractC6541s.C6542a aVar;
        AbstractC6541s sVar;
        this.f19408C.mo47527c(2);
        this.f19427V = false;
        this.f19416K.m50138b();
        this.f19432aa = 0L;
        for (AbstractC6884z zVar : this.f19424S) {
            try {
                m50064b(zVar);
            } catch (ExoPlaybackException | RuntimeException e) {
                Log.e(f19386d, "Stop failed.", e);
            }
        }
        this.f19424S = new AbstractC6884z[0];
        this.f19420O.m49680b(!z2);
        m50053d(false);
        if (z2) {
            this.f19431Z = null;
        }
        if (z3) {
            this.f19420O.m49697a(AbstractC5959af.f17295a);
            Iterator<C6253b> it2 = this.f19418M.iterator();
            while (it2.hasNext()) {
                it2.next().f19442a.m47371b(false);
            }
            this.f19418M.clear();
            this.f19433ab = 0;
        }
        AbstractC5959af afVar = z3 ? AbstractC5959af.f17295a : this.f19422Q.f21847a;
        Object obj = z3 ? null : this.f19422Q.f21848b;
        if (z2) {
            aVar = new AbstractC6541s.C6542a(m50042j());
        } else {
            aVar = this.f19422Q.f21849c;
        }
        AbstractC6541s.C6542a aVar2 = aVar;
        long j = C6011c.f17743b;
        long j2 = z2 ? -9223372036854775807L : this.f19422Q.f21856j;
        if (!z2) {
            j = this.f19422Q.f21851e;
        }
        this.f19422Q = new C6693u(afVar, obj, aVar2, j2, j, this.f19422Q.f21852f, false, z3 ? TrackGroupArray.f19903a : this.f19422Q.f21854h, z3 ? this.f19406A : this.f19422Q.f21855i);
        if (z && (sVar = this.f19423R) != null) {
            sVar.mo48974a(this);
            this.f19423R = null;
        }
    }

    /* renamed from: b */
    private void m50065b(C6881y yVar) throws ExoPlaybackException {
        if (yVar.m47367f() == C6011c.f17743b) {
            m50059c(yVar);
        } else if (this.f19423R == null || this.f19430Y > 0) {
            this.f19418M.add(new C6253b(yVar));
        } else {
            C6253b bVar = new C6253b(yVar);
            if (m50090a(bVar)) {
                this.f19418M.add(bVar);
                Collections.sort(this.f19418M);
                return;
            }
            yVar.m47371b(false);
        }
    }

    /* renamed from: c */
    private void m50059c(C6881y yVar) throws ExoPlaybackException {
        if (yVar.m47368e().getLooper() == this.f19408C.mo47537a()) {
            m50051e(yVar);
            if (this.f19422Q.f21852f == 3 || this.f19422Q.f21852f == 2) {
                this.f19408C.mo47528b(2);
                return;
            }
            return;
        }
        this.f19408C.mo47532a(15, yVar).sendToTarget();
    }

    /* renamed from: d */
    private void m50054d(final C6881y yVar) {
        yVar.m47368e().post(new Runnable() { // from class: com.google.android.exoplayer2.l.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6250l.this.m50051e(yVar);
                } catch (ExoPlaybackException e) {
                    Log.e(C6250l.f19386d, "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m50051e(C6881y yVar) throws ExoPlaybackException {
        if (!yVar.m47362k()) {
            try {
                yVar.m47372b().mo47359a(yVar.m47370c(), yVar.m47369d());
            } finally {
                yVar.m47371b(true);
            }
        }
    }

    /* renamed from: k */
    private void m50041k() {
        for (int size = this.f19418M.size() - 1; size >= 0; size--) {
            if (!m50090a(this.f19418M.get(size))) {
                this.f19418M.get(size).f19442a.m47371b(false);
                this.f19418M.remove(size);
            }
        }
        Collections.sort(this.f19418M);
    }

    /* renamed from: a */
    private boolean m50090a(C6253b bVar) {
        if (bVar.f19445d == null) {
            Pair<Integer, Long> a = m50088a(new C6255d(bVar.f19442a.m47379a(), bVar.f19442a.m47366g(), C6011c.m50781b(bVar.f19442a.m47367f())), false);
            if (a == null) {
                return false;
            }
            bVar.m50033a(((Integer) a.first).intValue(), ((Long) a.second).longValue(), this.f19422Q.f21847a.mo48994a(((Integer) a.first).intValue(), this.f19413H, true).f17297b);
        } else {
            int a2 = this.f19422Q.f21847a.mo48992a(bVar.f19445d);
            if (a2 == -1) {
                return false;
            }
            bVar.f19443b = a2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050 A[LOOP:0: B:13:0x0036->B:22:0x0050, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095 A[LOOP:1: B:27:0x0071->B:38:0x0095, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0035 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0035 -> B:13:0x0036). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0070 -> B:27:0x0071). Please submit an issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m50071b(long r7, long r9) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C6250l.m50071b(long, long):void");
    }

    /* renamed from: a */
    private void m50078a(AbstractC6884z zVar) throws ExoPlaybackException {
        if (zVar.mo47341u_() == 2) {
            zVar.mo47345k();
        }
    }

    /* renamed from: b */
    private void m50064b(AbstractC6884z zVar) throws ExoPlaybackException {
        this.f19416K.m50137b(zVar);
        m50078a(zVar);
        zVar.mo47344l();
    }

    /* renamed from: l */
    private void m50040l() throws ExoPlaybackException {
        if (this.f19420O.m49676f()) {
            float f = this.f19416K.mo47542e().f22667b;
            C6339p d = this.f19420O.m49678d();
            boolean z = true;
            for (C6339p c = this.f19420O.m49679c(); c != null && c.f19817f; c = c.f19820i) {
                if (c.m49716b(f)) {
                    if (z) {
                        C6339p c2 = this.f19420O.m49679c();
                        boolean a = this.f19420O.m49696a(c2);
                        boolean[] zArr = new boolean[this.f19434x.length];
                        long a2 = c2.m49721a(this.f19422Q.f21856j, a, zArr);
                        m50085a(c2.f19821j, c2.f19822k);
                        if (!(this.f19422Q.f21852f == 4 || a2 == this.f19422Q.f21856j)) {
                            C6693u uVar = this.f19422Q;
                            this.f19422Q = uVar.m48308a(uVar.f21849c, a2, this.f19422Q.f21851e);
                            this.f19417L.m50028b(4);
                            m50095a(a2);
                        }
                        boolean[] zArr2 = new boolean[this.f19434x.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            AbstractC6884z[] zVarArr = this.f19434x;
                            if (i >= zVarArr.length) {
                                break;
                            }
                            AbstractC6884z zVar = zVarArr[i];
                            zArr2[i] = zVar.mo47341u_() != 0;
                            AbstractC6588x xVar = c2.f19814c[i];
                            if (xVar != null) {
                                i2++;
                            }
                            if (zArr2[i]) {
                                if (xVar != zVar.mo47350f()) {
                                    m50064b(zVar);
                                } else if (zArr[i]) {
                                    zVar.mo47356a(this.f19432aa);
                                }
                            }
                            i++;
                        }
                        this.f19422Q = this.f19422Q.m48309a(c2.f19821j, c2.f19822k);
                        m50074a(zArr2, i2);
                    } else {
                        this.f19420O.m49696a(c);
                        if (c.f19817f) {
                            c.m49722a(Math.max(c.f19819h.f19828b, c.m49715b(this.f19432aa)), false);
                            m50085a(c.f19821j, c.f19822k);
                        }
                    }
                    if (this.f19422Q.f21852f != 4) {
                        m50034r();
                        m50047g();
                        this.f19408C.mo47528b(2);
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
    private void m50085a(TrackGroupArray trackGroupArray, C6692i iVar) {
        this.f19407B.mo49847a(this.f19434x, trackGroupArray, iVar.f21845c);
    }

    /* renamed from: a */
    private void m50099a(float f) {
        AbstractC6687f[] a;
        for (C6339p e = this.f19420O.m49677e(); e != null; e = e.f19820i) {
            if (e.f19822k != null) {
                for (AbstractC6687f fVar : e.f19822k.f21845c.m48321a()) {
                    if (fVar != null) {
                        fVar.mo48338a(f);
                    }
                }
            }
        }
    }

    /* renamed from: h */
    private boolean m50044h(boolean z) {
        if (this.f19424S.length == 0) {
            return m50039m();
        }
        if (!z) {
            return false;
        }
        if (!this.f19422Q.f21853g) {
            return true;
        }
        C6339p b = this.f19420O.m49684b();
        long a = b.m49719a(!b.f19819h.f19833g);
        return a == Long.MIN_VALUE || this.f19407B.mo49848a(a - b.m49715b(this.f19432aa), this.f19416K.mo47542e().f22667b, this.f19427V);
    }

    /* renamed from: m */
    private boolean m50039m() {
        C6339p c = this.f19420O.m49679c();
        long j = c.f19819h.f19831e;
        return j == C6011c.f17743b || this.f19422Q.f21856j < j || (c.f19820i != null && (c.f19820i.f19817f || c.f19820i.f19819h.f19827a.m48972a()));
    }

    /* renamed from: n */
    private void m50038n() throws IOException {
        C6339p b = this.f19420O.m49684b();
        C6339p d = this.f19420O.m49678d();
        if (!(b == null || b.f19817f)) {
            if (d == null || d.f19820i == b) {
                for (AbstractC6884z zVar : this.f19424S) {
                    if (!zVar.mo47349g()) {
                        return;
                    }
                }
                b.f19812a.mo48843w_();
            }
        }
    }

    /* renamed from: a */
    private void m50091a(C6252a aVar) throws ExoPlaybackException {
        if (aVar.f19439a == this.f19423R) {
            AbstractC5959af afVar = this.f19422Q.f21847a;
            AbstractC5959af afVar2 = aVar.f19440b;
            Object obj = aVar.f19441c;
            this.f19420O.m49697a(afVar2);
            this.f19422Q = this.f19422Q.m48310a(afVar2, obj);
            m50041k();
            int i = this.f19430Y;
            long j = 0;
            if (i > 0) {
                this.f19417L.m50031a(i);
                this.f19430Y = 0;
                C6255d dVar = this.f19431Z;
                if (dVar != null) {
                    Pair<Integer, Long> a = m50088a(dVar, true);
                    this.f19431Z = null;
                    if (a == null) {
                        m50037o();
                        return;
                    }
                    int intValue = ((Integer) a.first).intValue();
                    long longValue = ((Long) a.second).longValue();
                    AbstractC6541s.C6542a a2 = this.f19420O.m49701a(intValue, longValue);
                    this.f19422Q = this.f19422Q.m48308a(a2, a2.m48972a() ? 0L : longValue, longValue);
                } else if (this.f19422Q.f21850d != C6011c.f17743b) {
                } else {
                    if (afVar2.m51031a()) {
                        m50037o();
                        return;
                    }
                    Pair<Integer, Long> b = m50069b(afVar2, afVar2.mo48990b(this.f19429X), C6011c.f17743b);
                    int intValue2 = ((Integer) b.first).intValue();
                    long longValue2 = ((Long) b.second).longValue();
                    AbstractC6541s.C6542a a3 = this.f19420O.m49701a(intValue2, longValue2);
                    this.f19422Q = this.f19422Q.m48308a(a3, a3.m48972a() ? 0L : longValue2, longValue2);
                }
            } else {
                int i2 = this.f19422Q.f21849c.f20812a;
                long j2 = this.f19422Q.f21851e;
                if (!afVar.m51031a()) {
                    C6339p e = this.f19420O.m49677e();
                    int a4 = afVar2.mo48992a(e == null ? afVar.mo48994a(i2, this.f19413H, true).f17297b : e.f19813b);
                    if (a4 == -1) {
                        int a5 = m50097a(i2, afVar, afVar2);
                        if (a5 == -1) {
                            m50037o();
                            return;
                        }
                        Pair<Integer, Long> b2 = m50069b(afVar2, afVar2.m51030a(a5, this.f19413H).f17298c, C6011c.f17743b);
                        int intValue3 = ((Integer) b2.first).intValue();
                        long longValue3 = ((Long) b2.second).longValue();
                        AbstractC6541s.C6542a a6 = this.f19420O.m49701a(intValue3, longValue3);
                        afVar2.mo48994a(intValue3, this.f19413H, true);
                        if (e != null) {
                            Object obj2 = this.f19413H.f17297b;
                            e.f19819h = e.f19819h.m49706a(-1);
                            while (e.f19820i != null) {
                                e = e.f19820i;
                                if (e.f19813b.equals(obj2)) {
                                    e.f19819h = this.f19420O.m49693a(e.f19819h, intValue3);
                                } else {
                                    e.f19819h = e.f19819h.m49706a(-1);
                                }
                            }
                        }
                        if (!a6.m48972a()) {
                            j = longValue3;
                        }
                        this.f19422Q = this.f19422Q.m48308a(a6, m50084a(a6, j), longValue3);
                        return;
                    }
                    if (a4 != i2) {
                        this.f19422Q = this.f19422Q.m48311a(a4);
                    }
                    AbstractC6541s.C6542a aVar2 = this.f19422Q.f21849c;
                    if (aVar2.m48972a()) {
                        AbstractC6541s.C6542a a7 = this.f19420O.m49701a(a4, j2);
                        if (!a7.equals(aVar2)) {
                            if (!a7.m48972a()) {
                                j = j2;
                            }
                            this.f19422Q = this.f19422Q.m48308a(a7, m50084a(a7, j), j2);
                            return;
                        }
                    }
                    if (!this.f19420O.m49690a(aVar2, this.f19432aa)) {
                        m50046g(false);
                    }
                } else if (!afVar2.m51031a()) {
                    AbstractC6541s.C6542a a8 = this.f19420O.m49701a(i2, j2);
                    C6693u uVar = this.f19422Q;
                    if (!a8.m48972a()) {
                        j = j2;
                    }
                    this.f19422Q = uVar.m48308a(a8, j, j2);
                }
            }
        }
    }

    /* renamed from: o */
    private void m50037o() {
        m50072b(4);
        m50075a(false, true, false);
    }

    /* renamed from: a */
    private int m50097a(int i, AbstractC5959af afVar, AbstractC5959af afVar2) {
        int c = afVar.mo48981c();
        int i2 = i;
        int i3 = -1;
        for (int i4 = 0; i4 < c && i3 == -1; i4++) {
            i2 = afVar.m51029a(i2, this.f19413H, this.f19412G, this.f19428W, this.f19429X);
            if (i2 == -1) {
                break;
            }
            i3 = afVar2.mo48992a(afVar.mo48994a(i2, this.f19413H, true).f17297b);
        }
        return i3;
    }

    /* renamed from: a */
    private Pair<Integer, Long> m50088a(C6255d dVar, boolean z) {
        int a;
        AbstractC5959af afVar = this.f19422Q.f21847a;
        AbstractC5959af afVar2 = dVar.f19450a;
        if (afVar.m51031a()) {
            return null;
        }
        if (afVar2.m51031a()) {
            afVar2 = afVar;
        }
        try {
            Pair<Integer, Long> a2 = afVar2.m51026a(this.f19412G, this.f19413H, dVar.f19451b, dVar.f19452c);
            if (afVar == afVar2) {
                return a2;
            }
            int a3 = afVar.mo48992a(afVar2.mo48994a(((Integer) a2.first).intValue(), this.f19413H, true).f17297b);
            if (a3 != -1) {
                return Pair.create(Integer.valueOf(a3), a2.second);
            }
            if (!z || (a = m50097a(((Integer) a2.first).intValue(), afVar2, afVar)) == -1) {
                return null;
            }
            return m50069b(afVar, afVar.m51030a(a, this.f19413H).f17298c, C6011c.f17743b);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalSeekPositionException(afVar, dVar.f19451b, dVar.f19452c);
        }
    }

    /* renamed from: b */
    private Pair<Integer, Long> m50069b(AbstractC5959af afVar, int i, long j) {
        return afVar.m51026a(this.f19412G, this.f19413H, i, j);
    }

    /* renamed from: p */
    private void m50036p() throws ExoPlaybackException, IOException {
        AbstractC6541s sVar = this.f19423R;
        if (sVar != null) {
            if (this.f19430Y > 0) {
                sVar.mo48923b();
                return;
            }
            m50035q();
            C6339p b = this.f19420O.m49684b();
            int i = 0;
            if (b == null || b.m49717b()) {
                m50053d(false);
            } else if (!this.f19422Q.f21853g) {
                m50034r();
            }
            if (this.f19420O.m49676f()) {
                C6339p c = this.f19420O.m49679c();
                C6339p d = this.f19420O.m49678d();
                boolean z = false;
                while (this.f19426U && c != d && this.f19432aa >= c.f19820i.f19816e) {
                    if (z) {
                        m50056d();
                    }
                    int i2 = c.f19819h.f19832f ? 0 : 3;
                    C6339p h = this.f19420O.m49674h();
                    m50086a(c);
                    this.f19422Q = this.f19422Q.m48308a(h.f19819h.f19827a, h.f19819h.f19828b, h.f19819h.f19830d);
                    this.f19417L.m50028b(i2);
                    m50047g();
                    c = h;
                    z = true;
                }
                if (d.f19819h.f19833g) {
                    while (true) {
                        AbstractC6884z[] zVarArr = this.f19434x;
                        if (i < zVarArr.length) {
                            AbstractC6884z zVar = zVarArr[i];
                            AbstractC6588x xVar = d.f19814c[i];
                            if (xVar != null && zVar.mo47350f() == xVar && zVar.mo47349g()) {
                                zVar.mo47348h();
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                } else if (d.f19820i != null && d.f19820i.f19817f) {
                    int i3 = 0;
                    while (true) {
                        AbstractC6884z[] zVarArr2 = this.f19434x;
                        if (i3 < zVarArr2.length) {
                            AbstractC6884z zVar2 = zVarArr2[i3];
                            AbstractC6588x xVar2 = d.f19814c[i3];
                            if (zVar2.mo47350f() != xVar2) {
                                return;
                            }
                            if (xVar2 == null || zVar2.mo47349g()) {
                                i3++;
                            } else {
                                return;
                            }
                        } else {
                            C6692i iVar = d.f19822k;
                            C6339p g = this.f19420O.m49675g();
                            C6692i iVar2 = g.f19822k;
                            boolean z2 = g.f19812a.mo48844c() != C6011c.f17743b;
                            int i4 = 0;
                            while (true) {
                                AbstractC6884z[] zVarArr3 = this.f19434x;
                                if (i4 < zVarArr3.length) {
                                    AbstractC6884z zVar3 = zVarArr3[i4];
                                    if (iVar.m48314a(i4)) {
                                        if (z2) {
                                            zVar3.mo47348h();
                                        } else if (!zVar3.mo47347i()) {
                                            AbstractC6687f a = iVar2.f21845c.m48320a(i4);
                                            boolean a2 = iVar2.m48314a(i4);
                                            boolean z3 = this.f19435y[i4].mo47358a() == 5;
                                            C5952ab abVar = iVar.f21844b[i4];
                                            C5952ab abVar2 = iVar2.f21844b[i4];
                                            if (!a2 || !abVar2.equals(abVar) || z3) {
                                                zVar3.mo47348h();
                                            } else {
                                                zVar3.mo47353a(m50080a(a), g.f19814c[i4], g.m49725a());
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
    private void m50035q() throws IOException {
        this.f19420O.m49699a(this.f19432aa);
        if (this.f19420O.m49704a()) {
            C6340q a = this.f19420O.m49698a(this.f19432aa, this.f19422Q);
            if (a == null) {
                this.f19423R.mo48923b();
                return;
            }
            this.f19420O.m49685a(this.f19435y, this.f19436z, this.f19407B.mo49844d(), this.f19423R, this.f19422Q.f21847a.mo48994a(a.f19827a.f20812a, this.f19413H, true).f17297b, a).mo48850a(this, a.f19828b);
            m50053d(true);
        }
    }

    /* renamed from: c */
    private void m50061c(AbstractC6539r rVar) throws ExoPlaybackException {
        if (this.f19420O.m49691a(rVar)) {
            C6339p b = this.f19420O.m49684b();
            b.m49724a(this.f19416K.mo47542e().f22667b);
            m50085a(b.f19821j, b.f19822k);
            if (!this.f19420O.m49676f()) {
                m50095a(this.f19420O.m49674h().f19819h.f19828b);
                m50086a((C6339p) null);
            }
            m50034r();
        }
    }

    /* renamed from: d */
    private void m50055d(AbstractC6539r rVar) {
        if (this.f19420O.m49691a(rVar)) {
            this.f19420O.m49699a(this.f19432aa);
            m50034r();
        }
    }

    /* renamed from: r */
    private void m50034r() {
        C6339p b = this.f19420O.m49684b();
        long d = b.m49709d();
        if (d == Long.MIN_VALUE) {
            m50053d(false);
            return;
        }
        boolean a = this.f19407B.mo49849a(d - b.m49715b(this.f19432aa), this.f19416K.mo47542e().f22667b);
        m50053d(a);
        if (a) {
            b.m49708d(this.f19432aa);
        }
    }

    /* renamed from: a */
    private void m50086a(@AbstractC0209ag C6339p pVar) throws ExoPlaybackException {
        C6339p c = this.f19420O.m49679c();
        if (c != null && pVar != c) {
            boolean[] zArr = new boolean[this.f19434x.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                AbstractC6884z[] zVarArr = this.f19434x;
                if (i < zVarArr.length) {
                    AbstractC6884z zVar = zVarArr[i];
                    zArr[i] = zVar.mo47341u_() != 0;
                    if (c.f19822k.m48314a(i)) {
                        i2++;
                    }
                    if (zArr[i] && (!c.f19822k.m48314a(i) || (zVar.mo47347i() && zVar.mo47350f() == pVar.f19814c[i]))) {
                        m50064b(zVar);
                    }
                    i++;
                } else {
                    this.f19422Q = this.f19422Q.m48309a(c.f19821j, c.f19822k);
                    m50074a(zArr, i2);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private void m50074a(boolean[] zArr, int i) throws ExoPlaybackException {
        this.f19424S = new AbstractC6884z[i];
        C6339p c = this.f19420O.m49679c();
        int i2 = 0;
        for (int i3 = 0; i3 < this.f19434x.length; i3++) {
            if (c.f19822k.m48314a(i3)) {
                i2++;
                m50096a(i3, zArr[i3], i2);
            }
        }
    }

    /* renamed from: a */
    private void m50096a(int i, boolean z, int i2) throws ExoPlaybackException {
        C6339p c = this.f19420O.m49679c();
        AbstractC6884z zVar = this.f19434x[i];
        this.f19424S[i2] = zVar;
        if (zVar.mo47341u_() == 0) {
            C5952ab abVar = c.f19822k.f21844b[i];
            Format[] a = m50080a(c.f19822k.f21845c.m48320a(i));
            boolean z2 = this.f19426U && this.f19422Q.f21852f == 3;
            zVar.mo47354a(abVar, a, c.f19814c[i], this.f19432aa, !z && z2, c.m49725a());
            this.f19416K.m50139a(zVar);
            if (z2) {
                zVar.mo47340v_();
            }
        }
    }

    /* renamed from: c */
    private boolean m50058c(AbstractC6884z zVar) {
        C6339p d = this.f19420O.m49678d();
        return d.f19820i != null && d.f19820i.f19817f && zVar.mo47349g();
    }

    @AbstractC0208af
    /* renamed from: a */
    private static Format[] m50080a(AbstractC6687f fVar) {
        int g = fVar != null ? fVar.mo48325g() : 0;
        Format[] formatArr = new Format[g];
        for (int i = 0; i < g; i++) {
            formatArr[i] = fVar.mo48337a(i);
        }
        return formatArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.l$d */
    /* loaded from: classes4.dex */
    public static final class C6255d {

        /* renamed from: a */
        public final AbstractC5959af f19450a;

        /* renamed from: b */
        public final int f19451b;

        /* renamed from: c */
        public final long f19452c;

        public C6255d(AbstractC5959af afVar, int i, long j) {
            this.f19450a = afVar;
            this.f19451b = i;
            this.f19452c = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.l$b */
    /* loaded from: classes4.dex */
    public static final class C6253b implements Comparable<C6253b> {

        /* renamed from: a */
        public final C6881y f19442a;

        /* renamed from: b */
        public int f19443b;

        /* renamed from: c */
        public long f19444c;
        @AbstractC0209ag

        /* renamed from: d */
        public Object f19445d;

        public C6253b(C6881y yVar) {
            this.f19442a = yVar;
        }

        /* renamed from: a */
        public void m50033a(int i, long j, Object obj) {
            this.f19443b = i;
            this.f19444c = j;
            this.f19445d = obj;
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af C6253b bVar) {
            if ((this.f19445d == null) != (bVar.f19445d == null)) {
                return this.f19445d != null ? -1 : 1;
            }
            if (this.f19445d == null) {
                return 0;
            }
            int i = this.f19443b - bVar.f19443b;
            return i != 0 ? i : C6812ad.m47755b(this.f19444c, bVar.f19444c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.l$a */
    /* loaded from: classes4.dex */
    public static final class C6252a {

        /* renamed from: a */
        public final AbstractC6541s f19439a;

        /* renamed from: b */
        public final AbstractC5959af f19440b;

        /* renamed from: c */
        public final Object f19441c;

        public C6252a(AbstractC6541s sVar, AbstractC5959af afVar, Object obj) {
            this.f19439a = sVar;
            this.f19440b = afVar;
            this.f19441c = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.l$c */
    /* loaded from: classes4.dex */
    public static final class C6254c {

        /* renamed from: a */
        private C6693u f19446a;

        /* renamed from: b */
        private int f19447b;

        /* renamed from: c */
        private boolean f19448c;

        /* renamed from: d */
        private int f19449d;

        private C6254c() {
        }

        /* renamed from: a */
        public boolean m50029a(C6693u uVar) {
            return uVar != this.f19446a || this.f19447b > 0 || this.f19448c;
        }

        /* renamed from: b */
        public void m50026b(C6693u uVar) {
            this.f19446a = uVar;
            this.f19447b = 0;
            this.f19448c = false;
        }

        /* renamed from: a */
        public void m50031a(int i) {
            this.f19447b += i;
        }

        /* renamed from: b */
        public void m50028b(int i) {
            boolean z = true;
            if (!this.f19448c || this.f19449d == 4) {
                this.f19448c = true;
                this.f19449d = i;
                return;
            }
            if (i != 4) {
                z = false;
            }
            C6808a.m47824a(z);
        }
    }
}
