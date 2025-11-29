package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableRetryBiPredicate<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final BiPredicate<? super Integer, ? super Throwable> f36862c;

    /* loaded from: classes2.dex */
    static final class RetryBiSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f36863a;

        /* renamed from: b */
        public final SubscriptionArbiter f36864b;

        /* renamed from: c */
        public final Publisher<? extends T> f36865c;

        /* renamed from: d */
        public final BiPredicate<? super Integer, ? super Throwable> f36866d;

        /* renamed from: e */
        public int f36867e;

        /* renamed from: f */
        public long f36868f;

        public RetryBiSubscriber(Subscriber<? super T> subscriber, BiPredicate<? super Integer, ? super Throwable> biPredicate, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.f36863a = subscriber;
            this.f36864b = subscriptionArbiter;
            this.f36865c = publisher;
            this.f36866d = biPredicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            this.f36864b.m4714b(subscription);
        }

        /* renamed from: b */
        public void m5316b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f36864b.m4712e()) {
                    long j = this.f36868f;
                    if (j != 0) {
                        this.f36868f = 0L;
                        this.f36864b.m4715b(j);
                    }
                    this.f36865c.mo292a(this);
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36863a.mo288c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36868f++;
            this.f36863a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            try {
                BiPredicate<? super Integer, ? super Throwable> biPredicate = this.f36866d;
                int i = this.f36867e + 1;
                this.f36867e = i;
                if (!biPredicate.test(Integer.valueOf(i), th)) {
                    this.f36863a.mo290a(th);
                } else {
                    m5316b();
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f36863a.mo290a((Throwable) new CompositeException(th, th2));
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.mo289a((Subscription) subscriptionArbiter);
        new RetryBiSubscriber(subscriber, this.f36862c, subscriptionArbiter, this.f35855b).m5316b();
    }
}
