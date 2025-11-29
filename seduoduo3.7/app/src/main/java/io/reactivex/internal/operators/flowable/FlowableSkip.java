package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSkip<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36970c;

    /* loaded from: classes2.dex */
    static final class SkipSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36971a;

        /* renamed from: b */
        public long f36972b;

        /* renamed from: c */
        public Subscription f36973c;

        public SkipSubscriber(Subscriber<? super T> subscriber, long j) {
            this.f36971a = subscriber;
            this.f36972b = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36973c, subscription)) {
                long j = this.f36972b;
                this.f36973c = subscription;
                this.f36971a.mo289a((Subscription) this);
                subscription.mo287c(j);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36971a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36973c.cancel();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36973c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long j = this.f36972b;
            if (j != 0) {
                this.f36972b = j - 1;
            } else {
                this.f36971a.mo291a((Subscriber<? super T>) t);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36971a.mo290a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new SkipSubscriber(subscriber, this.f36970c));
    }
}
