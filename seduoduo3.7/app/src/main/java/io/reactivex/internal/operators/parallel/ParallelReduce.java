package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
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
public final class ParallelReduce<T, R> extends ParallelFlowable<R> {

    /* renamed from: a */
    public final ParallelFlowable<? extends T> f39301a;

    /* renamed from: b */
    public final Callable<R> f39302b;

    /* renamed from: c */
    public final BiFunction<R, ? super T, R> f39303c;

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super R>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super Object>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                try {
                    R call = this.f39302b.call();
                    ObjectHelper.m5573a(call, "The initialSupplier returned a null value");
                    subscriberArr2[i] = new ParallelReduceSubscriber(subscriberArr[i], call, this.f39303c);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    m4857a(subscriberArr, th);
                    return;
                }
            }
            this.f39301a.mo4607a(subscriberArr2);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelReduceSubscriber<T, R> extends DeferredScalarSubscriber<T, R> {

        /* renamed from: e */
        public final BiFunction<R, ? super T, R> f39304e;

        /* renamed from: f */
        public R f39305f;

        /* renamed from: g */
        public boolean f39306g;

        public ParallelReduceSubscriber(Subscriber<? super R> subscriber, R r, BiFunction<R, ? super T, R> biFunction) {
            super(subscriber);
            this.f39305f = r;
            this.f39304e = biFunction;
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
            if (!this.f39306g) {
                this.f39306g = true;
                R r = this.f39305f;
                this.f39305f = null;
                m4720d(r);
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
            if (!this.f39306g) {
                try {
                    R apply = this.f39304e.apply(this.f39305f, t);
                    ObjectHelper.m5573a(apply, "The reducer returned a null value");
                    this.f39305f = apply;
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
            if (this.f39306g) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39306g = true;
            this.f39305f = null;
            this.f39788a.mo290a(th);
        }
    }

    /* renamed from: a */
    public void m4857a(Subscriber<?>[] subscriberArr, Throwable th) {
        for (Subscriber<?> subscriber : subscriberArr) {
            EmptySubscription.m4718a(th, subscriber);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39301a.mo4608a();
    }
}
