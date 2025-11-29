package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;

/* loaded from: classes2.dex */
public final class SingleDoOnTerminate<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39442a;

    /* renamed from: b */
    public final Action f39443b;

    /* loaded from: classes2.dex */
    final class DoOnTerminate implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super T> f39444a;

        public DoOnTerminate(SingleObserver<? super T> singleObserver) {
            this.f39444a = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39444a.mo4477a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                SingleDoOnTerminate.this.f39443b.run();
                this.f39444a.mo4472c(t);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39444a.mo4475a(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            try {
                SingleDoOnTerminate.this.f39443b.run();
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f39444a.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39442a.mo5655a(new DoOnTerminate(singleObserver));
    }
}
