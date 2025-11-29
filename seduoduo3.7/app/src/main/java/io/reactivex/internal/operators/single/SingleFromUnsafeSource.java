package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;

/* loaded from: classes2.dex */
public final class SingleFromUnsafeSource<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f39499a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f39499a.mo5655a(singleObserver);
    }
}
