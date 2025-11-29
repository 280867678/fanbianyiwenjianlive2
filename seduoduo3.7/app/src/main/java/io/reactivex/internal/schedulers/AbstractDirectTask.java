package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class AbstractDirectTask extends AtomicReference<Future<?>> implements Disposable, SchedulerRunnableIntrospection {

    /* renamed from: a */
    public static final FutureTask<Void> f39606a = new FutureTask<>(Functions.f35573b, null);

    /* renamed from: b */
    public static final FutureTask<Void> f39607b = new FutureTask<>(Functions.f35573b, null);

    /* renamed from: c */
    public final Runnable f39608c;

    /* renamed from: d */
    public Thread f39609d;

    public AbstractDirectTask(Runnable runnable) {
        this.f39608c = runnable;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future != f39606a && future != (futureTask = f39607b) && compareAndSet(future, futureTask) && future != null) {
            future.cancel(this.f39609d != Thread.currentThread());
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        Future<?> future = get();
        return future == f39606a || future == f39607b;
    }

    /* renamed from: a */
    public final void m4785a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 != f39606a) {
                if (future2 == f39607b) {
                    future.cancel(this.f39609d != Thread.currentThread());
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(future2, future));
    }
}
