package io.reactivex.disposables;

import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public abstract class ReferenceDisposable<T> extends AtomicReference<T> implements Disposable {
    public static final long serialVersionUID = 6537757548749041217L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferenceDisposable(T t) {
        super(t);
        ObjectHelper.m694a((Object) t, "value is null");
    }

    @Override // p481f.p482a.p507y.Disposable
    public final void dispose() {
        T andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            onDisposed(andSet);
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public final boolean isDisposed() {
        return get() == null;
    }

    public abstract void onDisposed(T t);
}
