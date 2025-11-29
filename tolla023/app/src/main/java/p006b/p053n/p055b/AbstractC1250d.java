package p006b.p053n.p055b;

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

/* renamed from: b.n.b.d */
/* loaded from: classes.dex */
abstract class AbstractC1250d<Params, Progress, Result> {

    /* renamed from: a */
    private static final ThreadFactory f6063a;

    /* renamed from: b */
    private static final BlockingQueue<Runnable> f6064b;

    /* renamed from: c */
    public static final Executor f6065c;

    /* renamed from: d */
    private static HandlerC1256f f6066d;

    /* renamed from: e */
    private static volatile Executor f6067e;

    /* renamed from: f */
    private final AbstractCallableC1258h<Params, Result> f6068f;

    /* renamed from: g */
    private final FutureTask<Result> f6069g;

    /* renamed from: h */
    private volatile EnumC1257g f6070h = EnumC1257g.PENDING;

    /* renamed from: i */
    final AtomicBoolean f6071i = new AtomicBoolean();

    /* renamed from: j */
    final AtomicBoolean f6072j = new AtomicBoolean();

    /* renamed from: b.n.b.d$a */
    /* loaded from: classes.dex */
    static class ThreadFactoryC1251a implements ThreadFactory {

        /* renamed from: a */
        private final AtomicInteger f6073a = new AtomicInteger(1);

        ThreadFactoryC1251a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f6073a.getAndIncrement());
        }
    }

    /* renamed from: b.n.b.d$b */
    /* loaded from: classes.dex */
    class C1252b extends AbstractCallableC1258h<Params, Result> {
        C1252b() {
        }

        @Override // java.util.concurrent.Callable
        public Result call() {
            AbstractC1250d.this.f6072j.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) AbstractC1250d.this.mo22208b(this.f6079a);
                Binder.flushPendingCommands();
                return result;
            } finally {
            }
        }
    }

    /* renamed from: b.n.b.d$c */
    /* loaded from: classes.dex */
    class C1253c extends FutureTask<Result> {
        C1253c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                AbstractC1250d.this.m22197m(get());
            } catch (InterruptedException e) {
                Log.w("AsyncTask", e);
            } catch (CancellationException unused) {
                AbstractC1250d.this.m22197m(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* renamed from: b.n.b.d$d */
    /* loaded from: classes.dex */
    static /* synthetic */ class C1254d {

        /* renamed from: a */
        static final /* synthetic */ int[] f6076a;

        static {
            int[] iArr = new int[EnumC1257g.values().length];
            f6076a = iArr;
            try {
                iArr[EnumC1257g.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6076a[EnumC1257g.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.n.b.d$e */
    /* loaded from: classes.dex */
    public static class C1255e<Data> {

        /* renamed from: a */
        final AbstractC1250d f6077a;

        /* renamed from: b */
        final Data[] f6078b;

        C1255e(AbstractC1250d abstractC1250d, Data... dataArr) {
            this.f6077a = abstractC1250d;
            this.f6078b = dataArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.n.b.d$f */
    /* loaded from: classes.dex */
    public static class HandlerC1256f extends Handler {
        HandlerC1256f() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1255e c1255e = (C1255e) message.obj;
            int i = message.what;
            if (i == 1) {
                c1255e.f6077a.m22206d(c1255e.f6078b[0]);
            } else if (i != 2) {
            } else {
                c1255e.f6077a.m22199k(c1255e.f6078b);
            }
        }
    }

    /* renamed from: b.n.b.d$g */
    /* loaded from: classes.dex */
    public enum EnumC1257g {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: b.n.b.d$h */
    /* loaded from: classes.dex */
    private static abstract class AbstractCallableC1258h<Params, Result> implements Callable<Result> {

        /* renamed from: a */
        Params[] f6079a;

        AbstractCallableC1258h() {
        }
    }

    static {
        ThreadFactoryC1251a threadFactoryC1251a = new ThreadFactoryC1251a();
        f6063a = threadFactoryC1251a;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f6064b = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, threadFactoryC1251a);
        f6065c = threadPoolExecutor;
        f6067e = threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC1250d() {
        C1252b c1252b = new C1252b();
        this.f6068f = c1252b;
        this.f6069g = new C1253c(c1252b);
    }

    /* renamed from: e */
    private static Handler m22205e() {
        HandlerC1256f handlerC1256f;
        synchronized (AbstractC1250d.class) {
            if (f6066d == null) {
                f6066d = new HandlerC1256f();
            }
            handlerC1256f = f6066d;
        }
        return handlerC1256f;
    }

    /* renamed from: a */
    public final boolean m22209a(boolean z) {
        this.f6071i.set(true);
        return this.f6069g.cancel(z);
    }

    /* renamed from: b */
    protected abstract Result mo22208b(Params... paramsArr);

    /* renamed from: c */
    public final AbstractC1250d<Params, Progress, Result> m22207c(Executor executor, Params... paramsArr) {
        if (this.f6070h == EnumC1257g.PENDING) {
            this.f6070h = EnumC1257g.RUNNING;
            m22200j();
            this.f6068f.f6079a = paramsArr;
            executor.execute(this.f6069g);
            return this;
        }
        int i = C1254d.f6076a[this.f6070h.ordinal()];
        if (i == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    /* renamed from: d */
    void m22206d(Result result) {
        if (m22204f()) {
            mo22202h(result);
        } else {
            mo22201i(result);
        }
        this.f6070h = EnumC1257g.FINISHED;
    }

    /* renamed from: f */
    public final boolean m22204f() {
        return this.f6071i.get();
    }

    /* renamed from: g */
    protected void m22203g() {
    }

    /* renamed from: h */
    protected void mo22202h(Result result) {
        m22203g();
    }

    /* renamed from: i */
    protected void mo22201i(Result result) {
    }

    /* renamed from: j */
    protected void m22200j() {
    }

    /* renamed from: k */
    protected void m22199k(Progress... progressArr) {
    }

    /* renamed from: l */
    Result m22198l(Result result) {
        m22205e().obtainMessage(1, new C1255e(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: m */
    void m22197m(Result result) {
        if (!this.f6072j.get()) {
            m22198l(result);
        }
    }
}
