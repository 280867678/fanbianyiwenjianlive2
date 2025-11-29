package p007c;

import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: c.b */
/* loaded from: classes.dex */
public final class BoltsExecutors {

    /* renamed from: d */
    public static final BoltsExecutors f80d = new BoltsExecutors();

    /* renamed from: a */
    public final ExecutorService f81a;

    /* renamed from: b */
    public final ScheduledExecutorService f82b;

    /* renamed from: c */
    public final Executor f83c;

    /* compiled from: BoltsExecutors.java */
    /* renamed from: c.b$b */
    /* loaded from: classes.dex */
    public static class ExecutorC0540b implements Executor {

        /* renamed from: a */
        public ThreadLocal<Integer> f84a;

        public ExecutorC0540b() {
            this.f84a = new ThreadLocal<>();
        }

        /* renamed from: a */
        public final int m21538a() {
            Integer num = this.f84a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f84a.remove();
            } else {
                this.f84a.set(Integer.valueOf(intValue));
            }
            return intValue;
        }

        /* renamed from: b */
        public final int m21537b() {
            Integer num = this.f84a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() + 1;
            this.f84a.set(Integer.valueOf(intValue));
            return intValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (m21537b() <= 15) {
                    runnable.run();
                } else {
                    BoltsExecutors.m21542a().execute(runnable);
                }
            } finally {
                m21538a();
            }
        }
    }

    public BoltsExecutors() {
        this.f81a = !m21540c() ? Executors.newCachedThreadPool() : AndroidExecutors.m21545a();
        this.f82b = Executors.newSingleThreadScheduledExecutor();
        this.f83c = new ExecutorC0540b();
    }

    /* renamed from: a */
    public static ExecutorService m21542a() {
        return f80d.f81a;
    }

    /* renamed from: b */
    public static Executor m21541b() {
        return f80d.f83c;
    }

    /* renamed from: c */
    public static boolean m21540c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains(ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
    }

    /* renamed from: d */
    public static ScheduledExecutorService m21539d() {
        return f80d.f82b;
    }
}
