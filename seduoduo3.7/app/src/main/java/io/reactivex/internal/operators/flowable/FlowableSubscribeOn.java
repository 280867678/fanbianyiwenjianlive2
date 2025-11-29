package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSubscribeOn<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Scheduler f37006c;

    /* renamed from: d */
    public final boolean f37007d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        Scheduler.Worker b = this.f37006c.mo4526b();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(subscriber, b, this.f35855b, this.f37007d);
        subscriber.mo289a((Subscription) subscribeOnSubscriber);
        b.mo4525a(subscribeOnSubscriber);
    }

    /* loaded from: classes2.dex */
    static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super T> f37008a;

        /* renamed from: b */
        public final Scheduler.Worker f37009b;

        /* renamed from: c */
        public final AtomicReference<Subscription> f37010c = new AtomicReference<>();

        /* renamed from: d */
        public final AtomicLong f37011d = new AtomicLong();

        /* renamed from: e */
        public final boolean f37012e;

        /* renamed from: f */
        public Publisher<T> f37013f;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class Request implements Runnable {

            /* renamed from: a */
            public final Subscription f37014a;

            /* renamed from: b */
            public final long f37015b;

            public Request(Subscription subscription, long j) {
                this.f37014a = subscription;
                this.f37015b = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f37014a.mo287c(this.f37015b);
            }
        }

        public SubscribeOnSubscriber(Subscriber<? super T> subscriber, Scheduler.Worker worker, Publisher<T> publisher, boolean z) {
            this.f37008a = subscriber;
            this.f37009b = worker;
            this.f37013f = publisher;
            this.f37012e = !z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this.f37010c, subscription)) {
                long andSet = this.f37011d.getAndSet(0L);
                if (andSet != 0) {
                    m5292a(andSet, subscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37008a.mo288c();
            this.f37009b.mo124a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f37010c);
            this.f37009b.mo124a();
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            Publisher<T> publisher = this.f37013f;
            this.f37013f = null;
            publisher.mo292a(this);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                Subscription subscription = this.f37010c.get();
                if (subscription != null) {
                    m5292a(j, subscription);
                    return;
                }
                BackpressureHelper.m4693a(this.f37011d, j);
                Subscription subscription2 = this.f37010c.get();
                if (subscription2 != null) {
                    long andSet = this.f37011d.getAndSet(0L);
                    if (andSet != 0) {
                        m5292a(andSet, subscription2);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f37008a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37008a.mo290a(th);
            this.f37009b.mo124a();
        }

        /* renamed from: a */
        public void m5292a(long j, Subscription subscription) {
            if (this.f37012e || Thread.currentThread() == get()) {
                subscription.mo287c(j);
            } else {
                this.f37009b.mo4525a(new Request(subscription, j));
            }
        }
    }
}
