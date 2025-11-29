package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableRepeatWhen<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Function<? super Flowable<Object>, ? extends Publisher<?>> f36810c;

    /* loaded from: classes2.dex */
    static final class RepeatWhenSubscriber<T> extends WhenSourceSubscriber<T, Object> {
        public RepeatWhenSubscriber(Subscriber<? super T> subscriber, FlowableProcessor<Object> flowableProcessor, Subscription subscription) {
            super(subscriber, flowableProcessor, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36817k.cancel();
            this.f36815i.mo290a(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            m5342c((RepeatWhenSubscriber<T>) 0);
        }
    }

    /* loaded from: classes2.dex */
    static final class WhenReceiver<T, U> extends AtomicInteger implements FlowableSubscriber<Object>, Subscription {

        /* renamed from: a */
        public final Publisher<T> f36811a;

        /* renamed from: b */
        public final AtomicReference<Subscription> f36812b = new AtomicReference<>();

        /* renamed from: c */
        public final AtomicLong f36813c = new AtomicLong();

        /* renamed from: d */
        public WhenSourceSubscriber<T, U> f36814d;

        public WhenReceiver(Publisher<T> publisher) {
            this.f36811a = publisher;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f36812b, this.f36813c, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36814d.cancel();
            this.f36814d.f36815i.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f36812b);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            if (getAndIncrement() == 0) {
                while (this.f36812b.get() != SubscriptionHelper.CANCELLED) {
                    this.f36811a.mo292a(this.f36814d);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f36812b, this.f36813c, j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36814d.cancel();
            this.f36814d.f36815i.mo290a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements FlowableSubscriber<T> {

        /* renamed from: i */
        public final Subscriber<? super T> f36815i;

        /* renamed from: j */
        public final FlowableProcessor<U> f36816j;

        /* renamed from: k */
        public final Subscription f36817k;

        /* renamed from: l */
        public long f36818l;

        public WhenSourceSubscriber(Subscriber<? super T> subscriber, FlowableProcessor<U> flowableProcessor, Subscription subscription) {
            super(false);
            this.f36815i = subscriber;
            this.f36816j = flowableProcessor;
            this.f36817k = subscription;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo289a(Subscription subscription) {
            m4714b(subscription);
        }

        /* renamed from: c */
        public final void m5342c(U u) {
            m4714b(EmptySubscription.INSTANCE);
            long j = this.f36818l;
            if (j != 0) {
                this.f36818l = 0L;
                m4715b(j);
            }
            this.f36817k.mo287c(1L);
            this.f36816j.mo291a((FlowableProcessor<U>) u);
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.f36817k.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo291a(T t) {
            this.f36818l++;
            this.f36815i.mo291a((Subscriber<? super T>) t);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        FlowableProcessor<T> k = UnicastProcessor.m4537b(8).m4564k();
        try {
            Publisher<?> apply = this.f36810c.apply(k);
            ObjectHelper.m5573a(apply, "handler returned a null Publisher");
            Publisher<?> publisher = apply;
            WhenReceiver whenReceiver = new WhenReceiver(this.f35855b);
            RepeatWhenSubscriber repeatWhenSubscriber = new RepeatWhenSubscriber(serializedSubscriber, k, whenReceiver);
            whenReceiver.f36814d = repeatWhenSubscriber;
            subscriber.mo289a((Subscription) repeatWhenSubscriber);
            publisher.mo292a(whenReceiver);
            whenReceiver.mo291a((Object) 0);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptySubscription.m4718a(th, subscriber);
        }
    }
}
