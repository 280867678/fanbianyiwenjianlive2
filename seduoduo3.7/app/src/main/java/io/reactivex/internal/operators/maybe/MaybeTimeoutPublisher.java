package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeTimeoutPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Publisher<U> f37651b;

    /* renamed from: c */
    public final MaybeSource<? extends T> f37652c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37653a;

        public TimeoutFallbackMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.f37653a = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37653a.mo4496c(t);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37653a.mo4500a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37653a.mo4497c();
        }
    }

    /* loaded from: classes2.dex */
    static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {

        /* renamed from: a */
        public final TimeoutMainMaybeObserver<T, U> f37658a;

        public TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver<T, U> timeoutMainMaybeObserver) {
            this.f37658a = timeoutMainMaybeObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37658a.m5205b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            get().cancel();
            this.f37658a.m5205b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37658a.m5204b(th);
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        TimeoutMainMaybeObserver timeoutMainMaybeObserver = new TimeoutMainMaybeObserver(maybeObserver, this.f37652c);
        maybeObserver.mo4502a(timeoutMainMaybeObserver);
        this.f37651b.mo292a(timeoutMainMaybeObserver.f37655b);
        this.f37375a.mo5723a(timeoutMainMaybeObserver);
    }

    /* loaded from: classes2.dex */
    static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37654a;

        /* renamed from: b */
        public final TimeoutOtherMaybeObserver<T, U> f37655b = new TimeoutOtherMaybeObserver<>(this);

        /* renamed from: c */
        public final MaybeSource<? extends T> f37656c;

        /* renamed from: d */
        public final TimeoutFallbackMaybeObserver<T> f37657d;

        public TimeoutMainMaybeObserver(MaybeObserver<? super T> maybeObserver, MaybeSource<? extends T> maybeSource) {
            this.f37654a = maybeObserver;
            this.f37656c = maybeSource;
            this.f37657d = maybeSource != null ? new TimeoutFallbackMaybeObserver<>(maybeObserver) : null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            SubscriptionHelper.m4709a(this.f37655b);
            TimeoutFallbackMaybeObserver<T> timeoutFallbackMaybeObserver = this.f37657d;
            if (timeoutFallbackMaybeObserver != null) {
                DisposableHelper.m5617a(timeoutFallbackMaybeObserver);
            }
        }

        /* renamed from: b */
        public void m5204b(Throwable th) {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                this.f37654a.mo4500a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            SubscriptionHelper.m4709a(this.f37655b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37654a.mo4496c(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        /* renamed from: b */
        public void m5205b() {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                MaybeSource<? extends T> maybeSource = this.f37656c;
                if (maybeSource == null) {
                    this.f37654a.mo4500a(new TimeoutException());
                } else {
                    maybeSource.mo5723a(this.f37657d);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            SubscriptionHelper.m4709a(this.f37655b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37654a.mo4497c();
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            SubscriptionHelper.m4709a(this.f37655b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37654a.mo4500a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }
}
