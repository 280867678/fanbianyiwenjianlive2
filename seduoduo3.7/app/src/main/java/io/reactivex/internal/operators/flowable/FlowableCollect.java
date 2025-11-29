package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableCollect<T, U> extends AbstractFlowableWithUpstream<T, U> {

    /* renamed from: c */
    public final Callable<? extends U> f36036c;

    /* renamed from: d */
    public final BiConsumer<? super U, ? super T> f36037d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super U> subscriber) {
        try {
            U call = this.f36036c.call();
            ObjectHelper.m5573a(call, "The initial value supplied is null");
            this.f35855b.m5745a((FlowableSubscriber) new CollectSubscriber(subscriber, call, this.f36037d));
        } catch (Throwable th) {
            EmptySubscription.m4718a(th, subscriber);
        }
    }

    /* loaded from: classes2.dex */
    static final class CollectSubscriber<T, U> extends DeferredScalarSubscription<U> implements FlowableSubscriber<T> {

        /* renamed from: c */
        public final BiConsumer<? super U, ? super T> f36038c;

        /* renamed from: d */
        public final U f36039d;

        /* renamed from: e */
        public Subscription f36040e;

        /* renamed from: f */
        public boolean f36041f;

        public CollectSubscriber(Subscriber<? super U> subscriber, U u, BiConsumer<? super U, ? super T> biConsumer) {
            super(subscriber);
            this.f36038c = biConsumer;
            this.f36039d = u;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36040e, subscription)) {
                this.f36040e = subscription;
                this.f39788a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36041f) {
                this.f36041f = true;
                m4720d(this.f36039d);
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f36040e.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36041f) {
                try {
                    this.f36038c.accept((U) this.f36039d, t);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36040e.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36041f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36041f = true;
            this.f39788a.mo290a(th);
        }
    }
}
