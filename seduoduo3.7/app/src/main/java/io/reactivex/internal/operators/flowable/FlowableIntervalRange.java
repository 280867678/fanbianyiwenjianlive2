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
public final class FlowableIntervalRange extends Flowable<Long> {

    /* renamed from: b */
    public final Scheduler f36535b;

    /* renamed from: c */
    public final long f36536c;

    /* renamed from: d */
    public final long f36537d;

    /* renamed from: e */
    public final long f36538e;

    /* renamed from: f */
    public final long f36539f;

    /* renamed from: g */
    public final TimeUnit f36540g;

    /* loaded from: classes2.dex */
    static final class IntervalRangeSubscriber extends AtomicLong implements Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super Long> f36541a;

        /* renamed from: b */
        public final long f36542b;

        /* renamed from: c */
        public long f36543c;

        /* renamed from: d */
        public final AtomicReference<Disposable> f36544d = new AtomicReference<>();

        public IntervalRangeSubscriber(Subscriber<? super Long> subscriber, long j, long j2) {
            this.f36541a = subscriber;
            this.f36543c = j;
            this.f36542b = j2;
        }

        /* renamed from: a */
        public void m5397a(Disposable disposable) {
            DisposableHelper.m5613c(this.f36544d, disposable);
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
            DisposableHelper.m5617a(this.f36544d);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f36544d.get() != DisposableHelper.DISPOSED) {
                long j = get();
                if (j != 0) {
                    long j2 = this.f36543c;
                    this.f36541a.mo291a((Subscriber<? super Long>) Long.valueOf(j2));
                    if (j2 == this.f36542b) {
                        if (this.f36544d.get() != DisposableHelper.DISPOSED) {
                            this.f36541a.mo288c();
                        }
                        DisposableHelper.m5617a(this.f36544d);
                        return;
                    }
                    this.f36543c = j2 + 1;
                    if (j != Long.MAX_VALUE) {
                        decrementAndGet();
                        return;
                    }
                    return;
                }
                Subscriber<? super Long> subscriber = this.f36541a;
                subscriber.mo290a((Throwable) new MissingBackpressureException("Can't deliver value " + this.f36543c + " due to lack of requests"));
                DisposableHelper.m5617a(this.f36544d);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Long> subscriber) {
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(subscriber, this.f36536c, this.f36537d);
        subscriber.mo289a((Subscription) intervalRangeSubscriber);
        Scheduler scheduler = this.f36535b;
        if (scheduler instanceof TrampolineScheduler) {
            Scheduler.Worker b = scheduler.mo4526b();
            intervalRangeSubscriber.m5397a(b);
            b.mo4779a(intervalRangeSubscriber, this.f36538e, this.f36539f, this.f36540g);
            return;
        }
        intervalRangeSubscriber.m5397a(scheduler.mo4753a(intervalRangeSubscriber, this.f36538e, this.f36539f, this.f36540g));
    }
}
