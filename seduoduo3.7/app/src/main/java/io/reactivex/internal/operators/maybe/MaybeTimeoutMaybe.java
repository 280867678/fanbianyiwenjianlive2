package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeTimeoutMaybe<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final MaybeSource<U> f37643b;

    /* renamed from: c */
    public final MaybeSource<? extends T> f37644c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37645a;

        public TimeoutFallbackMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.f37645a = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37645a.mo4496c(t);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37645a.mo4500a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37645a.mo4497c();
        }
    }

    /* loaded from: classes2.dex */
    static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<Object> {

        /* renamed from: a */
        public final TimeoutMainMaybeObserver<T, U> f37650a;

        public TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver<T, U> timeoutMainMaybeObserver) {
            this.f37650a = timeoutMainMaybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(Object obj) {
            this.f37650a.m5207b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37650a.m5206b(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37650a.m5207b();
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        TimeoutMainMaybeObserver timeoutMainMaybeObserver = new TimeoutMainMaybeObserver(maybeObserver, this.f37644c);
        maybeObserver.mo4502a(timeoutMainMaybeObserver);
        this.f37643b.mo5723a(timeoutMainMaybeObserver.f37647b);
        this.f37375a.mo5723a(timeoutMainMaybeObserver);
    }

    /* loaded from: classes2.dex */
    static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37646a;

        /* renamed from: b */
        public final TimeoutOtherMaybeObserver<T, U> f37647b = new TimeoutOtherMaybeObserver<>(this);

        /* renamed from: c */
        public final MaybeSource<? extends T> f37648c;

        /* renamed from: d */
        public final TimeoutFallbackMaybeObserver<T> f37649d;

        public TimeoutMainMaybeObserver(MaybeObserver<? super T> maybeObserver, MaybeSource<? extends T> maybeSource) {
            this.f37646a = maybeObserver;
            this.f37648c = maybeSource;
            this.f37649d = maybeSource != null ? new TimeoutFallbackMaybeObserver<>(maybeObserver) : null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            DisposableHelper.m5617a(this.f37647b);
            TimeoutFallbackMaybeObserver<T> timeoutFallbackMaybeObserver = this.f37649d;
            if (timeoutFallbackMaybeObserver != null) {
                DisposableHelper.m5617a(timeoutFallbackMaybeObserver);
            }
        }

        /* renamed from: b */
        public void m5206b(Throwable th) {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                this.f37646a.mo4500a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            DisposableHelper.m5617a(this.f37647b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37646a.mo4496c(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        /* renamed from: b */
        public void m5207b() {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                MaybeSource<? extends T> maybeSource = this.f37648c;
                if (maybeSource == null) {
                    this.f37646a.mo4500a(new TimeoutException());
                } else {
                    maybeSource.mo5723a(this.f37649d);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            DisposableHelper.m5617a(this.f37647b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37646a.mo4497c();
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
            DisposableHelper.m5617a(this.f37647b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37646a.mo4500a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }
}
