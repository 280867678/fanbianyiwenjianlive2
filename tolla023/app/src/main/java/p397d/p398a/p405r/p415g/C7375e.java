package p397d.p398a.p405r.p415g;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p406a.AbstractC7290a;
import p397d.p398a.p405r.p406a.EnumC7292c;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.g.e */
/* loaded from: classes2.dex */
public class C7375e extends AbstractC7257k.AbstractC7259b implements AbstractC7270b {

    /* renamed from: a */
    private final ScheduledExecutorService f29726a;

    /* renamed from: b */
    volatile boolean f29727b;

    public C7375e(ThreadFactory threadFactory) {
        this.f29726a = C7380i.m2454a(threadFactory);
    }

    @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
    /* renamed from: b */
    public AbstractC7270b mo2441b(Runnable runnable) {
        return mo2440c(runnable, 0L, null);
    }

    @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
    /* renamed from: c */
    public AbstractC7270b mo2440c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f29727b ? EnumC7292c.INSTANCE : m2459d(runnable, j, timeUnit, null);
    }

    /* renamed from: d */
    public RunnableC7379h m2459d(Runnable runnable, long j, TimeUnit timeUnit, AbstractC7290a abstractC7290a) {
        RunnableC7379h runnableC7379h = new RunnableC7379h(C7403a.m2401r(runnable), abstractC7290a);
        if (abstractC7290a == null || abstractC7290a.mo2540b(runnableC7379h)) {
            try {
                runnableC7379h.m2455a(j <= 0 ? this.f29726a.submit((Callable) runnableC7379h) : this.f29726a.schedule((Callable) runnableC7379h, j, timeUnit));
            } catch (RejectedExecutionException e) {
                if (abstractC7290a != null) {
                    abstractC7290a.mo2541a(runnableC7379h);
                }
                C7403a.m2403p(e);
            }
            return runnableC7379h;
        }
        return runnableC7379h;
    }

    @Override // p397d.p398a.p402o.AbstractC7270b
    public void dispose() {
        if (!this.f29727b) {
            this.f29727b = true;
            this.f29726a.shutdownNow();
        }
    }

    /* renamed from: e */
    public AbstractC7270b m2458e(Runnable runnable, long j, TimeUnit timeUnit) {
        CallableC7378g callableC7378g = new CallableC7378g(C7403a.m2401r(runnable));
        try {
            callableC7378g.m2472a(j <= 0 ? this.f29726a.submit(callableC7378g) : this.f29726a.schedule(callableC7378g, j, timeUnit));
            return callableC7378g;
        } catch (RejectedExecutionException e) {
            C7403a.m2403p(e);
            return EnumC7292c.INSTANCE;
        }
    }

    /* renamed from: f */
    public void m2457f() {
        if (!this.f29727b) {
            this.f29727b = true;
            this.f29726a.shutdown();
        }
    }
}
