package io.reactivex;

import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public interface ObservableOperator<Downstream, Upstream> {
    @NonNull
    /* renamed from: a */
    Observer<? super Upstream> m5673a(@NonNull Observer<? super Downstream> observer) throws Exception;
}
