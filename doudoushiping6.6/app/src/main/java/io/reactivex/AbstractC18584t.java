package io.reactivex;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;

/* renamed from: io.reactivex.t */
/* loaded from: classes3.dex */
public interface AbstractC18584t<T> {
    void onComplete();

    void onError(@AbstractC17758e Throwable th);

    void onSubscribe(@AbstractC17758e AbstractC17789b bVar);

    void onSuccess(@AbstractC17758e T t);
}
