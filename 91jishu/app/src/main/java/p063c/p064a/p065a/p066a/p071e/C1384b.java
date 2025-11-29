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
import p063c.p064a.p065a.p066a.p070d.C1377a;
import p063c.p064a.p065a.p066a.p072f.C1393e;

/* renamed from: c.a.a.a.e.b */
/* loaded from: classes.dex */
public class C1384b extends ThreadPoolExecutor {

    /* renamed from: a */
    private static final int f6477a;

    /* renamed from: b */
    private static final int f6478b;

    /* renamed from: c */
    private static final int f6479c;

    /* renamed from: d */
    private static volatile C1384b f6480d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.a.a.a.e.b$a */
    /* loaded from: classes.dex */
    public class RejectedExecutionHandlerC1385a implements RejectedExecutionHandler {
        RejectedExecutionHandlerC1385a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C1377a.f6452c.error(ILogger.defaultTag, "Task rejected, too many task!");
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f6477a = availableProcessors;
        int i = availableProcessors + 1;
        f6478b = i;
        f6479c = i;
    }

    private C1384b(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, new RejectedExecutionHandlerC1385a());
    }

    /* renamed from: a */
    public static C1384b m20832a() {
        if (f6480d == null) {
            synchronized (C1384b.class) {
                if (f6480d == null) {
                    f6480d = new C1384b(f6478b, f6479c, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new ThreadFactoryC1386c());
                }
            }
        }
        return f6480d;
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
            ILogger iLogger = C1377a.f6452c;
            iLogger.warning(ILogger.defaultTag, "Running task appeared exception! Thread [" + Thread.currentThread().getName() + "], because [" + th.getMessage() + "]\n" + C1393e.m20819a(th.getStackTrace()));
        }
    }
}
