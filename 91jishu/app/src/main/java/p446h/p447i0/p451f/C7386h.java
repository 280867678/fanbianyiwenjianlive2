package p446h.p447i0.p451f;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7291a;
import p446h.C7332g0;
import p446h.p447i0.C7340b;
import p446h.p447i0.p450e.AbstractC7362a;
import p446h.p447i0.p450e.C7365d;
import p446h.p447i0.p450e.C7366e;
import p446h.p447i0.p451f.C7377e;
import p446h.p447i0.p456k.C7489h;

/* renamed from: h.i0.f.h */
/* loaded from: classes2.dex */
public final class C7386h {

    /* renamed from: a */
    public static final C7387a f29752a = new C7387a(null);

    /* renamed from: b */
    private final long f29753b;

    /* renamed from: c */
    private final C7365d f29754c;

    /* renamed from: d */
    private final C7388b f29755d = new C7388b(C7340b.f29561i + " ConnectionPool");

    /* renamed from: e */
    private final ConcurrentLinkedQueue<C7381f> f29756e = new ConcurrentLinkedQueue<>();

    /* renamed from: f */
    private final int f29757f;

    /* renamed from: h.i0.f.h$a */
    /* loaded from: classes2.dex */
    public static final class C7387a {
        private C7387a() {
        }

        public /* synthetic */ C7387a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: h.i0.f.h$b */
    /* loaded from: classes2.dex */
    public static final class C7388b extends AbstractC7362a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7388b(String str) {
            super(str, false, 2, null);
            C7386h.this = r3;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            return C7386h.this.m1270b(System.nanoTime());
        }
    }

    public C7386h(C7366e c7366e, int i, long j, TimeUnit timeUnit) {
        C7261l.m1863e(c7366e, "taskRunner");
        C7261l.m1863e(timeUnit, "timeUnit");
        this.f29757f = i;
        this.f29753b = timeUnit.toNanos(j);
        this.f29754c = c7366e.m1379i();
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j).toString());
    }

    /* renamed from: d */
    private final int m1268d(C7381f c7381f, long j) {
        if (C7340b.f29560h && !Thread.holdsLock(c7381f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7381f);
            throw new AssertionError(sb.toString());
        }
        List<Reference<C7377e>> m1286n = c7381f.m1286n();
        int i = 0;
        while (i < m1286n.size()) {
            Reference<C7377e> reference = m1286n.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                C7489h.f30081c.m908g().mo918m("A connection to " + c7381f.m1274z().m1559a().m1781l() + " was leaked. Did you forget to close a response body?", ((C7377e.C7379b) reference).m1305a());
                m1286n.remove(i);
                c7381f.m1302C(true);
                if (m1286n.isEmpty()) {
                    c7381f.m1303B(j - this.f29753b);
                    return 0;
                }
            }
        }
        return m1286n.size();
    }

    /* renamed from: a */
    public final boolean m1271a(C7291a c7291a, C7377e c7377e, List<C7332g0> list, boolean z) {
        C7261l.m1863e(c7291a, "address");
        C7261l.m1863e(c7377e, "call");
        Iterator<C7381f> it = this.f29756e.iterator();
        while (it.hasNext()) {
            C7381f next = it.next();
            C7261l.m1864d(next, "connection");
            synchronized (next) {
                if (z) {
                    if (!next.m1278v()) {
                        C7145r c7145r = C7145r.f29143a;
                    }
                }
                if (next.m1280t(c7291a, list)) {
                    c7377e.m1333c(next);
                    return true;
                }
                C7145r c7145r2 = C7145r.f29143a;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final long m1270b(long j) {
        Iterator<C7381f> it = this.f29756e.iterator();
        int i = 0;
        long j2 = Long.MIN_VALUE;
        C7381f c7381f = null;
        int i2 = 0;
        while (it.hasNext()) {
            C7381f next = it.next();
            C7261l.m1864d(next, "connection");
            synchronized (next) {
                if (m1268d(next, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long m1285o = j - next.m1285o();
                    if (m1285o > j2) {
                        C7145r c7145r = C7145r.f29143a;
                        c7381f = next;
                        j2 = m1285o;
                    } else {
                        C7145r c7145r2 = C7145r.f29143a;
                    }
                }
            }
        }
        long j3 = this.f29753b;
        if (j2 < j3 && i <= this.f29757f) {
            if (i > 0) {
                return j3 - j2;
            }
            if (i2 <= 0) {
                return -1L;
            }
            return j3;
        }
        C7261l.m1865c(c7381f);
        synchronized (c7381f) {
            if (!c7381f.m1286n().isEmpty()) {
                return 0L;
            }
            if (c7381f.m1285o() + j2 != j) {
                return 0L;
            }
            c7381f.m1302C(true);
            this.f29756e.remove(c7381f);
            C7340b.m1505k(c7381f.m1301D());
            if (this.f29756e.isEmpty()) {
                this.f29754c.m1401a();
            }
            return 0L;
        }
    }

    /* renamed from: c */
    public final boolean m1269c(C7381f c7381f) {
        C7261l.m1863e(c7381f, "connection");
        if (C7340b.f29560h && !Thread.holdsLock(c7381f)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7381f);
            throw new AssertionError(sb.toString());
        } else if (!c7381f.m1284p() && this.f29757f != 0) {
            C7365d.m1392j(this.f29754c, this.f29755d, 0L, 2, null);
            return false;
        } else {
            c7381f.m1302C(true);
            this.f29756e.remove(c7381f);
            if (!this.f29756e.isEmpty()) {
                return true;
            }
            this.f29754c.m1401a();
            return true;
        }
    }

    /* renamed from: e */
    public final void m1267e(C7381f c7381f) {
        C7261l.m1863e(c7381f, "connection");
        if (!C7340b.f29560h || Thread.holdsLock(c7381f)) {
            this.f29756e.add(c7381f);
            C7365d.m1392j(this.f29754c, this.f29755d, 0L, 2, null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7261l.m1864d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(c7381f);
        throw new AssertionError(sb.toString());
    }
}
