package io.reactivex;

import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p468c.AbstractC17772f;

/* renamed from: io.reactivex.s */
/* loaded from: classes.dex */
public interface AbstractC18573s<T> {
    boolean isDisposed();

    void onComplete();

    void onError(@AbstractC17758e Throwable th);

    void onSuccess(@AbstractC17758e T t);

    void setCancellable(@AbstractC17759f AbstractC17772f fVar);

    void setDisposable(@AbstractC17759f AbstractC17789b bVar);

    @AbstractC17757d
    boolean tryOnError(@AbstractC17758e Throwable th);
}
