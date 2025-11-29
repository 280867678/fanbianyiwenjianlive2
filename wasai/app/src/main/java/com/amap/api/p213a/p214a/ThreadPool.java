package com.amap.api.p213a.p214a;

import com.amap.api.p213a.p214a.ThreadTask;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.amap.api.a.a.kc */
/* loaded from: classes.dex */
public final class ThreadPool {

    /* renamed from: a */
    private static ThreadPool f10393a;

    /* renamed from: b */
    private ExecutorService f10394b;

    /* renamed from: c */
    private ConcurrentHashMap<ThreadTask, Future<?>> f10395c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private ThreadTask.AbstractC2172a f10396d = new ThreadTask.AbstractC2172a() { // from class: com.amap.api.a.a.kc.1
        @Override // com.amap.api.p213a.p214a.ThreadTask.AbstractC2172a
        /* renamed from: a */
        public void mo14310a(ThreadTask kdVar) {
        }

        @Override // com.amap.api.p213a.p214a.ThreadTask.AbstractC2172a
        /* renamed from: b */
        public void mo14309b(ThreadTask kdVar) {
            ThreadPool.this.m14314a(kdVar, false);
        }

        @Override // com.amap.api.p213a.p214a.ThreadTask.AbstractC2172a
        /* renamed from: c */
        public void mo14308c(ThreadTask kdVar) {
            ThreadPool.this.m14314a(kdVar, true);
        }
    };

    /* renamed from: a */
    public static synchronized ThreadPool m14318a(int i) {
        ThreadPool kcVar;
        synchronized (ThreadPool.class) {
            if (f10393a == null) {
                f10393a = new ThreadPool(i);
            }
            kcVar = f10393a;
        }
        return kcVar;
    }

    /* renamed from: b */
    public static ThreadPool m14312b(int i) {
        return new ThreadPool(i);
    }

    private ThreadPool(int i) {
        try {
            this.f10394b = new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256));
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m14316a(ThreadTask kdVar) throws AMapCoreException {
        try {
            if (!m14311b(kdVar) && this.f10394b != null && !this.f10394b.isShutdown()) {
                kdVar.f10398d = this.f10396d;
                try {
                    Future<?> submit = this.f10394b.submit(kdVar);
                    if (submit != null) {
                        m14315a(kdVar, submit);
                    }
                } catch (RejectedExecutionException unused) {
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            SDKLogHandler.m14807c(th, "TPool", "addTask");
            throw new AMapCoreException("thread pool has exception");
        }
    }

    /* renamed from: a */
    public static synchronized void m14319a() {
        synchronized (ThreadPool.class) {
            try {
                if (f10393a != null) {
                    f10393a.m14313b();
                    f10393a = null;
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "TPool", "onDestroy");
                th.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    private void m14313b() {
        try {
            for (Map.Entry<ThreadTask, Future<?>> entry : this.f10395c.entrySet()) {
                Future<?> future = this.f10395c.get(entry.getKey());
                if (future != null) {
                    try {
                        future.cancel(true);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            this.f10395c.clear();
            this.f10394b.shutdown();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "TPool", "destroy");
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    private synchronized boolean m14311b(ThreadTask kdVar) {
        boolean z;
        z = false;
        try {
            z = this.f10395c.containsKey(kdVar);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "TPool", "contain");
            th.printStackTrace();
        }
        return z;
    }

    /* renamed from: a */
    private synchronized void m14315a(ThreadTask kdVar, Future<?> future) {
        try {
            this.f10395c.put(kdVar, future);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "TPool", "addQueue");
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m14314a(ThreadTask kdVar, boolean z) {
        try {
            Future<?> remove = this.f10395c.remove(kdVar);
            if (z && remove != null) {
                remove.cancel(true);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }
}
