package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* loaded from: classes2.dex */
public final class SingleDoOnError<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39428a;

    /* renamed from: b */
    public final Consumer<? super Throwable> f39429b;

    /* loaded from: classes2.dex */
    final class DoOnError implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super T> f39430a;

        public DoOnError(SingleObserver<? super T> singleObserver) {
            this.f39430a = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39430a.mo4477a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39430a.mo4472c(t);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            try {
                SingleDoOnError.this.f39429b.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f39430a.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39428a.mo5655a(new DoOnError(singleObserver));
    }
}
