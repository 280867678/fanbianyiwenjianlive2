package p392d.p393a.p400r.p410g;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p401a.AbstractC6948a;
import p392d.p393a.p400r.p401a.EnumC6950c;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.g.e */
/* loaded from: classes2.dex */
public class C7033e extends AbstractC6915k.AbstractC6917b implements AbstractC6928b {

    /* renamed from: a */
    private final ScheduledExecutorService f28968a;

    /* renamed from: b */
    volatile boolean f28969b;

    public C7033e(ThreadFactory threadFactory) {
        this.f28968a = C7038i.m2325a(threadFactory);
    }

    @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
    /* renamed from: b */
    public AbstractC6928b mo2312b(Runnable runnable) {
        return mo2311c(runnable, 0L, null);
    }

    @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
    /* renamed from: c */
    public AbstractC6928b mo2311c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f28969b ? EnumC6950c.INSTANCE : m2330d(runnable, j, timeUnit, null);
    }

    /* renamed from: d */
    public RunnableC7037h m2330d(Runnable runnable, long j, TimeUnit timeUnit, AbstractC6948a abstractC6948a) {
        RunnableC7037h runnableC7037h = new RunnableC7037h(C7061a.m2272r(runnable), abstractC6948a);
        if (abstractC6948a == null || abstractC6948a.mo2411b(runnableC7037h)) {
            try {
                runnableC7037h.m2326a(j <= 0 ? this.f28968a.submit((Callable) runnableC7037h) : this.f28968a.schedule((Callable) runnableC7037h, j, timeUnit));
            } catch (RejectedExecutionException e) {
                if (abstractC6948a != null) {
                    abstractC6948a.mo2412a(runnableC7037h);
                }
                C7061a.m2274p(e);
            }
            return runnableC7037h;
        }
        return runnableC7037h;
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public void dispose() {
        if (!this.f28969b) {
            this.f28969b = true;
            this.f28968a.shutdownNow();
        }
    }

    /* renamed from: e */
    public AbstractC6928b m2329e(Runnable runnable, long j, TimeUnit timeUnit) {
        CallableC7036g callableC7036g = new CallableC7036g(C7061a.m2272r(runnable));
        try {
            callableC7036g.m2343a(j <= 0 ? this.f28968a.submit(callableC7036g) : this.f28968a.schedule(callableC7036g, j, timeUnit));
            return callableC7036g;
        } catch (RejectedExecutionException e) {
            C7061a.m2274p(e);
            return EnumC6950c.INSTANCE;
        }
    }

    /* renamed from: f */
    public void m2328f() {
        if (!this.f28969b) {
            this.f28969b = true;
            this.f28968a.shutdown();
        }
    }
}
