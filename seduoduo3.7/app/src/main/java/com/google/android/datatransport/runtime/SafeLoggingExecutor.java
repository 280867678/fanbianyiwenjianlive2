package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.logging.Logging;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class SafeLoggingExecutor implements Executor {

    /* renamed from: a */
    public final Executor f13486a;

    /* loaded from: classes.dex */
    static class SafeLoggingRunnable implements Runnable {

        /* renamed from: a */
        public final Runnable f13487a;

        public SafeLoggingRunnable(Runnable runnable) {
            this.f13487a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f13487a.run();
            } catch (Exception e) {
                Logging.m30996a("Executor", "Background execution failure.", (Throwable) e);
            }
        }
    }

    public SafeLoggingExecutor(Executor executor) {
        this.f13486a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f13486a.execute(new SafeLoggingRunnable(runnable));
    }
}
