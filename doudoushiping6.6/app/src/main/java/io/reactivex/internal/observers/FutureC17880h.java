package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C18522c;
import io.reactivex.p470e.C17793a;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.observers.h */
/* loaded from: classes2.dex */
public final class FutureC17880h<T> extends CountDownLatch implements AbstractC17742ag<T>, AbstractC17789b, Future<T> {

    /* renamed from: a */
    T f56526a;

    /* renamed from: b */
    Throwable f56527b;

    /* renamed from: c */
    final AtomicReference<AbstractC17789b> f56528c = new AtomicReference<>();

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
    }

    public FutureC17880h() {
        super(1);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        AbstractC17789b bVar;
        do {
            bVar = this.f56528c.get();
            if (bVar == this || bVar == DisposableHelper.DISPOSED) {
                return false;
            }
        } while (!this.f56528c.compareAndSet(bVar, DisposableHelper.DISPOSED));
        if (bVar != null) {
            bVar.dispose();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return DisposableHelper.isDisposed(this.f56528c.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public T get() throws InterruptedException, ExecutionException {
        if (getCount() != 0) {
            C18522c.m16572a();
            await();
        }
        if (!isCancelled()) {
            Throwable th = this.f56527b;
            if (th == null) {
                return this.f56526a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        if (getCount() != 0) {
            C18522c.m16572a();
            if (!await(j, timeUnit)) {
                throw new TimeoutException();
            }
        }
        if (!isCancelled()) {
            Throwable th = this.f56527b;
            if (th == null) {
                return this.f56526a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        DisposableHelper.setOnce(this.f56528c, bVar);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        if (this.f56526a != null) {
            this.f56528c.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.f56526a = t;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        AbstractC17789b bVar;
        if (this.f56527b == null) {
            this.f56527b = th;
            do {
                bVar = this.f56528c.get();
                if (bVar == this || bVar == DisposableHelper.DISPOSED) {
                    C17793a.m17090a(th);
                    return;
                }
            } while (!this.f56528c.compareAndSet(bVar, this));
            countDown();
            return;
        }
        C17793a.m17090a(th);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        AbstractC17789b bVar;
        if (this.f56526a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            bVar = this.f56528c.get();
            if (bVar == this || bVar == DisposableHelper.DISPOSED) {
                return;
            }
        } while (!this.f56528c.compareAndSet(bVar, this));
        countDown();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return isDone();
    }
}
