package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTakeUntil<T, U> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Publisher<? extends U> f37077c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TakeUntilMainSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37078a;

        /* renamed from: b */
        public final AtomicLong f37079b = new AtomicLong();

        /* renamed from: c */
        public final AtomicReference<Subscription> f37080c = new AtomicReference<>();

        /* renamed from: e */
        public final TakeUntilMainSubscriber<T>.OtherSubscriber f37082e = new OtherSubscriber();

        /* renamed from: d */
        public final AtomicThrowable f37081d = new AtomicThrowable();

        /* loaded from: classes2.dex */
        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
            public OtherSubscriber() {
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo289a(Subscription subscription) {
                SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: c */
            public void mo288c() {
                SubscriptionHelper.m4709a(TakeUntilMainSubscriber.this.f37080c);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                HalfSerializer.m4667a(takeUntilMainSubscriber.f37078a, takeUntilMainSubscriber, takeUntilMainSubscriber.f37081d);
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo291a(Object obj) {
                SubscriptionHelper.m4709a(this);
                mo288c();
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo290a(Throwable th) {
                SubscriptionHelper.m4709a(TakeUntilMainSubscriber.this.f37080c);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                HalfSerializer.m4668a((Subscriber<?>) takeUntilMainSubscriber.f37078a, th, (AtomicInteger) takeUntilMainSubscriber, takeUntilMainSubscriber.f37081d);
            }
        }

        public TakeUntilMainSubscriber(Subscriber<? super T> subscriber) {
            this.f37078a = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f37080c, this.f37079b, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            SubscriptionHelper.m4709a(this.f37082e);
            HalfSerializer.m4667a(this.f37078a, this, this.f37081d);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f37080c);
            SubscriptionHelper.m4709a(this.f37082e);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            HalfSerializer.m4669a(this.f37078a, t, this, this.f37081d);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            SubscriptionHelper.m4709a(this.f37082e);
            HalfSerializer.m4668a((Subscriber<?>) this.f37078a, th, (AtomicInteger) this, this.f37081d);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f37080c, this.f37079b, j);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        TakeUntilMainSubscriber takeUntilMainSubscriber = new TakeUntilMainSubscriber(subscriber);
        subscriber.mo289a((Subscription) takeUntilMainSubscriber);
        this.f37077c.mo292a(takeUntilMainSubscriber.f37082e);
        this.f35855b.m5745a((FlowableSubscriber) takeUntilMainSubscriber);
    }
}
