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
    private static final String f7044a = "AsyncTask";

    /* renamed from: b */
    private static final int f7045b = 5;

    /* renamed from: f */
    private static final int f7047f = 128;

    /* renamed from: g */
    private static final int f7048g = 1;

    /* renamed from: j */
    private static final int f7051j = 1;

    /* renamed from: k */
    private static final int f7052k = 2;

    /* renamed from: l */
    private static HandlerC0842b f7053l;

    /* renamed from: h */
    private static final ThreadFactory f7049h = new ThreadFactory() { // from class: androidx.loader.content.ModernAsyncTask.1

        /* renamed from: a */
        private final AtomicInteger f7060a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f7060a.getAndIncrement());
        }
    };

    /* renamed from: i */
    private static final BlockingQueue<Runnable> f7050i = new LinkedBlockingQueue(10);

    /* renamed from: c */
    public static final Executor f7046c = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, f7050i, f7049h);

    /* renamed from: m */
    private static volatile Executor f7054m = f7046c;

    /* renamed from: p */
    private volatile Status f7059p = Status.PENDING;

    /* renamed from: d */
    final AtomicBoolean f7055d = new AtomicBoolean();

    /* renamed from: e */
    final AtomicBoolean f7056e = new AtomicBoolean();

    /* renamed from: n */
    private final AbstractCallableC0843c<Params, Result> f7057n = new AbstractCallableC0843c<Params, Result>() { // from class: androidx.loader.content.ModernAsyncTask.2
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            ModernAsyncTask.this.f7056e.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) ModernAsyncTask.this.mo37041a((Object[]) this.f7067b);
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
    private final FutureTask<Result> f7058o = new FutureTask<Result>(this.f7057n) { // from class: androidx.loader.content.ModernAsyncTask.3
        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                ModernAsyncTask.this.m37058c((ModernAsyncTask) get());
            } catch (InterruptedException e) {
                Log.w(ModernAsyncTask.f7044a, e);
            } catch (CancellationException unused) {
                ModernAsyncTask.this.m37058c((ModernAsyncTask) null);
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
    protected abstract Result mo37041a(Params... paramsArr);

    /* renamed from: a */
    protected void mo37042a(Result result) {
    }

    /* renamed from: b */
    protected void m37060b(Progress... progressArr) {
    }

    /* renamed from: c */
    protected void m37059c() {
    }

    /* renamed from: d */
    protected void m37056d() {
    }

    /* renamed from: a */
    private static Handler m37067a() {
        HandlerC0842b bVar;
        synchronized (ModernAsyncTask.class) {
            if (f7053l == null) {
                f7053l = new HandlerC0842b();
            }
            bVar = f7053l;
        }
        return bVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static void m37064a(Executor executor) {
        f7054m = executor;
    }

    /* renamed from: c */
    void m37058c(Result result) {
        if (!this.f7056e.get()) {
            m37055d((ModernAsyncTask<Params, Progress, Result>) result);
        }
    }

    /* renamed from: d */
    Result m37055d(Result result) {
        m37067a().obtainMessage(1, new C0841a(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: b */
    public final Status m37061b() {
        return this.f7059p;
    }

    /* renamed from: b */
    protected void mo37039b(Result result) {
        m37056d();
    }

    /* renamed from: e */
    public final boolean m37053e() {
        return this.f7055d.get();
    }

    /* renamed from: a */
    public final boolean m37062a(boolean z) {
        this.f7055d.set(true);
        return this.f7058o.cancel(z);
    }

    /* renamed from: f */
    public final Result m37051f() throws InterruptedException, ExecutionException {
        return this.f7058o.get();
    }

    /* renamed from: a */
    public final Result m37066a(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f7058o.get(j, timeUnit);
    }

    /* renamed from: c */
    public final ModernAsyncTask<Params, Progress, Result> m37057c(Params... paramsArr) {
        return m37063a(f7054m, paramsArr);
    }

    /* renamed from: a */
    public final ModernAsyncTask<Params, Progress, Result> m37063a(Executor executor, Params... paramsArr) {
        if (this.f7059p != Status.PENDING) {
            switch (this.f7059p) {
                case RUNNING:
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                case FINISHED:
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                default:
                    throw new IllegalStateException("We should never reach this state");
            }
        } else {
            this.f7059p = Status.RUNNING;
            m37059c();
            this.f7057n.f7067b = paramsArr;
            executor.execute(this.f7058o);
            return this;
        }
    }

    /* renamed from: a */
    public static void m37065a(Runnable runnable) {
        f7054m.execute(runnable);
    }

    /* renamed from: d */
    protected final void m37054d(Progress... progressArr) {
        if (!m37053e()) {
            m37067a().obtainMessage(2, new C0841a(this, progressArr)).sendToTarget();
        }
    }

    /* renamed from: e */
    void m37052e(Result result) {
        if (m37053e()) {
            mo37039b((ModernAsyncTask<Params, Progress, Result>) result);
        } else {
            mo37042a((ModernAsyncTask<Params, Progress, Result>) result);
        }
        this.f7059p = Status.FINISHED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.loader.content.ModernAsyncTask$b */
    /* loaded from: classes.dex */
    public static class HandlerC0842b extends Handler {
        HandlerC0842b() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C0841a aVar = (C0841a) message.obj;
            switch (message.what) {
                case 1:
                    aVar.f7065a.m37052e(aVar.f7066b[0]);
                    return;
                case 2:
                    aVar.f7065a.m37060b((Object[]) aVar.f7066b);
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.loader.content.ModernAsyncTask$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractCallableC0843c<Params, Result> implements Callable<Result> {

        /* renamed from: b */
        Params[] f7067b;

        AbstractCallableC0843c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.loader.content.ModernAsyncTask$a */
    /* loaded from: classes.dex */
    public static class C0841a<Data> {

        /* renamed from: a */
        final ModernAsyncTask f7065a;

        /* renamed from: b */
        final Data[] f7066b;

        C0841a(ModernAsyncTask modernAsyncTask, Data... dataArr) {
            this.f7065a = modernAsyncTask;
            this.f7066b = dataArr;
        }
    }
}
