package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableDoOnLifecycle<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Consumer<? super Subscription> f36260c;

    /* renamed from: d */
    public final LongConsumer f36261d;

    /* renamed from: e */
    public final Action f36262e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new SubscriptionLambdaSubscriber(subscriber, this.f36260c, this.f36261d, this.f36262e));
    }

    /* loaded from: classes2.dex */
    static final class SubscriptionLambdaSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36263a;

        /* renamed from: b */
        public final Consumer<? super Subscription> f36264b;

        /* renamed from: c */
        public final LongConsumer f36265c;

        /* renamed from: d */
        public final Action f36266d;

        /* renamed from: e */
        public Subscription f36267e;

        public SubscriptionLambdaSubscriber(Subscriber<? super T> subscriber, Consumer<? super Subscription> consumer, LongConsumer longConsumer, Action action) {
            this.f36263a = subscriber;
            this.f36264b = consumer;
            this.f36266d = action;
            this.f36265c = longConsumer;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            try {
                this.f36264b.accept(subscription);
                if (SubscriptionHelper.m4704a(this.f36267e, subscription)) {
                    this.f36267e = subscription;
                    this.f36263a.mo289a((Subscription) this);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                subscription.cancel();
                this.f36267e = SubscriptionHelper.CANCELLED;
                EmptySubscription.m4718a(th, this.f36263a);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f36267e != SubscriptionHelper.CANCELLED) {
                this.f36263a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription subscription = this.f36267e;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                this.f36267e = subscriptionHelper;
                try {
                    this.f36266d.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
                subscription.cancel();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            try {
                this.f36265c.accept(j);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
            this.f36267e.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36263a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36267e != SubscriptionHelper.CANCELLED) {
                this.f36263a.mo290a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }
}
