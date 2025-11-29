package p114io.reactivex;

import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Cancellable;

/* renamed from: io.reactivex.ObservableEmitter */
public interface ObservableEmitter<T> extends Emitter<T> {
    boolean isDisposed();

    void setCancellable(Cancellable cancellable);

    void setDisposable(Disposable disposable);
}
