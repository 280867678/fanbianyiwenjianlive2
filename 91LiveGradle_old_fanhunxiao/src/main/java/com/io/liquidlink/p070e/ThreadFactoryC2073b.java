package com.io.liquidlink.p070e;

import android.support.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.io.liquidlink.e.b */
class ThreadFactoryC2073b implements ThreadFactory {

    /* renamed from: a */
    AtomicInteger f1457a = new AtomicInteger(1);

    ThreadFactoryC2073b(HandlerC2072a aVar) {
    }

    public Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("pool-core-t" + this.f1457a.getAndIncrement());
        return thread;
    }
}
