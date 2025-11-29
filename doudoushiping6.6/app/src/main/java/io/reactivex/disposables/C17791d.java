package io.reactivex.disposables;

import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.disposables.d */
/* loaded from: classes.dex */
public final class C17791d implements AbstractC17789b {

    /* renamed from: a */
    final AtomicReference<AbstractC17789b> f56403a;

    public C17791d() {
        this.f56403a = new AtomicReference<>();
    }

    public C17791d(@AbstractC17759f AbstractC17789b bVar) {
        this.f56403a = new AtomicReference<>(bVar);
    }

    /* renamed from: a */
    public boolean m17120a(@AbstractC17759f AbstractC17789b bVar) {
        return DisposableHelper.set(this.f56403a, bVar);
    }

    /* renamed from: b */
    public boolean m17119b(@AbstractC17759f AbstractC17789b bVar) {
        return DisposableHelper.replace(this.f56403a, bVar);
    }

    @AbstractC17759f
    /* renamed from: a */
    public AbstractC17789b m17121a() {
        AbstractC17789b bVar = this.f56403a.get();
        return bVar == DisposableHelper.DISPOSED ? C17790c.m17122b() : bVar;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        DisposableHelper.dispose(this.f56403a);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f56403a.get());
    }
}
