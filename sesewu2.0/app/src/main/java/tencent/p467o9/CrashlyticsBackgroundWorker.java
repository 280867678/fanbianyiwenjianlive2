package tencent.p467o9;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import tencent.p620t7.AbstractC5415h;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.o9.m */
/* loaded from: classes.dex */
public class CrashlyticsBackgroundWorker {

    /* renamed from: a */
    public final Executor f16294a;

    /* renamed from: b */
    public AbstractC5415h<Void> f16295b = C5817h0.m2513H(null);

    /* renamed from: c */
    public final Object f16296c = new Object();

    /* renamed from: d */
    public final ThreadLocal<Boolean> f16297d = new ThreadLocal<>();

    /* compiled from: CrashlyticsBackgroundWorker.java */
    /* renamed from: tencent.o9.m$a */
    /* loaded from: classes.dex */
    public class RunnableC4071a implements Runnable {
        public RunnableC4071a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CrashlyticsBackgroundWorker.this.f16297d.set(Boolean.TRUE);
        }
    }

    public CrashlyticsBackgroundWorker(Executor executor) {
        this.f16294a = executor;
        executor.execute(new RunnableC4071a());
    }

    /* renamed from: a */
    public void m5394a() {
        if (!Boolean.TRUE.equals(this.f16297d.get())) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    /* renamed from: b */
    public <T> AbstractC5415h<T> m5393b(Callable<T> callable) {
        AbstractC5415h<T> hVar;
        synchronized (this.f16296c) {
            hVar = (AbstractC5415h<T>) this.f16295b.mo3376e(this.f16294a, new C4072n(this, callable));
            this.f16295b = hVar.mo3376e(this.f16294a, new C4073o(this));
        }
        return hVar;
    }

    /* renamed from: c */
    public <T> AbstractC5415h<T> m5392c(Callable<AbstractC5415h<T>> callable) {
        AbstractC5415h<T> hVar;
        synchronized (this.f16296c) {
            hVar = (AbstractC5415h<T>) this.f16295b.mo3375f(this.f16294a, new C4072n(this, callable));
            this.f16295b = hVar.mo3376e(this.f16294a, new C4073o(this));
        }
        return hVar;
    }
}
