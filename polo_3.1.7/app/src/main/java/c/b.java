package c;

import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: BoltsExecutors.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d  reason: collision with root package name */
    public static final b f21d = new b();

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f22a;

    /* renamed from: b  reason: collision with root package name */
    public final ScheduledExecutorService f23b;

    /* renamed from: c  reason: collision with root package name */
    public final Executor f24c;

    /* compiled from: BoltsExecutors.java */
    /* renamed from: c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class ExecutorC0005b implements Executor {

        /* renamed from: a  reason: collision with root package name */
        public ThreadLocal<Integer> f25a;

        public ExecutorC0005b() {
            this.f25a = new ThreadLocal<>();
        }

        public final int a() {
            Integer num = this.f25a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f25a.remove();
            } else {
                this.f25a.set(Integer.valueOf(intValue));
            }
            return intValue;
        }

        public final int b() {
            Integer num = this.f25a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() + 1;
            this.f25a.set(Integer.valueOf(intValue));
            return intValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    b.a().execute(runnable);
                }
            } finally {
                a();
            }
        }
    }

    public b() {
        this.f22a = !c() ? Executors.newCachedThreadPool() : c.a.a();
        this.f23b = Executors.newSingleThreadScheduledExecutor();
        this.f24c = new ExecutorC0005b();
    }

    public static ExecutorService a() {
        return f21d.f22a;
    }

    public static Executor b() {
        return f21d.f24c;
    }

    public static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains(ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
    }

    public static ScheduledExecutorService d() {
        return f21d.f23b;
    }
}
