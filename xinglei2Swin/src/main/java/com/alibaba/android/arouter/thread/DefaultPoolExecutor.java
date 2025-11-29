package com.alibaba.android.arouter.thread;

import com.alibaba.android.arouter.launcher.ARouter;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class DefaultPoolExecutor extends ThreadPoolExecutor {
    private static final int CPU_COUNT = Runtime.getRuntime().availableProcessors();
    private static final int INIT_THREAD_COUNT = (CPU_COUNT + 1);
    private static final int MAX_THREAD_COUNT = INIT_THREAD_COUNT;
    private static final long SURPLUS_THREAD_LIFE = 30;
    private static DefaultPoolExecutor instance;

    public static DefaultPoolExecutor getInstance() {
        if (instance == null) {
            synchronized (DefaultPoolExecutor.class) {
                if (instance == null) {
                    instance = new DefaultPoolExecutor(INIT_THREAD_COUNT, MAX_THREAD_COUNT, 30, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new DefaultThreadFactory());
                }
            }
        }
        return instance;
    }

    private DefaultPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, new RejectedExecutionHandler() {
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                ARouter.logger.error("ARouter::", "Task rejected, too many task!");
            }
        });
    }

    protected void afterExecute(java.lang.Runnable r3, java.lang.Throwable r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        super.afterExecute(r3, r4);
        if (r4 != 0) goto L_0x001f;
    L_0x0005:
        r0 = r3 instanceof java.util.concurrent.Future;
        if (r0 == 0) goto L_0x001f;
    L_0x0009:
        r3 = (java.util.concurrent.Future) r3;	 Catch:{ CancellationException -> 0x001d, ExecutionException -> 0x0017, InterruptedException -> 0x000f }
        r3.get();	 Catch:{ CancellationException -> 0x001d, ExecutionException -> 0x0017, InterruptedException -> 0x000f }
        goto L_0x001f;
    L_0x000f:
        r3 = java.lang.Thread.currentThread();
        r3.interrupt();
        goto L_0x001f;
    L_0x0017:
        r3 = move-exception;
        r4 = r3.getCause();
        goto L_0x001f;
    L_0x001d:
        r3 = move-exception;
        r4 = r3;
    L_0x001f:
        if (r4 == 0) goto L_0x005d;
    L_0x0021:
        r3 = com.alibaba.android.arouter.launcher.ARouter.logger;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Running task appeared exception! Thread [";
        r0.append(r1);
        r1 = java.lang.Thread.currentThread();
        r1 = r1.getName();
        r0.append(r1);
        r1 = "], because [";
        r0.append(r1);
        r1 = r4.getMessage();
        r0.append(r1);
        r1 = "]\n";
        r0.append(r1);
        r4 = r4.getStackTrace();
        r4 = com.alibaba.android.arouter.utils.TextUtils.formatStackTrace(r4);
        r0.append(r4);
        r4 = r0.toString();
        r0 = "ARouter::";
        r3.warning(r0, r4);
    L_0x005d:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.thread.DefaultPoolExecutor.afterExecute(java.lang.Runnable, java.lang.Throwable):void");
    }
}
