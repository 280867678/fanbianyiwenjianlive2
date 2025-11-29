package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.disposables.EmptyDisposable;

/* loaded from: classes2.dex */
public final class SingleNever extends Single<Object> {

    /* renamed from: a */
    public static final Single<Object> f39519a = new SingleNever();

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Object> singleObserver) {
        singleObserver.mo4477a(EmptyDisposable.NEVER);
    }
}
