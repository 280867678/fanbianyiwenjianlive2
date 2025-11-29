package io.reactivex.internal.disposables;

import f.a.a0.d;
import f.a.y.b;
import f.a.z.a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CancellableDisposable extends AtomicReference<d> implements b {
    public static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(d dVar) {
        super(dVar);
    }

    @Override // f.a.y.b
    public void dispose() {
        d andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e2) {
                a.b(e2);
                f.a.e0.a.b(e2);
            }
        }
    }

    @Override // f.a.y.b
    public boolean isDisposed() {
        return get() == null;
    }
}
