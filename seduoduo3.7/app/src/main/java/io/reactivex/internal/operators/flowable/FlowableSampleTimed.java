package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSampleTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36889c;

    /* renamed from: d */
    public final TimeUnit f36890d;

    /* renamed from: e */
    public final Scheduler f36891e;

    /* renamed from: f */
    public final boolean f36892f;

    /* loaded from: classes2.dex */
    static final class SampleTimedEmitLast<T> extends SampleTimedSubscriber<T> {

        /* renamed from: h */
        public final AtomicInteger f36893h = new AtomicInteger(1);

        public SampleTimedEmitLast(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, j, timeUnit, scheduler);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        /* renamed from: d */
        public void mo5307d() {
            m5306e();
            if (this.f36893h.decrementAndGet() == 0) {
                this.f36894a.mo288c();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f36893h.incrementAndGet() == 2) {
                m5306e();
                if (this.f36893h.decrementAndGet() == 0) {
                    this.f36894a.mo288c();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class SampleTimedNoLast<T> extends SampleTimedSubscriber<T> {
        public SampleTimedNoLast(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, j, timeUnit, scheduler);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        /* renamed from: d */
        public void mo5307d() {
            this.f36894a.mo288c();
        }

        @Override // java.lang.Runnable
        public void run() {
            m5306e();
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        if (this.f36892f) {
            this.f35855b.m5745a((FlowableSubscriber) new SampleTimedEmitLast(serializedSubscriber, this.f36889c, this.f36890d, this.f36891e));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new SampleTimedNoLast(serializedSubscriber, this.f36889c, this.f36890d, this.f36891e));
        }
    }

    /* loaded from: classes2.dex */
    static abstract class SampleTimedSubscriber<T> extends AtomicReference<T> implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super T> f36894a;

        /* renamed from: b */
        public final long f36895b;

        /* renamed from: c */
        public final TimeUnit f36896c;

        /* renamed from: d */
        public final Scheduler f36897d;

        /* renamed from: e */
        public final AtomicLong f36898e = new AtomicLong();

        /* renamed from: f */
        public final SequentialDisposable f36899f = new SequentialDisposable();

        /* renamed from: g */
        public Subscription f36900g;

        public SampleTimedSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.f36894a = subscriber;
            this.f36895b = j;
            this.f36896c = timeUnit;
            this.f36897d = scheduler;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36900g, subscription)) {
                this.f36900g = subscription;
                this.f36894a.mo289a((Subscription) this);
                SequentialDisposable sequentialDisposable = this.f36899f;
                Scheduler scheduler = this.f36897d;
                long j = this.f36895b;
                sequentialDisposable.m5600a(scheduler.mo4753a(this, j, j, this.f36896c));
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* renamed from: b */
        public void m5308b() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this.f36899f);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            m5308b();
            mo5307d();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            m5308b();
            this.f36900g.cancel();
        }

        /* renamed from: d */
        public abstract void mo5307d();

        /* renamed from: e */
        public void m5306e() {
            T andSet = getAndSet(null);
            if (andSet == null) {
                return;
            }
            if (this.f36898e.get() != 0) {
                this.f36894a.mo291a((Subscriber<? super T>) andSet);
                BackpressureHelper.m4690c(this.f36898e, 1L);
                return;
            }
            cancel();
            this.f36894a.mo290a((Throwable) new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36898e, j);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            lazySet(t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            m5308b();
            this.f36894a.mo290a(th);
        }
    }
}
