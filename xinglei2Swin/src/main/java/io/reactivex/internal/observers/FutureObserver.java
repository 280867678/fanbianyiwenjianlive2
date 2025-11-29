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

public final class FutureObserver<T> extends CountDownLatch implements Observer<T>, Future<T>, Disposable {
    Throwable error;
    final AtomicReference<Disposable> upstream = new AtomicReference();
    T value;

    public void dispose() {
    }

    public FutureObserver() {
        super(1);
    }

    public boolean cancel(boolean z) {
        DisposableHelper disposableHelper;
        DisposableHelper disposableHelper2;
        do {
            disposableHelper = (Disposable) this.upstream.get();
            if (disposableHelper != this) {
                disposableHelper2 = DisposableHelper.DISPOSED;
                if (disposableHelper == disposableHelper2) {
                }
            }
            return false;
        } while (!this.upstream.compareAndSet(disposableHelper, disposableHelper2));
        if (disposableHelper != null) {
            disposableHelper.dispose();
        }
        countDown();
        return true;
    }

    public boolean isCancelled() {
        return DisposableHelper.isDisposed((Disposable) this.upstream.get());
    }

    public boolean isDone() {
        return getCount() == 0;
    }

    public T get() throws InterruptedException, ExecutionException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.error;
        if (th == null) {
            return this.value;
        }
        throw new ExecutionException(th);
    }

    public T get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            if (!await(j, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.timeoutMessage(j, timeUnit));
            }
        }
        if (isCancelled() == null) {
            j = this.error;
            if (j == null) {
                return this.value;
            }
            throw new ExecutionException(j);
        }
        throw new CancellationException();
    }

    public void onSubscribe(Disposable disposable) {
        DisposableHelper.setOnce(this.upstream, disposable);
    }

    public void onNext(T t) {
        if (this.value != null) {
            ((Disposable) this.upstream.get()).dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.value = t;
    }

    public void onError(Throwable th) {
        if (this.error == null) {
            this.error = th;
            DisposableHelper disposableHelper;
            do {
                disposableHelper = (Disposable) this.upstream.get();
                if (disposableHelper != this) {
                    if (disposableHelper == DisposableHelper.DISPOSED) {
                    }
                }
                RxJavaPlugins.onError(th);
                return;
            } while (!this.upstream.compareAndSet(disposableHelper, this));
            countDown();
            return;
        }
        RxJavaPlugins.onError(th);
    }

    public void onComplete() {
        if (this.value == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        DisposableHelper disposableHelper;
        do {
            disposableHelper = (Disposable) this.upstream.get();
            if (disposableHelper == this) {
                break;
            } else if (disposableHelper == DisposableHelper.DISPOSED) {
                break;
            }
        } while (!this.upstream.compareAndSet(disposableHelper, this));
        countDown();
    }

    public boolean isDisposed() {
        return isDone();
    }
}
