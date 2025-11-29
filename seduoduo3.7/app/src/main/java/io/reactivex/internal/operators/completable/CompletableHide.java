package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class CompletableHide extends Completable {

    /* renamed from: a */
    public final CompletableSource f35761a;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35761a.mo5750a(new HideCompletableObserver(completableObserver));
    }

    /* loaded from: classes2.dex */
    static final class HideCompletableObserver implements CompletableObserver, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35762a;

        /* renamed from: b */
        public Disposable f35763b;

        public HideCompletableObserver(CompletableObserver completableObserver) {
            this.f35762a = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35763b.mo124a();
            this.f35763b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            this.f35762a.mo4503c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35763b.mo123d();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f35763b, disposable)) {
                this.f35763b = disposable;
                this.f35762a.mo4508a(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35762a.mo4506a(th);
        }
    }
}
