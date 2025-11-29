package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.functions.Cancellable;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class CancellableDisposable extends AtomicReference<Cancellable> implements Disposable {
    public static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(Cancellable dVar) {
        super(dVar);
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        Cancellable andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e) {
                Exceptions.m440b(e);
                RxJavaPlugins.m586b(e);
            }
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return get() == null;
    }
}
