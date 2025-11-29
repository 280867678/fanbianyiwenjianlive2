package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableDelay<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36195c;

    /* renamed from: d */
    public final TimeUnit f36196d;

    /* renamed from: e */
    public final Scheduler f36197e;

    /* renamed from: f */
    public final boolean f36198f;

    /* loaded from: classes2.dex */
    static final class DelaySubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36199a;

        /* renamed from: b */
        public final long f36200b;

        /* renamed from: c */
        public final TimeUnit f36201c;

        /* renamed from: d */
        public final Scheduler.Worker f36202d;

        /* renamed from: e */
        public final boolean f36203e;

        /* renamed from: f */
        public Subscription f36204f;

        /* loaded from: classes2.dex */
        final class OnComplete implements Runnable {
            public OnComplete() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelaySubscriber.this.f36199a.mo288c();
                } finally {
                    DelaySubscriber.this.f36202d.mo124a();
                }
            }
        }

        /* loaded from: classes2.dex */
        final class OnError implements Runnable {

            /* renamed from: a */
            public final Throwable f36205a;

            public OnError(Throwable th) {
                this.f36205a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelaySubscriber.this.f36199a.mo290a(this.f36205a);
                } finally {
                    DelaySubscriber.this.f36202d.mo124a();
                }
            }
        }

        /* loaded from: classes2.dex */
        final class OnNext implements Runnable {

            /* renamed from: a */
            public final T f36206a;

            public OnNext(T t) {
                this.f36206a = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                DelaySubscriber.this.f36199a.mo291a((Subscriber<? super T>) ((T) this.f36206a));
            }
        }

        public DelaySubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.f36199a = subscriber;
            this.f36200b = j;
            this.f36201c = timeUnit;
            this.f36202d = worker;
            this.f36203e = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36204f, subscription)) {
                this.f36204f = subscription;
                this.f36199a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36202d.mo4524a(new OnComplete(), this.f36200b, this.f36201c);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36204f.cancel();
            this.f36202d.mo124a();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36204f.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36202d.mo4524a(new OnNext(t), this.f36200b, this.f36201c);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36202d.mo4524a(new OnError(th), this.f36203e ? this.f36200b : 0L, this.f36201c);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new DelaySubscriber(this.f36198f ? subscriber : new SerializedSubscriber(subscriber), this.f36195c, this.f36196d, this.f36197e.mo4526b(), this.f36198f));
    }
}
