package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSamplePublisher<T> extends Flowable<T> {

    /* renamed from: b */
    public final Publisher<T> f36878b;

    /* renamed from: c */
    public final Publisher<?> f36879c;

    /* renamed from: d */
    public final boolean f36880d;

    /* loaded from: classes2.dex */
    static final class SampleMainEmitLast<T> extends SamplePublisherSubscriber<T> {

        /* renamed from: f */
        public final AtomicInteger f36881f = new AtomicInteger();

        /* renamed from: g */
        public volatile boolean f36882g;

        public SampleMainEmitLast(Subscriber<? super T> subscriber, Publisher<?> publisher) {
            super(subscriber, publisher);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        /* renamed from: d */
        public void mo5311d() {
            this.f36882g = true;
            if (this.f36881f.getAndIncrement() == 0) {
                m5310e();
                this.f36883a.mo288c();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        /* renamed from: f */
        public void mo5309f() {
            if (this.f36881f.getAndIncrement() == 0) {
                do {
                    boolean z = this.f36882g;
                    m5310e();
                    if (z) {
                        this.f36883a.mo288c();
                        return;
                    }
                } while (this.f36881f.decrementAndGet() != 0);
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class SampleMainNoLast<T> extends SamplePublisherSubscriber<T> {
        public SampleMainNoLast(Subscriber<? super T> subscriber, Publisher<?> publisher) {
            super(subscriber, publisher);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        /* renamed from: d */
        public void mo5311d() {
            this.f36883a.mo288c();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        /* renamed from: f */
        public void mo5309f() {
            m5310e();
        }
    }

    /* loaded from: classes2.dex */
    static abstract class SamplePublisherSubscriber<T> extends AtomicReference<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36883a;

        /* renamed from: b */
        public final Publisher<?> f36884b;

        /* renamed from: c */
        public final AtomicLong f36885c = new AtomicLong();

        /* renamed from: d */
        public final AtomicReference<Subscription> f36886d = new AtomicReference<>();

        /* renamed from: e */
        public Subscription f36887e;

        public SamplePublisherSubscriber(Subscriber<? super T> subscriber, Publisher<?> publisher) {
            this.f36883a = subscriber;
            this.f36884b = publisher;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36887e, subscription)) {
                this.f36887e = subscription;
                this.f36883a.mo289a((Subscription) this);
                if (this.f36886d.get() == null) {
                    this.f36884b.mo292a(new SamplerSubscriber(this));
                    subscription.mo287c(Long.MAX_VALUE);
                }
            }
        }

        /* renamed from: b */
        public void m5312b(Subscription subscription) {
            SubscriptionHelper.m4705a(this.f36886d, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            SubscriptionHelper.m4709a(this.f36886d);
            mo5311d();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f36886d);
            this.f36887e.cancel();
        }

        /* renamed from: d */
        public abstract void mo5311d();

        /* renamed from: e */
        public void m5310e() {
            T andSet = getAndSet(null);
            if (andSet == null) {
                return;
            }
            if (this.f36885c.get() != 0) {
                this.f36883a.mo291a((Subscriber<? super T>) andSet);
                BackpressureHelper.m4690c(this.f36885c, 1L);
                return;
            }
            cancel();
            this.f36883a.mo290a((Throwable) new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
        }

        /* renamed from: f */
        public abstract void mo5309f();

        /* renamed from: b */
        public void m5313b(Throwable th) {
            this.f36887e.cancel();
            this.f36883a.mo290a(th);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36885c, j);
            }
        }

        /* renamed from: b */
        public void m5314b() {
            this.f36887e.cancel();
            mo5311d();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            lazySet(t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            SubscriptionHelper.m4709a(this.f36886d);
            this.f36883a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class SamplerSubscriber<T> implements FlowableSubscriber<Object> {

        /* renamed from: a */
        public final SamplePublisherSubscriber<T> f36888a;

        public SamplerSubscriber(SamplePublisherSubscriber<T> samplePublisherSubscriber) {
            this.f36888a = samplePublisherSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            this.f36888a.m5312b(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36888a.m5314b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            this.f36888a.mo5309f();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36888a.m5313b(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        if (this.f36880d) {
            this.f36878b.mo292a(new SampleMainEmitLast(serializedSubscriber, this.f36879c));
        } else {
            this.f36878b.mo292a(new SampleMainNoLast(serializedSubscriber, this.f36879c));
        }
    }
}
