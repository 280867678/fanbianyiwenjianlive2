package io1.reactivex;

import io1.reactivex.functions.Cancellable;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.n */
/* loaded from: classes2.dex */
public interface ObservableEmitter<T> extends Emitter<T> {
    boolean isDisposed();

    void setCancellable(Cancellable dVar);

    void setDisposable(Disposable bVar);
}
