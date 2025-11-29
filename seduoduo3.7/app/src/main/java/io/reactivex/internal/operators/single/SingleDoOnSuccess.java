package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* loaded from: classes2.dex */
public final class SingleDoOnSuccess<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39439a;

    /* renamed from: b */
    public final Consumer<? super T> f39440b;

    /* loaded from: classes2.dex */
    final class DoOnSuccess implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super T> f39441a;

        public DoOnSuccess(SingleObserver<? super T> singleObserver) {
            this.f39441a = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39441a.mo4477a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                SingleDoOnSuccess.this.f39440b.accept(t);
                this.f39441a.mo4472c(t);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39441a.mo4475a(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39441a.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39439a.mo5655a(new DoOnSuccess(singleObserver));
    }
}
