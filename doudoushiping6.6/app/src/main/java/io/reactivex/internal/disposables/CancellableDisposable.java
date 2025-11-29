package io.reactivex.internal.disposables;

import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p468c.AbstractC17772f;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CancellableDisposable extends AtomicReference<AbstractC17772f> implements AbstractC17789b {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(AbstractC17772f fVar) {
        super(fVar);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return get() == null;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        AbstractC17772f andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.mo17150a();
            } catch (Exception e) {
                C17797a.m17024b(e);
                C17793a.m17090a(e);
            }
        }
    }
}
