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
    private static final int A0 = 1;
    private static final int B0 = 2;
    private static f C0 = null;
    private static final String t0 = "AsyncTask";
    private static final int u0 = 5;
    private static final int v0 = 128;
    private static final int w0 = 1;
    private static final ThreadFactory x0 = new a();
    private static final BlockingQueue<Runnable> y0 = new LinkedBlockingQueue(10);
    public static final Executor z0 = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, y0, x0);
    private static volatile Executor D0 = z0;
    private volatile Status q0 = Status.PENDING;
    final AtomicBoolean r0 = new AtomicBoolean();
    final AtomicBoolean s0 = new AtomicBoolean();
    private final g<Params, Result> o0 = new b();
    private final FutureTask<Result> p0 = new c(this.o0);

    /* loaded from: classes.dex */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* loaded from: classes.dex */
    static class a implements ThreadFactory {
        private final AtomicInteger o0 = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.o0.getAndIncrement());
        }
    }

    /* loaded from: classes.dex */
    class b extends g<Params, Result> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            ModernAsyncTask.this.s0.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) ModernAsyncTask.this.a((Object[]) this.f1431a);
                Binder.flushPendingCommands();
                return result;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class c extends FutureTask<Result> {
        c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                ModernAsyncTask.this.e(get());
            } catch (InterruptedException e) {
                Log.w(ModernAsyncTask.t0, e);
            } catch (CancellationException unused) {
                ModernAsyncTask.this.e(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1428a = new int[Status.values().length];

        static {
            try {
                f1428a[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1428a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class e<Data> {

        /* renamed from: a  reason: collision with root package name */
        final ModernAsyncTask f1429a;

        /* renamed from: b  reason: collision with root package name */
        final Data[] f1430b;

        e(ModernAsyncTask modernAsyncTask, Data... dataArr) {
            this.f1429a = modernAsyncTask;
            this.f1430b = dataArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f extends Handler {
        f() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i = message.what;
            if (i == 1) {
                eVar.f1429a.a((ModernAsyncTask) eVar.f1430b[0]);
            } else if (i == 2) {
                eVar.f1429a.c((Object[]) eVar.f1430b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class g<Params, Result> implements Callable<Result> {

        /* renamed from: a  reason: collision with root package name */
        Params[] f1431a;

        g() {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void a(Executor executor) {
        D0 = executor;
    }

    private static Handler f() {
        f fVar;
        synchronized (ModernAsyncTask.class) {
            if (C0 == null) {
                C0 = new f();
            }
            fVar = C0;
        }
        return fVar;
    }

    protected abstract Result a(Params... paramsArr);

    public final Status b() {
        return this.q0;
    }

    protected void c(Result result) {
    }

    protected void c(Progress... progressArr) {
    }

    public final boolean c() {
        return this.r0.get();
    }

    Result d(Result result) {
        f().obtainMessage(1, new e(this, result)).sendToTarget();
        return result;
    }

    protected void d() {
    }

    protected void e() {
    }

    void e(Result result) {
        if (!this.s0.get()) {
            d((ModernAsyncTask<Params, Progress, Result>) result);
        }
    }

    public final boolean a(boolean z) {
        this.r0.set(true);
        return this.p0.cancel(z);
    }

    protected void b(Result result) {
        d();
    }

    public final ModernAsyncTask<Params, Progress, Result> b(Params... paramsArr) {
        return a(D0, paramsArr);
    }

    protected final void d(Progress... progressArr) {
        if (!c()) {
            f().obtainMessage(2, new e(this, progressArr)).sendToTarget();
        }
    }

    public final Result a() throws InterruptedException, ExecutionException {
        return this.p0.get();
    }

    public final Result a(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.p0.get(j, timeUnit);
    }

    public final ModernAsyncTask<Params, Progress, Result> a(Executor executor, Params... paramsArr) {
        if (this.q0 != Status.PENDING) {
            int i = d.f1428a[this.q0.ordinal()];
            if (i == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            } else if (i != 2) {
                throw new IllegalStateException("We should never reach this state");
            } else {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        } else {
            this.q0 = Status.RUNNING;
            e();
            this.o0.f1431a = paramsArr;
            executor.execute(this.p0);
            return this;
        }
    }

    public static void a(Runnable runnable) {
        D0.execute(runnable);
    }

    void a(Result result) {
        if (c()) {
            b((ModernAsyncTask<Params, Progress, Result>) result);
        } else {
            c((ModernAsyncTask<Params, Progress, Result>) result);
        }
        this.q0 = Status.FINISHED;
    }
}
