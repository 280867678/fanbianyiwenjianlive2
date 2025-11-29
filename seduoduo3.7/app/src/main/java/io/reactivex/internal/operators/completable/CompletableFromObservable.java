package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public final class CompletableFromObservable<T> extends Completable {

    /* renamed from: a */
    public final ObservableSource<T> f35752a;

    /* loaded from: classes2.dex */
    static final class CompletableFromObservableObserver<T> implements Observer<T> {

        /* renamed from: a */
        public final CompletableObserver f35753a;

        public CompletableFromObservableObserver(CompletableObserver completableObserver) {
            this.f35753a = completableObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f35753a.mo4508a(disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f35753a.mo4503c();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f35753a.mo4506a(th);
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35752a.mo4970a(new CompletableFromObservableObserver(completableObserver));
    }
}
