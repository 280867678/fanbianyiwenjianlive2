package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeTakeUntilPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Publisher<U> f37639b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        TakeUntilMainMaybeObserver takeUntilMainMaybeObserver = new TakeUntilMainMaybeObserver(maybeObserver);
        maybeObserver.mo4502a(takeUntilMainMaybeObserver);
        this.f37639b.mo292a(takeUntilMainMaybeObserver.f37641b);
        this.f37375a.mo5723a(takeUntilMainMaybeObserver);
    }

    /* loaded from: classes2.dex */
    static final class TakeUntilMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37640a;

        /* renamed from: b */
        public final TakeUntilOtherMaybeObserver<U> f37641b = new TakeUntilOtherMaybeObserver<>(this);

        /* loaded from: classes2.dex */
        static final class TakeUntilOtherMaybeObserver<U> extends AtomicReference<Subscription> implements FlowableSubscriber<U> {

            /* renamed from: a */
            public final TakeUntilMainMaybeObserver<?, U> f37642a;

            public TakeUntilOtherMaybeObserver(TakeUntilMainMaybeObserver<?, U> takeUntilMainMaybeObserver) {
                this.f37642a = takeUntilMainMaybeObserver;
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo289a(Subscription subscription) {
                SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: c */
            public void mo288c() {
                this.f37642a.m5209b();
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo291a(Object obj) {
                SubscriptionHelper.m4709a(this);
                this.f37642a.m5209b();
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo290a(Throwable th) {
                this.f37642a.m5208b(th);
            }
        }

        public TakeUntilMainMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.f37640a = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            SubscriptionHelper.m4709a(this.f37641b);
        }

        /* renamed from: b */
        public void m5208b(Throwable th) {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                this.f37640a.mo4500a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            SubscriptionHelper.m4709a(this.f37641b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37640a.mo4496c(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            SubscriptionHelper.m4709a(this.f37641b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37640a.mo4500a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        /* renamed from: b */
        public void m5209b() {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                this.f37640a.mo4497c();
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            SubscriptionHelper.m4709a(this.f37641b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37640a.mo4497c();
            }
        }
    }
}
