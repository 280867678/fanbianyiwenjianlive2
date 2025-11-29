package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableReduce<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final BiFunction<T, T, T> f36763c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new ReduceSubscriber(subscriber, this.f36763c));
    }

    /* loaded from: classes2.dex */
    static final class ReduceSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T> {

        /* renamed from: c */
        public final BiFunction<T, T, T> f36764c;

        /* renamed from: d */
        public Subscription f36765d;

        public ReduceSubscriber(Subscriber<? super T> subscriber, BiFunction<T, T, T> biFunction) {
            super(subscriber);
            this.f36764c = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36765d, subscription)) {
                this.f36765d = subscription;
                this.f39788a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            Subscription subscription = this.f36765d;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                this.f36765d = subscriptionHelper;
                T t = this.f39789b;
                if (t != null) {
                    m4720d(t);
                } else {
                    this.f39788a.mo288c();
                }
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f36765d.cancel();
            this.f36765d = SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f36765d != SubscriptionHelper.CANCELLED) {
                T t2 = this.f39789b;
                if (t2 == null) {
                    this.f39789b = t;
                    return;
                }
                try {
                    T apply = this.f36764c.apply(t2, t);
                    ObjectHelper.m5573a((Object) apply, "The reducer returned a null value");
                    this.f39789b = apply;
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36765d.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            Subscription subscription = this.f36765d;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription == subscriptionHelper) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36765d = subscriptionHelper;
            this.f39788a.mo290a(th);
        }
    }
}
