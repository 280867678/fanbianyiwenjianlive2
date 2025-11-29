package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes2.dex */
public final class SingleDetach<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39406a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39406a.mo5655a(new DetachSingleObserver(singleObserver));
    }

    /* loaded from: classes2.dex */
    static final class DetachSingleObserver<T> implements SingleObserver<T>, Disposable {

        /* renamed from: a */
        public SingleObserver<? super T> f39407a;

        /* renamed from: b */
        public Disposable f39408b;

        public DetachSingleObserver(SingleObserver<? super T> singleObserver) {
            this.f39407a = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39407a = null;
            this.f39408b.mo124a();
            this.f39408b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39408b = DisposableHelper.DISPOSED;
            SingleObserver<? super T> singleObserver = this.f39407a;
            if (singleObserver != null) {
                this.f39407a = null;
                singleObserver.mo4472c(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39408b.mo123d();
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39408b, disposable)) {
                this.f39408b = disposable;
                this.f39407a.mo4477a(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39408b = DisposableHelper.DISPOSED;
            SingleObserver<? super T> singleObserver = this.f39407a;
            if (singleObserver != null) {
                this.f39407a = null;
                singleObserver.mo4475a(th);
            }
        }
    }
}
