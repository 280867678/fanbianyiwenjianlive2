package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class SingleDoOnSubscribe<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39434a;

    /* renamed from: b */
    public final Consumer<? super Disposable> f39435b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39434a.mo5655a(new DoOnSubscribeSingleObserver(singleObserver, this.f39435b));
    }

    /* loaded from: classes2.dex */
    static final class DoOnSubscribeSingleObserver<T> implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super T> f39436a;

        /* renamed from: b */
        public final Consumer<? super Disposable> f39437b;

        /* renamed from: c */
        public boolean f39438c;

        public DoOnSubscribeSingleObserver(SingleObserver<? super T> singleObserver, Consumer<? super Disposable> consumer) {
            this.f39436a = singleObserver;
            this.f39437b = consumer;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            try {
                this.f39437b.accept(disposable);
                this.f39436a.mo4477a(disposable);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39438c = true;
                disposable.mo124a();
                EmptyDisposable.m5605a(th, this.f39436a);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            if (!this.f39438c) {
                this.f39436a.mo4472c(t);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            if (this.f39438c) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f39436a.mo4475a(th);
            }
        }
    }
}
