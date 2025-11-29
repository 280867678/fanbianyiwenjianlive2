package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableCountSingle<T> extends Single<Long> implements FuseToFlowable<Long> {

    /* renamed from: a */
    public final Flowable<T> f36146a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Long> singleObserver) {
        this.f36146a.m5745a((FlowableSubscriber) new CountSubscriber(singleObserver));
    }

    /* loaded from: classes2.dex */
    static final class CountSubscriber implements FlowableSubscriber<Object>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Long> f36147a;

        /* renamed from: b */
        public Subscription f36148b;

        /* renamed from: c */
        public long f36149c;

        public CountSubscriber(SingleObserver<? super Long> singleObserver) {
            this.f36147a = singleObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36148b, subscription)) {
                this.f36148b = subscription;
                this.f36147a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36148b = SubscriptionHelper.CANCELLED;
            this.f36147a.mo4472c(Long.valueOf(this.f36149c));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36148b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            this.f36149c++;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36148b = SubscriptionHelper.CANCELLED;
            this.f36147a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36148b.cancel();
            this.f36148b = SubscriptionHelper.CANCELLED;
        }
    }
}
