package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSingleMaybe<T> extends Maybe<T> implements FuseToFlowable<T> {

    /* renamed from: a */
    public final Flowable<T> f36958a;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f36958a.m5745a((FlowableSubscriber) new SingleElementSubscriber(maybeObserver));
    }

    /* loaded from: classes2.dex */
    static final class SingleElementSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f36959a;

        /* renamed from: b */
        public Subscription f36960b;

        /* renamed from: c */
        public boolean f36961c;

        /* renamed from: d */
        public T f36962d;

        public SingleElementSubscriber(MaybeObserver<? super T> maybeObserver) {
            this.f36959a = maybeObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36960b, subscription)) {
                this.f36960b = subscription;
                this.f36959a.mo4502a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36961c) {
                this.f36961c = true;
                this.f36960b = SubscriptionHelper.CANCELLED;
                T t = this.f36962d;
                this.f36962d = null;
                if (t == null) {
                    this.f36959a.mo4497c();
                } else {
                    this.f36959a.mo4496c(t);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36960b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36961c) {
                if (this.f36962d != null) {
                    this.f36961c = true;
                    this.f36960b.cancel();
                    this.f36960b = SubscriptionHelper.CANCELLED;
                    this.f36959a.mo4500a(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f36962d = t;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36961c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36961c = true;
            this.f36960b = SubscriptionHelper.CANCELLED;
            this.f36959a.mo4500a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36960b.cancel();
            this.f36960b = SubscriptionHelper.CANCELLED;
        }
    }
}
