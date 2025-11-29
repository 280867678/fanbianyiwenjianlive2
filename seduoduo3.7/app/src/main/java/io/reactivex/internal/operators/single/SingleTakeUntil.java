package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SingleTakeUntil<T, U> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39539a;

    /* renamed from: b */
    public final Publisher<U> f39540b;

    /* loaded from: classes2.dex */
    static final class TakeUntilOtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {

        /* renamed from: a */
        public final TakeUntilMainObserver<?> f39543a;

        public TakeUntilOtherSubscriber(TakeUntilMainObserver<?> takeUntilMainObserver) {
            this.f39543a = takeUntilMainObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.f39543a.m4830b(new CancellationException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            if (SubscriptionHelper.m4709a(this)) {
                this.f39543a.m4830b(new CancellationException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f39543a.m4830b(th);
        }

        /* renamed from: a */
        public void m4829a() {
            SubscriptionHelper.m4709a(this);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(singleObserver);
        singleObserver.mo4477a(takeUntilMainObserver);
        this.f39540b.mo292a(takeUntilMainObserver.f39542b);
        this.f39539a.mo5655a(takeUntilMainObserver);
    }

    /* loaded from: classes2.dex */
    static final class TakeUntilMainObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39541a;

        /* renamed from: b */
        public final TakeUntilOtherSubscriber f39542b = new TakeUntilOtherSubscriber(this);

        public TakeUntilMainObserver(SingleObserver<? super T> singleObserver) {
            this.f39541a = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            this.f39542b.m4829a();
        }

        /* renamed from: b */
        public void m4830b(Throwable th) {
            Disposable andSet;
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper || (andSet = getAndSet(disposableHelper)) == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (andSet != null) {
                andSet.mo124a();
            }
            this.f39541a.mo4475a(th);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39542b.m4829a();
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f39541a.mo4472c(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39542b.m4829a();
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper || getAndSet(disposableHelper) == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f39541a.mo4475a(th);
            }
        }
    }
}
