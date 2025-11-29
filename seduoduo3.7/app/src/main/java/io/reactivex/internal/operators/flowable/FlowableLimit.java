package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableLimit<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36579c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new LimitSubscriber(subscriber, this.f36579c));
    }

    /* loaded from: classes2.dex */
    static final class LimitSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36580a;

        /* renamed from: b */
        public long f36581b;

        /* renamed from: c */
        public Subscription f36582c;

        public LimitSubscriber(Subscriber<? super T> subscriber, long j) {
            this.f36580a = subscriber;
            this.f36581b = j;
            lazySet(j);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (!SubscriptionHelper.m4704a(this.f36582c, subscription)) {
                return;
            }
            if (this.f36581b == 0) {
                subscription.cancel();
                EmptySubscription.m4717a(this.f36580a);
                return;
            }
            this.f36582c = subscription;
            this.f36580a.mo289a((Subscription) this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f36581b > 0) {
                this.f36581b = 0L;
                this.f36580a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36582c.cancel();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            long j2;
            long j3;
            if (SubscriptionHelper.m4703b(j)) {
                do {
                    j2 = get();
                    if (j2 != 0) {
                        j3 = j2 <= j ? j2 : j;
                    } else {
                        return;
                    }
                } while (!compareAndSet(j2, j2 - j3));
                this.f36582c.mo287c(j3);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long j = this.f36581b;
            if (j > 0) {
                long j2 = j - 1;
                this.f36581b = j2;
                this.f36580a.mo291a((Subscriber<? super T>) t);
                if (j2 == 0) {
                    this.f36582c.cancel();
                    this.f36580a.mo288c();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36581b > 0) {
                this.f36581b = 0L;
                this.f36580a.mo290a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
