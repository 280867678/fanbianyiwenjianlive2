package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTake<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f37042c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new TakeSubscriber(subscriber, this.f37042c));
    }

    /* loaded from: classes2.dex */
    static final class TakeSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37043a;

        /* renamed from: b */
        public final long f37044b;

        /* renamed from: c */
        public boolean f37045c;

        /* renamed from: d */
        public Subscription f37046d;

        /* renamed from: e */
        public long f37047e;

        public TakeSubscriber(Subscriber<? super T> subscriber, long j) {
            this.f37043a = subscriber;
            this.f37044b = j;
            this.f37047e = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37046d, subscription)) {
                this.f37046d = subscription;
                if (this.f37044b == 0) {
                    subscription.cancel();
                    this.f37045c = true;
                    EmptySubscription.m4717a(this.f37043a);
                    return;
                }
                this.f37043a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37045c) {
                this.f37045c = true;
                this.f37043a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37046d.cancel();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                if (get() || !compareAndSet(false, true) || j < this.f37044b) {
                    this.f37046d.mo287c(j);
                } else {
                    this.f37046d.mo287c(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37045c) {
                long j = this.f37047e;
                this.f37047e = j - 1;
                if (j > 0) {
                    boolean z = this.f37047e == 0;
                    this.f37043a.mo291a((Subscriber<? super T>) t);
                    if (z) {
                        this.f37046d.cancel();
                        mo288c();
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f37045c) {
                this.f37045c = true;
                this.f37046d.cancel();
                this.f37043a.mo290a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
