package p114io.reactivex.internal.util;

import p114io.reactivex.internal.schedulers.NonBlockingThread;
import p114io.reactivex.plugins.RxJavaPlugins;

/* renamed from: io.reactivex.internal.util.BlockingHelper */
public final class BlockingHelper {
    public static void verifyNonBlocking() {
        if (!RxJavaPlugins.isFailOnNonBlockingScheduler()) {
            return;
        }
        if ((Thread.currentThread() instanceof NonBlockingThread) || RxJavaPlugins.onBeforeBlocking()) {
            throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
        }
    }
}
