package com.p037io.liquidlink.p042e;

import androidx.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.io.liquidlink.e.b */
/* loaded from: classes6.dex */
class ThreadFactoryC3057b implements ThreadFactory {

    /* renamed from: a */
    AtomicInteger f1288a = new AtomicInteger(1);

    /* renamed from: b */
    final /* synthetic */ HandlerC3056a f1289b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ThreadFactoryC3057b(HandlerC3056a aVar) {
        this.f1289b = aVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("pool-core-t" + this.f1288a.getAndIncrement());
        return thread;
    }
}
