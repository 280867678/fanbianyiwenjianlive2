package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableCollectSingle<T, U> extends Single<U> implements FuseToFlowable<U> {

    /* renamed from: a */
    public final Flowable<T> f36042a;

    /* renamed from: b */
    public final Callable<? extends U> f36043b;

    /* renamed from: c */
    public final BiConsumer<? super U, ? super T> f36044c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super U> singleObserver) {
        try {
            U call = this.f36043b.call();
            ObjectHelper.m5573a(call, "The initialSupplier returned a null value");
            this.f36042a.m5745a((FlowableSubscriber) new CollectSubscriber(singleObserver, call, this.f36044c));
        } catch (Throwable th) {
            EmptyDisposable.m5605a(th, singleObserver);
        }
    }

    /* loaded from: classes2.dex */
    static final class CollectSubscriber<T, U> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super U> f36045a;

        /* renamed from: b */
        public final BiConsumer<? super U, ? super T> f36046b;

        /* renamed from: c */
        public final U f36047c;

        /* renamed from: d */
        public Subscription f36048d;

        /* renamed from: e */
        public boolean f36049e;

        public CollectSubscriber(SingleObserver<? super U> singleObserver, U u, BiConsumer<? super U, ? super T> biConsumer) {
            this.f36045a = singleObserver;
            this.f36046b = biConsumer;
            this.f36047c = u;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36048d, subscription)) {
                this.f36048d = subscription;
                this.f36045a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36049e) {
                this.f36049e = true;
                this.f36048d = SubscriptionHelper.CANCELLED;
                this.f36045a.mo4472c((U) this.f36047c);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36048d == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36049e) {
                try {
                    this.f36046b.accept((U) this.f36047c, t);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36048d.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36049e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36049e = true;
            this.f36048d = SubscriptionHelper.CANCELLED;
            this.f36045a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36048d.cancel();
            this.f36048d = SubscriptionHelper.CANCELLED;
        }
    }
}
