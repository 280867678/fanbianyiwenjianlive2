package p006b.p015b.p016a.p017a;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: b.b.a.a.b */
/* loaded from: classes.dex */
public class C0918b extends AbstractC0920c {

    /* renamed from: a */
    private final Object f4833a = new Object();

    /* renamed from: b */
    private final ExecutorService f4834b = Executors.newFixedThreadPool(4, new ThreadFactoryC0919a());

    /* renamed from: c */
    private volatile Handler f4835c;

    /* renamed from: b.b.a.a.b$a */
    /* loaded from: classes.dex */
    class ThreadFactoryC0919a implements ThreadFactory {

        /* renamed from: a */
        private final AtomicInteger f4836a = new AtomicInteger(0);

        ThreadFactoryC0919a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f4836a.getAndIncrement())));
            return thread;
        }
    }

    /* renamed from: d */
    private static Handler m23655d(Looper looper) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return Handler.createAsync(looper);
        }
        if (i >= 16) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            } catch (InvocationTargetException unused2) {
                return new Handler(looper);
            }
        }
        return new Handler(looper);
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0920c
    /* renamed from: a */
    public void mo23654a(Runnable runnable) {
        this.f4834b.execute(runnable);
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0920c
    /* renamed from: b */
    public boolean mo23653b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0920c
    /* renamed from: c */
    public void mo23652c(Runnable runnable) {
        if (this.f4835c == null) {
            synchronized (this.f4833a) {
                if (this.f4835c == null) {
                    this.f4835c = m23655d(Looper.getMainLooper());
                }
            }
        }
        this.f4835c.post(runnable);
    }
}
