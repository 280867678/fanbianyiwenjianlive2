package io.reactivex.observers;

import io.reactivex.AbstractC18584t;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C18525f;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.observers.c */
/* loaded from: classes.dex */
public abstract class AbstractC18551c<T> implements AbstractC17789b, AbstractC18584t<T> {

    /* renamed from: a */
    final AtomicReference<AbstractC17789b> f59030a = new AtomicReference<>();

    /* renamed from: a */
    protected void m15953a() {
    }

    @Override // io.reactivex.AbstractC18584t
    public final void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
        if (C18525f.m16565a(this.f59030a, bVar, getClass())) {
            m15953a();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return this.f59030a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        DisposableHelper.dispose(this.f59030a);
    }
}
