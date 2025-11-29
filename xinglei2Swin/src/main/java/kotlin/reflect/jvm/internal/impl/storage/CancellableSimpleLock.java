package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import org.aspectj.lang.JoinPoint;
import org.jetbrains.annotations.NotNull;

public final class CancellableSimpleLock extends DefaultSimpleLock {
    private final Runnable checkCancelled;

    public CancellableSimpleLock(@NotNull Lock lock, @NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(lock, JoinPoint.SYNCHRONIZATION_LOCK);
        Intrinsics.checkNotNullParameter(runnable, "checkCancelled");
        super(lock);
        this.checkCancelled = runnable;
    }

    public CancellableSimpleLock(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "checkCancelled");
        this(new ReentrantLock(), runnable);
    }

    public void lock() {
        while (!getLock().tryLock(50, TimeUnit.MILLISECONDS)) {
            this.checkCancelled.run();
        }
    }
}
