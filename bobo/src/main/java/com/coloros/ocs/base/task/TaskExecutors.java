package com.coloros.ocs.base.task;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

public class TaskExecutors {
    public static final Executor CURRENT_THREAD = new r();
    public static final Executor MAIN_THREAD = new MainExecutor();

    private TaskExecutors() {
    }

    static class MainExecutor implements Executor {
        private Handler a = new Handler(Looper.getMainLooper());

        public void execute(@NonNull Runnable runnable) {
            this.a.post(runnable);
        }
    }
}
