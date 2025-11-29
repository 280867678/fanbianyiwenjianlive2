package com.amazonaws.mobileconnectors.p091s3.transferutility;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferThreadPool */
/* loaded from: classes2.dex */
public class TransferThreadPool {

    /* renamed from: a */
    private static final Log f7683a = LogFactory.m65837a(TransferService.class);

    /* renamed from: b */
    private static ExecutorService f7684b = null;

    /* renamed from: c */
    private static ExecutorService f7685c = null;

    /* renamed from: d */
    private static final int f7686d = 250;

    TransferThreadPool() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized void m64662a(int i) {
        synchronized (TransferThreadPool.class) {
            f7683a.mo65850b("Initializing the thread pool of size: " + i);
            double d = i;
            Double.isNaN(d);
            int max = Math.max((int) Math.ceil(d / 2.0d), 1);
            if (f7684b == null) {
                f7684b = m64659b(max);
            }
            if (f7685c == null) {
                f7685c = m64659b(max);
            }
        }
    }

    /* renamed from: a */
    public static <T> Future<T> m64661a(Callable<T> callable) {
        m64662a(TransferUtilityOptions.getDefaultThreadPoolSize());
        if (callable instanceof UploadPartTask) {
            return f7685c.submit(callable);
        }
        return f7684b.submit(callable);
    }

    /* renamed from: a */
    public static void m64663a() {
        ExecutorService executorService = f7685c;
        if (executorService != null) {
            m64660a(executorService);
            f7685c = null;
        }
        ExecutorService executorService2 = f7684b;
        if (executorService2 != null) {
            m64660a(executorService2);
            f7684b = null;
        }
    }

    /* renamed from: a */
    private static void m64660a(ExecutorService executorService) {
        if (executorService != null) {
            executorService.shutdown();
            try {
                if (!executorService.awaitTermination(250L, TimeUnit.MILLISECONDS)) {
                    executorService.shutdownNow();
                }
            } catch (InterruptedException unused) {
                executorService.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: b */
    private static ExecutorService m64659b(int i) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
