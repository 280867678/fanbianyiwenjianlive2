package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableInterval extends Flowable<Long> {

    /* renamed from: b */
    public final Scheduler f36528b;

    /* renamed from: c */
    public final long f36529c;

    /* renamed from: d */
    public final long f36530d;

    /* renamed from: e */
    public final TimeUnit f36531e;

    /* loaded from: classes2.dex */
    static final class IntervalSubscriber extends AtomicLong implements Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super Long> f36532a;

        /* renamed from: b */
        public long f36533b;

        /* renamed from: c */
        public final AtomicReference<Disposable> f36534c = new AtomicReference<>();

        public IntervalSubscriber(Subscriber<? super Long> subscriber) {
            this.f36532a = subscriber;
        }

        /* renamed from: a */
        public void m5398a(Disposable disposable) {
            DisposableHelper.m5613c(this.f36534c, disposable);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.m5617a(this.f36534c);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f36534c.get() == DisposableHelper.DISPOSED) {
                return;
            }
            if (get() != 0) {
                Subscriber<? super Long> subscriber = this.f36532a;
                long j = this.f36533b;
                this.f36533b = j + 1;
                subscriber.mo291a((Subscriber<? super Long>) Long.valueOf(j));
                BackpressureHelper.m4690c(this, 1L);
                return;
            }
            Subscriber<? super Long> subscriber2 = this.f36532a;
            subscriber2.mo290a((Throwable) new MissingBackpressureException("Can't deliver value " + this.f36533b + " due to lack of requests"));
            DisposableHelper.m5617a(this.f36534c);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Long> subscriber) {
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(subscriber);
        subscriber.mo289a((Subscription) intervalSubscriber);
        Scheduler scheduler = this.f36528b;
        if (scheduler instanceof TrampolineScheduler) {
            Scheduler.Worker b = scheduler.mo4526b();
            intervalSubscriber.m5398a(b);
            b.mo4779a(intervalSubscriber, this.f36529c, this.f36530d, this.f36531e);
            return;
        }
        intervalSubscriber.m5398a(scheduler.mo4753a(intervalSubscriber, this.f36529c, this.f36530d, this.f36531e));
    }
}
