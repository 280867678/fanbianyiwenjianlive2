package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableTimeoutTimed;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTimeout<T, U, V> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Publisher<U> f37129c;

    /* renamed from: d */
    public final Function<? super T, ? extends Publisher<V>> f37130d;

    /* renamed from: e */
    public final Publisher<? extends T> f37131e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimeoutConsumer extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {

        /* renamed from: a */
        public final TimeoutSelectorSupport f37132a;

        /* renamed from: b */
        public final long f37133b;

        public TimeoutConsumer(long j, TimeoutSelectorSupport timeoutSelectorSupport) {
            this.f37133b = j;
            this.f37132a = timeoutSelectorSupport;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.f37132a.mo5278a(this.f37133b);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            Subscription subscription = (Subscription) get();
            if (subscription != SubscriptionHelper.CANCELLED) {
                subscription.cancel();
                lazySet(SubscriptionHelper.CANCELLED);
                this.f37132a.mo5278a(this.f37133b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            Object obj = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (obj != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.f37132a.mo5282a(this.f37133b, th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            SubscriptionHelper.m4709a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface TimeoutSelectorSupport extends FlowableTimeoutTimed.TimeoutSupport {
        /* renamed from: a */
        void mo5282a(long j, Throwable th);
    }

    /* loaded from: classes2.dex */
    static final class TimeoutSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, TimeoutSelectorSupport {

        /* renamed from: a */
        public final Subscriber<? super T> f37141a;

        /* renamed from: b */
        public final Function<? super T, ? extends Publisher<?>> f37142b;

        /* renamed from: c */
        public final SequentialDisposable f37143c = new SequentialDisposable();

        /* renamed from: d */
        public final AtomicReference<Subscription> f37144d = new AtomicReference<>();

        /* renamed from: e */
        public final AtomicLong f37145e = new AtomicLong();

        public TimeoutSubscriber(Subscriber<? super T> subscriber, Function<? super T, ? extends Publisher<?>> function) {
            this.f37141a = subscriber;
            this.f37142b = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f37144d, this.f37145e, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f37143c.mo124a();
                this.f37141a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f37144d);
            this.f37143c.mo124a();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    Disposable disposable = this.f37143c.get();
                    if (disposable != null) {
                        disposable.mo124a();
                    }
                    this.f37141a.mo291a((Subscriber<? super T>) t);
                    try {
                        Publisher<?> apply = this.f37142b.apply(t);
                        ObjectHelper.m5573a(apply, "The itemTimeoutIndicator returned a null Publisher.");
                        Publisher<?> publisher = apply;
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (this.f37143c.m5600a(timeoutConsumer)) {
                            publisher.mo292a(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f37144d.get().cancel();
                        getAndSet(Long.MAX_VALUE);
                        this.f37141a.mo290a(th);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f37144d, this.f37145e, j);
        }

        /* renamed from: a */
        public void m5281a(Publisher<?> publisher) {
            if (publisher != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.f37143c.m5600a(timeoutConsumer)) {
                    publisher.mo292a(timeoutConsumer);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f37143c.mo124a();
                this.f37141a.mo290a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        /* renamed from: a */
        public void mo5278a(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.m4709a(this.f37144d);
                this.f37141a.mo290a((Throwable) new TimeoutException());
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeout.TimeoutSelectorSupport
        /* renamed from: a */
        public void mo5282a(long j, Throwable th) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.m4709a(this.f37144d);
                this.f37141a.mo290a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        Publisher<? extends T> publisher = this.f37131e;
        if (publisher == null) {
            TimeoutSubscriber timeoutSubscriber = new TimeoutSubscriber(subscriber, this.f37130d);
            subscriber.mo289a((Subscription) timeoutSubscriber);
            timeoutSubscriber.m5281a((Publisher<?>) this.f37129c);
            this.f35855b.m5745a((FlowableSubscriber) timeoutSubscriber);
            return;
        }
        TimeoutFallbackSubscriber timeoutFallbackSubscriber = new TimeoutFallbackSubscriber(subscriber, this.f37130d, publisher);
        subscriber.mo289a((Subscription) timeoutFallbackSubscriber);
        timeoutFallbackSubscriber.m5283a((Publisher<?>) this.f37129c);
        this.f35855b.m5745a((FlowableSubscriber) timeoutFallbackSubscriber);
    }

    /* loaded from: classes2.dex */
    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>, TimeoutSelectorSupport {

        /* renamed from: i */
        public final Subscriber<? super T> f37134i;

        /* renamed from: j */
        public final Function<? super T, ? extends Publisher<?>> f37135j;

        /* renamed from: k */
        public final SequentialDisposable f37136k = new SequentialDisposable();

        /* renamed from: l */
        public final AtomicReference<Subscription> f37137l = new AtomicReference<>();

        /* renamed from: m */
        public final AtomicLong f37138m = new AtomicLong();

        /* renamed from: n */
        public Publisher<? extends T> f37139n;

        /* renamed from: o */
        public long f37140o;

        public TimeoutFallbackSubscriber(Subscriber<? super T> subscriber, Function<? super T, ? extends Publisher<?>> function, Publisher<? extends T> publisher) {
            super(true);
            this.f37134i = subscriber;
            this.f37135j = function;
            this.f37139n = publisher;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this.f37137l, subscription)) {
                m4714b(subscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f37138m.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f37136k.mo124a();
                this.f37134i.mo288c();
                this.f37136k.mo124a();
            }
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f37136k.mo124a();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long j = this.f37138m.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.f37138m.compareAndSet(j, j2)) {
                    Disposable disposable = this.f37136k.get();
                    if (disposable != null) {
                        disposable.mo124a();
                    }
                    this.f37140o++;
                    this.f37134i.mo291a((Subscriber<? super T>) t);
                    try {
                        Publisher<?> apply = this.f37135j.apply(t);
                        ObjectHelper.m5573a(apply, "The itemTimeoutIndicator returned a null Publisher.");
                        Publisher<?> publisher = apply;
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (this.f37136k.m5600a(timeoutConsumer)) {
                            publisher.mo292a(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f37137l.get().cancel();
                        this.f37138m.getAndSet(Long.MAX_VALUE);
                        this.f37134i.mo290a(th);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m5283a(Publisher<?> publisher) {
            if (publisher != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, this);
                if (this.f37136k.m5600a(timeoutConsumer)) {
                    publisher.mo292a(timeoutConsumer);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37138m.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f37136k.mo124a();
                this.f37134i.mo290a(th);
                this.f37136k.mo124a();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        /* renamed from: a */
        public void mo5278a(long j) {
            if (this.f37138m.compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.m4709a(this.f37137l);
                Publisher<? extends T> publisher = this.f37139n;
                this.f37139n = null;
                long j2 = this.f37140o;
                if (j2 != 0) {
                    m4715b(j2);
                }
                publisher.mo292a(new FlowableTimeoutTimed.FallbackSubscriber(this.f37134i, this));
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeout.TimeoutSelectorSupport
        /* renamed from: a */
        public void mo5282a(long j, Throwable th) {
            if (this.f37138m.compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.m4709a(this.f37137l);
                this.f37134i.mo290a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
