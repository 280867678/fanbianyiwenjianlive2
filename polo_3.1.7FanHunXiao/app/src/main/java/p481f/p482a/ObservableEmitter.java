package p481f.p482a;

import p481f.p482a.p483a0.Cancellable;
import p481f.p482a.p507y.Disposable;

/* renamed from: f.a.n */
/* loaded from: classes2.dex */
public interface ObservableEmitter<T> extends Emitter<T> {
    boolean isDisposed();

    void setCancellable(Cancellable dVar);

    void setDisposable(Disposable bVar);
}
