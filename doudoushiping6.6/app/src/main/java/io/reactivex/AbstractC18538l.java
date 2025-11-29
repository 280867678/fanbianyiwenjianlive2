package io.reactivex;

import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p468c.AbstractC17772f;

/* renamed from: io.reactivex.l */
/* loaded from: classes.dex */
public interface AbstractC18538l<T> extends AbstractC17816i<T> {
    boolean isCancelled();

    long requested();

    @AbstractC17758e
    AbstractC18538l<T> serialize();

    void setCancellable(@AbstractC17759f AbstractC17772f fVar);

    void setDisposable(@AbstractC17759f AbstractC17789b bVar);

    @AbstractC17757d
    boolean tryOnError(@AbstractC17758e Throwable th);
}
