package com.gg.ssp.net.x.a.a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PriorityExecutor */
final class e implements ThreadFactory {
    private final AtomicInteger a = new AtomicInteger(1);

    e() {
    }

    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, "xTID#" + this.a.getAndIncrement());
    }
}
