package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import androidx.annotation.RestrictTo;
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
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
abstract class ModernAsyncTask<Params, Progress, Result> {

    /* renamed from: a */
    private static final String f5601a = "AsyncTask";

    /* renamed from: b */
    private static final int f5602b = 5;

    /* renamed from: f */
    private static final int f5604f = 128;

    /* renamed from: g */
    private static final int f5605g = 1;

    /* renamed from: j */
    private static final int f5608j = 1;

    /* renamed from: k */
    private static final int f5609k = 2;

    /* renamed from: l */
    private static HandlerC0716b f5610l;

    /* renamed from: h */
    private static final ThreadFactory f5606h = new ThreadFactory() { // from class: androidx.loader.content.ModernAsyncTask.1

        /* renamed from: a */
        private final AtomicInteger f5617a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f5617a.getAndIncrement());
        }
    };

    /* renamed from: i */
    private static final BlockingQueue<Runnable> f5607i = new LinkedBlockingQueue(10);

    /* renamed from: c */
    public static final Executor f5603c = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, f5607i, f5606h);

    /* renamed from: m */
    private static volatile Executor f5611m = f5603c;

    /* renamed from: p */
    private volatile Status f5616p = Status.PENDING;

    /* renamed from: d */
    final AtomicBoolean f5612d = new AtomicBoolean();

    /* renamed from: e */
    final AtomicBoolean f5613e = new AtomicBoolean();

    /* renamed from: n */
    private final AbstractCallableC0717c<Params, Result> f5614n = new AbstractCallableC0717c<Params, Result>() { // from class: androidx.loader.content.ModernAsyncTask.2
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            ModernAsyncTask.this.f5613e.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) ModernAsyncTask.this.mo33343a((Object[]) this.f5624b);
                Binder.flushPendingCommands();
                return result;
            } finally {
                try {
                } finally {
                }
            }
        }
    };

    /* renamed from: o */
    private final FutureTask<Result> f5615o = new FutureTask<Result>(this.f5614n) { // from class: androidx.loader.content.ModernAsyncTask.3
        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                ModernAsyncTask.this.m33360c((ModernAsyncTask) get());
            } catch (InterruptedException e) {
                Log.w(ModernAsyncTask.f5601a, e);
            } catch (CancellationException unused) {
                ModernAsyncTask.this.m33360c((ModernAsyncTask) null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    };

    /* loaded from: classes.dex */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: a */
    protected abstract Result mo33343a(Params... paramsArr);

    /* renamed from: a */
    protected void mo33344a(Result result) {
    }

    /* renamed from: b */
    protected void m33362b(Progress... progressArr) {
    }

    /* renamed from: c */
    protected void m33361c() {
    }

    /* renamed from: d */
    protected void m33358d() {
    }

    /* renamed from: a */
    private static Handler m33369a() {
        HandlerC0716b bVar;
        synchronized (ModernAsyncTask.class) {
            if (f5610l == null) {
                f5610l = new HandlerC0716b();
            }
            bVar = f5610l;
        }
        return bVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static void m33366a(Executor executor) {
        f5611m = executor;
    }

    /* renamed from: c */
    void m33360c(Result result) {
        if (!this.f5613e.get()) {
            m33357d((ModernAsyncTask<Params, Progress, Result>) result);
        }
    }

    /* renamed from: d */
    Result m33357d(Result result) {
        m33369a().obtainMessage(1, new C0715a(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: b */
    public final Status m33363b() {
        return this.f5616p;
    }

    /* renamed from: b */
    protected void mo33341b(Result result) {
        m33358d();
    }

    /* renamed from: e */
    public final boolean m33355e() {
        return this.f5612d.get();
    }

    /* renamed from: a */
    public final boolean m33364a(boolean z) {
        this.f5612d.set(true);
        return this.f5615o.cancel(z);
    }

    /* renamed from: f */
    public final Result m33353f() throws InterruptedException, ExecutionException {
        return this.f5615o.get();
    }

    /* renamed from: a */
    public final Result m33368a(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f5615o.get(j, timeUnit);
    }

    /* renamed from: c */
    public final ModernAsyncTask<Params, Progress, Result> m33359c(Params... paramsArr) {
        return m33365a(f5611m, paramsArr);
    }

    /* renamed from: a */
    public final ModernAsyncTask<Params, Progress, Result> m33365a(Executor executor, Params... paramsArr) {
        if (this.f5616p != Status.PENDING) {
            switch (this.f5616p) {
                case RUNNING:
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                case FINISHED:
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                default:
                    throw new IllegalStateException("We should never reach this state");
            }
        } else {
            this.f5616p = Status.RUNNING;
            m33361c();
            this.f5614n.f5624b = paramsArr;
            executor.execute(this.f5615o);
            return this;
        }
    }

    /* renamed from: a */
    public static void m33367a(Runnable runnable) {
        f5611m.execute(runnable);
    }

    /* renamed from: d */
    protected final void m33356d(Progress... progressArr) {
        if (!m33355e()) {
            m33369a().obtainMessage(2, new C0715a(this, progressArr)).sendToTarget();
        }
    }

    /* renamed from: e */
    void m33354e(Result result) {
        if (m33355e()) {
            mo33341b((ModernAsyncTask<Params, Progress, Result>) result);
        } else {
            mo33344a((ModernAsyncTask<Params, Progress, Result>) result);
        }
        this.f5616p = Status.FINISHED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.loader.content.ModernAsyncTask$b */
    /* loaded from: classes.dex */
    public static class HandlerC0716b extends Handler {
        HandlerC0716b() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C0715a aVar = (C0715a) message.obj;
            switch (message.what) {
                case 1:
                    aVar.f5622a.m33354e(aVar.f5623b[0]);
                    return;
                case 2:
                    aVar.f5622a.m33362b((Object[]) aVar.f5623b);
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.loader.content.ModernAsyncTask$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractCallableC0717c<Params, Result> implements Callable<Result> {

        /* renamed from: b */
        Params[] f5624b;

        AbstractCallableC0717c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.loader.content.ModernAsyncTask$a */
    /* loaded from: classes.dex */
    public static class C0715a<Data> {

        /* renamed from: a */
        final ModernAsyncTask f5622a;

        /* renamed from: b */
        final Data[] f5623b;

        C0715a(ModernAsyncTask modernAsyncTask, Data... dataArr) {
            this.f5622a = modernAsyncTask;
            this.f5623b = dataArr;
        }
    }
}
