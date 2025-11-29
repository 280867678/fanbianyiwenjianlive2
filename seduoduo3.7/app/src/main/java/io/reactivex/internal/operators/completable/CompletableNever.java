package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* loaded from: classes2.dex */
public final class CompletableNever extends Completable {

    /* renamed from: a */
    public static final Completable f35790a = new CompletableNever();

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        completableObserver.mo4508a(EmptyDisposable.NEVER);
    }
}
