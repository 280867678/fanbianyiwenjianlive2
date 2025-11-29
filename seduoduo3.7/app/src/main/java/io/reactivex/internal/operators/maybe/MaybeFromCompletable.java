package io.reactivex.internal.operators.maybe;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamCompletableSource;

/* loaded from: classes2.dex */
public final class MaybeFromCompletable<T> extends Maybe<T> implements HasUpstreamCompletableSource {

    /* renamed from: a */
    public final CompletableSource f37546a;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37546a.mo5750a(new FromCompletableObserver(maybeObserver));
    }

    /* loaded from: classes2.dex */
    static final class FromCompletableObserver<T> implements CompletableObserver, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37547a;

        /* renamed from: b */
        public Disposable f37548b;

        public FromCompletableObserver(MaybeObserver<? super T> maybeObserver) {
            this.f37547a = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37548b.mo124a();
            this.f37548b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            this.f37548b = DisposableHelper.DISPOSED;
            this.f37547a.mo4497c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37548b.mo123d();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37548b, disposable)) {
                this.f37548b = disposable;
                this.f37547a.mo4502a(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f37548b = DisposableHelper.DISPOSED;
            this.f37547a.mo4500a(th);
        }
    }
}
