package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;

/* renamed from: io.reactivex.internal.operators.observable.ao */
/* loaded from: classes3.dex */
public final class C18262ao<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58117a;

    public C18262ao(AbstractC17740ae<T> aeVar) {
        this.f58117a = aeVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58117a.subscribe(agVar);
    }
}
