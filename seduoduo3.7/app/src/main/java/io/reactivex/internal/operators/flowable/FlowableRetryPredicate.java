package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableRetryPredicate<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Predicate<? super Throwable> f36869c;

    /* renamed from: d */
    public final long f36870d;

    /* loaded from: classes2.dex */
    static final class RetrySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f36871a;

        /* renamed from: b */
        public final SubscriptionArbiter f36872b;

        /* renamed from: c */
        public final Publisher<? extends T> f36873c;

        /* renamed from: d */
        public final Predicate<? super Throwable> f36874d;

        /* renamed from: e */
        public long f36875e;

        /* renamed from: f */
        public long f36876f;

        public RetrySubscriber(Subscriber<? super T> subscriber, long j, Predicate<? super Throwable> predicate, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.f36871a = subscriber;
            this.f36872b = subscriptionArbiter;
            this.f36873c = publisher;
            this.f36874d = predicate;
            this.f36875e = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            this.f36872b.m4714b(subscription);
        }

        /* renamed from: b */
        public void m5315b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f36872b.m4712e()) {
                    long j = this.f36876f;
                    if (j != 0) {
                        this.f36876f = 0L;
                        this.f36872b.m4715b(j);
                    }
                    this.f36873c.mo292a(this);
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
            this.f36871a.mo288c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36876f++;
            this.f36871a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            long j = this.f36875e;
            if (j != Long.MAX_VALUE) {
                this.f36875e = j - 1;
            }
            if (j == 0) {
                this.f36871a.mo290a(th);
                return;
            }
            try {
                if (!this.f36874d.test(th)) {
                    this.f36871a.mo290a(th);
                } else {
                    m5315b();
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f36871a.mo290a((Throwable) new CompositeException(th, th2));
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.mo289a((Subscription) subscriptionArbiter);
        new RetrySubscriber(subscriber, this.f36870d, this.f36869c, subscriptionArbiter, this.f35855b).m5315b();
    }
}
