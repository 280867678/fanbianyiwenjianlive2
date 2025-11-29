package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ScheduledDirectTask extends AbstractDirectTask implements Callable<Void> {
    public ScheduledDirectTask(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f39609d = Thread.currentThread();
        try {
            this.f39608c.run();
            return null;
        } finally {
            lazySet(AbstractDirectTask.f39606a);
            this.f39609d = null;
        }
    }
}
