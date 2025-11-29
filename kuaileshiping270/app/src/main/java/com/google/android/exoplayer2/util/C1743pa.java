package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.util.AbstractC1923ub;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.exoplayer2.util.pa */
/* loaded from: classes6.dex */
public class C1743pa<T extends AbstractC1923ub> {
    public final C1634ma<Object, T> OooO00o = new C1634ma<>();
    public final HashMap<T, Object> OooO0O0 = new HashMap<>();
    public final HashMap<T, Future<?>> OooO0OO = new HashMap<>();
    public final ThreadPoolExecutor OooO0Oo;

    /* renamed from: com.google.android.exoplayer2.util.pa$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends ThreadPoolExecutor.DiscardPolicy {

        /* renamed from: com.google.android.exoplayer2.util.pa$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public class OooO00o extends AbstractRunnableC1888tb {
            public OooO00o(OooO0O0 oooO0O0, AbstractC1923ub ubVar) {
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() {
            }
        }

        public OooO0O0() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ThreadPoolExecutor.DiscardPolicy, java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            super.rejectedExecution(runnable, threadPoolExecutor);
            AbstractC1923ub OooO00o2 = C1743pa.OooO00o(runnable);
            if (OooO00o2 != null) {
                synchronized (C1743pa.this.OooO0OO) {
                    C1743pa.this.OooO0OO.remove(OooO00o2);
                }
                C1743pa.this.OooO0O0(OooO00o2);
                new OooO00o(this, OooO00o2).run();
            }
        }
    }

    public C1743pa(String str, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        OooO00o oooO00o = new OooO00o(timeUnit, blockingQueue);
        this.OooO0Oo = oooO00o;
        oooO00o.setRejectedExecutionHandler(new OooO0O0());
        this.OooO0Oo.setThreadFactory(new ThreadFactoryC1671nb(str));
    }

    public static /* synthetic */ AbstractC1923ub OooO00o(Runnable runnable) {
        if (runnable instanceof C1707oa) {
            return (AbstractC1923ub) ((C1707oa) runnable).OooO00o();
        }
        if (runnable instanceof AbstractC1923ub) {
            return (AbstractC1923ub) runnable;
        }
        C1779qa.OooO0OO(6, "TrackedThreadPoolExecutor", "Unknown runnable class: " + runnable.getClass().getName());
        return null;
    }

    public final synchronized void OooO0O0(T t) {
        OooO0Oo(this.OooO0O0.get(t), t);
    }

    public final synchronized void OooO0OO(Object obj, T t) {
        if (obj != null) {
            OooO0o0(obj, t);
            this.OooO0Oo.submit(t);
        }
    }

    public final synchronized void OooO0Oo(Object obj, T t) {
        List<T> OooO0O02;
        C1634ma<Object, T> maVar = this.OooO00o;
        if (!(obj == null || (OooO0O02 = maVar.OooO0O0(obj, false)) == null)) {
            OooO0O02.remove(t);
            if (OooO0O02.size() == 0) {
                maVar.OooO00o.remove(obj);
            }
        }
        this.OooO0O0.remove(t);
    }

    public final synchronized void OooO0o0(Object obj, T t) {
        this.OooO00o.OooO0OO(obj, t);
        this.OooO0O0.put(t, obj);
    }

    /* renamed from: com.google.android.exoplayer2.util.pa$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends ThreadPoolExecutor {

        /* renamed from: com.google.android.exoplayer2.util.pa$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3029OooO00o extends AbstractRunnableC1888tb {
            public C3029OooO00o(OooO00o oooO00o, AbstractC1923ub ubVar) {
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() {
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.pa$OooO00o$OooO0O0 */
        /* loaded from: classes6.dex */
        public class OooO0O0 extends AbstractRunnableC1888tb {
            public OooO0O0(OooO00o oooO00o, AbstractC1923ub ubVar) {
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() {
            }
        }

        public OooO00o(TimeUnit timeUnit, BlockingQueue blockingQueue) {
            super(0, 5, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, timeUnit, blockingQueue);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            AbstractC1923ub OooO00o = C1743pa.OooO00o(runnable);
            if (OooO00o != null) {
                synchronized (C1743pa.this.OooO0OO) {
                    C1743pa.this.OooO0OO.remove(OooO00o);
                }
                C1743pa.this.OooO0O0(OooO00o);
                new OooO0O0(this, OooO00o).run();
            }
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            AbstractC1923ub OooO00o = C1743pa.OooO00o(runnable);
            if (OooO00o != null) {
                new C3029OooO00o(this, OooO00o).run();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.AbstractExecutorService
        public final <V> RunnableFuture<V> newTaskFor(Runnable runnable, V v) {
            C1707oa oaVar = new C1707oa(runnable, v);
            synchronized (C1743pa.this.OooO0OO) {
                C1743pa.this.OooO0OO.put((AbstractC1923ub) runnable, oaVar);
            }
            return oaVar;
        }

        @Override // java.util.concurrent.AbstractExecutorService
        public final <V> RunnableFuture<V> newTaskFor(Callable<V> callable) {
            throw new UnsupportedOperationException("Callable not supported");
        }
    }
}
