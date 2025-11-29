package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;

/* loaded from: classes2.dex */
public final class ObservableCountSingle<T> extends Single<Long> implements FuseToObservable<Long> {

    /* renamed from: a */
    public final ObservableSource<T> f38171a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Long> singleObserver) {
        this.f38171a.mo4970a(new CountObserver(singleObserver));
    }

    /* loaded from: classes2.dex */
    static final class CountObserver implements Observer<Object>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Long> f38172a;

        /* renamed from: b */
        public Disposable f38173b;

        /* renamed from: c */
        public long f38174c;

        public CountObserver(SingleObserver<? super Long> singleObserver) {
            this.f38172a = singleObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38173b, disposable)) {
                this.f38173b = disposable;
                this.f38172a.mo4477a(this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38173b = DisposableHelper.DISPOSED;
            this.f38172a.mo4472c(Long.valueOf(this.f38174c));
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38173b.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38173b.mo124a();
            this.f38173b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
            this.f38174c++;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38173b = DisposableHelper.DISPOSED;
            this.f38172a.mo4475a(th);
        }
    }
}
