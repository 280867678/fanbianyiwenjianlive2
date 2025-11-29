package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableWithLatestFrom<T, U, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final BiFunction<? super T, ? super U, ? extends R> f37326c;

    /* renamed from: d */
    public final Publisher<? extends U> f37327d;

    /* loaded from: classes2.dex */
    static final class WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f37329a;

        /* renamed from: b */
        public final BiFunction<? super T, ? super U, ? extends R> f37330b;

        /* renamed from: c */
        public final AtomicReference<Subscription> f37331c = new AtomicReference<>();

        /* renamed from: d */
        public final AtomicLong f37332d = new AtomicLong();

        /* renamed from: e */
        public final AtomicReference<Subscription> f37333e = new AtomicReference<>();

        public WithLatestFromSubscriber(Subscriber<? super R> subscriber, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.f37329a = subscriber;
            this.f37330b = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f37331c, this.f37332d, subscription);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            U u = get();
            if (u != null) {
                try {
                    R apply = this.f37330b.apply(t, u);
                    ObjectHelper.m5573a(apply, "The combiner returned a null value");
                    this.f37329a.mo291a((Subscriber<? super R>) apply);
                    return true;
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    this.f37329a.mo290a(th);
                }
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            SubscriptionHelper.m4709a(this.f37333e);
            this.f37329a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f37331c);
            SubscriptionHelper.m4709a(this.f37333e);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b((WithLatestFromSubscriber<T, U, R>) t)) {
                this.f37331c.get().mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f37331c, this.f37332d, j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            SubscriptionHelper.m4709a(this.f37333e);
            this.f37329a.mo290a(th);
        }

        /* renamed from: b */
        public boolean m5249b(Subscription subscription) {
            return SubscriptionHelper.m4706a(this.f37333e, subscription);
        }

        /* renamed from: b */
        public void m5250b(Throwable th) {
            SubscriptionHelper.m4709a(this.f37331c);
            this.f37329a.mo290a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(serializedSubscriber, this.f37326c);
        serializedSubscriber.mo289a((Subscription) withLatestFromSubscriber);
        this.f37327d.mo292a(new FlowableWithLatestSubscriber(withLatestFromSubscriber));
        this.f35855b.m5745a((FlowableSubscriber) withLatestFromSubscriber);
    }

    /* loaded from: classes2.dex */
    final class FlowableWithLatestSubscriber implements FlowableSubscriber<U> {

        /* renamed from: a */
        public final WithLatestFromSubscriber<T, U, R> f37328a;

        public FlowableWithLatestSubscriber(WithLatestFromSubscriber<T, U, R> withLatestFromSubscriber) {
            this.f37328a = withLatestFromSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (this.f37328a.m5249b(subscription)) {
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(U u) {
            this.f37328a.lazySet(u);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37328a.m5250b(th);
        }
    }
}
