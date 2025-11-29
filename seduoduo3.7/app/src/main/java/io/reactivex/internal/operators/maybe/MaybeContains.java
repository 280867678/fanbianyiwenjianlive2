package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

/* loaded from: classes2.dex */
public final class MaybeContains<T> extends Single<Boolean> implements HasUpstreamMaybeSource<T> {

    /* renamed from: a */
    public final MaybeSource<T> f37416a;

    /* renamed from: b */
    public final Object f37417b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        this.f37416a.mo5723a(new ContainsMaybeObserver(singleObserver, this.f37417b));
    }

    /* loaded from: classes2.dex */
    static final class ContainsMaybeObserver implements MaybeObserver<Object>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f37418a;

        /* renamed from: b */
        public final Object f37419b;

        /* renamed from: c */
        public Disposable f37420c;

        public ContainsMaybeObserver(SingleObserver<? super Boolean> singleObserver, Object obj) {
            this.f37418a = singleObserver;
            this.f37419b = obj;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37420c.mo124a();
            this.f37420c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(Object obj) {
            this.f37420c = DisposableHelper.DISPOSED;
            this.f37418a.mo4472c(Boolean.valueOf(ObjectHelper.m5574a(obj, this.f37419b)));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37420c.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37420c, disposable)) {
                this.f37420c = disposable;
                this.f37418a.mo4477a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37420c = DisposableHelper.DISPOSED;
            this.f37418a.mo4472c(false);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37420c = DisposableHelper.DISPOSED;
            this.f37418a.mo4475a(th);
        }
    }
}
