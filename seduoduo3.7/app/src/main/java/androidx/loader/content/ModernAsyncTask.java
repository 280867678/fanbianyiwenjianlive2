package androidx.loader.content;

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

/* loaded from: classes.dex */
public abstract class ModernAsyncTask<Params, Progress, Result> {

    /* renamed from: d */
    public static InternalHandler f4729d;

    /* renamed from: a */
    public static final ThreadFactory f4726a = new ThreadFactory() { // from class: androidx.loader.content.ModernAsyncTask.1

        /* renamed from: a */
        public final AtomicInteger f4736a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f4736a.getAndIncrement());
        }
    };

    /* renamed from: b */
    public static final BlockingQueue<Runnable> f4727b = new LinkedBlockingQueue(10);

    /* renamed from: c */
    public static final Executor f4728c = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, f4727b, f4726a);

    /* renamed from: e */
    public static volatile Executor f4730e = f4728c;

    /* renamed from: h */
    public volatile Status f4733h = Status.PENDING;

    /* renamed from: i */
    public final AtomicBoolean f4734i = new AtomicBoolean();

    /* renamed from: j */
    public final AtomicBoolean f4735j = new AtomicBoolean();

    /* renamed from: f */
    public final WorkerRunnable<Params, Result> f4731f = new WorkerRunnable<Params, Result>() { // from class: androidx.loader.content.ModernAsyncTask.2
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            ModernAsyncTask.this.f4735j.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) ModernAsyncTask.this.mo38108a((Object[]) this.f4744a);
                Binder.flushPendingCommands();
                return result;
            } finally {
                try {
                } finally {
                }
            }
        }
    };

    /* renamed from: g */
    public final FutureTask<Result> f4732g = new FutureTask<Result>(this.f4731f) { // from class: androidx.loader.content.ModernAsyncTask.3
        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                ModernAsyncTask.this.m38100e(get());
            } catch (InterruptedException e) {
                Log.w("AsyncTask", e);
            } catch (CancellationException unused) {
                ModernAsyncTask.this.m38100e(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    };

    /* renamed from: androidx.loader.content.ModernAsyncTask$4 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C04804 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4737a = new int[Status.values().length];

        static {
            try {
                f4737a[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4737a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AsyncTaskResult<Data> {

        /* renamed from: a */
        public final ModernAsyncTask f4738a;

        /* renamed from: b */
        public final Data[] f4739b;

        public AsyncTaskResult(ModernAsyncTask modernAsyncTask, Data... dataArr) {
            this.f4738a = modernAsyncTask;
            this.f4739b = dataArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class InternalHandler extends Handler {
        public InternalHandler() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AsyncTaskResult asyncTaskResult = (AsyncTaskResult) message.obj;
            int i = message.what;
            if (i == 1) {
                asyncTaskResult.f4738a.m38111a((ModernAsyncTask) asyncTaskResult.f4739b[0]);
            } else if (i == 2) {
                asyncTaskResult.f4738a.m38105b((Object[]) asyncTaskResult.f4739b);
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* loaded from: classes.dex */
    private static abstract class WorkerRunnable<Params, Result> implements Callable<Result> {

        /* renamed from: a */
        public Params[] f4744a;
    }

    /* renamed from: a */
    public static Handler m38112a() {
        InternalHandler internalHandler;
        synchronized (ModernAsyncTask.class) {
            if (f4729d == null) {
                f4729d = new InternalHandler();
            }
            internalHandler = f4729d;
        }
        return internalHandler;
    }

    /* renamed from: a */
    public abstract Result mo38108a(Params... paramsArr);

    /* renamed from: b */
    public void mo38106b(Result result) {
        m38104c();
    }

    /* renamed from: b */
    public void m38105b(Progress... progressArr) {
    }

    /* renamed from: c */
    public void m38104c() {
    }

    /* renamed from: c */
    public void mo38103c(Result result) {
    }

    /* renamed from: d */
    public Result m38101d(Result result) {
        m38112a().obtainMessage(1, new AsyncTaskResult(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: d */
    public void m38102d() {
    }

    /* renamed from: e */
    public void m38100e(Result result) {
        if (!this.f4735j.get()) {
            m38101d(result);
        }
    }

    /* renamed from: b */
    public final boolean m38107b() {
        return this.f4734i.get();
    }

    /* renamed from: a */
    public final boolean m38109a(boolean z) {
        this.f4734i.set(true);
        return this.f4732g.cancel(z);
    }

    /* renamed from: a */
    public final ModernAsyncTask<Params, Progress, Result> m38110a(Executor executor, Params... paramsArr) {
        if (this.f4733h != Status.PENDING) {
            int i = C04804.f4737a[this.f4733h.ordinal()];
            if (i == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            } else if (i != 2) {
                throw new IllegalStateException("We should never reach this state");
            } else {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        } else {
            this.f4733h = Status.RUNNING;
            m38102d();
            this.f4731f.f4744a = paramsArr;
            executor.execute(this.f4732g);
            return this;
        }
    }

    /* renamed from: a */
    public void m38111a(Result result) {
        if (m38107b()) {
            mo38106b((ModernAsyncTask<Params, Progress, Result>) result);
        } else {
            mo38103c(result);
        }
        this.f4733h = Status.FINISHED;
    }
}
