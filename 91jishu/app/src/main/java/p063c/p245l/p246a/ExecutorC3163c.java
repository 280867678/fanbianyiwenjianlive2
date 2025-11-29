package p063c.p245l.p246a;

import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Exchanger;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: c.l.a.c */
/* loaded from: classes.dex */
public class ExecutorC3163c implements Executor {

    /* renamed from: a */
    private static final String f13185a = ExecutorC3163c.class.getSimpleName();

    /* renamed from: b */
    private static final Object f13186b = new Object();

    /* renamed from: c */
    private static final ThreadLocal<Exchanger<Object>> f13187c = new C3164a();

    /* renamed from: d */
    private final Handler f13188d;

    /* renamed from: e */
    private final Looper f13189e;

    /* renamed from: f */
    private long f13190f;

    /* renamed from: g */
    private final C3167e<Object> f13191g;

    /* renamed from: c.l.a.c$a */
    /* loaded from: classes.dex */
    static class C3164a extends ThreadLocal<Exchanger<Object>> {
        C3164a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Exchanger<Object> initialValue() {
            return new C3162b();
        }
    }

    /* renamed from: c.l.a.c$b */
    /* loaded from: classes.dex */
    public class RunnableC3165b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Callable f13192a;

        /* renamed from: b */
        final /* synthetic */ C3162b f13193b;

        RunnableC3165b(Callable callable, C3162b c3162b) {
            ExecutorC3163c.this = r1;
            this.f13192a = callable;
            this.f13193b = c3162b;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f13192a.call();
            } catch (Exception e) {
                e.printStackTrace();
                obj = null;
            }
            try {
                if (ExecutorC3163c.this.f13190f < 0) {
                    this.f13193b.m14921a(obj);
                } else {
                    this.f13193b.m14920b(obj, ExecutorC3163c.this.f13190f, TimeUnit.MILLISECONDS);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public ExecutorC3163c() {
        this((Looper) m14909k(Looper.myLooper()));
    }

    public ExecutorC3163c(Looper looper) {
        this.f13190f = 5000L;
        this.f13191g = new C3167e<>();
        m14909k(looper);
        this.f13189e = looper;
        this.f13188d = new Handler(looper);
    }

    /* renamed from: k */
    private static <T> T m14909k(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    /* renamed from: b */
    public <T> T m14918b(Callable<T> callable) {
        try {
            return (T) m14917c(callable, -1L);
        } catch (TimeoutException e) {
            e.printStackTrace();
            throw new UnknownError("UnknownError exchange error ");
        }
    }

    /* renamed from: c */
    public <T> T m14917c(Callable<T> callable, long j) {
        Exchanger<T> m14916d = m14916d(callable);
        try {
            return j < 0 ? m14916d.exchange((T) f13186b) : m14916d.exchange((T) f13186b, j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public <T> Exchanger<T> m14916d(Callable<T> callable) {
        try {
            if (Looper.myLooper() != m14915e()) {
                C3162b c3162b = (C3162b) f13187c.get();
                this.f13188d.post(new RunnableC3165b(callable, c3162b));
                return c3162b;
            }
            T t = null;
            try {
                t = callable.call();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f13191g.m14906a(t);
            return this.f13191g;
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new UnknownError("UnknownError exchange error ");
        }
    }

    /* renamed from: e */
    public Looper m14915e() {
        return this.f13189e;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m14913g(runnable);
    }

    /* renamed from: f */
    public void m14914f(Runnable runnable) {
        if (Looper.myLooper() == m14915e()) {
            runnable.run();
        } else {
            m14913g(runnable);
        }
    }

    /* renamed from: g */
    public void m14913g(Runnable runnable) {
        m14912h(runnable, 0L);
    }

    /* renamed from: h */
    public void m14912h(Runnable runnable, long j) {
        if (j <= 0) {
            this.f13188d.post(runnable);
        } else {
            this.f13188d.postDelayed(runnable, j);
        }
    }

    /* renamed from: i */
    public void m14911i(Runnable runnable) {
        m14910j(runnable, -1L);
    }

    /* renamed from: j */
    public void m14910j(Runnable runnable, long j) {
        if (Looper.myLooper() == m14915e()) {
            runnable.run();
        } else {
            new RunnableC3161a(runnable).m14922a(this.f13188d, j);
        }
    }
}
