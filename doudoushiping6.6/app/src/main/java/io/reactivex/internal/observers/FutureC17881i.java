package io.reactivex.internal.observers;

import io.reactivex.AbstractC17751al;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C18522c;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.observers.i */
/* loaded from: classes.dex */
public final class FutureC17881i<T> extends CountDownLatch implements AbstractC17751al<T>, AbstractC17789b, Future<T> {

    /* renamed from: a */
    T f56529a;

    /* renamed from: b */
    Throwable f56530b;

    /* renamed from: c */
    final AtomicReference<AbstractC17789b> f56531c = new AtomicReference<>();

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
    }

    public FutureC17881i() {
        super(1);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        AbstractC17789b bVar;
        do {
            bVar = this.f56531c.get();
            if (bVar == this || bVar == DisposableHelper.DISPOSED) {
                return false;
            }
        } while (!this.f56531c.compareAndSet(bVar, DisposableHelper.DISPOSED));
        if (bVar != null) {
            bVar.dispose();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return DisposableHelper.isDisposed(this.f56531c.get());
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
            Throwable th = this.f56530b;
            if (th == null) {
                return this.f56529a;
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
            Throwable th = this.f56530b;
            if (th == null) {
                return this.f56529a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSubscribe(AbstractC17789b bVar) {
        DisposableHelper.setOnce(this.f56531c, bVar);
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSuccess(T t) {
        AbstractC17789b bVar = this.f56531c.get();
        if (bVar != DisposableHelper.DISPOSED) {
            this.f56529a = t;
            this.f56531c.compareAndSet(bVar, this);
            countDown();
        }
    }

    @Override // io.reactivex.AbstractC17751al
    public void onError(Throwable th) {
        AbstractC17789b bVar;
        do {
            bVar = this.f56531c.get();
            if (bVar == DisposableHelper.DISPOSED) {
                C17793a.m17090a(th);
                return;
            }
            this.f56530b = th;
        } while (!this.f56531c.compareAndSet(bVar, this));
        countDown();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return isDone();
    }
}
