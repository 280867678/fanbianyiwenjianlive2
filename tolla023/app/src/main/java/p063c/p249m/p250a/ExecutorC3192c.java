package p063c.p249m.p250a;

import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Exchanger;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: c.m.a.c */
/* loaded from: classes.dex */
public class ExecutorC3192c implements Executor {

    /* renamed from: a */
    private static final String f13240a = ExecutorC3192c.class.getSimpleName();

    /* renamed from: b */
    private static final Object f13241b = new Object();

    /* renamed from: c */
    private static final ThreadLocal<Exchanger<Object>> f13242c = new C3193a();

    /* renamed from: d */
    private final Handler f13243d;

    /* renamed from: e */
    private final Looper f13244e;

    /* renamed from: f */
    private long f13245f;

    /* renamed from: g */
    private final C3196e<Object> f13246g;

    /* renamed from: c.m.a.c$a */
    /* loaded from: classes.dex */
    static class C3193a extends ThreadLocal<Exchanger<Object>> {
        C3193a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Exchanger<Object> initialValue() {
            return new C3191b();
        }
    }

    /* renamed from: c.m.a.c$b */
    /* loaded from: classes.dex */
    public class RunnableC3194b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Callable f13247a;

        /* renamed from: b */
        final /* synthetic */ C3191b f13248b;

        RunnableC3194b(Callable callable, C3191b c3191b) {
            ExecutorC3192c.this = r1;
            this.f13247a = callable;
            this.f13248b = c3191b;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f13247a.call();
            } catch (Exception e) {
                e.printStackTrace();
                obj = null;
            }
            try {
                if (ExecutorC3192c.this.f13245f < 0) {
                    this.f13248b.m15908a(obj);
                } else {
                    this.f13248b.m15907b(obj, ExecutorC3192c.this.f13245f, TimeUnit.MILLISECONDS);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public ExecutorC3192c() {
        this((Looper) m15896k(Looper.myLooper()));
    }

    public ExecutorC3192c(Looper looper) {
        this.f13245f = 5000L;
        this.f13246g = new C3196e<>();
        m15896k(looper);
        this.f13244e = looper;
        this.f13243d = new Handler(looper);
    }

    /* renamed from: k */
    private static <T> T m15896k(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    /* renamed from: b */
    public <T> T m15905b(Callable<T> callable) {
        try {
            return (T) m15904c(callable, -1L);
        } catch (TimeoutException e) {
            e.printStackTrace();
            throw new UnknownError("UnknownError exchange error ");
        }
    }

    /* renamed from: c */
    public <T> T m15904c(Callable<T> callable, long j) {
        Exchanger<T> m15903d = m15903d(callable);
        try {
            return j < 0 ? m15903d.exchange((T) f13241b) : m15903d.exchange((T) f13241b, j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public <T> Exchanger<T> m15903d(Callable<T> callable) {
        try {
            if (Looper.myLooper() != m15902e()) {
                C3191b c3191b = (C3191b) f13242c.get();
                this.f13243d.post(new RunnableC3194b(callable, c3191b));
                return c3191b;
            }
            T t = null;
            try {
                t = callable.call();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f13246g.m15893a(t);
            return this.f13246g;
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new UnknownError("UnknownError exchange error ");
        }
    }

    /* renamed from: e */
    public Looper m15902e() {
        return this.f13244e;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m15900g(runnable);
    }

    /* renamed from: f */
    public void m15901f(Runnable runnable) {
        if (Looper.myLooper() == m15902e()) {
            runnable.run();
        } else {
            m15900g(runnable);
        }
    }

    /* renamed from: g */
    public void m15900g(Runnable runnable) {
        m15899h(runnable, 0L);
    }

    /* renamed from: h */
    public void m15899h(Runnable runnable, long j) {
        if (j <= 0) {
            this.f13243d.post(runnable);
        } else {
            this.f13243d.postDelayed(runnable, j);
        }
    }

    /* renamed from: i */
    public void m15898i(Runnable runnable) {
        m15897j(runnable, -1L);
    }

    /* renamed from: j */
    public void m15897j(Runnable runnable, long j) {
        if (Looper.myLooper() == m15902e()) {
            runnable.run();
        } else {
            new RunnableC3190a(runnable).m15909a(this.f13243d, j);
        }
    }
}
