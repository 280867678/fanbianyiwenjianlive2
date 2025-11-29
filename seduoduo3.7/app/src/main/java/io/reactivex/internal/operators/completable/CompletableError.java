package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* loaded from: classes2.dex */
public final class CompletableError extends Completable {

    /* renamed from: a */
    public final Throwable f35748a;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        EmptyDisposable.m5608a(this.f35748a, completableObserver);
    }
}
