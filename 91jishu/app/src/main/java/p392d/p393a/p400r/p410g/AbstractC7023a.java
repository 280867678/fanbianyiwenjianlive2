package p392d.p393a.p400r.p410g;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p402b.C6954a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.a.r.g.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7023a extends AtomicReference<Future<?>> implements AbstractC6928b {

    /* renamed from: a */
    protected static final FutureTask<Void> f28929a;

    /* renamed from: b */
    protected static final FutureTask<Void> f28930b;

    /* renamed from: c */
    protected final Runnable f28931c;

    /* renamed from: d */
    protected Thread f28932d;

    static {
        Runnable runnable = C6954a.f28785b;
        f28929a = new FutureTask<>(runnable, null);
        f28930b = new FutureTask<>(runnable, null);
    }

    public AbstractC7023a(Runnable runnable) {
        this.f28931c = runnable;
    }

    /* renamed from: a */
    public final void m2343a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f28929a) {
                return;
            }
            if (future2 == f28930b) {
                future.cancel(this.f28932d != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f28929a || future == (futureTask = f28930b) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f28932d != Thread.currentThread());
    }
}
