package android.support.p025v4.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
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

/* renamed from: android.support.v4.content.f */
/* loaded from: classes.dex */
abstract class ModernAsyncTask<Params, Progress, Result> {

    /* renamed from: f */
    private static HandlerC0327b f1936f;

    /* renamed from: a */
    private static final ThreadFactory f1933a = new ThreadFactory() { // from class: android.support.v4.content.f.1

        /* renamed from: a */
        private final AtomicInteger f1943a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f1943a.getAndIncrement());
        }
    };

    /* renamed from: b */
    private static final BlockingQueue<Runnable> f1934b = new LinkedBlockingQueue(10);

    /* renamed from: c */
    public static final Executor f1935c = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, f1934b, f1933a);

    /* renamed from: g */
    private static volatile Executor f1937g = f1935c;

    /* renamed from: j */
    private volatile EnumC0328c f1942j = EnumC0328c.PENDING;

    /* renamed from: d */
    final AtomicBoolean f1938d = new AtomicBoolean();

    /* renamed from: e */
    final AtomicBoolean f1939e = new AtomicBoolean();

    /* renamed from: h */
    private final AbstractCallableC0329d<Params, Result> f1940h = new AbstractCallableC0329d<Params, Result>() { // from class: android.support.v4.content.f.2
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            ModernAsyncTask.this.f1939e.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) ModernAsyncTask.this.mo24392a((Object[]) this.f1953b);
                Binder.flushPendingCommands();
                return result;
            } finally {
                try {
                } finally {
                }
            }
        }
    };

    /* renamed from: i */
    private final FutureTask<Result> f1941i = new FutureTask<Result>(this.f1940h) { // from class: android.support.v4.content.f.3
        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                ModernAsyncTask.this.m24387c(get());
            } catch (InterruptedException e) {
                Log.w("AsyncTask", e);
            } catch (CancellationException unused) {
                ModernAsyncTask.this.m24387c(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    };

    /* compiled from: ModernAsyncTask.java */
    /* renamed from: android.support.v4.content.f$c */
    /* loaded from: classes.dex */
    public enum EnumC0328c {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: a */
    protected abstract Result mo24392a(Params... paramsArr);

    /* renamed from: a */
    protected void mo24395a(Result result) {
    }

    /* renamed from: b */
    protected void m24391b() {
    }

    /* renamed from: b */
    protected void m24389b(Progress... progressArr) {
    }

    /* renamed from: c */
    protected void m24388c() {
    }

    /* renamed from: a */
    private static Handler m24396a() {
        HandlerC0327b bVar;
        synchronized (ModernAsyncTask.class) {
            if (f1936f == null) {
                f1936f = new HandlerC0327b();
            }
            bVar = f1936f;
        }
        return bVar;
    }

    /* renamed from: c */
    void m24387c(Result result) {
        if (!this.f1939e.get()) {
            m24385d(result);
        }
    }

    /* renamed from: d */
    Result m24385d(Result result) {
        m24396a().obtainMessage(1, new C0326a(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: b */
    protected void mo24390b(Result result) {
        m24388c();
    }

    /* renamed from: d */
    public final boolean m24386d() {
        return this.f1938d.get();
    }

    /* renamed from: a */
    public final boolean m24393a(boolean z) {
        this.f1938d.set(true);
        return this.f1941i.cancel(z);
    }

    /* renamed from: a */
    public final ModernAsyncTask<Params, Progress, Result> m24394a(Executor executor, Params... paramsArr) {
        if (this.f1942j != EnumC0328c.PENDING) {
            switch (this.f1942j) {
                case RUNNING:
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                case FINISHED:
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                default:
                    throw new IllegalStateException("We should never reach this state");
            }
        } else {
            this.f1942j = EnumC0328c.RUNNING;
            m24391b();
            this.f1940h.f1953b = paramsArr;
            executor.execute(this.f1941i);
            return this;
        }
    }

    /* renamed from: e */
    void m24384e(Result result) {
        if (m24386d()) {
            mo24390b((ModernAsyncTask<Params, Progress, Result>) result);
        } else {
            mo24395a((ModernAsyncTask<Params, Progress, Result>) result);
        }
        this.f1942j = EnumC0328c.FINISHED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModernAsyncTask.java */
    /* renamed from: android.support.v4.content.f$b */
    /* loaded from: classes.dex */
    public static class HandlerC0327b extends Handler {
        HandlerC0327b() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C0326a aVar = (C0326a) message.obj;
            switch (message.what) {
                case 1:
                    aVar.f1947a.m24384e(aVar.f1948b[0]);
                    return;
                case 2:
                    aVar.f1947a.m24389b((Object[]) aVar.f1948b);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: ModernAsyncTask.java */
    /* renamed from: android.support.v4.content.f$d */
    /* loaded from: classes.dex */
    private static abstract class AbstractCallableC0329d<Params, Result> implements Callable<Result> {

        /* renamed from: b */
        Params[] f1953b;

        AbstractCallableC0329d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModernAsyncTask.java */
    /* renamed from: android.support.v4.content.f$a */
    /* loaded from: classes.dex */
    public static class C0326a<Data> {

        /* renamed from: a */
        final ModernAsyncTask f1947a;

        /* renamed from: b */
        final Data[] f1948b;

        C0326a(ModernAsyncTask fVar, Data... dataArr) {
            this.f1947a = fVar;
            this.f1948b = dataArr;
        }
    }
}
