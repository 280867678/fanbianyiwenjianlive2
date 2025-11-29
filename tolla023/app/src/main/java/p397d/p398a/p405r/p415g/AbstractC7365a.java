package p397d.p398a.p405r.p415g;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p407b.C7296a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.a.r.g.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7365a extends AtomicReference<Future<?>> implements AbstractC7270b {

    /* renamed from: a */
    protected static final FutureTask<Void> f29687a;

    /* renamed from: b */
    protected static final FutureTask<Void> f29688b;

    /* renamed from: c */
    protected final Runnable f29689c;

    /* renamed from: d */
    protected Thread f29690d;

    static {
        Runnable runnable = C7296a.f29543b;
        f29687a = new FutureTask<>(runnable, null);
        f29688b = new FutureTask<>(runnable, null);
    }

    public AbstractC7365a(Runnable runnable) {
        this.f29689c = runnable;
    }

    /* renamed from: a */
    public final void m2472a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f29687a) {
                return;
            }
            if (future2 == f29688b) {
                future.cancel(this.f29690d != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // p397d.p398a.p402o.AbstractC7270b
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f29687a || future == (futureTask = f29688b) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f29690d != Thread.currentThread());
    }
}
