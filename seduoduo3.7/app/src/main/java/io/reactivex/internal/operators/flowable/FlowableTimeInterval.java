package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.schedulers.Timed;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTimeInterval<T> extends AbstractFlowableWithUpstream<T, Timed<T>> {

    /* renamed from: c */
    public final Scheduler f37122c;

    /* renamed from: d */
    public final TimeUnit f37123d;

    /* loaded from: classes2.dex */
    static final class TimeIntervalSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super Timed<T>> f37124a;

        /* renamed from: b */
        public final TimeUnit f37125b;

        /* renamed from: c */
        public final Scheduler f37126c;

        /* renamed from: d */
        public Subscription f37127d;

        /* renamed from: e */
        public long f37128e;

        public TimeIntervalSubscriber(Subscriber<? super Timed<T>> subscriber, TimeUnit timeUnit, Scheduler scheduler) {
            this.f37124a = subscriber;
            this.f37126c = scheduler;
            this.f37125b = timeUnit;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37127d, subscription)) {
                this.f37128e = this.f37126c.mo4527a(this.f37125b);
                this.f37127d = subscription;
                this.f37124a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37124a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37127d.cancel();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f37127d.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long a = this.f37126c.mo4527a(this.f37125b);
            long j = this.f37128e;
            this.f37128e = a;
            this.f37124a.mo291a((Subscriber<? super Timed<T>>) new Timed(t, a - j, this.f37125b));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37124a.mo290a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Timed<T>> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new TimeIntervalSubscriber(subscriber, this.f37123d, this.f37122c));
    }
}
