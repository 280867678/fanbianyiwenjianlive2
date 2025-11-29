package com.amap.api.p213a.p214a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.amap.api.a.a.dm */
/* loaded from: classes.dex */
public abstract class AbstractAsyncTask<Params, Progress, Result> {

    /* renamed from: b */
    public static final Executor f9311b;

    /* renamed from: c */
    public static final Executor f9312c;

    /* renamed from: f */
    private static final HandlerC2028c f9315f;

    /* renamed from: g */
    private static volatile Executor f9316g;

    /* renamed from: d */
    private static final ThreadFactory f9313d = new ThreadFactory() { // from class: com.amap.api.a.a.dm.1

        /* renamed from: a */
        private final AtomicInteger f9322a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "AbstractAsyncTask #" + this.f9322a.getAndIncrement());
        }
    };

    /* renamed from: e */
    private static final BlockingQueue<Runnable> f9314e = new LinkedBlockingQueue(10);

    /* renamed from: a */
    public static final Executor f9310a = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, f9314e, f9313d, new ThreadPoolExecutor.DiscardOldestPolicy());

    /* renamed from: j */
    private volatile EnumC2031e f9319j = EnumC2031e.PENDING;

    /* renamed from: k */
    private final AtomicBoolean f9320k = new AtomicBoolean();

    /* renamed from: l */
    private final AtomicBoolean f9321l = new AtomicBoolean();

    /* renamed from: h */
    private final AbstractCallableC2026a<Params, Result> f9317h = new AbstractCallableC2026a<Params, Result>() { // from class: com.amap.api.a.a.dm.2
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            AbstractAsyncTask.this.f9321l.set(true);
            AbstractAsyncTask dmVar = AbstractAsyncTask.this;
            return (Result) dmVar.m15583d(dmVar.mo15338a((Object[]) this.f9326b));
        }
    };

    /* renamed from: i */
    private final FutureTask<Result> f9318i = new FutureTask<Result>(this.f9317h) { // from class: com.amap.api.a.a.dm.3
        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                AbstractAsyncTask.this.m15586c((AbstractAsyncTask) AbstractAsyncTask.this.f9318i.get());
            } catch (InterruptedException e) {
                Log.w("AbstractAsyncTask", e);
            } catch (CancellationException unused) {
                AbstractAsyncTask.this.m15586c((AbstractAsyncTask) null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occured while executing doInBackground()", e2.getCause());
            }
        }
    };

    /* compiled from: AbstractAsyncTask.java */
    /* renamed from: com.amap.api.a.a.dm$e */
    /* loaded from: classes.dex */
    public enum EnumC2031e {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: a */
    protected abstract Result mo15338a(Params... paramsArr);

    /* renamed from: a */
    protected void mo15343a(Result result) {
    }

    /* renamed from: b */
    protected void m15592b() {
    }

    /* renamed from: b */
    protected void m15589b(Progress... progressArr) {
    }

    /* renamed from: c */
    protected void m15588c() {
    }

    static {
        f9311b = C2044en.m15380c() ? new ExecutorC2029d() : new ThreadPoolExecutor(1, 2, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("AMapSERIAL_EXECUTOR"), new ThreadPoolExecutor.AbortPolicy());
        f9312c = new ThreadPoolExecutor(2, 2, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("AMapDUAL_THREAD_EXECUTOR"), new ThreadPoolExecutor.AbortPolicy());
        f9315f = new HandlerC2028c(Looper.getMainLooper());
        f9316g = f9311b;
    }

    /* compiled from: AbstractAsyncTask.java */
    /* renamed from: com.amap.api.a.a.dm$d */
    /* loaded from: classes.dex */
    private static class ExecutorC2029d implements Executor {

        /* renamed from: a */
        final ArrayDeque<Runnable> f9329a;

        /* renamed from: b */
        Runnable f9330b;

        private ExecutorC2029d() {
            this.f9329a = new ArrayDeque<>();
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(final Runnable runnable) {
            this.f9329a.offer(new Runnable() { // from class: com.amap.api.a.a.dm.d.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        runnable.run();
                    } finally {
                        ExecutorC2029d.this.m15581a();
                    }
                }
            });
            if (this.f9330b == null) {
                m15581a();
            }
        }

        /* renamed from: a */
        protected synchronized void m15581a() {
            Runnable poll = this.f9329a.poll();
            this.f9330b = poll;
            if (poll != null) {
                AbstractAsyncTask.f9310a.execute(this.f9330b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m15586c(Result result) {
        if (!this.f9321l.get()) {
            m15583d(result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Result m15583d(Result result) {
        f9315f.obtainMessage(1, new C2027b(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: a */
    public final EnumC2031e m15597a() {
        return this.f9319j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo15340b(Result result) {
        m15588c();
    }

    /* renamed from: d */
    public final boolean m15584d() {
        return this.f9320k.get();
    }

    /* renamed from: a */
    public final boolean m15593a(boolean z) {
        this.f9320k.set(true);
        return this.f9318i.cancel(z);
    }

    /* renamed from: c */
    public final AbstractAsyncTask<Params, Progress, Result> m15585c(Params... paramsArr) {
        return m15594a(f9316g, paramsArr);
    }

    /* renamed from: a */
    public final AbstractAsyncTask<Params, Progress, Result> m15594a(Executor executor, Params... paramsArr) {
        if (this.f9319j != EnumC2031e.PENDING) {
            switch (this.f9319j) {
                case RUNNING:
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                case FINISHED:
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f9319j = EnumC2031e.RUNNING;
        m15592b();
        this.f9317h.f9326b = paramsArr;
        executor.execute(this.f9318i);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m15582e(Result result) {
        if (m15584d()) {
            mo15340b((AbstractAsyncTask<Params, Progress, Result>) result);
        } else {
            mo15343a((AbstractAsyncTask<Params, Progress, Result>) result);
        }
        this.f9319j = EnumC2031e.FINISHED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractAsyncTask.java */
    /* renamed from: com.amap.api.a.a.dm$c */
    /* loaded from: classes.dex */
    public static class HandlerC2028c extends Handler {
        public HandlerC2028c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.obj != null && (message.obj instanceof C2027b)) {
                C2027b bVar = (C2027b) message.obj;
                switch (message.what) {
                    case 1:
                        bVar.f9327a.m15582e(bVar.f9328b[0]);
                        return;
                    case 2:
                        bVar.f9327a.m15589b((Object[]) bVar.f9328b);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractAsyncTask.java */
    /* renamed from: com.amap.api.a.a.dm$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractCallableC2026a<Params, Result> implements Callable<Result> {

        /* renamed from: b */
        Params[] f9326b;

        private AbstractCallableC2026a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractAsyncTask.java */
    /* renamed from: com.amap.api.a.a.dm$b */
    /* loaded from: classes.dex */
    public static class C2027b<Data> {

        /* renamed from: a */
        final AbstractAsyncTask f9327a;

        /* renamed from: b */
        final Data[] f9328b;

        C2027b(AbstractAsyncTask dmVar, Data... dataArr) {
            this.f9327a = dmVar;
            this.f9328b = dataArr;
        }
    }
}
