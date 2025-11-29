package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableRepeatUntil<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final BooleanSupplier f36804c;

    /* loaded from: classes2.dex */
    static final class RepeatSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f36805a;

        /* renamed from: b */
        public final SubscriptionArbiter f36806b;

        /* renamed from: c */
        public final Publisher<? extends T> f36807c;

        /* renamed from: d */
        public final BooleanSupplier f36808d;

        /* renamed from: e */
        public long f36809e;

        public RepeatSubscriber(Subscriber<? super T> subscriber, BooleanSupplier booleanSupplier, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.f36805a = subscriber;
            this.f36806b = subscriptionArbiter;
            this.f36807c = publisher;
            this.f36808d = booleanSupplier;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            this.f36806b.m4714b(subscription);
        }

        /* renamed from: b */
        public void m5343b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f36806b.m4712e()) {
                    long j = this.f36809e;
                    if (j != 0) {
                        this.f36809e = 0L;
                        this.f36806b.m4715b(j);
                    }
                    this.f36807c.mo292a(this);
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
            try {
                if (this.f36808d.getAsBoolean()) {
                    this.f36805a.mo288c();
                } else {
                    m5343b();
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f36805a.mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36809e++;
            this.f36805a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36805a.mo290a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.mo289a((Subscription) subscriptionArbiter);
        new RepeatSubscriber(subscriber, this.f36804c, subscriptionArbiter, this.f35855b).m5343b();
    }
}
