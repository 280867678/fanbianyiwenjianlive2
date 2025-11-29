package com.youdao.sdk.common.util;

import android.annotation.TargetApi;
import android.os.AsyncTask;
import android.os.Build.VERSION;
import com.youdao.sdk.app.other.r;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AsyncTasks {
    private static Executor sExecutor;

    static {
        init();
    }

    @TargetApi(11)
    private static void init() {
        if (VERSION.SDK_INT >= 11) {
            sExecutor = AsyncTask.THREAD_POOL_EXECUTOR;
        } else {
            sExecutor = Executors.newSingleThreadExecutor();
        }
    }

    public static void setExecutor(Executor executor) {
        sExecutor = executor;
    }

    @TargetApi(11)
    public static <P> void safeExecuteOnExecutor(AsyncTask<P, ?, ?> asyncTask, P... pArr) {
        r.a((Object) asyncTask, "Unable to execute null AsyncTask.");
        r.a("AsyncTask must be executed on the main thread");
        if (VERSION.SDK_INT >= 11) {
            asyncTask.executeOnExecutor(sExecutor, pArr);
        } else {
            asyncTask.execute(pArr);
        }
    }
}
