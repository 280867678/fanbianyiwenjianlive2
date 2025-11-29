package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

@Experimental
/* loaded from: classes2.dex */
public final class MaybeMaterialize<T> extends Single<Notification<T>> {

    /* renamed from: a */
    public final Maybe<T> f37574a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Notification<T>> singleObserver) {
        this.f37574a.mo5723a(new MaterializeSingleObserver(singleObserver));
    }
}
