package com.slzhibo.library.p095ui.view.widget.pop.blur.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.blur.thread.ThreadPoolManager */
public class ThreadPoolManager {
    private static ExecutorService threadPool;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        threadPool = new ThreadPoolExecutor(availableProcessors, (availableProcessors * 2) + 1, 20, TimeUnit.SECONDS, new SynchronousQueue());
    }

    public static void execute(Runnable runnable) {
        try {
            threadPool.execute(runnable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
