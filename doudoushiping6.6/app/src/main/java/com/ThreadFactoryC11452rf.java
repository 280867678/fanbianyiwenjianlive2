package com;

import java.util.concurrent.ThreadFactory;

/* compiled from: ۢۢۢۖۢۖۖۖۢۢۖۢۖۖۢۢۢۢۖۢۖۖۢۢۢۢۖۖۢۖ */
/* renamed from: com.rf */
/* loaded from: classes6.dex */
public final class ThreadFactoryC11452rf implements ThreadFactory {
    public /* synthetic */ ThreadFactoryC11452rf(CallableC11451re reVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public synchronized Thread newThread(Runnable runnable) {
        Thread thread;
        thread = new Thread(runnable, "glide-disk-lru-cache-thread");
        thread.setPriority(1);
        return thread;
    }
}
