package p063c.p064a.p065a.p066a.p071e;

import com.alibaba.android.arouter.facade.template.ILogger;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p063c.p064a.p065a.p066a.p070d.C1377a;

/* renamed from: c.a.a.a.e.c */
/* loaded from: classes.dex */
public class ThreadFactoryC1386c implements ThreadFactory {

    /* renamed from: a */
    private static final AtomicInteger f6481a = new AtomicInteger(1);

    /* renamed from: b */
    private final AtomicInteger f6482b = new AtomicInteger(1);

    /* renamed from: c */
    private final ThreadGroup f6483c;

    /* renamed from: d */
    private final String f6484d;

    /* renamed from: c.a.a.a.e.c$a */
    /* loaded from: classes.dex */
    class C1387a implements Thread.UncaughtExceptionHandler {
        C1387a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            ILogger iLogger = C1377a.f6452c;
            iLogger.info(ILogger.defaultTag, "Running task appeared exception! Thread [" + thread.getName() + "], because [" + th.getMessage() + "]");
        }
    }

    public ThreadFactoryC1386c() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f6483c = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.f6484d = "ARouter task pool No." + f6481a.getAndIncrement() + ", thread No.";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f6484d + this.f6482b.getAndIncrement();
        C1377a.f6452c.info(ILogger.defaultTag, "Thread production, name is [" + str + "]");
        Thread thread = new Thread(this.f6483c, runnable, str, 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new C1387a());
        return thread;
    }
}
