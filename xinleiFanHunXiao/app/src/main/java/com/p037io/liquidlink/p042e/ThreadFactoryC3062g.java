package com.p037io.liquidlink.p042e;

import androidx.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.io.liquidlink.e.g */
/* loaded from: classes6.dex */
class ThreadFactoryC3062g implements ThreadFactory {

    /* renamed from: a */
    AtomicInteger f1298a = new AtomicInteger(1);

    /* renamed from: b */
    final /* synthetic */ HandlerC3056a f1299b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ThreadFactoryC3062g(HandlerC3056a aVar) {
        this.f1299b = aVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("pool-core-f" + this.f1298a.getAndIncrement());
        return thread;
    }
}
