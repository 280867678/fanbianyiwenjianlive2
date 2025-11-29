package com.google.android.exoplayer2.util;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.exoplayer2.util.iz */
/* loaded from: classes5.dex */
public final class C1516iz extends v00 {
    public static final int OooO0Oo;
    public static final C1516iz OooO0o = new C1516iz();
    public static boolean OooO0o0;
    public static volatile Executor pool;

    /* renamed from: com.google.android.exoplayer2.util.iz$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements ThreadFactory {
        public final /* synthetic */ AtomicInteger OooO00o;

        public OooO00o(AtomicInteger atomicInteger) {
            this.OooO00o = atomicInteger;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "CommonPool-worker-" + this.OooO00o.incrementAndGet());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.iz$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements Runnable {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    static {
        String str;
        int i;
        try {
            str = System.getProperty("kotlinx.coroutines.default.parallelism");
        } catch (Throwable unused) {
            str = null;
        }
        if (str != null) {
            Integer OooO0o2 = C1730oy.OooO0o(str);
            if (OooO0o2 == null || OooO0o2.intValue() < 1) {
                throw new IllegalStateException(("Expected positive number in kotlinx.coroutines.default.parallelism, but has " + str).toString());
            }
            i = OooO0o2.intValue();
        } else {
            i = -1;
        }
        OooO0Oo = i;
    }

    public final ExecutorService OooOOOo() {
        return Executors.newFixedThreadPool(OooOOoo(), new OooO00o(new AtomicInteger()));
    }

    public final synchronized Executor OooOOo() {
        Executor executor;
        executor = pool;
        if (executor == null) {
            executor = OooOOo0();
            pool = executor;
        }
        return executor;
    }

    public final ExecutorService OooOOo0() {
        Class<?> cls;
        ExecutorService executorService;
        if (System.getSecurityManager() != null) {
            return OooOOOo();
        }
        ExecutorService executorService2 = null;
        try {
            cls = Class.forName("java.util.concurrent.ForkJoinPool");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return OooOOOo();
        }
        if (!OooO0o0 && OooO0Oo < 0) {
            try {
                Method method = cls.getMethod("commonPool", new Class[0]);
                Object invoke = method != null ? method.invoke(null, new Object[0]) : null;
                if (!(invoke instanceof ExecutorService)) {
                    invoke = null;
                }
                executorService = (ExecutorService) invoke;
            } catch (Throwable unused2) {
                executorService = null;
            }
            if (executorService != null) {
                if (!OooO0o.OooOo00(cls, executorService)) {
                    executorService = null;
                }
                if (executorService != null) {
                    return executorService;
                }
            }
        }
        try {
            Object newInstance = cls.getConstructor(Integer.TYPE).newInstance(Integer.valueOf(OooO0o.OooOOoo()));
            if (!(newInstance instanceof ExecutorService)) {
                newInstance = null;
            }
            executorService2 = (ExecutorService) newInstance;
        } catch (Throwable unused3) {
        }
        return executorService2 != null ? executorService2 : OooOOOo();
    }

    public final int OooOOoo() {
        Integer valueOf = Integer.valueOf(OooO0Oo);
        if (!(valueOf.intValue() > 0)) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : C1550jx.OooO00o(Runtime.getRuntime().availableProcessors() - 1, 1);
    }

    public final boolean OooOo00(Class<?> cls, ExecutorService executorService) {
        executorService.submit(OooO0O0.OooO0Oo);
        Integer num = null;
        try {
            Object invoke = cls.getMethod("getPoolSize", new Class[0]).invoke(executorService, new Object[0]);
            if (!(invoke instanceof Integer)) {
                invoke = null;
            }
            num = (Integer) invoke;
        } catch (Throwable unused) {
        }
        return num != null && num.intValue() >= 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on CommonPool".toString());
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public void dispatch(AbstractC1582ku kuVar, Runnable runnable) {
        Runnable runnable2;
        try {
            Executor executor = pool;
            if (executor == null) {
                executor = OooOOo();
            }
            w10 OooO00o2 = x10.OooO00o();
            if (OooO00o2 == null || (runnable2 = OooO00o2.OooO00o(runnable)) == null) {
                runnable2 = runnable;
            }
            executor.execute(runnable2);
        } catch (RejectedExecutionException unused) {
            w10 OooO00o3 = x10.OooO00o();
            if (OooO00o3 != null) {
                OooO00o3.OooO0OO();
            }
            e00.OooOO0.OooOooo(runnable);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1875sz
    public String toString() {
        return "CommonPool";
    }
}
