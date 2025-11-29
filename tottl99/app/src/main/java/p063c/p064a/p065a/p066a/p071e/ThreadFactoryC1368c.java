package p063c.p064a.p065a.p066a.p071e;

import com.alibaba.android.arouter.facade.template.ILogger;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p063c.p064a.p065a.p066a.p070d.C1359a;

/* renamed from: c.a.a.a.e.c */
/* loaded from: classes.dex */
public class ThreadFactoryC1368c implements ThreadFactory {

    /* renamed from: a */
    private static final AtomicInteger f6475a = new AtomicInteger(1);

    /* renamed from: b */
    private final AtomicInteger f6476b = new AtomicInteger(1);

    /* renamed from: c */
    private final ThreadGroup f6477c;

    /* renamed from: d */
    private final String f6478d;

    /* renamed from: c.a.a.a.e.c$a */
    /* loaded from: classes.dex */
    class C1369a implements Thread.UncaughtExceptionHandler {
        C1369a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            ILogger iLogger = C1359a.f6446c;
            iLogger.info(ILogger.defaultTag, "Running task appeared exception! Thread [" + thread.getName() + "], because [" + th.getMessage() + "]");
        }
    }

    public ThreadFactoryC1368c() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f6477c = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.f6478d = "ARouter task pool No." + f6475a.getAndIncrement() + ", thread No.";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f6478d + this.f6476b.getAndIncrement();
        C1359a.f6446c.info(ILogger.defaultTag, "Thread production, name is [" + str + "]");
        Thread thread = new Thread(this.f6477c, runnable, str, 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        thread.setUncaughtExceptionHandler(new C1369a());
        return thread;
    }
}
