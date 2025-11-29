package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableAllSingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean> {

    /* renamed from: a */
    public final Flowable<T> f35888a;

    /* renamed from: b */
    public final Predicate<? super T> f35889b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        this.f35888a.m5745a((FlowableSubscriber) new AllSubscriber(singleObserver, this.f35889b));
    }

    /* loaded from: classes2.dex */
    static final class AllSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f35890a;

        /* renamed from: b */
        public final Predicate<? super T> f35891b;

        /* renamed from: c */
        public Subscription f35892c;

        /* renamed from: d */
        public boolean f35893d;

        public AllSubscriber(SingleObserver<? super Boolean> singleObserver, Predicate<? super T> predicate) {
            this.f35890a = singleObserver;
            this.f35891b = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35892c, subscription)) {
                this.f35892c = subscription;
                this.f35890a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f35893d) {
                this.f35893d = true;
                this.f35892c = SubscriptionHelper.CANCELLED;
                this.f35890a.mo4472c(true);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35892c == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f35893d) {
                try {
                    if (!this.f35891b.test(t)) {
                        this.f35893d = true;
                        this.f35892c.cancel();
                        this.f35892c = SubscriptionHelper.CANCELLED;
                        this.f35890a.mo4472c(false);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35892c.cancel();
                    this.f35892c = SubscriptionHelper.CANCELLED;
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35893d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35893d = true;
            this.f35892c = SubscriptionHelper.CANCELLED;
            this.f35890a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35892c.cancel();
            this.f35892c = SubscriptionHelper.CANCELLED;
        }
    }
}
