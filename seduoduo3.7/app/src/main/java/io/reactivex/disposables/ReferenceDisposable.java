package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class ReferenceDisposable<T> extends AtomicReference<T> implements Disposable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferenceDisposable(T t) {
        super(t);
        ObjectHelper.m5573a((Object) t, "value is null");
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        T andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            mo5637a(andSet);
        }
    }

    /* renamed from: a */
    public abstract void mo5637a(@NonNull T t);

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return get() == null;
    }
}
