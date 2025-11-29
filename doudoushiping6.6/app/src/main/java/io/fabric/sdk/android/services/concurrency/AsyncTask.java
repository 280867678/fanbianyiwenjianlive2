package io.fabric.sdk.android.services.concurrency;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import java.util.LinkedList;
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
public abstract class AsyncTask<Params, Progress, Result> {

    /* renamed from: a */
    private static final String f56002a = "AsyncTask";

    /* renamed from: b */
    public static final Executor f56003b;

    /* renamed from: e */
    private static final int f56006e;

    /* renamed from: f */
    private static final int f56007f;

    /* renamed from: g */
    private static final int f56008g = 1;

    /* renamed from: j */
    private static final int f56011j = 1;

    /* renamed from: k */
    private static final int f56012k = 2;

    /* renamed from: d */
    private static final int f56005d = Runtime.getRuntime().availableProcessors();

    /* renamed from: h */
    private static final ThreadFactory f56009h = new ThreadFactory() { // from class: io.fabric.sdk.android.services.concurrency.AsyncTask.1

        /* renamed from: a */
        private final AtomicInteger f56020a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "AsyncTask #" + this.f56020a.getAndIncrement());
        }
    };

    /* renamed from: i */
    private static final BlockingQueue<Runnable> f56010i = new LinkedBlockingQueue(128);

    /* renamed from: c */
    public static final Executor f56004c = new ExecutorC17649c();

    /* renamed from: l */
    private static final HandlerC17648b f56013l = new HandlerC17648b();

    /* renamed from: m */
    private static volatile Executor f56014m = f56004c;

    /* renamed from: p */
    private volatile Status f56017p = Status.PENDING;

    /* renamed from: q */
    private final AtomicBoolean f56018q = new AtomicBoolean();

    /* renamed from: r */
    private final AtomicBoolean f56019r = new AtomicBoolean();

    /* renamed from: n */
    private final AbstractCallableC17651d<Params, Result> f56015n = new AbstractCallableC17651d<Params, Result>() { // from class: io.fabric.sdk.android.services.concurrency.AsyncTask.2
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            AsyncTask.this.f56019r.set(true);
            Process.setThreadPriority(10);
            AsyncTask asyncTask = AsyncTask.this;
            return (Result) asyncTask.m17731e(asyncTask.mo17739a((Object[]) this.f56031b));
        }
    };

    /* renamed from: o */
    private final FutureTask<Result> f56016o = new FutureTask<Result>(this.f56015n) { // from class: io.fabric.sdk.android.services.concurrency.AsyncTask.3
        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                AsyncTask.this.m17733d((AsyncTask) get());
            } catch (InterruptedException e) {
                Log.w(AsyncTask.f56002a, e);
            } catch (CancellationException unused) {
                AsyncTask.this.m17733d((AsyncTask) null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occured while executing doInBackground()", e2.getCause());
            }
        }
    };

    /* loaded from: classes.dex */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: J_ */
    protected void m17749J_() {
    }

    /* renamed from: a */
    protected abstract Result mo17739a(Params... paramsArr);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo17748a() {
    }

    /* renamed from: a */
    protected void mo17744a(Result result) {
    }

    /* renamed from: b */
    protected void m17736b(Progress... progressArr) {
    }

    static {
        int i = f56005d;
        f56006e = i + 1;
        f56007f = (i * 2) + 1;
        f56003b = new ThreadPoolExecutor(f56006e, f56007f, 1L, TimeUnit.SECONDS, f56010i, f56009h);
    }

    /* renamed from: io.fabric.sdk.android.services.concurrency.AsyncTask$c */
    /* loaded from: classes.dex */
    private static class ExecutorC17649c implements Executor {

        /* renamed from: a */
        final LinkedList<Runnable> f56027a;

        /* renamed from: b */
        Runnable f56028b;

        private ExecutorC17649c() {
            this.f56027a = new LinkedList<>();
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(final Runnable runnable) {
            this.f56027a.offer(new Runnable() { // from class: io.fabric.sdk.android.services.concurrency.AsyncTask.c.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        runnable.run();
                    } finally {
                        ExecutorC17649c.this.m17727a();
                    }
                }
            });
            if (this.f56028b == null) {
                m17727a();
            }
        }

        /* renamed from: a */
        protected synchronized void m17727a() {
            Runnable poll = this.f56027a.poll();
            this.f56028b = poll;
            if (poll != null) {
                AsyncTask.f56003b.execute(this.f56028b);
            }
        }
    }

    /* renamed from: H_ */
    public static void m17751H_() {
        f56013l.getLooper();
    }

    /* renamed from: a */
    public static void m17742a(Executor executor) {
        f56014m = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m17733d(Result result) {
        if (!this.f56019r.get()) {
            m17731e(result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public Result m17731e(Result result) {
        f56013l.obtainMessage(1, new C17647a(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: I_ */
    public final Status m17750I_() {
        return this.f56017p;
    }

    /* renamed from: b */
    protected void mo17737b(Result result) {
        m17749J_();
    }

    /* renamed from: f */
    public final boolean m17730f() {
        return this.f56018q.get();
    }

    /* renamed from: a */
    public final boolean m17740a(boolean z) {
        this.f56018q.set(true);
        return this.f56016o.cancel(z);
    }

    /* renamed from: g */
    public final Result m17728g() throws InterruptedException, ExecutionException {
        return this.f56016o.get();
    }

    /* renamed from: a */
    public final Result m17747a(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return this.f56016o.get(j, timeUnit);
    }

    /* renamed from: c */
    public final AsyncTask<Params, Progress, Result> m17734c(Params... paramsArr) {
        return m17741a(f56014m, paramsArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.fabric.sdk.android.services.concurrency.AsyncTask$4 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C176464 {

        /* renamed from: a */
        static final /* synthetic */ int[] f56023a = new int[Status.values().length];

        static {
            try {
                f56023a[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56023a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public final AsyncTask<Params, Progress, Result> m17741a(Executor executor, Params... paramsArr) {
        if (this.f56017p != Status.PENDING) {
            int i = C176464.f56023a[this.f56017p.ordinal()];
            if (i == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            } else if (i == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f56017p = Status.RUNNING;
        mo17748a();
        this.f56015n.f56031b = paramsArr;
        executor.execute(this.f56016o);
        return this;
    }

    /* renamed from: a */
    public static void m17743a(Runnable runnable) {
        f56014m.execute(runnable);
    }

    /* renamed from: d */
    protected final void m17732d(Progress... progressArr) {
        if (!m17730f()) {
            f56013l.obtainMessage(2, new C17647a(this, progressArr)).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m17729f(Result result) {
        if (m17730f()) {
            mo17737b((AsyncTask<Params, Progress, Result>) result);
        } else {
            mo17744a((AsyncTask<Params, Progress, Result>) result);
        }
        this.f56017p = Status.FINISHED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.fabric.sdk.android.services.concurrency.AsyncTask$b */
    /* loaded from: classes.dex */
    public static class HandlerC17648b extends Handler {
        public HandlerC17648b() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C17647a aVar = (C17647a) message.obj;
            int i = message.what;
            if (i == 1) {
                aVar.f56025a.m17729f(aVar.f56026b[0]);
            } else if (i == 2) {
                aVar.f56025a.m17736b((Object[]) aVar.f56026b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.fabric.sdk.android.services.concurrency.AsyncTask$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractCallableC17651d<Params, Result> implements Callable<Result> {

        /* renamed from: b */
        Params[] f56031b;

        private AbstractCallableC17651d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.fabric.sdk.android.services.concurrency.AsyncTask$a */
    /* loaded from: classes.dex */
    public static class C17647a<Data> {

        /* renamed from: a */
        final AsyncTask f56025a;

        /* renamed from: b */
        final Data[] f56026b;

        C17647a(AsyncTask asyncTask, Data... dataArr) {
            this.f56025a = asyncTask;
            this.f56026b = dataArr;
        }
    }
}
