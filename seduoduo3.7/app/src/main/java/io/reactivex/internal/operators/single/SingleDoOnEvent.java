package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;

/* loaded from: classes2.dex */
public final class SingleDoOnEvent<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39431a;

    /* renamed from: b */
    public final BiConsumer<? super T, ? super Throwable> f39432b;

    /* loaded from: classes2.dex */
    final class DoOnEvent implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super T> f39433a;

        public DoOnEvent(SingleObserver<? super T> singleObserver) {
            this.f39433a = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39433a.mo4477a(disposable);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            try {
                SingleDoOnEvent.this.f39432b.accept(t, null);
                this.f39433a.mo4472c(t);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39433a.mo4475a(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            try {
                SingleDoOnEvent.this.f39432b.accept(null, th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f39433a.mo4475a(th);
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39431a.mo5655a(new DoOnEvent(singleObserver));
    }
}
