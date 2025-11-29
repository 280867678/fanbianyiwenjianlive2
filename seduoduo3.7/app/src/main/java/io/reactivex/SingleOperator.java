package io.reactivex;

import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public interface SingleOperator<Downstream, Upstream> {
    @NonNull
    /* renamed from: a */
    SingleObserver<? super Upstream> m5656a(@NonNull SingleObserver<? super Downstream> singleObserver) throws Exception;
}
