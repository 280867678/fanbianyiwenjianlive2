package tencent.p740x3;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tencent.p740x3.AbstractC6493m2;

/* renamed from: tencent.x3.k1 */
/* loaded from: classes.dex */
public class C6472k1<T extends AbstractC6493m2> {

    /* renamed from: a */
    public final C6432h1<Object, T> f24371a = new C6432h1<>();

    /* renamed from: b */
    public final HashMap<T, Object> f24372b = new HashMap<>();

    /* renamed from: c */
    public final HashMap<T, Future<?>> f24373c = new HashMap<>();

    /* renamed from: d */
    public final ThreadPoolExecutor f24374d;

    /* renamed from: tencent.x3.k1$b */
    /* loaded from: classes.dex */
    public class C6474b extends ThreadPoolExecutor.DiscardPolicy {
        public C6474b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ThreadPoolExecutor.DiscardPolicy, java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            super.rejectedExecution(runnable, threadPoolExecutor);
            AbstractC6493m2 a = C6472k1.m1579a(runnable);
            if (a != null) {
                synchronized (C6472k1.this.f24373c) {
                    C6472k1.this.f24373c.remove(a);
                }
                C6472k1.this.m1578b(a);
            }
        }
    }

    public C6472k1(String str, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        C6473a aVar = new C6473a(timeUnit, blockingQueue);
        this.f24374d = aVar;
        aVar.setRejectedExecutionHandler(new C6474b());
        aVar.setThreadFactory(new ThreadFactoryC6433h2(str));
    }

    /* renamed from: a */
    public static AbstractC6493m2 m1579a(Runnable runnable) {
        if (runnable instanceof C6461j1) {
            return (AbstractC6493m2) ((C6461j1) runnable).f24343a.get();
        }
        if (runnable instanceof AbstractC6493m2) {
            return (AbstractC6493m2) runnable;
        }
        runnable.getClass().getName();
        return null;
    }

    /* renamed from: b */
    public final synchronized void m1578b(T t) {
        List<T> b;
        Object obj = this.f24372b.get(t);
        synchronized (this) {
            C6432h1<Object, T> h1Var = this.f24371a;
            if (!(obj == null || (b = h1Var.m1595b(obj, false)) == null)) {
                b.remove(t);
                if (b.size() == 0) {
                    h1Var.f24265a.remove(obj);
                }
            }
            this.f24372b.remove(t);
        }
    }

    /* renamed from: tencent.x3.k1$a */
    /* loaded from: classes.dex */
    public class C6473a extends ThreadPoolExecutor {
        public C6473a(TimeUnit timeUnit, BlockingQueue blockingQueue) {
            super(0, 5, 5000L, timeUnit, blockingQueue);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            AbstractC6493m2 a = C6472k1.m1579a(runnable);
            if (a != null) {
                synchronized (C6472k1.this.f24373c) {
                    C6472k1.this.f24373c.remove(a);
                }
                C6472k1.this.m1578b(a);
            }
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            if (C6472k1.m1579a(runnable) == null) {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.AbstractExecutorService
        public final <V> RunnableFuture<V> newTaskFor(Runnable runnable, V v) {
            C6461j1 j1Var = new C6461j1(runnable, v);
            synchronized (C6472k1.this.f24373c) {
                C6472k1.this.f24373c.put((AbstractC6493m2) runnable, j1Var);
            }
            return j1Var;
        }

        @Override // java.util.concurrent.AbstractExecutorService
        public final <V> RunnableFuture<V> newTaskFor(Callable<V> callable) {
            throw new UnsupportedOperationException("Callable not supported");
        }
    }
}
