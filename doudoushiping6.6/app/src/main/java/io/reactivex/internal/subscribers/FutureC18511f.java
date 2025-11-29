package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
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
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.subscribers.f */
/* loaded from: classes3.dex */
public final class FutureC18511f<T> extends CountDownLatch implements AbstractC18541o<T>, Future<T>, AbstractC20361d {

    /* renamed from: a */
    T f58924a;

    /* renamed from: b */
    Throwable f58925b;

    /* renamed from: c */
    final AtomicReference<AbstractC20361d> f58926c = new AtomicReference<>();

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
    }

    public FutureC18511f() {
        super(1);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        AbstractC20361d dVar;
        do {
            dVar = this.f58926c.get();
            if (dVar == this || dVar == SubscriptionHelper.CANCELLED) {
                return false;
            }
        } while (!this.f58926c.compareAndSet(dVar, SubscriptionHelper.CANCELLED));
        if (dVar != null) {
            dVar.cancel();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return SubscriptionHelper.isCancelled(this.f58926c.get());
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
            Throwable th = this.f58925b;
            if (th == null) {
                return this.f58924a;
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
            Throwable th = this.f58925b;
            if (th == null) {
                return this.f58924a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        SubscriptionHelper.setOnce(this.f58926c, dVar, Long.MAX_VALUE);
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (this.f58924a != null) {
            this.f58926c.get().cancel();
            onError(new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.f58924a = t;
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        AbstractC20361d dVar;
        do {
            dVar = this.f58926c.get();
            if (dVar == this || dVar == SubscriptionHelper.CANCELLED) {
                C17793a.m17090a(th);
                return;
            }
            this.f58925b = th;
        } while (!this.f58926c.compareAndSet(dVar, this));
        countDown();
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        AbstractC20361d dVar;
        if (this.f58924a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            dVar = this.f58926c.get();
            if (dVar == this || dVar == SubscriptionHelper.CANCELLED) {
                return;
            }
        } while (!this.f58926c.compareAndSet(dVar, this));
        countDown();
    }
}
