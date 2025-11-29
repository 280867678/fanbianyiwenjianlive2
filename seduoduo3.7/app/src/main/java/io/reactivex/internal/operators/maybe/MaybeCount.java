package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

/* loaded from: classes2.dex */
public final class MaybeCount<T> extends Single<Long> implements HasUpstreamMaybeSource<T> {

    /* renamed from: a */
    public final MaybeSource<T> f37421a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Long> singleObserver) {
        this.f37421a.mo5723a(new CountMaybeObserver(singleObserver));
    }

    /* loaded from: classes2.dex */
    static final class CountMaybeObserver implements MaybeObserver<Object>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Long> f37422a;

        /* renamed from: b */
        public Disposable f37423b;

        public CountMaybeObserver(SingleObserver<? super Long> singleObserver) {
            this.f37422a = singleObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37423b, disposable)) {
                this.f37423b = disposable;
                this.f37422a.mo4477a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(Object obj) {
            this.f37423b = DisposableHelper.DISPOSED;
            this.f37422a.mo4472c(1L);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37423b.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37423b = DisposableHelper.DISPOSED;
            this.f37422a.mo4472c(0L);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37423b = DisposableHelper.DISPOSED;
            this.f37422a.mo4475a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37423b.mo124a();
            this.f37423b = DisposableHelper.DISPOSED;
        }
    }
}
