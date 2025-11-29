package io.reactivex.internal.disposables;

import io.reactivex.disposables.AbstractC17789b;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class SequentialDisposable extends AtomicReference<AbstractC17789b> implements AbstractC17789b {
    private static final long serialVersionUID = -754898800686245608L;

    public SequentialDisposable() {
    }

    public SequentialDisposable(AbstractC17789b bVar) {
        lazySet(bVar);
    }

    public boolean update(AbstractC17789b bVar) {
        return DisposableHelper.set(this, bVar);
    }

    public boolean replace(AbstractC17789b bVar) {
        return DisposableHelper.replace(this, bVar);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }
}
