package io.reactivex.internal.operators.flowable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableIgnoreElementsCompletable<T> extends Completable implements FuseToFlowable<T> {

    /* renamed from: a */
    public final Flowable<T> f36497a;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f36497a.m5745a((FlowableSubscriber) new IgnoreElementsSubscriber(completableObserver));
    }

    /* loaded from: classes2.dex */
    static final class IgnoreElementsSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final CompletableObserver f36498a;

        /* renamed from: b */
        public Subscription f36499b;

        public IgnoreElementsSubscriber(CompletableObserver completableObserver) {
            this.f36498a = completableObserver;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36499b, subscription)) {
                this.f36499b = subscription;
                this.f36498a.mo4508a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36499b = SubscriptionHelper.CANCELLED;
            this.f36498a.mo4503c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36499b == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36499b = SubscriptionHelper.CANCELLED;
            this.f36498a.mo4506a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36499b.cancel();
            this.f36499b = SubscriptionHelper.CANCELLED;
        }
    }
}
