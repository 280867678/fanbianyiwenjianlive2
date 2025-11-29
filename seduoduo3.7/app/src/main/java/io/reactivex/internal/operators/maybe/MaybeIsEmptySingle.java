package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToMaybe;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

/* loaded from: classes2.dex */
public final class MaybeIsEmptySingle<T> extends Single<Boolean> implements HasUpstreamMaybeSource<T>, FuseToMaybe<Boolean> {

    /* renamed from: a */
    public final MaybeSource<T> f37565a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        this.f37565a.mo5723a(new IsEmptyMaybeObserver(singleObserver));
    }

    /* loaded from: classes2.dex */
    static final class IsEmptyMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f37566a;

        /* renamed from: b */
        public Disposable f37567b;

        public IsEmptyMaybeObserver(SingleObserver<? super Boolean> singleObserver) {
            this.f37566a = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37567b.mo124a();
            this.f37567b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37567b = DisposableHelper.DISPOSED;
            this.f37566a.mo4472c(false);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37567b.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37567b, disposable)) {
                this.f37567b = disposable;
                this.f37566a.mo4477a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37567b = DisposableHelper.DISPOSED;
            this.f37566a.mo4472c(true);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37567b = DisposableHelper.DISPOSED;
            this.f37566a.mo4475a(th);
        }
    }
}
