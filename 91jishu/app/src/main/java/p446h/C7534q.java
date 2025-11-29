package p446h;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p421f.C7145r;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;
import p446h.p447i0.p451f.C7377e;

/* renamed from: h.q */
/* loaded from: classes2.dex */
public final class C7534q {

    /* renamed from: c */
    private Runnable f30152c;

    /* renamed from: d */
    private ExecutorService f30153d;

    /* renamed from: a */
    private int f30150a = 64;

    /* renamed from: b */
    private int f30151b = 5;

    /* renamed from: e */
    private final ArrayDeque<C7377e.RunnableC7378a> f30154e = new ArrayDeque<>();

    /* renamed from: f */
    private final ArrayDeque<C7377e.RunnableC7378a> f30155f = new ArrayDeque<>();

    /* renamed from: g */
    private final ArrayDeque<C7377e> f30156g = new ArrayDeque<>();

    /* renamed from: e */
    private final C7377e.RunnableC7378a m824e(String str) {
        Iterator<C7377e.RunnableC7378a> it = this.f30155f.iterator();
        while (it.hasNext()) {
            C7377e.RunnableC7378a next = it.next();
            if (C7261l.m1867a(next.m1307d(), str)) {
                return next;
            }
        }
        Iterator<C7377e.RunnableC7378a> it2 = this.f30154e.iterator();
        while (it2.hasNext()) {
            C7377e.RunnableC7378a next2 = it2.next();
            if (C7261l.m1867a(next2.m1307d(), str)) {
                return next2;
            }
        }
        return null;
    }

    /* renamed from: f */
    private final <T> void m823f(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f30152c;
            C7145r c7145r = C7145r.f29143a;
        }
        if (m820i() || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* renamed from: i */
    private final boolean m820i() {
        int i;
        boolean z;
        if (C7340b.f29560h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<C7377e.RunnableC7378a> it = this.f30154e.iterator();
            C7261l.m1864d(it, "readyAsyncCalls.iterator()");
            while (it.hasNext()) {
                C7377e.RunnableC7378a next = it.next();
                if (this.f30155f.size() >= this.f30150a) {
                    break;
                } else if (next.m1308c().get() < this.f30151b) {
                    it.remove();
                    next.m1308c().incrementAndGet();
                    C7261l.m1864d(next, "asyncCall");
                    arrayList.add(next);
                    this.f30155f.add(next);
                }
            }
            z = m819j() > 0;
            C7145r c7145r = C7145r.f29143a;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((C7377e.RunnableC7378a) arrayList.get(i)).m1310a(m825d());
        }
        return z;
    }

    /* renamed from: a */
    public final synchronized void m828a() {
        Iterator<C7377e.RunnableC7378a> it = this.f30154e.iterator();
        while (it.hasNext()) {
            it.next().m1309b().cancel();
        }
        Iterator<C7377e.RunnableC7378a> it2 = this.f30155f.iterator();
        while (it2.hasNext()) {
            it2.next().m1309b().cancel();
        }
        Iterator<C7377e> it3 = this.f30156g.iterator();
        while (it3.hasNext()) {
            it3.next().cancel();
        }
    }

    /* renamed from: b */
    public final void m827b(C7377e.RunnableC7378a runnableC7378a) {
        C7377e.RunnableC7378a m824e;
        C7261l.m1863e(runnableC7378a, "call");
        synchronized (this) {
            this.f30154e.add(runnableC7378a);
            if (!runnableC7378a.m1309b().m1323n() && (m824e = m824e(runnableC7378a.m1307d())) != null) {
                runnableC7378a.m1306e(m824e);
            }
            C7145r c7145r = C7145r.f29143a;
        }
        m820i();
    }

    /* renamed from: c */
    public final synchronized void m826c(C7377e c7377e) {
        C7261l.m1863e(c7377e, "call");
        this.f30156g.add(c7377e);
    }

    /* renamed from: d */
    public final synchronized ExecutorService m825d() {
        ExecutorService executorService;
        if (this.f30153d == null) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            SynchronousQueue synchronousQueue = new SynchronousQueue();
            this.f30153d = new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, 60L, timeUnit, synchronousQueue, C7340b.m1528J(C7340b.f29561i + " Dispatcher", false));
        }
        executorService = this.f30153d;
        C7261l.m1865c(executorService);
        return executorService;
    }

    /* renamed from: g */
    public final void m822g(C7377e.RunnableC7378a runnableC7378a) {
        C7261l.m1863e(runnableC7378a, "call");
        runnableC7378a.m1308c().decrementAndGet();
        m823f(this.f30155f, runnableC7378a);
    }

    /* renamed from: h */
    public final void m821h(C7377e c7377e) {
        C7261l.m1863e(c7377e, "call");
        m823f(this.f30156g, c7377e);
    }

    /* renamed from: j */
    public final synchronized int m819j() {
        return this.f30155f.size() + this.f30156g.size();
    }
}
