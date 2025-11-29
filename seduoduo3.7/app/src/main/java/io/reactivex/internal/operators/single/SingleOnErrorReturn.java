package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;

/* loaded from: classes2.dex */
public final class SingleOnErrorReturn<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<? extends T> f39526a;

    /* renamed from: b */
    public final Function<? super Throwable, ? extends T> f39527b;

    /* renamed from: c */
    public final T f39528c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39526a.mo5655a(new OnErrorReturn(singleObserver));
    }

    /* loaded from: classes2.dex */
    final class OnErrorReturn implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super T> f39529a;

        public OnErrorReturn(SingleObserver<? super T> singleObserver) {
            this.f39529a = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            T apply;
            SingleOnErrorReturn singleOnErrorReturn = SingleOnErrorReturn.this;
            Function<? super Throwable, ? extends T> function = singleOnErrorReturn.f39527b;
            if (function != null) {
                try {
                    apply = function.apply(th);
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    this.f39529a.mo4475a(new CompositeException(th, th2));
                    return;
                }
            } else {
                apply = singleOnErrorReturn.f39528c;
            }
            if (apply == null) {
                NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                nullPointerException.initCause(th);
                this.f39529a.mo4475a(nullPointerException);
                return;
            }
            this.f39529a.mo4472c(apply);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39529a.mo4472c(t);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39529a.mo4477a(disposable);
        }
    }
}
