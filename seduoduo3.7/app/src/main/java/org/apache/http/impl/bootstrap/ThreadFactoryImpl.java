package org.apache.http.impl.bootstrap;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public class ThreadFactoryImpl implements ThreadFactory {

    /* renamed from: a */
    public final String f43206a;

    /* renamed from: b */
    public final ThreadGroup f43207b;

    /* renamed from: c */
    public final AtomicLong f43208c;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.f43207b;
        return new Thread(threadGroup, runnable, this.f43206a + "-" + this.f43208c.incrementAndGet());
    }
}
