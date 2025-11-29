package p007c;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: c.a */
/* loaded from: classes.dex */
public final class AndroidExecutors {

    /* renamed from: b */
    public static final AndroidExecutors f75b = new AndroidExecutors();

    /* renamed from: c */
    public static final int f76c = Runtime.getRuntime().availableProcessors();

    /* renamed from: d */
    public static final int f77d;

    /* renamed from: e */
    public static final int f78e;

    /* renamed from: a */
    public final Executor f79a = new ExecutorC0538b();

    /* compiled from: AndroidExecutors.java */
    /* renamed from: c.a$b */
    /* loaded from: classes.dex */
    public static class ExecutorC0538b implements Executor {
        public ExecutorC0538b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int i = f76c;
        f77d = i + 1;
        f78e = (i * 2) + 1;
    }

    /* renamed from: a */
    public static ExecutorService m21545a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f77d, f78e, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        m21544a(threadPoolExecutor, true);
        return threadPoolExecutor;
    }

    /* renamed from: b */
    public static Executor m21543b() {
        return f75b.f79a;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m21544a(ThreadPoolExecutor threadPoolExecutor, boolean z) {
        if (Build.VERSION.SDK_INT >= 9) {
            threadPoolExecutor.allowCoreThreadTimeOut(z);
        }
    }
}
