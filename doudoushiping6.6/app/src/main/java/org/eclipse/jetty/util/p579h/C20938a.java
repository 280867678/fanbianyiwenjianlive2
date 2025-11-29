package org.eclipse.jetty.util.p579h;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p573b.AbstractC20896h;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.h.a */
/* loaded from: classes.dex */
public class C20938a extends AbstractC20884a implements AbstractC20896h, AbstractC20944d {
    private static final AbstractC20904e LOG = C20902d.m3444a(C20938a.class);
    private final ExecutorService _executor;

    public C20938a(ExecutorService executorService) {
        this._executor = executorService;
    }

    public C20938a() {
        this(new ThreadPoolExecutor(256, 256, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue()));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C20938a(int r15) {
        /*
            r14 = this;
            if (r15 >= 0) goto L16
            java.util.concurrent.ThreadPoolExecutor r15 = new java.util.concurrent.ThreadPoolExecutor
            r1 = 256(0x100, float:3.59E-43)
            r2 = 256(0x100, float:3.59E-43)
            r3 = 60
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r6 = new java.util.concurrent.LinkedBlockingQueue
            r6.<init>()
            r0 = r15
            r0.<init>(r1, r2, r3, r5, r6)
            goto L40
        L16:
            if (r15 != 0) goto L2c
            java.util.concurrent.ThreadPoolExecutor r15 = new java.util.concurrent.ThreadPoolExecutor
            r8 = 32
            r9 = 256(0x100, float:3.59E-43)
            r10 = 60
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.SynchronousQueue r13 = new java.util.concurrent.SynchronousQueue
            r13.<init>()
            r7 = r15
            r7.<init>(r8, r9, r10, r12, r13)
            goto L40
        L2c:
            java.util.concurrent.ThreadPoolExecutor r7 = new java.util.concurrent.ThreadPoolExecutor
            r1 = 32
            r2 = 256(0x100, float:3.59E-43)
            r3 = 60
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.ArrayBlockingQueue r6 = new java.util.concurrent.ArrayBlockingQueue
            r6.<init>(r15)
            r0 = r7
            r0.<init>(r1, r2, r3, r5, r6)
            r15 = r7
        L40:
            r14.<init>(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p579h.C20938a.<init>(int):void");
    }

    public C20938a(int i, int i2, long j) {
        this(i, i2, j, TimeUnit.MILLISECONDS);
    }

    public C20938a(int i, int i2, long j, TimeUnit timeUnit) {
        this(i, i2, j, timeUnit, new LinkedBlockingQueue());
    }

    public C20938a(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue) {
        this(new ThreadPoolExecutor(i, i2, j, timeUnit, blockingQueue));
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public boolean dispatch(Runnable runnable) {
        try {
            this._executor.execute(runnable);
            return true;
        } catch (RejectedExecutionException e) {
            LOG.mo3407a(e);
            return false;
        }
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public int getIdleThreads() {
        ExecutorService executorService = this._executor;
        if (!(executorService instanceof ThreadPoolExecutor)) {
            return -1;
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        return threadPoolExecutor.getPoolSize() - threadPoolExecutor.getActiveCount();
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public int getThreads() {
        ExecutorService executorService = this._executor;
        if (executorService instanceof ThreadPoolExecutor) {
            return ((ThreadPoolExecutor) executorService).getPoolSize();
        }
        return -1;
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public boolean isLowOnThreads() {
        ExecutorService executorService = this._executor;
        if (!(executorService instanceof ThreadPoolExecutor)) {
            return false;
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        return threadPoolExecutor.getPoolSize() == threadPoolExecutor.getMaximumPoolSize() && threadPoolExecutor.getQueue().size() >= threadPoolExecutor.getPoolSize() - threadPoolExecutor.getActiveCount();
    }

    @Override // org.eclipse.jetty.util.p579h.AbstractC20944d
    public void join() throws InterruptedException {
        this._executor.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        this._executor.shutdownNow();
    }
}
