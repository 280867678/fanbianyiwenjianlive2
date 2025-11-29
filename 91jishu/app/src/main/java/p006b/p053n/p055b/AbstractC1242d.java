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
abstract class AbstractC1242d<Params, Progress, Result> {

    /* renamed from: a */
    private static final ThreadFactory f6078a;

    /* renamed from: b */
    private static final BlockingQueue<Runnable> f6079b;

    /* renamed from: c */
    public static final Executor f6080c;

    /* renamed from: d */
    private static HandlerC1248f f6081d;

    /* renamed from: e */
    private static volatile Executor f6082e;

    /* renamed from: f */
    private final AbstractCallableC1250h<Params, Result> f6083f;

    /* renamed from: g */
    private final FutureTask<Result> f6084g;

    /* renamed from: h */
    private volatile EnumC1249g f6085h = EnumC1249g.PENDING;

    /* renamed from: i */
    final AtomicBoolean f6086i = new AtomicBoolean();

    /* renamed from: j */
    final AtomicBoolean f6087j = new AtomicBoolean();

    /* renamed from: b.n.b.d$a */
    /* loaded from: classes.dex */
    static class ThreadFactoryC1243a implements ThreadFactory {

        /* renamed from: a */
        private final AtomicInteger f6088a = new AtomicInteger(1);

        ThreadFactoryC1243a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f6088a.getAndIncrement());
        }
    }

    /* renamed from: b.n.b.d$b */
    /* loaded from: classes.dex */
    class C1244b extends AbstractCallableC1250h<Params, Result> {
        C1244b() {
        }

        @Override // java.util.concurrent.Callable
        public Result call() {
            AbstractC1242d.this.f6087j.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) AbstractC1242d.this.mo21163b(this.f6094a);
                Binder.flushPendingCommands();
                return result;
            } finally {
            }
        }
    }

    /* renamed from: b.n.b.d$c */
    /* loaded from: classes.dex */
    class C1245c extends FutureTask<Result> {
        C1245c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                AbstractC1242d.this.m21152m(get());
            } catch (InterruptedException e) {
                Log.w("AsyncTask", e);
            } catch (CancellationException unused) {
                AbstractC1242d.this.m21152m(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* renamed from: b.n.b.d$d */
    /* loaded from: classes.dex */
    static /* synthetic */ class C1246d {

        /* renamed from: a */
        static final /* synthetic */ int[] f6091a;

        static {
            int[] iArr = new int[EnumC1249g.values().length];
            f6091a = iArr;
            try {
                iArr[EnumC1249g.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6091a[EnumC1249g.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.n.b.d$e */
    /* loaded from: classes.dex */
    public static class C1247e<Data> {

        /* renamed from: a */
        final AbstractC1242d f6092a;

        /* renamed from: b */
        final Data[] f6093b;

        C1247e(AbstractC1242d abstractC1242d, Data... dataArr) {
            this.f6092a = abstractC1242d;
            this.f6093b = dataArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.n.b.d$f */
    /* loaded from: classes.dex */
    public static class HandlerC1248f extends Handler {
        HandlerC1248f() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1247e c1247e = (C1247e) message.obj;
            int i = message.what;
            if (i == 1) {
                c1247e.f6092a.m21161d(c1247e.f6093b[0]);
            } else if (i != 2) {
            } else {
                c1247e.f6092a.m21154k(c1247e.f6093b);
            }
        }
    }

    /* renamed from: b.n.b.d$g */
    /* loaded from: classes.dex */
    public enum EnumC1249g {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* renamed from: b.n.b.d$h */
    /* loaded from: classes.dex */
    private static abstract class AbstractCallableC1250h<Params, Result> implements Callable<Result> {

        /* renamed from: a */
        Params[] f6094a;

        AbstractCallableC1250h() {
        }
    }

    static {
        ThreadFactoryC1243a threadFactoryC1243a = new ThreadFactoryC1243a();
        f6078a = threadFactoryC1243a;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f6079b = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, threadFactoryC1243a);
        f6080c = threadPoolExecutor;
        f6082e = threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC1242d() {
        C1244b c1244b = new C1244b();
        this.f6083f = c1244b;
        this.f6084g = new C1245c(c1244b);
    }

    /* renamed from: e */
    private static Handler m21160e() {
        HandlerC1248f handlerC1248f;
        synchronized (AbstractC1242d.class) {
            if (f6081d == null) {
                f6081d = new HandlerC1248f();
            }
            handlerC1248f = f6081d;
        }
        return handlerC1248f;
    }

    /* renamed from: a */
    public final boolean m21164a(boolean z) {
        this.f6086i.set(true);
        return this.f6084g.cancel(z);
    }

    /* renamed from: b */
    protected abstract Result mo21163b(Params... paramsArr);

    /* renamed from: c */
    public final AbstractC1242d<Params, Progress, Result> m21162c(Executor executor, Params... paramsArr) {
        if (this.f6085h == EnumC1249g.PENDING) {
            this.f6085h = EnumC1249g.RUNNING;
            m21155j();
            this.f6083f.f6094a = paramsArr;
            executor.execute(this.f6084g);
            return this;
        }
        int i = C1246d.f6091a[this.f6085h.ordinal()];
        if (i == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    /* renamed from: d */
    void m21161d(Result result) {
        if (m21159f()) {
            mo21157h(result);
        } else {
            mo21156i(result);
        }
        this.f6085h = EnumC1249g.FINISHED;
    }

    /* renamed from: f */
    public final boolean m21159f() {
        return this.f6086i.get();
    }

    /* renamed from: g */
    protected void m21158g() {
    }

    /* renamed from: h */
    protected void mo21157h(Result result) {
        m21158g();
    }

    /* renamed from: i */
    protected void mo21156i(Result result) {
    }

    /* renamed from: j */
    protected void m21155j() {
    }

    /* renamed from: k */
    protected void m21154k(Progress... progressArr) {
    }

    /* renamed from: l */
    Result m21153l(Result result) {
        m21160e().obtainMessage(1, new C1247e(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: m */
    void m21152m(Result result) {
        if (!this.f6087j.get()) {
            m21153l(result);
        }
    }
}
