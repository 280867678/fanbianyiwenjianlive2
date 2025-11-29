package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class BoundedSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription, Disposable, LambdaConsumerIntrospection {

    /* renamed from: a */
    public final Consumer<? super T> f39741a;

    /* renamed from: b */
    public final Consumer<? super Throwable> f39742b;

    /* renamed from: c */
    public final Action f39743c;

    /* renamed from: d */
    public final Consumer<? super Subscription> f39744d;

    /* renamed from: e */
    public int f39745e;

    /* renamed from: f */
    public final int f39746f;

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4706a((AtomicReference<Subscription>) this, subscription)) {
            try {
                this.f39744d.accept(this);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                subscription.cancel();
                mo290a(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        Subscription subscription = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (subscription != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.f39743c.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        SubscriptionHelper.m4709a(this);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (!mo123d()) {
            try {
                this.f39741a.accept(t);
                int i = this.f39745e + 1;
                if (i == this.f39746f) {
                    this.f39745e = 0;
                    get().mo287c(this.f39746f);
                } else {
                    this.f39745e = i;
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                get().cancel();
                mo290a(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        get().mo287c(j);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        Subscription subscription = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (subscription != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.f39742b.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                RxJavaPlugins.m4582b(new CompositeException(th, th2));
            }
        } else {
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        cancel();
    }
}
