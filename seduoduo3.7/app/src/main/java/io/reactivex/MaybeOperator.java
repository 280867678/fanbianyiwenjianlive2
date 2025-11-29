package io.reactivex;

import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public interface MaybeOperator<Downstream, Upstream> {
    @NonNull
    /* renamed from: a */
    MaybeObserver<? super Upstream> m5724a(@NonNull MaybeObserver<? super Downstream> maybeObserver) throws Exception;
}
