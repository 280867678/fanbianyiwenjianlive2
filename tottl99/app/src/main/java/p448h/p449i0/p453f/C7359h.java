package p448h.p449i0.p453f;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7264a;
import p448h.C7305g0;
import p448h.p449i0.C7313b;
import p448h.p449i0.p452e.AbstractC7335a;
import p448h.p449i0.p452e.C7338d;
import p448h.p449i0.p452e.C7339e;
import p448h.p449i0.p453f.C7350e;
import p448h.p449i0.p458k.C7462h;

/* renamed from: h.i0.f.h */
/* loaded from: classes2.dex */
public final class C7359h {

    /* renamed from: a */
    public static final C7360a f26903a = new C7360a(null);

    /* renamed from: b */
    private final long f26904b;

    /* renamed from: c */
    private final C7338d f26905c;

    /* renamed from: d */
    private final C7361b f26906d = new C7361b(C7313b.f26712i + " ConnectionPool");

    /* renamed from: e */
    private final ConcurrentLinkedQueue<C7354f> f26907e = new ConcurrentLinkedQueue<>();

    /* renamed from: f */
    private final int f26908f;

    /* renamed from: h.i0.f.h$a */
    /* loaded from: classes2.dex */
    public static final class C7360a {
        private C7360a() {
        }

        public /* synthetic */ C7360a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: h.i0.f.h$b */
    /* loaded from: classes2.dex */
    public static final class C7361b extends AbstractC7335a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7361b(String str) {
            super(str, false, 2, null);
            C7359h.this = r3;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            return C7359h.this.mo25498b(System.nanoTime());
        }
    }

    public C7359h(C7339e c7339e, int i, long j, TimeUnit timeUnit) {
        C7234l.m30617e(c7339e, "taskRunner");
        C7234l.m30617e(timeUnit, "timeUnit");
        this.f26908f = i;
        this.f26904b = timeUnit.toNanos(j);
        this.f26905c = c7339e.mo25410i();
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j).toString());
    }

    /* renamed from: d */
    private final int m31261d(C7354f c7354f, long j) {
        if (C7313b.f26711h && !Thread.holdsLock(c7354f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7354f);
            throw new AssertionError(sb.toString());
        }
        List<Reference<C7350e>> mo25481n = c7354f.mo25481n();
        int i = 0;
        while (i < mo25481n.size()) {
            Reference<C7350e> reference = mo25481n.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                C7462h.f27232c.mo25766g().mo25737m("A connection to " + c7354f.mo25494z().mo25310a().mo25075l() + " was leaked. Did you forget to close a response body?", ((C7350e.C7352b) reference).mo25470a());
                mo25481n.remove(i);
                c7354f.mo25473C(true);
                if (mo25481n.isEmpty()) {
                    c7354f.mo25472B(j - this.f26904b);
                    return 0;
                }
            }
        }
        return mo25481n.size();
    }

    /* renamed from: a */
    public final boolean mo25497a(C7264a c7264a, C7350e c7350e, List<C7305g0> list, boolean z) {
        C7234l.m30617e(c7264a, "address");
        C7234l.m30617e(c7350e, "call");
        Iterator<C7354f> it = this.f26907e.iterator();
        while (it.hasNext()) {
            C7354f next = it.next();
            C7234l.m30616d(next, "connection");
            synchronized (next) {
                if (z) {
                    if (!next.mo25490v()) {
                        C7118r c7118r = C7118r.f26294a;
                    }
                }
                if (next.mo25487t(c7264a, list)) {
                    c7350e.mo25444c(next);
                    return true;
                }
                C7118r c7118r2 = C7118r.f26294a;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final long mo25498b(long j) {
        Iterator<C7354f> it = this.f26907e.iterator();
        int i = 0;
        long j2 = Long.MIN_VALUE;
        C7354f c7354f = null;
        int i2 = 0;
        while (it.hasNext()) {
            C7354f next = it.next();
            C7234l.m30616d(next, "connection");
            synchronized (next) {
                if (m31261d(next, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long mo25482o = j - next.mo25482o();
                    if (mo25482o > j2) {
                        C7118r c7118r = C7118r.f26294a;
                        c7354f = next;
                        j2 = mo25482o;
                    } else {
                        C7118r c7118r2 = C7118r.f26294a;
                    }
                }
            }
        }
        long j3 = this.f26904b;
        if (j2 < j3 && i <= this.f26908f) {
            if (i > 0) {
                return j3 - j2;
            }
            if (i2 <= 0) {
                return -1L;
            }
            return j3;
        }
        C7234l.m30615c(c7354f);
        synchronized (c7354f) {
            if (!c7354f.mo25481n().isEmpty()) {
                return 0L;
            }
            if (c7354f.mo25482o() + j2 != j) {
                return 0L;
            }
            c7354f.mo25473C(true);
            this.f26907e.remove(c7354f);
            C7313b.m31009k(c7354f.mo25474D());
            if (this.f26907e.isEmpty()) {
                this.f26905c.mo25392a();
            }
            return 0L;
        }
    }

    /* renamed from: c */
    public final boolean mo25499c(C7354f c7354f) {
        C7234l.m30617e(c7354f, "connection");
        if (C7313b.f26711h && !Thread.holdsLock(c7354f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7354f);
            throw new AssertionError(sb.toString());
        } else if (!c7354f.mo25483p() && this.f26908f != 0) {
            C7338d.m31121j(this.f26905c, this.f26906d, 0L, 2, null);
            return false;
        } else {
            c7354f.mo25473C(true);
            this.f26907e.remove(c7354f);
            if (!this.f26907e.isEmpty()) {
                return true;
            }
            this.f26905c.mo25392a();
            return true;
        }
    }

    /* renamed from: e */
    public final void mo25500e(C7354f c7354f) {
        C7234l.m30617e(c7354f, "connection");
        if (!C7313b.f26711h || Thread.holdsLock(c7354f)) {
            this.f26907e.add(c7354f);
            C7338d.m31121j(this.f26905c, this.f26906d, 0L, 2, null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7234l.m30616d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(c7354f);
        throw new AssertionError(sb.toString());
    }
}
