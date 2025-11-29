package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableThrottleLatest<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f37104c;

    /* renamed from: d */
    public final TimeUnit f37105d;

    /* renamed from: e */
    public final Scheduler f37106e;

    /* renamed from: f */
    public final boolean f37107f;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new ThrottleLatestSubscriber(subscriber, this.f37104c, this.f37105d, this.f37106e.mo4526b(), this.f37107f));
    }

    /* loaded from: classes2.dex */
    static final class ThrottleLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super T> f37108a;

        /* renamed from: b */
        public final long f37109b;

        /* renamed from: c */
        public final TimeUnit f37110c;

        /* renamed from: d */
        public final Scheduler.Worker f37111d;

        /* renamed from: e */
        public final boolean f37112e;

        /* renamed from: f */
        public final AtomicReference<T> f37113f = new AtomicReference<>();

        /* renamed from: g */
        public final AtomicLong f37114g = new AtomicLong();

        /* renamed from: h */
        public Subscription f37115h;

        /* renamed from: i */
        public volatile boolean f37116i;

        /* renamed from: j */
        public Throwable f37117j;

        /* renamed from: k */
        public volatile boolean f37118k;

        /* renamed from: l */
        public volatile boolean f37119l;

        /* renamed from: m */
        public long f37120m;

        /* renamed from: n */
        public boolean f37121n;

        public ThrottleLatestSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.f37108a = subscriber;
            this.f37109b = j;
            this.f37110c = timeUnit;
            this.f37111d = worker;
            this.f37112e = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37115h, subscription)) {
                this.f37115h = subscription;
                this.f37108a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* renamed from: b */
        public void m5284b() {
            if (getAndIncrement() == 0) {
                AtomicReference<T> atomicReference = this.f37113f;
                AtomicLong atomicLong = this.f37114g;
                Subscriber<? super T> subscriber = this.f37108a;
                int i = 1;
                while (!this.f37118k) {
                    boolean z = this.f37116i;
                    if (!z || this.f37117j == null) {
                        boolean z2 = atomicReference.get() == null;
                        if (z) {
                            if (z2 || !this.f37112e) {
                                atomicReference.lazySet(null);
                                subscriber.mo288c();
                            } else {
                                T andSet = atomicReference.getAndSet(null);
                                long j = this.f37120m;
                                if (j != atomicLong.get()) {
                                    this.f37120m = j + 1;
                                    subscriber.mo291a((Subscriber<? super T>) andSet);
                                    subscriber.mo288c();
                                } else {
                                    subscriber.mo290a((Throwable) new MissingBackpressureException("Could not emit final value due to lack of requests"));
                                }
                            }
                            this.f37111d.mo124a();
                            return;
                        }
                        if (z2) {
                            if (this.f37119l) {
                                this.f37121n = false;
                                this.f37119l = false;
                            }
                        } else if (!this.f37121n || this.f37119l) {
                            T andSet2 = atomicReference.getAndSet(null);
                            long j2 = this.f37120m;
                            if (j2 != atomicLong.get()) {
                                subscriber.mo291a((Subscriber<? super T>) andSet2);
                                this.f37120m = j2 + 1;
                                this.f37119l = false;
                                this.f37121n = true;
                                this.f37111d.mo4524a(this, this.f37109b, this.f37110c);
                            } else {
                                this.f37115h.cancel();
                                subscriber.mo290a((Throwable) new MissingBackpressureException("Could not emit value due to lack of requests"));
                                this.f37111d.mo124a();
                                return;
                            }
                        }
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        atomicReference.lazySet(null);
                        subscriber.mo290a(this.f37117j);
                        this.f37111d.mo124a();
                        return;
                    }
                }
                atomicReference.lazySet(null);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37116i = true;
            m5284b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37118k = true;
            this.f37115h.cancel();
            this.f37111d.mo124a();
            if (getAndIncrement() == 0) {
                this.f37113f.lazySet(null);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37119l = true;
            m5284b();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37114g, j);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f37113f.set(t);
            m5284b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37117j = th;
            this.f37116i = true;
            m5284b();
        }
    }
}
