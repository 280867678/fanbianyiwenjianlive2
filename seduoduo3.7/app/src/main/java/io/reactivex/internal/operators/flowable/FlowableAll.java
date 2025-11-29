package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableAll<T> extends AbstractFlowableWithUpstream<T, Boolean> {

    /* renamed from: c */
    public final Predicate<? super T> f35884c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Boolean> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new AllSubscriber(subscriber, this.f35884c));
    }

    /* loaded from: classes2.dex */
    static final class AllSubscriber<T> extends DeferredScalarSubscription<Boolean> implements FlowableSubscriber<T> {

        /* renamed from: c */
        public final Predicate<? super T> f35885c;

        /* renamed from: d */
        public Subscription f35886d;

        /* renamed from: e */
        public boolean f35887e;

        public AllSubscriber(Subscriber<? super Boolean> subscriber, Predicate<? super T> predicate) {
            super(subscriber);
            this.f35885c = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35886d, subscription)) {
                this.f35886d = subscription;
                this.f39788a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f35887e) {
                this.f35887e = true;
                m4720d(true);
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f35886d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f35887e) {
                try {
                    if (!this.f35885c.test(t)) {
                        this.f35887e = true;
                        this.f35886d.cancel();
                        m4720d(false);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35886d.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35887e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35887e = true;
            this.f39788a.mo290a(th);
        }
    }
}
