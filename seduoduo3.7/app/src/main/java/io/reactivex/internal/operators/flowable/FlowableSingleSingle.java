package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSingleSingle<T> extends Single<T> implements FuseToFlowable<T> {

    /* renamed from: a */
    public final Flowable<T> f36963a;

    /* renamed from: b */
    public final T f36964b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f36963a.m5745a((FlowableSubscriber) new SingleElementSubscriber(singleObserver, this.f36964b));
    }

    /* loaded from: classes2.dex */
    static final class SingleElementSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f36965a;

        /* renamed from: b */
        public final T f36966b;

        /* renamed from: c */
        public Subscription f36967c;

        /* renamed from: d */
        public boolean f36968d;

        /* renamed from: e */
        public T f36969e;

        public SingleElementSubscriber(SingleObserver<? super T> singleObserver, T t) {
            this.f36965a = singleObserver;
            this.f36966b = t;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36967c, subscription)) {
                this.f36967c = subscription;
                this.f36965a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36968d) {
                this.f36968d = true;
                this.f36967c = SubscriptionHelper.CANCELLED;
                T t = this.f36969e;
                this.f36969e = null;
                if (t == null) {
                    t = this.f36966b;
                }
                if (t != null) {
                    this.f36965a.mo4472c(t);
                } else {
                    this.f36965a.mo4475a(new NoSuchElementException());
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36967c == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36968d) {
                if (this.f36969e != null) {
                    this.f36968d = true;
                    this.f36967c.cancel();
                    this.f36967c = SubscriptionHelper.CANCELLED;
                    this.f36965a.mo4475a(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f36969e = t;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36968d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36968d = true;
            this.f36967c = SubscriptionHelper.CANCELLED;
            this.f36965a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36967c.cancel();
            this.f36967c = SubscriptionHelper.CANCELLED;
        }
    }
}
