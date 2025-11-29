package com.huawei.hmf.tasks.p303a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.huawei.hmf.tasks.a.a */
/* loaded from: classes.dex */
public final class C3196a {

    /* renamed from: a */
    static final int f15266a;

    /* renamed from: b */
    static final int f15267b;

    /* renamed from: c */
    private static final C3196a f15268c = new C3196a();

    /* renamed from: e */
    private static final int f15269e;

    /* renamed from: d */
    private final Executor f15270d = new ExecutorC3197a((byte) 0);

    /* renamed from: com.huawei.hmf.tasks.a.a$a */
    /* loaded from: classes.dex */
    static class ExecutorC3197a implements Executor {
        private ExecutorC3197a() {
        }

        /* synthetic */ ExecutorC3197a(byte b) {
            this();
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f15269e = availableProcessors;
        f15266a = availableProcessors + 1;
        f15267b = (f15269e * 2) + 1;
    }

    /* renamed from: a */
    public static ExecutorService m9445a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f15266a, f15267b, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* renamed from: b */
    public static Executor m9444b() {
        return f15268c.f15270d;
    }
}
