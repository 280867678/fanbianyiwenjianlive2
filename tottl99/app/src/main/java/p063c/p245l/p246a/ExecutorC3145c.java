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
public class ExecutorC3145c implements Executor {

    /* renamed from: a */
    private static final String f13179a = ExecutorC3145c.class.getSimpleName();

    /* renamed from: b */
    private static final Object f13180b = new Object();

    /* renamed from: c */
    private static final ThreadLocal<Exchanger<Object>> f13181c = new C3146a();

    /* renamed from: d */
    private final Handler f13182d;

    /* renamed from: e */
    private final Looper f13183e;

    /* renamed from: f */
    private long f13184f;

    /* renamed from: g */
    private final C3149e<Object> f13185g;

    /* renamed from: c.l.a.c$a */
    /* loaded from: classes.dex */
    static class C3146a extends ThreadLocal<Exchanger<Object>> {
        C3146a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Exchanger<Object> initialValue() {
            return new C3144b();
        }
    }

    /* renamed from: c.l.a.c$b */
    /* loaded from: classes.dex */
    public class RunnableC3147b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Callable f13186a;

        /* renamed from: b */
        final /* synthetic */ C3144b f13187b;

        RunnableC3147b(Callable callable, C3144b c3144b) {
            ExecutorC3145c.this = r1;
            this.f13186a = callable;
            this.f13187b = c3144b;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f13186a.call();
            } catch (Exception e) {
                e.printStackTrace();
                obj = null;
            }
            try {
                if (ExecutorC3145c.this.f13184f < 0) {
                    this.f13187b.mo10602a(obj);
                } else {
                    this.f13187b.mo10603b(obj, ExecutorC3145c.this.f13184f, TimeUnit.MILLISECONDS);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public ExecutorC3145c() {
        this((Looper) m14858k(Looper.myLooper()));
    }

    public ExecutorC3145c(Looper looper) {
        this.f13184f = 5000L;
        this.f13185g = new C3149e<>();
        m14858k(looper);
        this.f13183e = looper;
        this.f13182d = new Handler(looper);
    }

    /* renamed from: k */
    private static <T> T m14858k(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    /* renamed from: b */
    public <T> T mo10606b(Callable<T> callable) {
        try {
            return (T) mo10607c(callable, -1L);
        } catch (TimeoutException e) {
            e.printStackTrace();
            throw new UnknownError("UnknownError exchange error ");
        }
    }

    /* renamed from: c */
    public <T> T mo10607c(Callable<T> callable, long j) {
        Exchanger<T> mo10608d = mo10608d(callable);
        try {
            return j < 0 ? mo10608d.exchange((T) f13180b) : mo10608d.exchange((T) f13180b, j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public <T> Exchanger<T> mo10608d(Callable<T> callable) {
        try {
            if (Looper.myLooper() != mo10609e()) {
                C3144b c3144b = (C3144b) f13181c.get();
                this.f13182d.post(new RunnableC3147b(callable, c3144b));
                return c3144b;
            }
            T t = null;
            try {
                t = callable.call();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f13185g.mo10619a(t);
            return this.f13185g;
        } catch (Exception e2) {
            e2.printStackTrace();
            throw new UnknownError("UnknownError exchange error ");
        }
    }

    /* renamed from: e */
    public Looper mo10609e() {
        return this.f13183e;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        mo10612g(runnable);
    }

    /* renamed from: f */
    public void mo10611f(Runnable runnable) {
        if (Looper.myLooper() == mo10609e()) {
            runnable.run();
        } else {
            mo10612g(runnable);
        }
    }

    /* renamed from: g */
    public void mo10612g(Runnable runnable) {
        mo10613h(runnable, 0L);
    }

    /* renamed from: h */
    public void mo10613h(Runnable runnable, long j) {
        if (j <= 0) {
            this.f13182d.post(runnable);
        } else {
            this.f13182d.postDelayed(runnable, j);
        }
    }

    /* renamed from: i */
    public void mo10614i(Runnable runnable) {
        mo10615j(runnable, -1L);
    }

    /* renamed from: j */
    public void mo10615j(Runnable runnable, long j) {
        if (Looper.myLooper() == mo10609e()) {
            runnable.run();
        } else {
            new RunnableC3143a(runnable).mo10600a(this.f13182d, j);
        }
    }
}
