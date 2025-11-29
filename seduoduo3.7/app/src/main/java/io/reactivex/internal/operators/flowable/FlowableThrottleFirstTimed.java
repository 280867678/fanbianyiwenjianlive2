package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableThrottleFirstTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f37093c;

    /* renamed from: d */
    public final TimeUnit f37094d;

    /* renamed from: e */
    public final Scheduler f37095e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new DebounceTimedSubscriber(new SerializedSubscriber(subscriber), this.f37093c, this.f37094d, this.f37095e.mo4526b()));
    }

    /* loaded from: classes2.dex */
    static final class DebounceTimedSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super T> f37096a;

        /* renamed from: b */
        public final long f37097b;

        /* renamed from: c */
        public final TimeUnit f37098c;

        /* renamed from: d */
        public final Scheduler.Worker f37099d;

        /* renamed from: e */
        public Subscription f37100e;

        /* renamed from: f */
        public final SequentialDisposable f37101f = new SequentialDisposable();

        /* renamed from: g */
        public volatile boolean f37102g;

        /* renamed from: h */
        public boolean f37103h;

        public DebounceTimedSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f37096a = subscriber;
            this.f37097b = j;
            this.f37098c = timeUnit;
            this.f37099d = worker;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37100e, subscription)) {
                this.f37100e = subscription;
                this.f37096a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37103h) {
                this.f37103h = true;
                this.f37096a.mo288c();
                this.f37099d.mo124a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37100e.cancel();
            this.f37099d.mo124a();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37102g = false;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37103h && !this.f37102g) {
                this.f37102g = true;
                if (get() != 0) {
                    this.f37096a.mo291a((Subscriber<? super T>) t);
                    BackpressureHelper.m4690c(this, 1L);
                    Disposable disposable = this.f37101f.get();
                    if (disposable != null) {
                        disposable.mo124a();
                    }
                    this.f37101f.m5600a(this.f37099d.mo4524a(this, this.f37097b, this.f37098c));
                    return;
                }
                this.f37103h = true;
                cancel();
                this.f37096a.mo290a((Throwable) new MissingBackpressureException("Could not deliver value due to lack of requests"));
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this, j);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37103h) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37103h = true;
            this.f37096a.mo290a(th);
            this.f37099d.mo124a();
        }
    }
}
