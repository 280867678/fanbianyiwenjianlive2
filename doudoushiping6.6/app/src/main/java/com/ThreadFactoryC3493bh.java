package com;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ۢۢۖۖۢۢۢۢۖۢۢۢۢۢۢۖۢۖۖۢۢۢۖۖۢۢۢۖۢۢ */
/* renamed from: com.bh */
/* loaded from: classes6.dex */
public class ThreadFactoryC3493bh implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f10407a = new AtomicInteger(0);

    public ThreadFactoryC3493bh(C3799bz bzVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f10407a.getAndIncrement())));
        return thread;
    }
}
