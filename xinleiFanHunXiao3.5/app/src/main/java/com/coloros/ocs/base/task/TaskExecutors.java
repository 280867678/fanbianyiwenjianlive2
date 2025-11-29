package com.coloros.ocs.base.task;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public class TaskExecutors {
    public static final Executor MAIN_THREAD = new MainExecutor();
    public static final Executor CURRENT_THREAD = new ExecutorC1647r();

    private TaskExecutors() {
    }

    /* loaded from: classes7.dex */
    static class MainExecutor implements Executor {

        /* renamed from: a */
        private Handler f1004a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f1004a.post(runnable);
        }
    }
}
