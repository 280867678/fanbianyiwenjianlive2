package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;

/* loaded from: classes2.dex */
public final class CompletableOnErrorComplete extends Completable {

    /* renamed from: a */
    public final CompletableSource f35796a;

    /* renamed from: b */
    public final Predicate<? super Throwable> f35797b;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35796a.mo5750a(new OnError(completableObserver));
    }

    /* loaded from: classes2.dex */
    final class OnError implements CompletableObserver {

        /* renamed from: a */
        public final CompletableObserver f35798a;

        public OnError(CompletableObserver completableObserver) {
            this.f35798a = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            try {
                if (CompletableOnErrorComplete.this.f35797b.test(th)) {
                    this.f35798a.mo4503c();
                } else {
                    this.f35798a.mo4506a(th);
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f35798a.mo4506a(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            this.f35798a.mo4503c();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35798a.mo4508a(disposable);
        }
    }
}
