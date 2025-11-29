package com.trend.lazyinject.lib.thread;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class WorkThreadFactory implements ThreadFactory {

    /* renamed from: a */
    public final String f34011a;

    /* renamed from: b */
    public final int f34012b;

    /* renamed from: c */
    public final AtomicInteger f34013c = new AtomicInteger();

    public WorkThreadFactory(String str, int i) {
        this.f34011a = str;
        this.f34012b = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f34011a + "-" + this.f34013c.getAndIncrement()) { // from class: com.trend.lazyinject.lib.thread.WorkThreadFactory.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(WorkThreadFactory.this.f34012b);
                super.run();
            }
        };
    }
}
