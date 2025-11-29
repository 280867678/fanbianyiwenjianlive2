package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableReduceSeedSingle<T, R> extends Single<R> {

    /* renamed from: a */
    public final Publisher<T> f36773a;

    /* renamed from: b */
    public final R f36774b;

    /* renamed from: c */
    public final BiFunction<R, ? super T, R> f36775c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        this.f36773a.mo292a(new ReduceSeedObserver(singleObserver, this.f36775c, this.f36774b));
    }

    /* loaded from: classes2.dex */
    static final class ReduceSeedObserver<T, R> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super R> f36776a;

        /* renamed from: b */
        public final BiFunction<R, ? super T, R> f36777b;

        /* renamed from: c */
        public R f36778c;

        /* renamed from: d */
        public Subscription f36779d;

        public ReduceSeedObserver(SingleObserver<? super R> singleObserver, BiFunction<R, ? super T, R> biFunction, R r) {
            this.f36776a = singleObserver;
            this.f36778c = r;
            this.f36777b = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36779d, subscription)) {
                this.f36779d = subscription;
                this.f36776a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            R r = this.f36778c;
            if (r != null) {
                this.f36778c = null;
                this.f36779d = SubscriptionHelper.CANCELLED;
                this.f36776a.mo4472c(r);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36779d == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            R r = this.f36778c;
            if (r != null) {
                try {
                    R apply = this.f36777b.apply(r, t);
                    ObjectHelper.m5573a(apply, "The reducer returned a null value");
                    this.f36778c = apply;
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36779d.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36778c != null) {
                this.f36778c = null;
                this.f36779d = SubscriptionHelper.CANCELLED;
                this.f36776a.mo4475a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36779d.cancel();
            this.f36779d = SubscriptionHelper.CANCELLED;
        }
    }
}
