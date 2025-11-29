package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableElementAt<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36268c;

    /* renamed from: d */
    public final T f36269d;

    /* renamed from: e */
    public final boolean f36270e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new ElementAtSubscriber(subscriber, this.f36268c, this.f36269d, this.f36270e));
    }

    /* loaded from: classes2.dex */
    static final class ElementAtSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T> {

        /* renamed from: c */
        public final long f36271c;

        /* renamed from: d */
        public final T f36272d;

        /* renamed from: e */
        public final boolean f36273e;

        /* renamed from: f */
        public Subscription f36274f;

        /* renamed from: g */
        public long f36275g;

        /* renamed from: h */
        public boolean f36276h;

        public ElementAtSubscriber(Subscriber<? super T> subscriber, long j, T t, boolean z) {
            super(subscriber);
            this.f36271c = j;
            this.f36272d = t;
            this.f36273e = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36274f, subscription)) {
                this.f36274f = subscription;
                this.f39788a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36276h) {
                this.f36276h = true;
                T t = this.f36272d;
                if (t != null) {
                    m4720d(t);
                } else if (this.f36273e) {
                    this.f39788a.mo290a((Throwable) new NoSuchElementException());
                } else {
                    this.f39788a.mo288c();
                }
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f36274f.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36276h) {
                long j = this.f36275g;
                if (j == this.f36271c) {
                    this.f36276h = true;
                    this.f36274f.cancel();
                    m4720d(t);
                    return;
                }
                this.f36275g = j + 1;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36276h) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36276h = true;
            this.f39788a.mo290a(th);
        }
    }
}
