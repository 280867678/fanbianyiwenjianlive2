package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableDetach<T> extends AbstractFlowableWithUpstream<T, T> {

    /* loaded from: classes2.dex */
    static final class DetachSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public Subscriber<? super T> f36218a;

        /* renamed from: b */
        public Subscription f36219b;

        public DetachSubscriber(Subscriber<? super T> subscriber) {
            this.f36218a = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36219b, subscription)) {
                this.f36219b = subscription;
                this.f36218a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36219b.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription subscription = this.f36219b;
            this.f36219b = EmptyComponent.INSTANCE;
            this.f36218a = EmptyComponent.m4684f();
            subscription.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            Subscriber<? super T> subscriber = this.f36218a;
            this.f36219b = EmptyComponent.INSTANCE;
            this.f36218a = EmptyComponent.m4684f();
            subscriber.mo288c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36218a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            Subscriber<? super T> subscriber = this.f36218a;
            this.f36219b = EmptyComponent.INSTANCE;
            this.f36218a = EmptyComponent.m4684f();
            subscriber.mo290a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new DetachSubscriber(subscriber));
    }
}
