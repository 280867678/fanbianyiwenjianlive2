package androidx.p004a.p005a.p006a;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.a.a.a.b */
/* loaded from: classes.dex */
public class DefaultTaskExecutor extends TaskExecutor {

    /* renamed from: a */
    private final Object f14a = new Object();

    /* renamed from: b */
    private final ExecutorService f15b = Executors.newFixedThreadPool(4, new ThreadFactory() { // from class: androidx.a.a.a.b.1

        /* renamed from: b */
        private static final String f17b = "arch_disk_io_%d";

        /* renamed from: c */
        private final AtomicInteger f19c = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(f17b, Integer.valueOf(this.f19c.getAndIncrement())));
            return thread;
        }
    });
    @Nullable

    /* renamed from: c */
    private volatile Handler f16c;

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: a */
    public void mo43872a(Runnable runnable) {
        this.f15b.execute(runnable);
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: b */
    public void mo43871b(Runnable runnable) {
        if (this.f16c == null) {
            synchronized (this.f14a) {
                if (this.f16c == null) {
                    this.f16c = m43873a(Looper.getMainLooper());
                }
            }
        }
        this.f16c.post(runnable);
    }

    @Override // androidx.p004a.p005a.p006a.TaskExecutor
    /* renamed from: d */
    public boolean mo43869d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: a */
    private static Handler m43873a(@NonNull Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Handler.createAsync(looper);
        }
        if (Build.VERSION.SDK_INT >= 16) {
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
