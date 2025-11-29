package io.reactivex.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C18525f;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.observers.d */
/* loaded from: classes.dex */
public abstract class AbstractC18552d<T> implements AbstractC17742ag<T>, AbstractC17789b {

    /* renamed from: s */
    final AtomicReference<AbstractC17789b> f59031s = new AtomicReference<>();

    protected void onStart() {
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
        if (C18525f.m16565a(this.f59031s, bVar, getClass())) {
            onStart();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return this.f59031s.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        DisposableHelper.dispose(this.f59031s);
    }
}
