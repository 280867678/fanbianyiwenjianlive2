package androidx.arch.core.executor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class DefaultTaskExecutor extends TaskExecutor {

    /* renamed from: a */
    public final Object f1453a = new Object();

    /* renamed from: b */
    public final ExecutorService f1454b = Executors.newFixedThreadPool(4, new ThreadFactory() { // from class: androidx.arch.core.executor.DefaultTaskExecutor.1

        /* renamed from: a */
        public final AtomicInteger f1456a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f1456a.getAndIncrement())));
            return thread;
        }
    });
    @Nullable

    /* renamed from: c */
    public volatile Handler f1455c;

    @Override // androidx.arch.core.executor.TaskExecutor
    /* renamed from: a */
    public void mo41562a(Runnable runnable) {
        this.f1454b.execute(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* renamed from: c */
    public void mo41560c(Runnable runnable) {
        if (this.f1455c == null) {
            synchronized (this.f1453a) {
                if (this.f1455c == null) {
                    this.f1455c = m41564a(Looper.getMainLooper());
                }
            }
        }
        this.f1455c.post(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    /* renamed from: a */
    public boolean mo41563a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: a */
    public static Handler m41564a(@NonNull Looper looper) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return Handler.createAsync(looper);
        }
        if (i >= 16) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, true);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            } catch (InvocationTargetException unused2) {
                return new Handler(looper);
            }
        }
        return new Handler(looper);
    }
}
