package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableReduceMaybe<T> extends Maybe<T> implements HasUpstreamPublisher<T>, FuseToFlowable<T> {

    /* renamed from: a */
    public final Flowable<T> f36766a;

    /* renamed from: b */
    public final BiFunction<T, T, T> f36767b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f36766a.m5745a((FlowableSubscriber) new ReduceSubscriber(maybeObserver, this.f36767b));
    }

    /* loaded from: classes2.dex */
    static final class ReduceSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f36768a;

        /* renamed from: b */
        public final BiFunction<T, T, T> f36769b;

        /* renamed from: c */
        public T f36770c;

        /* renamed from: d */
        public Subscription f36771d;

        /* renamed from: e */
        public boolean f36772e;

        public ReduceSubscriber(MaybeObserver<? super T> maybeObserver, BiFunction<T, T, T> biFunction) {
            this.f36768a = maybeObserver;
            this.f36769b = biFunction;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36771d.cancel();
            this.f36772e = true;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36772e) {
                this.f36772e = true;
                T t = this.f36770c;
                if (t != null) {
                    this.f36768a.mo4496c(t);
                } else {
                    this.f36768a.mo4497c();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36772e;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36771d, subscription)) {
                this.f36771d = subscription;
                this.f36768a.mo4502a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36772e) {
                T t2 = this.f36770c;
                if (t2 == null) {
                    this.f36770c = t;
                    return;
                }
                try {
                    T apply = this.f36769b.apply(t2, t);
                    ObjectHelper.m5573a((Object) apply, "The reducer returned a null value");
                    this.f36770c = apply;
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36771d.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36772e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36772e = true;
            this.f36768a.mo4500a(th);
        }
    }
}
