package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableDelaySubscriptionOther<T, U> extends Flowable<T> {

    /* renamed from: b */
    public final Publisher<? extends T> f36207b;

    /* renamed from: c */
    public final Publisher<U> f36208c;

    /* loaded from: classes2.dex */
    static final class MainSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36209a;

        /* renamed from: b */
        public final Publisher<? extends T> f36210b;

        /* renamed from: c */
        public final MainSubscriber<T>.OtherSubscriber f36211c = new OtherSubscriber();

        /* renamed from: d */
        public final AtomicReference<Subscription> f36212d = new AtomicReference<>();

        public MainSubscriber(Subscriber<? super T> subscriber, Publisher<? extends T> publisher) {
            this.f36209a = subscriber;
            this.f36210b = publisher;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36209a.mo291a((Subscriber<? super T>) t);
        }

        /* renamed from: b */
        public void m5469b() {
            this.f36210b.mo292a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36209a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f36211c);
            SubscriptionHelper.m4709a(this.f36212d);
        }

        /* loaded from: classes2.dex */
        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
            public OtherSubscriber() {
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo289a(Subscription subscription) {
                if (SubscriptionHelper.m4706a(this, subscription)) {
                    subscription.mo287c(Long.MAX_VALUE);
                }
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: c */
            public void mo288c() {
                if (get() != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.m5469b();
                }
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo291a(Object obj) {
                Subscription subscription = get();
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (subscription != subscriptionHelper) {
                    lazySet(subscriptionHelper);
                    subscription.cancel();
                    MainSubscriber.this.m5469b();
                }
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo290a(Throwable th) {
                if (get() != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.f36209a.mo290a(th);
                } else {
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36209a.mo290a(th);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                SubscriptionHelper.m4708a(this.f36212d, (AtomicLong) this, j);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f36212d, this, subscription);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        MainSubscriber mainSubscriber = new MainSubscriber(subscriber, this.f36207b);
        subscriber.mo289a((Subscription) mainSubscriber);
        this.f36208c.mo292a(mainSubscriber.f36211c);
    }
}
