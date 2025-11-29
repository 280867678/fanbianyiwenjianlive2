package com.amazonaws.mobileconnectors.s3.transferutility;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor.DiscardPolicy;
import java.util.concurrent.TimeUnit;

class TransferThreadPool {
    private static final Log LOGGER = LogFactory.getLog(TransferService.class);
    private static final int WAIT_TIME = 250;
    private static ExecutorService executorMainTask;
    private static ExecutorService executorPartTask;

    TransferThreadPool() {
    }

    static synchronized void init(int i) {
        synchronized (TransferThreadPool.class) {
            Log log = LOGGER;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing the thread pool of size: ");
            stringBuilder.append(i);
            log.debug(stringBuilder.toString());
            double d = (double) i;
            Double.isNaN(d);
            i = Math.max((int) Math.ceil(d / 2.0d), 1);
            if (executorMainTask == null) {
                executorMainTask = buildExecutor(i);
            }
            if (executorPartTask == null) {
                executorPartTask = buildExecutor(i);
            }
        }
    }

    public static <T> Future<T> submitTask(Callable<T> callable) {
        init(TransferUtilityOptions.getDefaultThreadPoolSize());
        if (callable instanceof UploadPartTask) {
            return executorPartTask.submit(callable);
        }
        return executorMainTask.submit(callable);
    }

    public static void closeThreadPool() {
        ExecutorService executorService = executorPartTask;
        if (executorService != null) {
            shutdown(executorService);
            executorPartTask = null;
        }
        executorService = executorMainTask;
        if (executorService != null) {
            shutdown(executorService);
            executorMainTask = null;
        }
    }

    private static void shutdown(java.util.concurrent.ExecutorService r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r3 != 0) goto L_0x0003;
    L_0x0002:
        return;
    L_0x0003:
        r3.shutdown();
        r0 = 250; // 0xfa float:3.5E-43 double:1.235E-321;
        r2 = java.util.concurrent.TimeUnit.MILLISECONDS;	 Catch:{ InterruptedException -> 0x0014 }
        r0 = r3.awaitTermination(r0, r2);	 Catch:{ InterruptedException -> 0x0014 }
        if (r0 != 0) goto L_0x001e;	 Catch:{ InterruptedException -> 0x0014 }
    L_0x0010:
        r3.shutdownNow();	 Catch:{ InterruptedException -> 0x0014 }
        goto L_0x001e;
    L_0x0014:
        r3.shutdownNow();
        r3 = java.lang.Thread.currentThread();
        r3.interrupt();
    L_0x001e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.mobileconnectors.s3.transferutility.TransferThreadPool.shutdown(java.util.concurrent.ExecutorService):void");
    }

    private static ExecutorService buildExecutor(int i) {
        ExecutorService threadPoolExecutor = new ThreadPoolExecutor(i, i, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.setRejectedExecutionHandler(new DiscardPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(1);
        return threadPoolExecutor;
    }
}
