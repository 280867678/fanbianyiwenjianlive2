package com.flurry.sdk;

import com.flurry.sdk.ec;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class cx<T extends ec> {

    /* renamed from: d  reason: collision with root package name */
    public final ThreadPoolExecutor f1828d;

    /* renamed from: b  reason: collision with root package name */
    public final cu<Object, T> f1826b = new cu<>();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap<T, Object> f1827c = new HashMap<>();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<T, Future<?>> f1825a = new HashMap<>();

    public cx(String str, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        this.f1828d = new ThreadPoolExecutor(timeUnit, blockingQueue) { // from class: com.flurry.sdk.cx.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.ThreadPoolExecutor
            public final void afterExecute(Runnable runnable, Throwable th) {
                super.afterExecute(runnable, th);
                final ec a2 = cx.a(runnable);
                if (a2 != null) {
                    synchronized (cx.this.f1825a) {
                        cx.this.f1825a.remove(a2);
                    }
                    cx.this.a((cx) a2);
                    new eb() { // from class: com.flurry.sdk.cx.1.2
                        @Override // com.flurry.sdk.eb
                        public final void a() {
                        }
                    }.run();
                }
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            public final void beforeExecute(Thread thread, Runnable runnable) {
                super.beforeExecute(thread, runnable);
                final ec a2 = cx.a(runnable);
                if (a2 != null) {
                    new eb() { // from class: com.flurry.sdk.cx.1.1
                        @Override // com.flurry.sdk.eb
                        public final void a() {
                        }
                    }.run();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.AbstractExecutorService
            public final <V> RunnableFuture<V> newTaskFor(Runnable runnable, V v) {
                cw cwVar = new cw(runnable, v);
                synchronized (cx.this.f1825a) {
                    cx.this.f1825a.put((ec) runnable, cwVar);
                }
                return cwVar;
            }

            @Override // java.util.concurrent.AbstractExecutorService
            public final <V> RunnableFuture<V> newTaskFor(Callable<V> callable) {
                throw new UnsupportedOperationException("Callable not supported");
            }
        };
        this.f1828d.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy() { // from class: com.flurry.sdk.cx.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.ThreadPoolExecutor.DiscardPolicy, java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                super.rejectedExecution(runnable, threadPoolExecutor);
                final ec a2 = cx.a(runnable);
                if (a2 != null) {
                    synchronized (cx.this.f1825a) {
                        cx.this.f1825a.remove(a2);
                    }
                    cx.this.a((cx) a2);
                    new eb() { // from class: com.flurry.sdk.cx.2.1
                        @Override // com.flurry.sdk.eb
                        public final void a() {
                        }
                    }.run();
                }
            }
        });
        this.f1828d.setThreadFactory(new dw(str));
    }

    private synchronized void b(Object obj, T t) {
        List<T> a2;
        cu<Object, T> cuVar = this.f1826b;
        if (!(obj == null || (a2 = cuVar.a((cu<Object, T>) obj, false)) == null)) {
            a2.remove(t);
            if (a2.size() == 0) {
                cuVar.f1821a.remove(obj);
            }
        }
        this.f1827c.remove(t);
    }

    private synchronized void c(Object obj, T t) {
        this.f1826b.a((cu<Object, T>) obj, t);
        this.f1827c.put(t, obj);
    }

    public final synchronized void a(T t) {
        b(this.f1827c.get(t), t);
    }

    public final synchronized void a(Object obj, T t) {
        if (obj != null) {
            c(obj, t);
            this.f1828d.submit(t);
        }
    }

    public static /* synthetic */ ec a(Runnable runnable) {
        if (runnable instanceof cw) {
            return (ec) ((cw) runnable).a();
        }
        if (runnable instanceof ec) {
            return (ec) runnable;
        }
        cy.a(6, "TrackedThreadPoolExecutor", "Unknown runnable class: " + runnable.getClass().getName());
        return null;
    }
}
