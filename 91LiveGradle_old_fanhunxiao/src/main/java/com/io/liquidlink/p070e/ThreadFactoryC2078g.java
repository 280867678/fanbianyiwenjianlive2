package com.io.liquidlink.p070e;

import android.support.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.io.liquidlink.e.g */
class ThreadFactoryC2078g implements ThreadFactory {

    /* renamed from: a */
    AtomicInteger f1464a = new AtomicInteger(1);

    ThreadFactoryC2078g(HandlerC2072a aVar) {
    }

    public Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("pool-core-f" + this.f1464a.getAndIncrement());
        return thread;
    }
}
