package io.reactivex;

import io.reactivex.disposables.b;

/* compiled from: ObservableEmitter.java */
/* loaded from: classes2.dex */
public interface p<T> extends e<T> {
    boolean isDisposed();

    void setCancellable(es esVar);

    void setDisposable(b bVar);
}
