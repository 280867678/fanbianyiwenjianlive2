package p451h;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;
import p451h.p452k0.p456f.C7724e;

/* renamed from: h.q */
/* loaded from: classes2.dex */
public final class C7898q {

    /* renamed from: c */
    private Runnable f31014c;

    /* renamed from: d */
    private ExecutorService f31015d;

    /* renamed from: a */
    private int f31012a = 64;

    /* renamed from: b */
    private int f31013b = 5;

    /* renamed from: e */
    private final ArrayDeque<C7724e.RunnableC7725a> f31016e = new ArrayDeque<>();

    /* renamed from: f */
    private final ArrayDeque<C7724e.RunnableC7725a> f31017f = new ArrayDeque<>();

    /* renamed from: g */
    private final ArrayDeque<C7724e> f31018g = new ArrayDeque<>();

    /* renamed from: e */
    private final C7724e.RunnableC7725a m872e(String str) {
        Iterator<C7724e.RunnableC7725a> it = this.f31017f.iterator();
        while (it.hasNext()) {
            C7724e.RunnableC7725a next = it.next();
            if (C7603l.m1984a(next.m1407d(), str)) {
                return next;
            }
        }
        Iterator<C7724e.RunnableC7725a> it2 = this.f31016e.iterator();
        while (it2.hasNext()) {
            C7724e.RunnableC7725a next2 = it2.next();
            if (C7603l.m1984a(next2.m1407d(), str)) {
                return next2;
            }
        }
        return null;
    }

    /* renamed from: f */
    private final <T> void m871f(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f31014c;
            C7487r c7487r = C7487r.f29901a;
        }
        if (m868i() || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* renamed from: i */
    private final boolean m868i() {
        int i;
        boolean z;
        if (C7687b.f30320h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<C7724e.RunnableC7725a> it = this.f31016e.iterator();
            C7603l.m1981d(it, "readyAsyncCalls.iterator()");
            while (it.hasNext()) {
                C7724e.RunnableC7725a next = it.next();
                if (this.f31017f.size() >= this.f31012a) {
                    break;
                } else if (next.m1408c().get() < this.f31013b) {
                    it.remove();
                    next.m1408c().incrementAndGet();
                    C7603l.m1981d(next, "asyncCall");
                    arrayList.add(next);
                    this.f31017f.add(next);
                }
            }
            z = m867j() > 0;
            C7487r c7487r = C7487r.f29901a;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((C7724e.RunnableC7725a) arrayList.get(i)).m1410a(m873d());
        }
        return z;
    }

    /* renamed from: a */
    public final synchronized void m876a() {
        Iterator<C7724e.RunnableC7725a> it = this.f31016e.iterator();
        while (it.hasNext()) {
            it.next().m1409b().cancel();
        }
        Iterator<C7724e.RunnableC7725a> it2 = this.f31017f.iterator();
        while (it2.hasNext()) {
            it2.next().m1409b().cancel();
        }
        Iterator<C7724e> it3 = this.f31018g.iterator();
        while (it3.hasNext()) {
            it3.next().cancel();
        }
    }

    /* renamed from: b */
    public final void m875b(C7724e.RunnableC7725a runnableC7725a) {
        C7724e.RunnableC7725a m872e;
        C7603l.m1980e(runnableC7725a, "call");
        synchronized (this) {
            this.f31016e.add(runnableC7725a);
            if (!runnableC7725a.m1409b().m1423m() && (m872e = m872e(runnableC7725a.m1407d())) != null) {
                runnableC7725a.m1406e(m872e);
            }
            C7487r c7487r = C7487r.f29901a;
        }
        m868i();
    }

    /* renamed from: c */
    public final synchronized void m874c(C7724e c7724e) {
        C7603l.m1980e(c7724e, "call");
        this.f31018g.add(c7724e);
    }

    /* renamed from: d */
    public final synchronized ExecutorService m873d() {
        ExecutorService executorService;
        if (this.f31015d == null) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            SynchronousQueue synchronousQueue = new SynchronousQueue();
            this.f31015d = new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, 60L, timeUnit, synchronousQueue, C7687b.m1632J(C7687b.f30321i + " Dispatcher", false));
        }
        executorService = this.f31015d;
        C7603l.m1982c(executorService);
        return executorService;
    }

    /* renamed from: g */
    public final void m870g(C7724e.RunnableC7725a runnableC7725a) {
        C7603l.m1980e(runnableC7725a, "call");
        runnableC7725a.m1408c().decrementAndGet();
        m871f(this.f31017f, runnableC7725a);
    }

    /* renamed from: h */
    public final void m869h(C7724e c7724e) {
        C7603l.m1980e(c7724e, "call");
        m871f(this.f31018g, c7724e);
    }

    /* renamed from: j */
    public final synchronized int m867j() {
        return this.f31017f.size() + this.f31018g.size();
    }
}
