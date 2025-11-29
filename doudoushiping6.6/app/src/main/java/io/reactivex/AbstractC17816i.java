package io.reactivex;

import io.reactivex.annotations.AbstractC17758e;

/* renamed from: io.reactivex.i */
/* loaded from: classes.dex */
public interface AbstractC17816i<T> {
    void onComplete();

    void onError(@AbstractC17758e Throwable th);

    void onNext(@AbstractC17758e T t);
}
