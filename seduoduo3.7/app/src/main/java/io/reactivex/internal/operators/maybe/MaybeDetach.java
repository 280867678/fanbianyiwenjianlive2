package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class MaybeDetach<T> extends AbstractMaybeWithUpstream<T, T> {
    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new DetachMaybeObserver(maybeObserver));
    }

    /* loaded from: classes2.dex */
    static final class DetachMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public MaybeObserver<? super T> f37454a;

        /* renamed from: b */
        public Disposable f37455b;

        public DetachMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.f37454a = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37454a = null;
            this.f37455b.mo124a();
            this.f37455b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37455b = DisposableHelper.DISPOSED;
            MaybeObserver<? super T> maybeObserver = this.f37454a;
            if (maybeObserver != null) {
                this.f37454a = null;
                maybeObserver.mo4496c(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37455b.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37455b, disposable)) {
                this.f37455b = disposable;
                this.f37454a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37455b = DisposableHelper.DISPOSED;
            MaybeObserver<? super T> maybeObserver = this.f37454a;
            if (maybeObserver != null) {
                this.f37454a = null;
                maybeObserver.mo4497c();
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37455b = DisposableHelper.DISPOSED;
            MaybeObserver<? super T> maybeObserver = this.f37454a;
            if (maybeObserver != null) {
                this.f37454a = null;
                maybeObserver.mo4500a(th);
            }
        }
    }
}
