package io.reactivex.internal.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class FutureSingleObserver<T> extends CountDownLatch implements SingleObserver<T>, Future<T>, Disposable {

    /* renamed from: a */
    public T f35652a;

    /* renamed from: b */
    public Throwable f35653b;

    /* renamed from: c */
    public final AtomicReference<Disposable> f35654c = new AtomicReference<>();

    public FutureSingleObserver() {
        super(1);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4477a(Disposable disposable) {
        DisposableHelper.m5613c(this.f35654c, disposable);
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: c */
    public void mo4472c(T t) {
        Disposable disposable = this.f35654c.get();
        if (disposable != DisposableHelper.DISPOSED) {
            this.f35652a = t;
            this.f35654c.compareAndSet(disposable, this);
            countDown();
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Disposable disposable;
        DisposableHelper disposableHelper;
        do {
            disposable = this.f35654c.get();
            if (disposable == this || disposable == (disposableHelper = DisposableHelper.DISPOSED)) {
                return false;
            }
        } while (!this.f35654c.compareAndSet(disposable, disposableHelper));
        if (disposable != null) {
            disposable.mo124a();
        }
        countDown();
        return true;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return isDone();
    }

    @Override // java.util.concurrent.Future
    public T get() throws InterruptedException, ExecutionException {
        if (getCount() != 0) {
            BlockingHelper.m4688a();
            await();
        }
        if (!isCancelled()) {
            Throwable th = this.f35653b;
            if (th == null) {
                return this.f35652a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return DisposableHelper.m5619a(this.f35654c.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4475a(Throwable th) {
        Disposable disposable;
        do {
            disposable = this.f35654c.get();
            if (disposable == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35653b = th;
        } while (!this.f35654c.compareAndSet(disposable, this));
        countDown();
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        if (getCount() != 0) {
            BlockingHelper.m4688a();
            if (!await(j, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.m4677a(j, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th = this.f35653b;
            if (th == null) {
                return this.f35652a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
