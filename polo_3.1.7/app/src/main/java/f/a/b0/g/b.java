package f.a.b0.g;

import f.a.b0.b.a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: InstantPeriodicTask.java */
/* loaded from: classes2.dex */
public final class b implements Callable<Void>, f.a.y.b {

    /* renamed from: g  reason: collision with root package name */
    public static final FutureTask<Void> f14430g = new FutureTask<>(a.f14264b, null);

    /* renamed from: b  reason: collision with root package name */
    public final Runnable f14431b;

    /* renamed from: e  reason: collision with root package name */
    public final ExecutorService f14434e;

    /* renamed from: f  reason: collision with root package name */
    public Thread f14435f;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReference<Future<?>> f14433d = new AtomicReference<>();

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference<Future<?>> f14432c = new AtomicReference<>();

    public b(Runnable runnable, ExecutorService executorService) {
        this.f14431b = runnable;
        this.f14434e = executorService;
    }

    public void a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f14433d.get();
            if (future2 == f14430g) {
                future.cancel(this.f14435f != Thread.currentThread());
                return;
            }
        } while (!this.f14433d.compareAndSet(future2, future));
    }

    public void b(Future<?> future) {
        Future<?> future2;
        do {
            future2 = this.f14432c.get();
            if (future2 == f14430g) {
                future.cancel(this.f14435f != Thread.currentThread());
                return;
            }
        } while (!this.f14432c.compareAndSet(future2, future));
    }

    @Override // f.a.y.b
    public void dispose() {
        Future<?> andSet = this.f14433d.getAndSet(f14430g);
        boolean z = true;
        if (!(andSet == null || andSet == f14430g)) {
            andSet.cancel(this.f14435f != Thread.currentThread());
        }
        Future<?> andSet2 = this.f14432c.getAndSet(f14430g);
        if (andSet2 != null && andSet2 != f14430g) {
            if (this.f14435f == Thread.currentThread()) {
                z = false;
            }
            andSet2.cancel(z);
        }
    }

    @Override // f.a.y.b
    public boolean isDisposed() {
        return this.f14433d.get() == f14430g;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f14435f = Thread.currentThread();
        try {
            this.f14431b.run();
            b(this.f14434e.submit(this));
            this.f14435f = null;
        } catch (Throwable th) {
            this.f14435f = null;
            f.a.e0.a.b(th);
        }
        return null;
    }
}
