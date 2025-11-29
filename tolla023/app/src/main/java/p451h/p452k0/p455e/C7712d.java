package p451h.p452k0.p455e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;

/* renamed from: h.k0.e.d */
/* loaded from: classes2.dex */
public final class C7712d {

    /* renamed from: a */
    private boolean f30416a;

    /* renamed from: b */
    private AbstractC7709a f30417b;

    /* renamed from: c */
    private final List<AbstractC7709a> f30418c = new ArrayList();

    /* renamed from: d */
    private boolean f30419d;

    /* renamed from: e */
    private final C7713e f30420e;

    /* renamed from: f */
    private final String f30421f;

    public C7712d(C7713e c7713e, String str) {
        C7603l.m1980e(c7713e, "taskRunner");
        C7603l.m1980e(str, "name");
        this.f30420e = c7713e;
        this.f30421f = str;
    }

    /* renamed from: j */
    public static /* synthetic */ void m1494j(C7712d c7712d, AbstractC7709a abstractC7709a, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        c7712d.m1495i(abstractC7709a, j);
    }

    /* renamed from: a */
    public final void m1503a() {
        if (!C7687b.f30320h || !Thread.holdsLock(this)) {
            synchronized (this.f30420e) {
                if (m1502b()) {
                    this.f30420e.m1482h(this);
                }
                C7487r c7487r = C7487r.f29901a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7603l.m1981d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* renamed from: b */
    public final boolean m1502b() {
        AbstractC7709a abstractC7709a = this.f30417b;
        if (abstractC7709a != null) {
            C7603l.m1982c(abstractC7709a);
            if (abstractC7709a.m1512a()) {
                this.f30419d = true;
            }
        }
        boolean z = false;
        for (int size = this.f30418c.size() - 1; size >= 0; size--) {
            if (this.f30418c.get(size).m1512a()) {
                AbstractC7709a abstractC7709a2 = this.f30418c.get(size);
                if (C7713e.f30424c.m1479a().isLoggable(Level.FINE)) {
                    C7710b.m1504c(abstractC7709a2, this, "canceled");
                }
                this.f30418c.remove(size);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    public final AbstractC7709a m1501c() {
        return this.f30417b;
    }

    /* renamed from: d */
    public final boolean m1500d() {
        return this.f30419d;
    }

    /* renamed from: e */
    public final List<AbstractC7709a> m1499e() {
        return this.f30418c;
    }

    /* renamed from: f */
    public final String m1498f() {
        return this.f30421f;
    }

    /* renamed from: g */
    public final boolean m1497g() {
        return this.f30416a;
    }

    /* renamed from: h */
    public final C7713e m1496h() {
        return this.f30420e;
    }

    /* renamed from: i */
    public final void m1495i(AbstractC7709a abstractC7709a, long j) {
        C7603l.m1980e(abstractC7709a, "task");
        synchronized (this.f30420e) {
            if (!this.f30416a) {
                if (m1493k(abstractC7709a, j, false)) {
                    this.f30420e.m1482h(this);
                }
                C7487r c7487r = C7487r.f29901a;
            } else if (abstractC7709a.m1512a()) {
                if (C7713e.f30424c.m1479a().isLoggable(Level.FINE)) {
                    C7710b.m1504c(abstractC7709a, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (C7713e.f30424c.m1479a().isLoggable(Level.FINE)) {
                    C7710b.m1504c(abstractC7709a, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* renamed from: k */
    public final boolean m1493k(AbstractC7709a abstractC7709a, long j, boolean z) {
        StringBuilder sb;
        String str;
        C7603l.m1980e(abstractC7709a, "task");
        abstractC7709a.m1508e(this);
        long mo1476c = this.f30420e.m1483g().mo1476c();
        long j2 = mo1476c + j;
        int indexOf = this.f30418c.indexOf(abstractC7709a);
        if (indexOf != -1) {
            if (abstractC7709a.m1510c() <= j2) {
                if (C7713e.f30424c.m1479a().isLoggable(Level.FINE)) {
                    C7710b.m1504c(abstractC7709a, this, "already scheduled");
                }
                return false;
            }
            this.f30418c.remove(indexOf);
        }
        abstractC7709a.m1507g(j2);
        if (C7713e.f30424c.m1479a().isLoggable(Level.FINE)) {
            if (z) {
                sb = new StringBuilder();
                str = "run again after ";
            } else {
                sb = new StringBuilder();
                str = "scheduled after ";
            }
            sb.append(str);
            sb.append(C7710b.m1505b(j2 - mo1476c));
            C7710b.m1504c(abstractC7709a, this, sb.toString());
        }
        Iterator<AbstractC7709a> it = this.f30418c.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().m1510c() - mo1476c > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = this.f30418c.size();
        }
        this.f30418c.add(i, abstractC7709a);
        return i == 0;
    }

    /* renamed from: l */
    public final void m1492l(AbstractC7709a abstractC7709a) {
        this.f30417b = abstractC7709a;
    }

    /* renamed from: m */
    public final void m1491m(boolean z) {
        this.f30419d = z;
    }

    /* renamed from: n */
    public final void m1490n() {
        if (!C7687b.f30320h || !Thread.holdsLock(this)) {
            synchronized (this.f30420e) {
                this.f30416a = true;
                if (m1502b()) {
                    this.f30420e.m1482h(this);
                }
                C7487r c7487r = C7487r.f29901a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7603l.m1981d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public String toString() {
        return this.f30421f;
    }
}
