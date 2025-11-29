package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposables;

/* loaded from: classes2.dex */
public final class SingleJust<T> extends Single<T> {

    /* renamed from: a */
    public final T f39511a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        singleObserver.mo4477a(Disposables.m5642a());
        singleObserver.mo4472c((T) this.f39511a);
    }
}
