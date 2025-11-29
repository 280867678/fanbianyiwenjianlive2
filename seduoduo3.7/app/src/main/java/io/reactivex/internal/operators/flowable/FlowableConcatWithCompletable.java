package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableConcatWithCompletable<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final CompletableSource f36132c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new ConcatWithSubscriber(subscriber, this.f36132c));
    }

    /* loaded from: classes2.dex */
    static final class ConcatWithSubscriber<T> extends AtomicReference<Disposable> implements FlowableSubscriber<T>, CompletableObserver, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36133a;

        /* renamed from: b */
        public Subscription f36134b;

        /* renamed from: c */
        public CompletableSource f36135c;

        /* renamed from: d */
        public boolean f36136d;

        public ConcatWithSubscriber(Subscriber<? super T> subscriber, CompletableSource completableSource) {
            this.f36133a = subscriber;
            this.f36135c = completableSource;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36134b, subscription)) {
                this.f36134b = subscription;
                this.f36133a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f36136d) {
                this.f36133a.mo288c();
                return;
            }
            this.f36136d = true;
            this.f36134b = SubscriptionHelper.CANCELLED;
            CompletableSource completableSource = this.f36135c;
            this.f36135c = null;
            completableSource.mo5750a(this);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36134b.cancel();
            DisposableHelper.m5617a(this);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36133a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36133a.mo290a(th);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36134b.mo287c(j);
        }
    }
}
