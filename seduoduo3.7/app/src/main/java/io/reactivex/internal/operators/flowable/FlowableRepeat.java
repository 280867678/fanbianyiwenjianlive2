package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableRepeat<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36798c;

    /* loaded from: classes2.dex */
    static final class RepeatSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f36799a;

        /* renamed from: b */
        public final SubscriptionArbiter f36800b;

        /* renamed from: c */
        public final Publisher<? extends T> f36801c;

        /* renamed from: d */
        public long f36802d;

        /* renamed from: e */
        public long f36803e;

        public RepeatSubscriber(Subscriber<? super T> subscriber, long j, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.f36799a = subscriber;
            this.f36800b = subscriptionArbiter;
            this.f36801c = publisher;
            this.f36802d = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            this.f36800b.m4714b(subscription);
        }

        /* renamed from: b */
        public void m5344b() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f36800b.m4712e()) {
                    long j = this.f36803e;
                    if (j != 0) {
                        this.f36803e = 0L;
                        this.f36800b.m4715b(j);
                    }
                    this.f36801c.mo292a(this);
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
            long j = this.f36802d;
            if (j != Long.MAX_VALUE) {
                this.f36802d = j - 1;
            }
            if (j != 0) {
                m5344b();
            } else {
                this.f36799a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36803e++;
            this.f36799a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36799a.mo290a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.mo289a((Subscription) subscriptionArbiter);
        long j = this.f36798c;
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            j2 = j - 1;
        }
        new RepeatSubscriber(subscriber, j2, subscriptionArbiter, this.f35855b).m5344b();
    }
}
