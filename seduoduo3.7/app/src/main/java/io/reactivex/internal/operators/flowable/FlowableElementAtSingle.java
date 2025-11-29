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
public final class FlowableElementAtSingle<T> extends Single<T> implements FuseToFlowable<T> {

    /* renamed from: a */
    public final Flowable<T> f36284a;

    /* renamed from: b */
    public final long f36285b;

    /* renamed from: c */
    public final T f36286c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f36284a.m5745a((FlowableSubscriber) new ElementAtSubscriber(singleObserver, this.f36285b, this.f36286c));
    }

    /* loaded from: classes2.dex */
    static final class ElementAtSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f36287a;

        /* renamed from: b */
        public final long f36288b;

        /* renamed from: c */
        public final T f36289c;

        /* renamed from: d */
        public Subscription f36290d;

        /* renamed from: e */
        public long f36291e;

        /* renamed from: f */
        public boolean f36292f;

        public ElementAtSubscriber(SingleObserver<? super T> singleObserver, long j, T t) {
            this.f36287a = singleObserver;
            this.f36288b = j;
            this.f36289c = t;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36290d, subscription)) {
                this.f36290d = subscription;
                this.f36287a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36290d = SubscriptionHelper.CANCELLED;
            if (!this.f36292f) {
                this.f36292f = true;
                T t = this.f36289c;
                if (t != null) {
                    this.f36287a.mo4472c(t);
                } else {
                    this.f36287a.mo4475a(new NoSuchElementException());
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36290d == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36292f) {
                long j = this.f36291e;
                if (j == this.f36288b) {
                    this.f36292f = true;
                    this.f36290d.cancel();
                    this.f36290d = SubscriptionHelper.CANCELLED;
                    this.f36287a.mo4472c(t);
                    return;
                }
                this.f36291e = j + 1;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36292f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36292f = true;
            this.f36290d = SubscriptionHelper.CANCELLED;
            this.f36287a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36290d.cancel();
            this.f36290d = SubscriptionHelper.CANCELLED;
        }
    }
}
