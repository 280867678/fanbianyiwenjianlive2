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
abstract class AbstractC1224d<Params, Progress, Result> {

    /* renamed from: a */
    private static final ThreadFactory f6072a;

    /* renamed from: b */
    private static final BlockingQueue<Runnable> f6073b;

    /* renamed from: c */
    public static final Executor f6074c;

    /* renamed from: d */
    private static HandlerC1230f f6075d;

    /* renamed from: e */
    private static volatile Executor f6076e;

    /* renamed from: f */
    private final AbstractCallableC1232h<Params, Result> f6077f;

    /* renamed from: g */
    private final FutureTask<Result> f6078g;

    /* renamed from: h */
    private volatile EnumC1231g f6079h = EnumC1231g.PENDING;

    /* renamed from: i */
    final AtomicBoolean f6080i = new AtomicBoolean();

    /* renamed from: j */
    final AtomicBoolean f6081j = new AtomicBoolean();

    /* renamed from: b.n.b.d$a */
    /* loaded from: classes.dex */
    static class ThreadFactoryC1225a implements ThreadFactory {

        /* renamed from: a */
        private final AtomicInteger f6082a = new AtomicInteger(1);

        ThreadFactoryC1225a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f6082a.getAndIncrement());
        }
    }

    /* renamed from: b.n.b.d$b */
    /* loaded from: classes.dex */
    class C1226b extends AbstractCallableC1232h<Params, Result> {
        C1226b() {
        }

        @Override // java.util.concurrent.Callable
        public Result call() {
            AbstractC1224d.this.f6081j.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) AbstractC1224d.this.mo6315b(this.f6088a);
                Binder.flushPendingCommands();
                return result;
            } finally {
            }
        }
    }

    /* renamed from: b.n.b.d$c */
    /* loaded from: classes.dex */
    class C1227c extends FutureTask<Result> {
        C1227c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                AbstractC1224d.this.mo6357m(get());
            } catch (InterruptedException e) {
                Log.w("AsyncTask", e);
            } catch (CancellationException unused) {
                AbstractC1224d.this.mo6357m(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* renamed from: b.n.b.d$d */
    /* loaded from: classes.dex */
    static /* synthetic */ class C1228d {

        /* renamed from: a */
        static final /* synthetic */ int[] f6085a;

        static {
            int[] iArr = new int[EnumC1231g.values().length];
            f6085a = iArr;
            try {
                iArr[EnumC1231g.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6085a[EnumC1231g.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.n.b.d$e */
    /* loaded from: classes.dex */
    public static class C1229e<Data> {

        /* renamed from: a */
        final AbstractC1224d f6086a;

        /* renamed from: b */
        final Data[] f6087b;

        C1229e(AbstractC1224d abstractC1224d, Data... dataArr) {
            this.f6086a = abstractC1224d;
            this.f6087b = dataArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.n.b.d$f */
    /* loaded from: classes.dex */
    public static class HandlerC1230f extends Handler {
        HandlerC1230f() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1229e c1229e = (C1229e) message.obj;
            int i = message.what;
            if (i == 1) {
                c1229e.f6086a.mo6351d(c1229e.f6087b[0]);
            } else if (i != 2) {
            } else {
                c1229e.f6086a.mo6355k(c1229e.f6087b);
            }
        }
    }

    /* renamed from: b.n.b.d$g */
    /* loaded from: classes.dex */
    public enum EnumC1231g {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: b.n.b.d$h */
    /* loaded from: classes.dex */
    private static abstract class AbstractCallableC1232h<Params, Result> implements Callable<Result> {

        /* renamed from: a */
        Params[] f6088a;

        AbstractCallableC1232h() {
        }
    }

    static {
        ThreadFactoryC1225a threadFactoryC1225a = new ThreadFactoryC1225a();
        f6072a = threadFactoryC1225a;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f6073b = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, threadFactoryC1225a);
        f6074c = threadPoolExecutor;
        f6076e = threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC1224d() {
        C1226b c1226b = new C1226b();
        this.f6077f = c1226b;
        this.f6078g = new C1227c(c1226b);
    }

    /* renamed from: e */
    private static Handler m6770e() {
        HandlerC1230f handlerC1230f;
        synchronized (AbstractC1224d.class) {
            if (f6075d == null) {
                f6075d = new HandlerC1230f();
            }
            handlerC1230f = f6075d;
        }
        return handlerC1230f;
    }

    /* renamed from: a */
    public final boolean mo6349a(boolean z) {
        this.f6080i.set(true);
        return this.f6078g.cancel(z);
    }

    /* renamed from: b */
    protected abstract Result mo6315b(Params... paramsArr);

    /* renamed from: c */
    public final AbstractC1224d<Params, Progress, Result> mo6350c(Executor executor, Params... paramsArr) {
        if (this.f6079h == EnumC1231g.PENDING) {
            this.f6079h = EnumC1231g.RUNNING;
            mo6354j();
            this.f6077f.f6088a = paramsArr;
            executor.execute(this.f6078g);
            return this;
        }
        int i = C1228d.f6085a[this.f6079h.ordinal()];
        if (i == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    /* renamed from: d */
    void mo6351d(Result result) {
        if (mo6352f()) {
            mo6316h(result);
        } else {
            mo6317i(result);
        }
        this.f6079h = EnumC1231g.FINISHED;
    }

    /* renamed from: f */
    public final boolean mo6352f() {
        return this.f6080i.get();
    }

    /* renamed from: g */
    protected void mo6353g() {
    }

    /* renamed from: h */
    protected void mo6316h(Result result) {
        mo6353g();
    }

    /* renamed from: i */
    protected void mo6317i(Result result) {
    }

    /* renamed from: j */
    protected void mo6354j() {
    }

    /* renamed from: k */
    protected void mo6355k(Progress... progressArr) {
    }

    /* renamed from: l */
    Result mo6356l(Result result) {
        m6770e().obtainMessage(1, new C1229e(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: m */
    void mo6357m(Result result) {
        if (!this.f6081j.get()) {
            mo6356l(result);
        }
    }
}
