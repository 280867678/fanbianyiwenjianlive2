package com.bumptech.glide.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.bumptech.glide.util.e */
/* loaded from: classes.dex */
public final class Executors {

    /* renamed from: a */
    private static final Executor f14350a = new Executor() { // from class: com.bumptech.glide.util.e.1

        /* renamed from: a */
        private final Handler f14352a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f14352a.post(runnable);
        }
    };

    /* renamed from: b */
    private static final Executor f14351b = new Executor() { // from class: com.bumptech.glide.util.e.2
        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    };

    private Executors() {
    }

    /* renamed from: a */
    public static Executor m27344a() {
        return f14350a;
    }

    /* renamed from: b */
    public static Executor m27342b() {
        return f14351b;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m27343a(ExecutorService executorService) {
        executorService.shutdownNow();
        try {
            if (!executorService.awaitTermination(5L, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
                if (!executorService.awaitTermination(5L, TimeUnit.SECONDS)) {
                    throw new RuntimeException("Failed to shutdown");
                }
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}
