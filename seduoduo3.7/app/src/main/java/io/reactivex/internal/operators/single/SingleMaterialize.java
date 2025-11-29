package io.reactivex.internal.operators.single;

import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

@Experimental
/* loaded from: classes2.dex */
public final class SingleMaterialize<T> extends Single<Notification<T>> {

    /* renamed from: a */
    public final Single<T> f39518a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Notification<T>> singleObserver) {
        this.f39518a.mo5655a(new MaterializeSingleObserver(singleObserver));
    }
}
