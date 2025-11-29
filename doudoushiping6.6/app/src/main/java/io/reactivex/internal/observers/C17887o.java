package io.reactivex.internal.observers;

import io.reactivex.AbstractC17751al;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.observers.o */
/* loaded from: classes.dex */
public final class C17887o<T> implements AbstractC17751al<T> {

    /* renamed from: a */
    final AtomicReference<AbstractC17789b> f56568a;

    /* renamed from: b */
    final AbstractC17751al<? super T> f56569b;

    public C17887o(AtomicReference<AbstractC17789b> atomicReference, AbstractC17751al<? super T> alVar) {
        this.f56568a = atomicReference;
        this.f56569b = alVar;
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSubscribe(AbstractC17789b bVar) {
        DisposableHelper.replace(this.f56568a, bVar);
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSuccess(T t) {
        this.f56569b.onSuccess(t);
    }

    @Override // io.reactivex.AbstractC17751al
    public void onError(Throwable th) {
        this.f56569b.onError(th);
    }
}
