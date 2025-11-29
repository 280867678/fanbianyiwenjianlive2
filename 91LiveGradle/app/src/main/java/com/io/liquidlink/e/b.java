package com.io.liquidlink.e;

import android.support.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
class b implements ThreadFactory {

    /* renamed from: a */
    AtomicInteger f498a = new AtomicInteger(1);

    public b(a aVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("pool-core-t" + this.f498a.getAndIncrement());
        return thread;
    }
}
