package com.tencent.bugly.proguard;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tencent.bugly.proguard.w */
/* loaded from: classes5.dex */
public final class C12294w {

    /* renamed from: a */
    private static final AtomicInteger f41956a = new AtomicInteger(1);

    /* renamed from: b */
    private static C12294w f41957b;

    /* renamed from: c */
    private ScheduledExecutorService f41958c;

    protected C12294w() {
        this.f41958c = null;
        this.f41958c = Executors.newScheduledThreadPool(3, new ThreadFactory(this) { // from class: com.tencent.bugly.proguard.w.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("BuglyThread-" + C12294w.f41956a.getAndIncrement());
                return thread;
            }
        });
        ScheduledExecutorService scheduledExecutorService = this.f41958c;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            C12296x.m30570d("[AsyncTaskHandler] ScheduledExecutorService is not valiable!", new Object[0]);
        }
    }

    /* renamed from: a */
    public static synchronized C12294w m30584a() {
        C12294w wVar;
        synchronized (C12294w.class) {
            if (f41957b == null) {
                f41957b = new C12294w();
            }
            wVar = f41957b;
        }
        return wVar;
    }

    /* renamed from: a */
    public final synchronized boolean m30582a(Runnable runnable, long j) {
        if (!m30580c()) {
            C12296x.m30570d("[AsyncTaskHandler] Async handler was closed, should not post task.", new Object[0]);
            return false;
        } else if (runnable == null) {
            C12296x.m30570d("[AsyncTaskHandler] Task input is null.", new Object[0]);
            return false;
        } else {
            if (j <= 0) {
                j = 0;
            }
            C12296x.m30571c("[AsyncTaskHandler] Post a delay(time: %dms) task: %s", Long.valueOf(j), runnable.getClass().getName());
            this.f41958c.schedule(runnable, j, TimeUnit.MILLISECONDS);
            return true;
        }
    }

    /* renamed from: a */
    public final synchronized boolean m30583a(Runnable runnable) {
        if (!m30580c()) {
            C12296x.m30570d("[AsyncTaskHandler] Async handler was closed, should not post task.", new Object[0]);
            return false;
        } else if (runnable == null) {
            C12296x.m30570d("[AsyncTaskHandler] Task input is null.", new Object[0]);
            return false;
        } else {
            C12296x.m30571c("[AsyncTaskHandler] Post a normal task: %s", runnable.getClass().getName());
            this.f41958c.execute(runnable);
            return true;
        }
    }

    /* renamed from: b */
    public final synchronized void m30581b() {
        if (this.f41958c != null && !this.f41958c.isShutdown()) {
            C12296x.m30571c("[AsyncTaskHandler] Close async handler.", new Object[0]);
            this.f41958c.shutdownNow();
        }
    }

    /* renamed from: c */
    public final synchronized boolean m30580c() {
        boolean z;
        if (this.f41958c != null) {
            if (!this.f41958c.isShutdown()) {
                z = true;
            }
        }
        z = false;
        return z;
    }
}
