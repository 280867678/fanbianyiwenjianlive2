package com.slzhibo.library.ui.view.widget.pop.blur.thread;

import android.os.AsyncTask;
import android.os.Build.VERSION;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadPoolManager {
    private static ExecutorService threadPool;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        threadPool = new ThreadPoolExecutor(availableProcessors, (availableProcessors * 2) + 1, 20, TimeUnit.SECONDS, new SynchronousQueue());
    }

    public static void execute(Runnable runnable) {
        try {
            threadPool.execute(runnable);
        } catch (Runnable runnable2) {
            runnable2.printStackTrace();
        }
    }

    public static <Params, Progress, Result> void executeOnExecutor(AsyncTask<Params, Progress, Result> asyncTask, Params... paramsArr) {
        if (VERSION.SDK_INT >= 11) {
            asyncTask.executeOnExecutor(threadPool, paramsArr);
        } else {
            asyncTask.execute(paramsArr);
        }
    }
}
