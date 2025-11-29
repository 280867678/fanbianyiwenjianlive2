package p448h;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p423f.C7118r;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;
import p448h.p449i0.p453f.C7350e;

/* renamed from: h.q */
/* loaded from: classes2.dex */
public final class C7507q {

    /* renamed from: c */
    private Runnable f27303c;

    /* renamed from: d */
    private ExecutorService f27304d;

    /* renamed from: a */
    private int f27301a = 64;

    /* renamed from: b */
    private int f27302b = 5;

    /* renamed from: e */
    private final ArrayDeque<C7350e.RunnableC7351a> f27305e = new ArrayDeque<>();

    /* renamed from: f */
    private final ArrayDeque<C7350e.RunnableC7351a> f27306f = new ArrayDeque<>();

    /* renamed from: g */
    private final ArrayDeque<C7350e> f27307g = new ArrayDeque<>();

    /* renamed from: e */
    private final C7350e.RunnableC7351a m31839e(String str) {
        Iterator<C7350e.RunnableC7351a> it = this.f27306f.iterator();
        while (it.hasNext()) {
            C7350e.RunnableC7351a next = it.next();
            if (C7234l.m30613a(next.mo25467d(), str)) {
                return next;
            }
        }
        Iterator<C7350e.RunnableC7351a> it2 = this.f27305e.iterator();
        while (it2.hasNext()) {
            C7350e.RunnableC7351a next2 = it2.next();
            if (C7234l.m30613a(next2.mo25467d(), str)) {
                return next2;
            }
        }
        return null;
    }

    /* renamed from: f */
    private final <T> void m31840f(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f27303c;
            C7118r c7118r = C7118r.f26294a;
        }
        if (m31841i() || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* renamed from: i */
    private final boolean m31841i() {
        int i;
        boolean z;
        if (C7313b.f26711h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<C7350e.RunnableC7351a> it = this.f27305e.iterator();
            C7234l.m30616d(it, "readyAsyncCalls.iterator()");
            while (it.hasNext()) {
                C7350e.RunnableC7351a next = it.next();
                if (this.f27306f.size() >= this.f27301a) {
                    break;
                } else if (next.mo25466c().get() < this.f27302b) {
                    it.remove();
                    next.mo25466c().incrementAndGet();
                    C7234l.m30616d(next, "asyncCall");
                    arrayList.add(next);
                    this.f27306f.add(next);
                }
            }
            z = mo25836j() > 0;
            C7118r c7118r = C7118r.f26294a;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((C7350e.RunnableC7351a) arrayList.get(i)).mo25464a(mo25833d());
        }
        return z;
    }

    /* renamed from: a */
    public final synchronized void mo25830a() {
        Iterator<C7350e.RunnableC7351a> it = this.f27305e.iterator();
        while (it.hasNext()) {
            it.next().mo25465b().cancel();
        }
        Iterator<C7350e.RunnableC7351a> it2 = this.f27306f.iterator();
        while (it2.hasNext()) {
            it2.next().mo25465b().cancel();
        }
        Iterator<C7350e> it3 = this.f27307g.iterator();
        while (it3.hasNext()) {
            it3.next().cancel();
        }
    }

    /* renamed from: b */
    public final void mo25831b(C7350e.RunnableC7351a runnableC7351a) {
        C7350e.RunnableC7351a m31839e;
        C7234l.m30617e(runnableC7351a, "call");
        synchronized (this) {
            this.f27305e.add(runnableC7351a);
            if (!runnableC7351a.mo25465b().mo25452n() && (m31839e = m31839e(runnableC7351a.mo25467d())) != null) {
                runnableC7351a.mo25468e(m31839e);
            }
            C7118r c7118r = C7118r.f26294a;
        }
        m31841i();
    }

    /* renamed from: c */
    public final synchronized void mo25832c(C7350e c7350e) {
        C7234l.m30617e(c7350e, "call");
        this.f27307g.add(c7350e);
    }

    /* renamed from: d */
    public final synchronized ExecutorService mo25833d() {
        ExecutorService executorService;
        if (this.f27304d == null) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            SynchronousQueue synchronousQueue = new SynchronousQueue();
            this.f27304d = new ThreadPoolExecutor(0, (int) SubsamplingScaleImageView.TILE_SIZE_AUTO, 60L, timeUnit, synchronousQueue, C7313b.m30986J(C7313b.f26712i + " Dispatcher", false));
        }
        executorService = this.f27304d;
        C7234l.m30615c(executorService);
        return executorService;
    }

    /* renamed from: g */
    public final void mo25834g(C7350e.RunnableC7351a runnableC7351a) {
        C7234l.m30617e(runnableC7351a, "call");
        runnableC7351a.mo25466c().decrementAndGet();
        m31840f(this.f27306f, runnableC7351a);
    }

    /* renamed from: h */
    public final void mo25835h(C7350e c7350e) {
        C7234l.m30617e(c7350e, "call");
        m31840f(this.f27307g, c7350e);
    }

    /* renamed from: j */
    public final synchronized int mo25836j() {
        return this.f27306f.size() + this.f27307g.size();
    }
}
