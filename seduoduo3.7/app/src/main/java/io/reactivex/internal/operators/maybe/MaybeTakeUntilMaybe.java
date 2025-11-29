package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeTakeUntilMaybe<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final MaybeSource<U> f37635b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        TakeUntilMainMaybeObserver takeUntilMainMaybeObserver = new TakeUntilMainMaybeObserver(maybeObserver);
        maybeObserver.mo4502a(takeUntilMainMaybeObserver);
        this.f37635b.mo5723a(takeUntilMainMaybeObserver.f37637b);
        this.f37375a.mo5723a(takeUntilMainMaybeObserver);
    }

    /* loaded from: classes2.dex */
    static final class TakeUntilMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37636a;

        /* renamed from: b */
        public final TakeUntilOtherMaybeObserver<U> f37637b = new TakeUntilOtherMaybeObserver<>(this);

        /* loaded from: classes2.dex */
        static final class TakeUntilOtherMaybeObserver<U> extends AtomicReference<Disposable> implements MaybeObserver<U> {

            /* renamed from: a */
            public final TakeUntilMainMaybeObserver<?, U> f37638a;

            public TakeUntilOtherMaybeObserver(TakeUntilMainMaybeObserver<?, U> takeUntilMainMaybeObserver) {
                this.f37638a = takeUntilMainMaybeObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(Object obj) {
                this.f37638a.m5211b();
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f37638a.m5210b(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f37638a.m5211b();
            }
        }

        public TakeUntilMainMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.f37636a = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            DisposableHelper.m5617a(this.f37637b);
        }

        /* renamed from: b */
        public void m5210b(Throwable th) {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                this.f37636a.mo4500a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            DisposableHelper.m5617a(this.f37637b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37636a.mo4496c(t);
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
            DisposableHelper.m5617a(this.f37637b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37636a.mo4500a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        /* renamed from: b */
        public void m5211b() {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                this.f37636a.mo4497c();
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            DisposableHelper.m5617a(this.f37637b);
            if (getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.f37636a.mo4497c();
            }
        }
    }
}
