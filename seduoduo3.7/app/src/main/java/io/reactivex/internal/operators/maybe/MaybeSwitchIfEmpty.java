package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class MaybeSwitchIfEmpty<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final MaybeSource<? extends T> f37624b;

    /* loaded from: classes2.dex */
    static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37625a;

        /* renamed from: b */
        public final MaybeSource<? extends T> f37626b;

        /* loaded from: classes2.dex */
        static final class OtherMaybeObserver<T> implements MaybeObserver<T> {

            /* renamed from: a */
            public final MaybeObserver<? super T> f37627a;

            /* renamed from: b */
            public final AtomicReference<Disposable> f37628b;

            public OtherMaybeObserver(MaybeObserver<? super T> maybeObserver, AtomicReference<Disposable> atomicReference) {
                this.f37627a = maybeObserver;
                this.f37628b = atomicReference;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this.f37628b, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(T t) {
                this.f37627a.mo4496c(t);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f37627a.mo4500a(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f37627a.mo4497c();
            }
        }

        public SwitchIfEmptyMaybeObserver(MaybeObserver<? super T> maybeObserver, MaybeSource<? extends T> maybeSource) {
            this.f37625a = maybeObserver;
            this.f37626b = maybeSource;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37625a.mo4496c(t);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                this.f37625a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            Disposable disposable = get();
            if (disposable != DisposableHelper.DISPOSED && compareAndSet(disposable, null)) {
                this.f37626b.mo5723a(new OtherMaybeObserver(this.f37625a, this));
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37625a.mo4500a(th);
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new SwitchIfEmptyMaybeObserver(maybeObserver, this.f37624b));
    }
}
