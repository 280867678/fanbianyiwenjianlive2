package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class InstantPeriodicTask implements Callable<Void>, Disposable {

    /* renamed from: a */
    public static final FutureTask<Void> f39646a = new FutureTask<>(Functions.f35573b, null);

    /* renamed from: b */
    public final Runnable f39647b;

    /* renamed from: e */
    public final ExecutorService f39650e;

    /* renamed from: f */
    public Thread f39651f;

    /* renamed from: d */
    public final AtomicReference<Future<?>> f39649d = new AtomicReference<>();

    /* renamed from: c */
    public final AtomicReference<Future<?>> f39648c = new AtomicReference<>();

    public InstantPeriodicTask(Runnable runnable, ExecutorService executorService) {
        this.f39647b = runnable;
        this.f39650e = executorService;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        Future<?> andSet = this.f39649d.getAndSet(f39646a);
        boolean z = true;
        if (!(andSet == null || andSet == f39646a)) {
            andSet.cancel(this.f39651f != Thread.currentThread());
        }
        Future<?> andSet2 = this.f39648c.getAndSet(f39646a);
        if (andSet2 != null && andSet2 != f39646a) {
            if (this.f39651f == Thread.currentThread()) {
                z = false;
            }
            andSet2.cancel(z);
        }
    }

    /* renamed from: b */
    public void m4777b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f39648c.get();
            if (future2 == f39646a) {
                future.cancel(this.f39651f != Thread.currentThread());
                return;
            }
        } while (!this.f39648c.compareAndSet(future2, future));
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f39649d.get() == f39646a;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f39651f = Thread.currentThread();
        try {
            this.f39647b.run();
            m4777b(this.f39650e.submit(this));
            this.f39651f = null;
        } catch (Throwable th) {
            this.f39651f = null;
            RxJavaPlugins.m4582b(th);
        }
        return null;
    }

    /* renamed from: a */
    public void m4778a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f39649d.get();
            if (future2 == f39646a) {
                future.cancel(this.f39651f != Thread.currentThread());
                return;
            }
        } while (!this.f39649d.compareAndSet(future2, future));
    }
}
