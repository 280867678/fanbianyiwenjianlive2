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
public class C0910b extends AbstractC0912c {

    /* renamed from: a */
    private final Object f4848a = new Object();

    /* renamed from: b */
    private final ExecutorService f4849b = Executors.newFixedThreadPool(4, new ThreadFactoryC0911a());

    /* renamed from: c */
    private volatile Handler f4850c;

    /* renamed from: b.b.a.a.b$a */
    /* loaded from: classes.dex */
    class ThreadFactoryC0911a implements ThreadFactory {

        /* renamed from: a */
        private final AtomicInteger f4851a = new AtomicInteger(0);

        ThreadFactoryC0911a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f4851a.getAndIncrement())));
            return thread;
        }
    }

    /* renamed from: d */
    private static Handler m22610d(Looper looper) {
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

    @Override // p006b.p015b.p016a.p017a.AbstractC0912c
    /* renamed from: a */
    public void mo22609a(Runnable runnable) {
        this.f4849b.execute(runnable);
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0912c
    /* renamed from: b */
    public boolean mo22608b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p006b.p015b.p016a.p017a.AbstractC0912c
    /* renamed from: c */
    public void mo22607c(Runnable runnable) {
        if (this.f4850c == null) {
            synchronized (this.f4848a) {
                if (this.f4850c == null) {
                    this.f4850c = m22610d(Looper.getMainLooper());
                }
            }
        }
        this.f4850c.post(runnable);
    }
}
