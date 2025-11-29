package b.a.a.b;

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

/* compiled from: DefaultTaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2428a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f2429b = Executors.newFixedThreadPool(4, new a());
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private volatile Handler f2430c;

    /* compiled from: DefaultTaskExecutor.java */
    /* loaded from: classes.dex */
    class a implements ThreadFactory {
        private static final String q0 = "arch_disk_io_%d";
        private final AtomicInteger o0 = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(q0, Integer.valueOf(this.o0.getAndIncrement())));
            return thread;
        }
    }

    @Override // b.a.a.b.c
    public void a(Runnable runnable) {
        this.f2429b.execute(runnable);
    }

    @Override // b.a.a.b.c
    public void c(Runnable runnable) {
        if (this.f2430c == null) {
            synchronized (this.f2428a) {
                if (this.f2430c == null) {
                    this.f2430c = a(Looper.getMainLooper());
                }
            }
        }
        this.f2430c.post(runnable);
    }

    @Override // b.a.a.b.c
    public boolean a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private static Handler a(@NonNull Looper looper) {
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
