package p446h.p447i0.p450e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p421f.C7145r;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;

/* renamed from: h.i0.e.d */
/* loaded from: classes2.dex */
public final class C7365d {

    /* renamed from: a */
    private boolean f29656a;

    /* renamed from: b */
    private AbstractC7362a f29657b;

    /* renamed from: c */
    private final List<AbstractC7362a> f29658c = new ArrayList();

    /* renamed from: d */
    private boolean f29659d;

    /* renamed from: e */
    private final C7366e f29660e;

    /* renamed from: f */
    private final String f29661f;

    public C7365d(C7366e c7366e, String str) {
        C7261l.m1863e(c7366e, "taskRunner");
        C7261l.m1863e(str, "name");
        this.f29660e = c7366e;
        this.f29661f = str;
    }

    /* renamed from: j */
    public static /* synthetic */ void m1392j(C7365d c7365d, AbstractC7362a abstractC7362a, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        c7365d.m1393i(abstractC7362a, j);
    }

    /* renamed from: a */
    public final void m1401a() {
        if (!C7340b.f29560h || !Thread.holdsLock(this)) {
            synchronized (this.f29660e) {
                if (m1400b()) {
                    this.f29660e.m1380h(this);
                }
                C7145r c7145r = C7145r.f29143a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7261l.m1864d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* renamed from: b */
    public final boolean m1400b() {
        AbstractC7362a abstractC7362a = this.f29657b;
        if (abstractC7362a != null) {
            C7261l.m1865c(abstractC7362a);
            if (abstractC7362a.m1410a()) {
                this.f29659d = true;
            }
        }
        boolean z = false;
        for (int size = this.f29658c.size() - 1; size >= 0; size--) {
            if (this.f29658c.get(size).m1410a()) {
                AbstractC7362a abstractC7362a2 = this.f29658c.get(size);
                if (C7366e.f29664c.m1377a().isLoggable(Level.FINE)) {
                    C7363b.m1402c(abstractC7362a2, this, "canceled");
                }
                this.f29658c.remove(size);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    public final AbstractC7362a m1399c() {
        return this.f29657b;
    }

    /* renamed from: d */
    public final boolean m1398d() {
        return this.f29659d;
    }

    /* renamed from: e */
    public final List<AbstractC7362a> m1397e() {
        return this.f29658c;
    }

    /* renamed from: f */
    public final String m1396f() {
        return this.f29661f;
    }

    /* renamed from: g */
    public final boolean m1395g() {
        return this.f29656a;
    }

    /* renamed from: h */
    public final C7366e m1394h() {
        return this.f29660e;
    }

    /* renamed from: i */
    public final void m1393i(AbstractC7362a abstractC7362a, long j) {
        C7261l.m1863e(abstractC7362a, "task");
        synchronized (this.f29660e) {
            if (!this.f29656a) {
                if (m1391k(abstractC7362a, j, false)) {
                    this.f29660e.m1380h(this);
                }
                C7145r c7145r = C7145r.f29143a;
            } else if (abstractC7362a.m1410a()) {
                if (C7366e.f29664c.m1377a().isLoggable(Level.FINE)) {
                    C7363b.m1402c(abstractC7362a, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (C7366e.f29664c.m1377a().isLoggable(Level.FINE)) {
                    C7363b.m1402c(abstractC7362a, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* renamed from: k */
    public final boolean m1391k(AbstractC7362a abstractC7362a, long j, boolean z) {
        StringBuilder sb;
        String str;
        C7261l.m1863e(abstractC7362a, "task");
        abstractC7362a.m1406e(this);
        long mo1374c = this.f29660e.m1381g().mo1374c();
        long j2 = mo1374c + j;
        int indexOf = this.f29658c.indexOf(abstractC7362a);
        if (indexOf != -1) {
            if (abstractC7362a.m1408c() <= j2) {
                if (C7366e.f29664c.m1377a().isLoggable(Level.FINE)) {
                    C7363b.m1402c(abstractC7362a, this, "already scheduled");
                }
                return false;
            }
            this.f29658c.remove(indexOf);
        }
        abstractC7362a.m1405g(j2);
        if (C7366e.f29664c.m1377a().isLoggable(Level.FINE)) {
            if (z) {
                sb = new StringBuilder();
                str = "run again after ";
            } else {
                sb = new StringBuilder();
                str = "scheduled after ";
            }
            sb.append(str);
            sb.append(C7363b.m1403b(j2 - mo1374c));
            C7363b.m1402c(abstractC7362a, this, sb.toString());
        }
        Iterator<AbstractC7362a> it = this.f29658c.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().m1408c() - mo1374c > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = this.f29658c.size();
        }
        this.f29658c.add(i, abstractC7362a);
        return i == 0;
    }

    /* renamed from: l */
    public final void m1390l(AbstractC7362a abstractC7362a) {
        this.f29657b = abstractC7362a;
    }

    /* renamed from: m */
    public final void m1389m(boolean z) {
        this.f29659d = z;
    }

    /* renamed from: n */
    public final void m1388n() {
        if (!C7340b.f29560h || !Thread.holdsLock(this)) {
            synchronized (this.f29660e) {
                this.f29656a = true;
                if (m1400b()) {
                    this.f29660e.m1380h(this);
                }
                C7145r c7145r = C7145r.f29143a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7261l.m1864d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public String toString() {
        return this.f29661f;
    }
}
