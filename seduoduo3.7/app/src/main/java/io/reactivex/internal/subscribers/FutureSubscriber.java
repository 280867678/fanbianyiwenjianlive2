package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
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
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FutureSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T>, Future<T>, Subscription {

    /* renamed from: a */
    public T f39753a;

    /* renamed from: b */
    public Throwable f39754b;

    /* renamed from: c */
    public final AtomicReference<Subscription> f39755c = new AtomicReference<>();

    public FutureSubscriber() {
        super(1);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        SubscriptionHelper.m4705a(this.f39755c, subscription, Long.MAX_VALUE);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        Subscription subscription;
        if (this.f39753a == null) {
            mo290a((Throwable) new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            subscription = this.f39755c.get();
            if (subscription == this || subscription == SubscriptionHelper.CANCELLED) {
                return;
            }
        } while (!this.f39755c.compareAndSet(subscription, this));
        countDown();
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Subscription subscription;
        SubscriptionHelper subscriptionHelper;
        do {
            subscription = this.f39755c.get();
            if (subscription == this || subscription == (subscriptionHelper = SubscriptionHelper.CANCELLED)) {
                return false;
            }
        } while (!this.f39755c.compareAndSet(subscription, subscriptionHelper));
        if (subscription != null) {
            subscription.cancel();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public T get() throws InterruptedException, ExecutionException {
        if (getCount() != 0) {
            BlockingHelper.m4688a();
            await();
        }
        if (!isCancelled()) {
            Throwable th = this.f39754b;
            if (th == null) {
                return this.f39753a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f39755c.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (this.f39753a != null) {
            this.f39755c.get().cancel();
            mo290a((Throwable) new IndexOutOfBoundsException("More than one element received"));
            return;
        }
        this.f39753a = t;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        Subscription subscription;
        do {
            subscription = this.f39755c.get();
            if (subscription == this || subscription == SubscriptionHelper.CANCELLED) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39754b = th;
        } while (!this.f39755c.compareAndSet(subscription, this));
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
            Throwable th = this.f39754b;
            if (th == null) {
                return this.f39753a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
