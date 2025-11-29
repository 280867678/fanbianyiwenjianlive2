package p393d.p394a.p401r.p411g;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p403b.C6927a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.a.r.g.a */
/* loaded from: classes2.dex */
public abstract class AbstractC6996a extends AtomicReference<Future<?>> implements AbstractC6901b {

    /* renamed from: a */
    protected static final FutureTask<Void> f26080a;

    /* renamed from: b */
    protected static final FutureTask<Void> f26081b;

    /* renamed from: c */
    protected final Runnable f26082c;

    /* renamed from: d */
    protected Thread f26083d;

    static {
        Runnable runnable = C6927a.f25936b;
        f26080a = new FutureTask<>(runnable, null);
        f26081b = new FutureTask<>(runnable, null);
    }

    public AbstractC6996a(Runnable runnable) {
        this.f26082c = runnable;
    }

    /* renamed from: a */
    public final void mo24707a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f26080a) {
                return;
            }
            if (future2 == f26081b) {
                future.cancel(this.f26083d != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // p393d.p394a.p398o.AbstractC6901b
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f26080a || future == (futureTask = f26081b) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f26083d != Thread.currentThread());
    }
}
