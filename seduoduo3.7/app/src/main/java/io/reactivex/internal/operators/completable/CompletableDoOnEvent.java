package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* loaded from: classes2.dex */
public final class CompletableDoOnEvent extends Completable {

    /* renamed from: a */
    public final CompletableSource f35744a;

    /* renamed from: b */
    public final Consumer<? super Throwable> f35745b;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35744a.mo5750a(new DoOnEvent(completableObserver));
    }

    /* loaded from: classes2.dex */
    final class DoOnEvent implements CompletableObserver {

        /* renamed from: a */
        public final CompletableObserver f35746a;

        public DoOnEvent(CompletableObserver completableObserver) {
            this.f35746a = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            try {
                CompletableDoOnEvent.this.f35745b.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f35746a.mo4506a(th);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            try {
                CompletableDoOnEvent.this.f35745b.accept(null);
                this.f35746a.mo4503c();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f35746a.mo4506a(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            this.f35746a.mo4508a(disposable);
        }
    }
}
