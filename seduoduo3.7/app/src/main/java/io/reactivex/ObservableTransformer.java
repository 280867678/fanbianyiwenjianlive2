package io.reactivex;

import io.reactivex.annotations.NonNull;

/* loaded from: classes2.dex */
public interface ObservableTransformer<Upstream, Downstream> {
    @NonNull
    /* renamed from: a */
    ObservableSource<Downstream> mo5672a(@NonNull Observable<Upstream> observable);
}
