package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTimer extends Flowable<Long> {

    /* renamed from: b */
    public final Scheduler f37170b;

    /* renamed from: c */
    public final long f37171c;

    /* renamed from: d */
    public final TimeUnit f37172d;

    /* loaded from: classes2.dex */
    static final class TimerSubscriber extends AtomicReference<Disposable> implements Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super Long> f37173a;

        /* renamed from: b */
        public volatile boolean f37174b;

        public TimerSubscriber(Subscriber<? super Long> subscriber) {
            this.f37173a = subscriber;
        }

        /* renamed from: a */
        public void m5277a(Disposable disposable) {
            DisposableHelper.m5612d(this, disposable);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                this.f37174b = true;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.m5617a(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == DisposableHelper.DISPOSED) {
                return;
            }
            if (this.f37174b) {
                this.f37173a.mo291a((Subscriber<? super Long>) 0L);
                lazySet(EmptyDisposable.INSTANCE);
                this.f37173a.mo288c();
                return;
            }
            lazySet(EmptyDisposable.INSTANCE);
            this.f37173a.mo290a((Throwable) new MissingBackpressureException("Can't deliver value due to lack of requests"));
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Long> subscriber) {
        TimerSubscriber timerSubscriber = new TimerSubscriber(subscriber);
        subscriber.mo289a((Subscription) timerSubscriber);
        timerSubscriber.m5277a(this.f37170b.mo4750a(timerSubscriber, this.f37171c, this.f37172d));
    }
}
