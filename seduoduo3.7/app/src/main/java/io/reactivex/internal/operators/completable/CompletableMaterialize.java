package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

@Experimental
/* loaded from: classes2.dex */
public final class CompletableMaterialize<T> extends Single<Notification<T>> {

    /* renamed from: a */
    public final Completable f35766a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Notification<T>> singleObserver) {
        this.f35766a.mo5750a(new MaterializeSingleObserver(singleObserver));
    }
}
