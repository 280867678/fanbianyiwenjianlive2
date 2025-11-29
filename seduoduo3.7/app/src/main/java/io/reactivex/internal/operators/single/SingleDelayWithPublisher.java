package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ResumeSingleObserver;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SingleDelayWithPublisher<T, U> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39391a;

    /* renamed from: b */
    public final Publisher<U> f39392b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39392b.mo292a(new OtherSubscriber(singleObserver, this.f39391a));
    }

    /* loaded from: classes2.dex */
    static final class OtherSubscriber<T, U> extends AtomicReference<Disposable> implements FlowableSubscriber<U>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39393a;

        /* renamed from: b */
        public final SingleSource<T> f39394b;

        /* renamed from: c */
        public boolean f39395c;

        /* renamed from: d */
        public Subscription f39396d;

        public OtherSubscriber(SingleObserver<? super T> singleObserver, SingleSource<T> singleSource) {
            this.f39393a = singleObserver;
            this.f39394b = singleSource;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39396d, subscription)) {
                this.f39396d = subscription;
                this.f39393a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39395c) {
                this.f39395c = true;
                this.f39394b.mo5655a(new ResumeSingleObserver(this, this.f39393a));
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(U u) {
            this.f39396d.cancel();
            mo288c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39395c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39395c = true;
            this.f39393a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39396d.cancel();
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }
}
