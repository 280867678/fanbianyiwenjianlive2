package io.reactivex;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;

/* renamed from: io.reactivex.ag */
/* loaded from: classes3.dex */
public interface AbstractC17742ag<T> {
    void onComplete();

    void onError(@AbstractC17758e Throwable th);

    void onNext(@AbstractC17758e T t);

    void onSubscribe(@AbstractC17758e AbstractC17789b bVar);
}
