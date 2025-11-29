package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;

/* loaded from: classes2.dex */
public final class SingleContains<T> extends Single<Boolean> {

    /* renamed from: a */
    public final SingleSource<T> f39366a;

    /* renamed from: b */
    public final Object f39367b;

    /* renamed from: c */
    public final BiPredicate<Object, Object> f39368c;

    /* loaded from: classes2.dex */
    final class ContainsSingleObserver implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f39369a;

        public ContainsSingleObserver(SingleObserver<? super Boolean> singleObserver) {
            this.f39369a = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39369a.mo4477a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                this.f39369a.mo4472c(Boolean.valueOf(SingleContains.this.f39368c.test(t, SingleContains.this.f39367b)));
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39369a.mo4475a(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39369a.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        this.f39366a.mo5655a(new ContainsSingleObserver(singleObserver));
    }
}
