package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.observers.C18560l;

/* renamed from: io.reactivex.internal.operators.observable.bi */
/* loaded from: classes3.dex */
public final class C18299bi<T> extends AbstractC18238a<T, T> {
    public C18299bi(AbstractC18590z<T> zVar) {
        super(zVar);
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18560l(agVar));
    }
}
