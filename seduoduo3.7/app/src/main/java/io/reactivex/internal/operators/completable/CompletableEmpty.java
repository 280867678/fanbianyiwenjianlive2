package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* loaded from: classes2.dex */
public final class CompletableEmpty extends Completable {

    /* renamed from: a */
    public static final Completable f35747a = new CompletableEmpty();

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        EmptyDisposable.m5611a(completableObserver);
    }
}
