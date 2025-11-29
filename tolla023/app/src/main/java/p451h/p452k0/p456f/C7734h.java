package p451h.p452k0.p456f;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7634a;
import p451h.C7675g0;
import p451h.p452k0.C7687b;
import p451h.p452k0.p455e.AbstractC7709a;
import p451h.p452k0.p455e.C7712d;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p456f.C7724e;
import p451h.p452k0.p461k.C7837h;

/* renamed from: h.k0.f.h */
/* loaded from: classes2.dex */
public final class C7734h {

    /* renamed from: a */
    public static final C7735a f30515a = new C7735a(null);

    /* renamed from: b */
    private final long f30516b;

    /* renamed from: c */
    private final C7712d f30517c;

    /* renamed from: d */
    private final C7736b f30518d = new C7736b(C7687b.f30321i + " ConnectionPool");

    /* renamed from: e */
    private final ConcurrentLinkedQueue<C7728f> f30519e = new ConcurrentLinkedQueue<>();

    /* renamed from: f */
    private final int f30520f;

    /* renamed from: h.k0.f.h$a */
    /* loaded from: classes2.dex */
    public static final class C7735a {
        private C7735a() {
        }

        public /* synthetic */ C7735a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: h.k0.f.h$b */
    /* loaded from: classes2.dex */
    public static final class C7736b extends AbstractC7709a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7736b(String str) {
            super(str, false, 2, null);
            C7734h.this = r3;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            return C7734h.this.m1369b(System.nanoTime());
        }
    }

    public C7734h(C7713e c7713e, int i, long j, TimeUnit timeUnit) {
        C7603l.m1980e(c7713e, "taskRunner");
        C7603l.m1980e(timeUnit, "timeUnit");
        this.f30520f = i;
        this.f30516b = timeUnit.toNanos(j);
        this.f30517c = c7713e.m1481i();
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j).toString());
    }

    /* renamed from: d */
    private final int m1367d(C7728f c7728f, long j) {
        if (C7687b.f30320h && !Thread.holdsLock(c7728f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7728f);
            throw new AssertionError(sb.toString());
        }
        List<Reference<C7724e>> m1385n = c7728f.m1385n();
        int i = 0;
        while (i < m1385n.size()) {
            Reference<C7724e> reference = m1385n.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                C7837h.f30844c.m1008g().mo1018m("A connection to " + c7728f.m1404A().m1670a().m1898l() + " was leaked. Did you forget to close a response body?", ((C7724e.C7726b) reference).m1405a());
                m1385n.remove(i);
                c7728f.m1401D(true);
                if (m1385n.isEmpty()) {
                    c7728f.m1402C(j - this.f30516b);
                    return 0;
                }
            }
        }
        return m1385n.size();
    }

    /* renamed from: a */
    public final boolean m1370a(C7634a c7634a, C7724e c7724e, List<C7675g0> list, boolean z) {
        C7603l.m1980e(c7634a, "address");
        C7603l.m1980e(c7724e, "call");
        Iterator<C7728f> it = this.f30519e.iterator();
        while (it.hasNext()) {
            C7728f next = it.next();
            C7603l.m1981d(next, "connection");
            synchronized (next) {
                if (z) {
                    if (!next.m1377v()) {
                        C7487r c7487r = C7487r.f29901a;
                    }
                }
                if (next.m1379t(c7634a, list)) {
                    c7724e.m1433c(next);
                    return true;
                }
                C7487r c7487r2 = C7487r.f29901a;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final long m1369b(long j) {
        Iterator<C7728f> it = this.f30519e.iterator();
        int i = 0;
        long j2 = Long.MIN_VALUE;
        C7728f c7728f = null;
        int i2 = 0;
        while (it.hasNext()) {
            C7728f next = it.next();
            C7603l.m1981d(next, "connection");
            synchronized (next) {
                if (m1367d(next, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long m1384o = j - next.m1384o();
                    if (m1384o > j2) {
                        C7487r c7487r = C7487r.f29901a;
                        c7728f = next;
                        j2 = m1384o;
                    } else {
                        C7487r c7487r2 = C7487r.f29901a;
                    }
                }
            }
        }
        long j3 = this.f30516b;
        if (j2 < j3 && i <= this.f30520f) {
            if (i > 0) {
                return j3 - j2;
            }
            if (i2 <= 0) {
                return -1L;
            }
            return j3;
        }
        C7603l.m1982c(c7728f);
        synchronized (c7728f) {
            if (!c7728f.m1385n().isEmpty()) {
                return 0L;
            }
            if (c7728f.m1384o() + j2 != j) {
                return 0L;
            }
            c7728f.m1401D(true);
            this.f30519e.remove(c7728f);
            C7687b.m1607k(c7728f.m1400E());
            if (this.f30519e.isEmpty()) {
                this.f30517c.m1503a();
            }
            return 0L;
        }
    }

    /* renamed from: c */
    public final boolean m1368c(C7728f c7728f) {
        C7603l.m1980e(c7728f, "connection");
        if (C7687b.f30320h && !Thread.holdsLock(c7728f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7728f);
            throw new AssertionError(sb.toString());
        } else if (!c7728f.m1383p() && this.f30520f != 0) {
            C7712d.m1494j(this.f30517c, this.f30518d, 0L, 2, null);
            return false;
        } else {
            c7728f.m1401D(true);
            this.f30519e.remove(c7728f);
            if (!this.f30519e.isEmpty()) {
                return true;
            }
            this.f30517c.m1503a();
            return true;
        }
    }

    /* renamed from: e */
    public final void m1366e(C7728f c7728f) {
        C7603l.m1980e(c7728f, "connection");
        if (!C7687b.f30320h || Thread.holdsLock(c7728f)) {
            this.f30519e.add(c7728f);
            C7712d.m1494j(this.f30517c, this.f30518d, 0L, 2, null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7603l.m1981d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(c7728f);
        throw new AssertionError(sb.toString());
    }
}
