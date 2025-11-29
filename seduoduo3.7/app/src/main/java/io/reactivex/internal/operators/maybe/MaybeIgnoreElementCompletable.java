package io.reactivex.internal.operators.maybe;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToMaybe;

/* loaded from: classes2.dex */
public final class MaybeIgnoreElementCompletable<T> extends Completable implements FuseToMaybe<T> {

    /* renamed from: a */
    public final MaybeSource<T> f37560a;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f37560a.mo5723a(new IgnoreMaybeObserver(completableObserver));
    }

    /* loaded from: classes2.dex */
    static final class IgnoreMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final CompletableObserver f37561a;

        /* renamed from: b */
        public Disposable f37562b;

        public IgnoreMaybeObserver(CompletableObserver completableObserver) {
            this.f37561a = completableObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37562b, disposable)) {
                this.f37562b = disposable;
                this.f37561a.mo4508a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37562b = DisposableHelper.DISPOSED;
            this.f37561a.mo4503c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37562b.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37562b = DisposableHelper.DISPOSED;
            this.f37561a.mo4503c();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37562b = DisposableHelper.DISPOSED;
            this.f37561a.mo4506a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37562b.mo124a();
            this.f37562b = DisposableHelper.DISPOSED;
        }
    }
}
