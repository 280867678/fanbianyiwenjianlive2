package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class FutureObserver<T> extends CountDownLatch implements Observer<T>, Future<T>, Disposable {

    /* renamed from: a */
    public T f35649a;

    /* renamed from: b */
    public Throwable f35650b;

    /* renamed from: c */
    public final AtomicReference<Disposable> f35651c = new AtomicReference<>();

    public FutureObserver() {
        super(1);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        DisposableHelper.m5613c(this.f35651c, disposable);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        Disposable disposable;
        if (this.f35649a == null) {
            mo117a((Throwable) new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            disposable = this.f35651c.get();
            if (disposable == this || disposable == DisposableHelper.DISPOSED) {
                return;
            }
        } while (!this.f35651c.compareAndSet(disposable, this));
        countDown();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Disposable disposable;
        DisposableHelper disposableHelper;
        do {
            disposable = this.f35651c.get();
            if (disposable == this || disposable == (disposableHelper = DisposableHelper.DISPOSED)) {
                return false;
            }
        } while (!this.f35651c.compareAndSet(disposable, disposableHelper));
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
            Throwable th = this.f35650b;
            if (th == null) {
                return this.f35649a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return DisposableHelper.m5619a(this.f35651c.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        if (this.f35649a != null) {
            this.f35651c.get().mo124a();
            mo117a((Throwable) new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.f35649a = t;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        Disposable disposable;
        if (this.f35650b == null) {
            this.f35650b = th;
            do {
                disposable = this.f35651c.get();
                if (disposable == this || disposable == DisposableHelper.DISPOSED) {
                    RxJavaPlugins.m4582b(th);
                    return;
                }
            } while (!this.f35651c.compareAndSet(disposable, this));
            countDown();
            return;
        }
        RxJavaPlugins.m4582b(th);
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
            Throwable th = this.f35650b;
            if (th == null) {
                return this.f35649a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
