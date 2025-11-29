package com.tencent.bugly.proguard;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.w */
/* loaded from: classes.dex */
public final class C3969w {

    /* renamed from: a */
    private static final AtomicInteger f18605a = new AtomicInteger(1);

    /* renamed from: b */
    private static C3969w f18606b;

    /* renamed from: c */
    private ScheduledExecutorService f18607c;

    protected C3969w() {
        this.f18607c = null;
        this.f18607c = Executors.newScheduledThreadPool(3, new ThreadFactory(this) { // from class: com.tencent.bugly.proguard.w.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("BuglyThread-" + C3969w.f18605a.getAndIncrement());
                return thread;
            }
        });
        ScheduledExecutorService scheduledExecutorService = this.f18607c;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            C3971x.m5865d("[AsyncTaskHandler] ScheduledExecutorService is not valiable!", new Object[0]);
        }
    }

    /* renamed from: a */
    public static synchronized C3969w m5879a() {
        C3969w wVar;
        synchronized (C3969w.class) {
            if (f18606b == null) {
                f18606b = new C3969w();
            }
            wVar = f18606b;
        }
        return wVar;
    }

    /* renamed from: a */
    public final synchronized boolean m5877a(Runnable runnable, long j) {
        if (!m5875c()) {
            C3971x.m5865d("[AsyncTaskHandler] Async handler was closed, should not post task.", new Object[0]);
            return false;
        } else if (runnable == null) {
            C3971x.m5865d("[AsyncTaskHandler] Task input is null.", new Object[0]);
            return false;
        } else {
            if (j <= 0) {
                j = 0;
            }
            C3971x.m5866c("[AsyncTaskHandler] Post a delay(time: %dms) task: %s", Long.valueOf(j), runnable.getClass().getName());
            this.f18607c.schedule(runnable, j, TimeUnit.MILLISECONDS);
            return true;
        }
    }

    /* renamed from: a */
    public final synchronized boolean m5878a(Runnable runnable) {
        if (!m5875c()) {
            C3971x.m5865d("[AsyncTaskHandler] Async handler was closed, should not post task.", new Object[0]);
            return false;
        } else if (runnable == null) {
            C3971x.m5865d("[AsyncTaskHandler] Task input is null.", new Object[0]);
            return false;
        } else {
            C3971x.m5866c("[AsyncTaskHandler] Post a normal task: %s", runnable.getClass().getName());
            this.f18607c.execute(runnable);
            return true;
        }
    }

    /* renamed from: b */
    public final synchronized void m5876b() {
        if (this.f18607c != null && !this.f18607c.isShutdown()) {
            C3971x.m5866c("[AsyncTaskHandler] Close async handler.", new Object[0]);
            this.f18607c.shutdownNow();
        }
    }

    /* renamed from: c */
    public final synchronized boolean m5875c() {
        boolean z;
        if (this.f18607c != null) {
            if (!this.f18607c.isShutdown()) {
                z = true;
            }
        }
        z = false;
        return z;
    }
}
