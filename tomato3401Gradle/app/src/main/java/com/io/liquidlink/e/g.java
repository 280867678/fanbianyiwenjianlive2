package com.io.liquidlink.e;

import android.support.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
class g implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    AtomicInteger f533a = new AtomicInteger(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(a aVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("pool-core-f" + this.f533a.getAndIncrement());
        return thread;
    }
}
