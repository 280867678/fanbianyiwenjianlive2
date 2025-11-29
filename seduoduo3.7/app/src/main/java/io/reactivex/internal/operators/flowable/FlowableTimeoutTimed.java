package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTimeoutTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f37146c;

    /* renamed from: d */
    public final TimeUnit f37147d;

    /* renamed from: e */
    public final Scheduler f37148e;

    /* renamed from: f */
    public final Publisher<? extends T> f37149f;

    /* loaded from: classes2.dex */
    static final class FallbackSubscriber<T> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T> f37150a;

        /* renamed from: b */
        public final SubscriptionArbiter f37151b;

        public FallbackSubscriber(Subscriber<? super T> subscriber, SubscriptionArbiter subscriptionArbiter) {
            this.f37150a = subscriber;
            this.f37151b = subscriptionArbiter;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            this.f37151b.m4714b(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37150a.mo288c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f37150a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37150a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class TimeoutSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, TimeoutSupport {

        /* renamed from: a */
        public final Subscriber<? super T> f37161a;

        /* renamed from: b */
        public final long f37162b;

        /* renamed from: c */
        public final TimeUnit f37163c;

        /* renamed from: d */
        public final Scheduler.Worker f37164d;

        /* renamed from: e */
        public final SequentialDisposable f37165e = new SequentialDisposable();

        /* renamed from: f */
        public final AtomicReference<Subscription> f37166f = new AtomicReference<>();

        /* renamed from: g */
        public final AtomicLong f37167g = new AtomicLong();

        public TimeoutSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f37161a = subscriber;
            this.f37162b = j;
            this.f37163c = timeUnit;
            this.f37164d = worker;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f37166f, this.f37167g, subscription);
        }

        /* renamed from: b */
        public void m5279b(long j) {
            this.f37165e.m5600a(this.f37164d.mo4524a(new TimeoutTask(j, this), this.f37162b, this.f37163c));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f37165e.mo124a();
                this.f37161a.mo288c();
                this.f37164d.mo124a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f37166f);
            this.f37164d.mo124a();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    this.f37165e.get().mo124a();
                    this.f37161a.mo291a((Subscriber<? super T>) t);
                    m5279b(j2);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f37166f, this.f37167g, j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f37165e.mo124a();
                this.f37161a.mo290a(th);
                this.f37164d.mo124a();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        /* renamed from: a */
        public void mo5278a(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.m4709a(this.f37166f);
                this.f37161a.mo290a((Throwable) new TimeoutException(ExceptionHelper.m4677a(this.f37162b, this.f37163c)));
                this.f37164d.mo124a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface TimeoutSupport {
        /* renamed from: a */
        void mo5278a(long j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimeoutTask implements Runnable {

        /* renamed from: a */
        public final TimeoutSupport f37168a;

        /* renamed from: b */
        public final long f37169b;

        public TimeoutTask(long j, TimeoutSupport timeoutSupport) {
            this.f37169b = j;
            this.f37168a = timeoutSupport;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f37168a.mo5278a(this.f37169b);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        if (this.f37149f == null) {
            TimeoutSubscriber timeoutSubscriber = new TimeoutSubscriber(subscriber, this.f37146c, this.f37147d, this.f37148e.mo4526b());
            subscriber.mo289a((Subscription) timeoutSubscriber);
            timeoutSubscriber.m5279b(0L);
            this.f35855b.m5745a((FlowableSubscriber) timeoutSubscriber);
            return;
        }
        TimeoutFallbackSubscriber timeoutFallbackSubscriber = new TimeoutFallbackSubscriber(subscriber, this.f37146c, this.f37147d, this.f37148e.mo4526b(), this.f37149f);
        subscriber.mo289a((Subscription) timeoutFallbackSubscriber);
        timeoutFallbackSubscriber.m5280d(0L);
        this.f35855b.m5745a((FlowableSubscriber) timeoutFallbackSubscriber);
    }

    /* loaded from: classes2.dex */
    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>, TimeoutSupport {

        /* renamed from: i */
        public final Subscriber<? super T> f37152i;

        /* renamed from: j */
        public final long f37153j;

        /* renamed from: k */
        public final TimeUnit f37154k;

        /* renamed from: l */
        public final Scheduler.Worker f37155l;

        /* renamed from: m */
        public final SequentialDisposable f37156m = new SequentialDisposable();

        /* renamed from: n */
        public final AtomicReference<Subscription> f37157n = new AtomicReference<>();

        /* renamed from: o */
        public final AtomicLong f37158o = new AtomicLong();

        /* renamed from: p */
        public long f37159p;

        /* renamed from: q */
        public Publisher<? extends T> f37160q;

        public TimeoutFallbackSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker, Publisher<? extends T> publisher) {
            super(true);
            this.f37152i = subscriber;
            this.f37153j = j;
            this.f37154k = timeUnit;
            this.f37155l = worker;
            this.f37160q = publisher;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this.f37157n, subscription)) {
                m4714b(subscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f37158o.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f37156m.mo124a();
                this.f37152i.mo288c();
                this.f37155l.mo124a();
            }
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f37155l.mo124a();
        }

        /* renamed from: d */
        public void m5280d(long j) {
            this.f37156m.m5600a(this.f37155l.mo4524a(new TimeoutTask(j, this), this.f37153j, this.f37154k));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long j = this.f37158o.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.f37158o.compareAndSet(j, j2)) {
                    this.f37156m.get().mo124a();
                    this.f37159p++;
                    this.f37152i.mo291a((Subscriber<? super T>) t);
                    m5280d(j2);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37158o.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f37156m.mo124a();
                this.f37152i.mo290a(th);
                this.f37155l.mo124a();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        /* renamed from: a */
        public void mo5278a(long j) {
            if (this.f37158o.compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.m4709a(this.f37157n);
                long j2 = this.f37159p;
                if (j2 != 0) {
                    m4715b(j2);
                }
                Publisher<? extends T> publisher = this.f37160q;
                this.f37160q = null;
                publisher.mo292a(new FallbackSubscriber(this.f37152i, this));
                this.f37155l.mo124a();
            }
        }
    }
}
