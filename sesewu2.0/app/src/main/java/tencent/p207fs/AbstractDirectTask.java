package tencent.p207fs;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p640tr.Disposable;
import tencent.p764xr.C6840a;

/* renamed from: tencent.fs.a */
/* loaded from: classes.dex */
public abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable {

    /* renamed from: a */
    public static final FutureTask<Void> f9400a;

    /* renamed from: b */
    public static final FutureTask<Void> f9401b;
    private static final long serialVersionUID = 1811839108042568751L;
    public final Runnable runnable;
    public Thread runner;

    static {
        Runnable runnable = C6840a.f25594a;
        f9400a = new FutureTask<>(runnable, null);
        f9401b = new FutureTask<>(runnable, null);
    }

    public AbstractDirectTask(Runnable runnable) {
        this.runnable = runnable;
    }

    /* renamed from: a */
    public final void m8535a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 != f9400a) {
                if (future2 == f9401b) {
                    future.cancel(this.runner != Thread.currentThread());
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public final void mo21f() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future != f9400a && future != (futureTask = f9401b) && compareAndSet(future, futureTask) && future != null) {
            future.cancel(this.runner != Thread.currentThread());
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public final boolean mo20i() {
        Future<?> future = get();
        return future == f9400a || future == f9401b;
    }
}
