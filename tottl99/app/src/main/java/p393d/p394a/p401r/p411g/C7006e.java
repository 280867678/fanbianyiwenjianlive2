package p393d.p394a.p401r.p411g;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p402a.AbstractC6921a;
import p393d.p394a.p401r.p402a.EnumC6923c;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.g.e */
/* loaded from: classes2.dex */
public class C7006e extends AbstractC6888k.AbstractC6890b implements AbstractC6901b {

    /* renamed from: a */
    private final ScheduledExecutorService f26119a;

    /* renamed from: b */
    volatile boolean f26120b;

    public C7006e(ThreadFactory threadFactory) {
        this.f26119a = C7011i.m30124a(threadFactory);
    }

    @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
    /* renamed from: b */
    public AbstractC6901b mo24620b(Runnable runnable) {
        return mo24621c(runnable, 0L, null);
    }

    @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
    /* renamed from: c */
    public AbstractC6901b mo24621c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f26120b ? EnumC6923c.INSTANCE : mo24720d(runnable, j, timeUnit, null);
    }

    /* renamed from: d */
    public RunnableC7010h mo24720d(Runnable runnable, long j, TimeUnit timeUnit, AbstractC6921a abstractC6921a) {
        RunnableC7010h runnableC7010h = new RunnableC7010h(C7034a.m30181r(runnable), abstractC6921a);
        if (abstractC6921a == null || abstractC6921a.mo24628b(runnableC7010h)) {
            try {
                runnableC7010h.mo24727a(j <= 0 ? this.f26119a.submit((Callable) runnableC7010h) : this.f26119a.schedule((Callable) runnableC7010h, j, timeUnit));
            } catch (RejectedExecutionException e) {
                if (abstractC6921a != null) {
                    abstractC6921a.mo24627a(runnableC7010h);
                }
                C7034a.m30179p(e);
            }
            return runnableC7010h;
        }
        return runnableC7010h;
    }

    @Override // p393d.p394a.p398o.AbstractC6901b
    public void dispose() {
        if (!this.f26120b) {
            this.f26120b = true;
            this.f26119a.shutdownNow();
        }
    }

    /* renamed from: e */
    public AbstractC6901b mo24721e(Runnable runnable, long j, TimeUnit timeUnit) {
        CallableC7009g callableC7009g = new CallableC7009g(C7034a.m30181r(runnable));
        try {
            callableC7009g.mo24707a(j <= 0 ? this.f26119a.submit(callableC7009g) : this.f26119a.schedule(callableC7009g, j, timeUnit));
            return callableC7009g;
        } catch (RejectedExecutionException e) {
            C7034a.m30179p(e);
            return EnumC6923c.INSTANCE;
        }
    }

    /* renamed from: f */
    public void mo24722f() {
        if (!this.f26120b) {
            this.f26120b = true;
            this.f26119a.shutdown();
        }
    }
}
