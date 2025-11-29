package io.reactivex.internal.schedulers;

import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable {
    public ScheduledDirectPeriodicTask(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f39609d = Thread.currentThread();
        try {
            this.f39608c.run();
            this.f39609d = null;
        } catch (Throwable th) {
            this.f39609d = null;
            lazySet(AbstractDirectTask.f39606a);
            RxJavaPlugins.m4582b(th);
        }
    }
}
