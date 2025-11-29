package com.flurry.sdk;

import com.flurry.sdk.AbstractC1205ec;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.flurry.sdk.cx */
/* loaded from: classes.dex */
public class C1144cx<T extends AbstractC1205ec> {

    /* renamed from: d */
    public final ThreadPoolExecutor f2610d;

    /* renamed from: b */
    public final C1141cu<Object, T> f2608b = new C1141cu<>();

    /* renamed from: c */
    public final HashMap<T, Object> f2609c = new HashMap<>();

    /* renamed from: a */
    public final HashMap<T, Future<?>> f2607a = new HashMap<>();

    public C1144cx(String str, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        this.f2610d = new ThreadPoolExecutor(timeUnit, blockingQueue) { // from class: com.flurry.sdk.cx.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.ThreadPoolExecutor
            public final void afterExecute(Runnable runnable, Throwable th) {
                super.afterExecute(runnable, th);
                final AbstractC1205ec a = C1144cx.m19614a(runnable);
                if (a != null) {
                    synchronized (C1144cx.this.f2607a) {
                        C1144cx.this.f2607a.remove(a);
                    }
                    C1144cx.this.m19616a((C1144cx) a);
                    new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.cx.1.2
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                        }
                    }.run();
                }
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            public final void beforeExecute(Thread thread, Runnable runnable) {
                super.beforeExecute(thread, runnable);
                final AbstractC1205ec a = C1144cx.m19614a(runnable);
                if (a != null) {
                    new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.cx.1.1
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                        }
                    }.run();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.AbstractExecutorService
            public final <V> RunnableFuture<V> newTaskFor(Runnable runnable, V v) {
                C1143cw cwVar = new C1143cw(runnable, v);
                synchronized (C1144cx.this.f2607a) {
                    C1144cx.this.f2607a.put((AbstractC1205ec) runnable, cwVar);
                }
                return cwVar;
            }

            @Override // java.util.concurrent.AbstractExecutorService
            public final <V> RunnableFuture<V> newTaskFor(Callable<V> callable) {
                throw new UnsupportedOperationException("Callable not supported");
            }
        };
        this.f2610d.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy() { // from class: com.flurry.sdk.cx.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.ThreadPoolExecutor.DiscardPolicy, java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                super.rejectedExecution(runnable, threadPoolExecutor);
                final AbstractC1205ec a = C1144cx.m19614a(runnable);
                if (a != null) {
                    synchronized (C1144cx.this.f2607a) {
                        C1144cx.this.f2607a.remove(a);
                    }
                    C1144cx.this.m19616a((C1144cx) a);
                    new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.cx.2.1
                        @Override // com.flurry.sdk.AbstractRunnableC1204eb
                        /* renamed from: a */
                        public final void mo19295a() {
                        }
                    }.run();
                }
            }
        });
        this.f2610d.setThreadFactory(new ThreadFactoryC1196dw(str));
    }

    /* renamed from: b */
    private synchronized void m19613b(Object obj, T t) {
        List<T> a;
        C1141cu<Object, T> cuVar = this.f2608b;
        if (!(obj == null || (a = cuVar.m19619a((C1141cu<Object, T>) obj, false)) == null)) {
            a.remove(t);
            if (a.size() == 0) {
                cuVar.f2603a.remove(obj);
            }
        }
        this.f2609c.remove(t);
    }

    /* renamed from: c */
    private synchronized void m19612c(Object obj, T t) {
        this.f2608b.m19620a((C1141cu<Object, T>) obj, t);
        this.f2609c.put(t, obj);
    }

    /* renamed from: a */
    public final synchronized void m19616a(T t) {
        m19613b(this.f2609c.get(t), t);
    }

    /* renamed from: a */
    public final synchronized void m19615a(Object obj, T t) {
        if (obj != null) {
            m19612c(obj, t);
            this.f2610d.submit(t);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ AbstractC1205ec m19614a(Runnable runnable) {
        if (runnable instanceof C1143cw) {
            return (AbstractC1205ec) ((C1143cw) runnable).m19617a();
        }
        if (runnable instanceof AbstractC1205ec) {
            return (AbstractC1205ec) runnable;
        }
        C1150cy.m19609a(6, "TrackedThreadPoolExecutor", "Unknown runnable class: " + runnable.getClass().getName());
        return null;
    }
}
