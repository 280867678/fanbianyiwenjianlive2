package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public final class SequentialDisposable extends AtomicReference<Disposable> implements Disposable {
    public static final long serialVersionUID = -754898800686245608L;

    public SequentialDisposable() {
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean replace(Disposable bVar) {
        return DisposableHelper.replace(this, bVar);
    }

    public boolean update(Disposable bVar) {
        return DisposableHelper.set(this, bVar);
    }

    public SequentialDisposable(Disposable bVar) {
        lazySet(bVar);
    }
}
