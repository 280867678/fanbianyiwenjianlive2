package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelCollect<T, C> extends ParallelFlowable<C> {

    /* renamed from: a */
    public final ParallelFlowable<? extends T> f39184a;

    /* renamed from: b */
    public final Callable<? extends C> f39185b;

    /* renamed from: c */
    public final BiConsumer<? super C, ? super T> f39186c;

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super C>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super Object>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                try {
                    C call = this.f39185b.call();
                    ObjectHelper.m5573a(call, "The initialSupplier returned a null value");
                    subscriberArr2[i] = new ParallelCollectSubscriber(subscriberArr[i], call, this.f39186c);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    m4876a(subscriberArr, th);
                    return;
                }
            }
            this.f39184a.mo4607a(subscriberArr2);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelCollectSubscriber<T, C> extends DeferredScalarSubscriber<T, C> {

        /* renamed from: e */
        public final BiConsumer<? super C, ? super T> f39187e;

        /* renamed from: f */
        public C f39188f;

        /* renamed from: g */
        public boolean f39189g;

        public ParallelCollectSubscriber(Subscriber<? super C> subscriber, C c, BiConsumer<? super C, ? super T> biConsumer) {
            super(subscriber);
            this.f39188f = c;
            this.f39187e = biConsumer;
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39747c, subscription)) {
                this.f39747c = subscription;
                this.f39788a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39189g) {
                this.f39189g = true;
                C c = this.f39188f;
                this.f39188f = null;
                m4720d(c);
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f39747c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39189g) {
                try {
                    this.f39187e.accept((C) this.f39188f, t);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    mo290a(th);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39189g) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39189g = true;
            this.f39188f = null;
            this.f39788a.mo290a(th);
        }
    }

    /* renamed from: a */
    public void m4876a(Subscriber<?>[] subscriberArr, Throwable th) {
        for (Subscriber<?> subscriber : subscriberArr) {
            EmptySubscription.m4718a(th, subscriber);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39184a.mo4608a();
    }
}
