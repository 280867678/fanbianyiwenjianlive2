package p063c.p064a.p065a.p066a.p071e;

import com.alibaba.android.arouter.facade.template.ILogger;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p063c.p064a.p065a.p066a.p070d.C1385a;

/* renamed from: c.a.a.a.e.c */
/* loaded from: classes.dex */
public class ThreadFactoryC1394c implements ThreadFactory {

    /* renamed from: a */
    private static final AtomicInteger f6468a = new AtomicInteger(1);

    /* renamed from: b */
    private final AtomicInteger f6469b = new AtomicInteger(1);

    /* renamed from: c */
    private final ThreadGroup f6470c;

    /* renamed from: d */
    private final String f6471d;

    /* renamed from: c.a.a.a.e.c$a */
    /* loaded from: classes.dex */
    class C1395a implements Thread.UncaughtExceptionHandler {
        C1395a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            ILogger iLogger = C1385a.f6439c;
            iLogger.info(ILogger.defaultTag, "Running task appeared exception! Thread [" + thread.getName() + "], because [" + th.getMessage() + "]");
        }
    }

    public ThreadFactoryC1394c() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f6470c = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.f6471d = "ARouter task pool No." + f6468a.getAndIncrement() + ", thread No.";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f6471d + this.f6469b.getAndIncrement();
        C1385a.f6439c.info(ILogger.defaultTag, "Thread production, name is [" + str + "]");
        Thread thread = new Thread(this.f6470c, runnable, str, 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new C1395a());
        return thread;
    }
}
