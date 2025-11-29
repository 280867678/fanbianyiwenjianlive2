package io.reactivex.observers;

import io.reactivex.AbstractC17785d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C18525f;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.observers.b */
/* loaded from: classes.dex */
public abstract class AbstractC18550b implements AbstractC17785d, AbstractC17789b {

    /* renamed from: a */
    final AtomicReference<AbstractC17789b> f59029a = new AtomicReference<>();

    /* renamed from: a */
    protected void m15954a() {
    }

    @Override // io.reactivex.AbstractC17785d
    public final void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
        if (C18525f.m16565a(this.f59029a, bVar, getClass())) {
            m15954a();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return this.f59029a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        DisposableHelper.dispose(this.f59029a);
    }
}
