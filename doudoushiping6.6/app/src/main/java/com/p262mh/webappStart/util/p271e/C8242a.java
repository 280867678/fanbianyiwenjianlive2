package com.p262mh.webappStart.util.p271e;

import android.support.annotation.AbstractC0209ag;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.mh.webappStart.util.e.a */
/* loaded from: classes4.dex */
public class C8242a {

    /* renamed from: a */
    private static volatile C8242a f26481a;

    /* renamed from: f */
    private long f26486f = 0;

    /* renamed from: c */
    private LinkedBlockingQueue<Runnable> f26483c = new LinkedBlockingQueue<>();

    /* renamed from: d */
    private ThreadFactoryC8244b f26484d = new ThreadFactoryC8244b();

    /* renamed from: e */
    private RejectedExecutionHandlerC8243a f26485e = new RejectedExecutionHandlerC8243a();

    /* renamed from: b */
    private ThreadPoolExecutor f26482b = new ThreadPoolExecutor(50, Integer.MAX_VALUE, 0, TimeUnit.MILLISECONDS, this.f26483c, this.f26484d, this.f26485e);

    /* renamed from: a */
    public static C8242a m43362a() {
        if (f26481a == null) {
            synchronized (C8242a.class) {
                if (f26481a == null) {
                    f26481a = new C8242a();
                }
            }
        }
        return f26481a;
    }

    private C8242a() {
    }

    /* renamed from: a */
    public boolean m43361a(@AbstractC0209ag Runnable runnable) {
        try {
            m43357c(runnable);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public Future m43360a(@AbstractC0209ag Callable callable) {
        try {
            return m43358b(callable);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public void m43359b(@AbstractC0209ag Runnable runnable) throws Exception {
        m43357c(runnable);
    }

    /* renamed from: c */
    private void m43357c(Runnable runnable) throws Exception {
        this.f26482b.execute(runnable);
    }

    /* renamed from: b */
    private Future m43358b(Callable callable) throws Exception {
        return this.f26482b.submit(callable);
    }

    /* renamed from: com.mh.webappStart.util.e.a$b */
    /* loaded from: classes4.dex */
    static class ThreadFactoryC8244b implements ThreadFactory {

        /* renamed from: a */
        private static final AtomicInteger f26487a = new AtomicInteger(1);

        /* renamed from: b */
        private final ThreadGroup f26488b;

        /* renamed from: c */
        private final AtomicInteger f26489c = new AtomicInteger(1);

        /* renamed from: d */
        private String f26490d;

        ThreadFactoryC8244b() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.f26488b = threadGroup;
            this.f26490d = "pool-" + f26487a.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.f26488b;
            Thread thread = new Thread(threadGroup, runnable, this.f26490d + this.f26489c.getAndIncrement());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* renamed from: com.mh.webappStart.util.e.a$a */
    /* loaded from: classes4.dex */
    static class RejectedExecutionHandlerC8243a implements RejectedExecutionHandler {
        RejectedExecutionHandlerC8243a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (!threadPoolExecutor.isShutdown()) {
                threadPoolExecutor.execute(runnable);
                return;
            }
            throw new RejectedExecutionException("Task " + runnable.toString() + " rejected from " + threadPoolExecutor.toString() + "\n pool is shutdown!");
        }
    }
}
