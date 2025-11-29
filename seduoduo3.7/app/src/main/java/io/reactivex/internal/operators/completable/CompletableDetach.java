package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class CompletableDetach extends Completable {

    /* renamed from: a */
    public final CompletableSource f35730a;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35730a.mo5750a(new DetachCompletableObserver(completableObserver));
    }

    /* loaded from: classes2.dex */
    static final class DetachCompletableObserver implements CompletableObserver, Disposable {

        /* renamed from: a */
        public CompletableObserver f35731a;

        /* renamed from: b */
        public Disposable f35732b;

        public DetachCompletableObserver(CompletableObserver completableObserver) {
            this.f35731a = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35731a = null;
            this.f35732b.mo124a();
            this.f35732b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            this.f35732b = DisposableHelper.DISPOSED;
            CompletableObserver completableObserver = this.f35731a;
            if (completableObserver != null) {
                this.f35731a = null;
                completableObserver.mo4503c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35732b.mo123d();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f35732b, disposable)) {
                this.f35732b = disposable;
                this.f35731a.mo4508a(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35732b = DisposableHelper.DISPOSED;
            CompletableObserver completableObserver = this.f35731a;
            if (completableObserver != null) {
                this.f35731a = null;
                completableObserver.mo4506a(th);
            }
        }
    }
}
