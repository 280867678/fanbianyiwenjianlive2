package p063c.p064a.p065a.p066a.p071e;

import com.alibaba.android.arouter.facade.template.ILogger;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p063c.p064a.p065a.p066a.p070d.C1359a;
import p063c.p064a.p065a.p066a.p072f.C1375e;

/* renamed from: c.a.a.a.e.b */
/* loaded from: classes.dex */
public class C1366b extends ThreadPoolExecutor {

    /* renamed from: a */
    private static final int f6471a;

    /* renamed from: b */
    private static final int f6472b;

    /* renamed from: c */
    private static final int f6473c;

    /* renamed from: d */
    private static volatile C1366b f6474d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.e.b$a */
    /* loaded from: classes.dex */
    public class RejectedExecutionHandlerC1367a implements RejectedExecutionHandler {
        RejectedExecutionHandlerC1367a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C1359a.f6446c.error(ILogger.defaultTag, "Task rejected, too many task!");
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f6471a = availableProcessors;
        int i = availableProcessors + 1;
        f6472b = i;
        f6473c = i;
    }

    private C1366b(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, new RejectedExecutionHandlerC1367a());
    }

    /* renamed from: a */
    public static C1366b m7198a() {
        if (f6474d == null) {
            synchronized (C1366b.class) {
                if (f6474d == null) {
                    f6474d = new C1366b(f6472b, f6473c, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new ThreadFactoryC1368c());
                }
            }
        }
        return f6474d;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (th == null && (runnable instanceof Future)) {
            try {
                ((Future) runnable).get();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException e) {
                th = e;
            } catch (ExecutionException e2) {
                th = e2.getCause();
            }
        }
        if (th != null) {
            ILogger iLogger = C1359a.f6446c;
            iLogger.warning(ILogger.defaultTag, "Running task appeared exception! Thread [" + Thread.currentThread().getName() + "], because [" + th.getMessage() + "]\n" + C1375e.m7211a(th.getStackTrace()));
        }
    }
}
