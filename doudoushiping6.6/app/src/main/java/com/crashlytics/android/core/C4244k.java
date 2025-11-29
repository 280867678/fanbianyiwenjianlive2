package com.crashlytics.android.core;

import android.os.Looper;
import io.fabric.sdk.android.C17558d;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* renamed from: com.crashlytics.android.core.k */
/* loaded from: classes2.dex */
class C4244k {

    /* renamed from: a */
    private final ExecutorService f12391a;

    public C4244k(ExecutorService executorService) {
        this.f12391a = executorService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public <T> T m56439a(Callable<T> callable) {
        try {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                return this.f12391a.submit(callable).get(4L, TimeUnit.SECONDS);
            }
            return this.f12391a.submit(callable).get();
        } catch (RejectedExecutionException unused) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Executor is shut down because we're handling a fatal crash.");
            return null;
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(C4287m.f12538a, "Failed to execute task.", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Future<?> m56440a(final Runnable runnable) {
        try {
            return this.f12391a.submit(new Runnable() { // from class: com.crashlytics.android.core.k.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        runnable.run();
                    } catch (Exception e) {
                        C17558d.m18063i().mo17992e(C4287m.f12538a, "Failed to execute task.", e);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Executor is shut down because we're handling a fatal crash.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public <T> Future<T> m56438b(final Callable<T> callable) {
        try {
            return this.f12391a.submit(new Callable<T>() { // from class: com.crashlytics.android.core.k.2
                /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
                @Override // java.util.concurrent.Callable
                public T call() throws Exception {
                    try {
                        return callable.call();
                    } catch (Exception e) {
                        C17558d.m18063i().mo17992e(C4287m.f12538a, "Failed to execute task.", e);
                        return null;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Executor is shut down because we're handling a fatal crash.");
            return null;
        }
    }
}
