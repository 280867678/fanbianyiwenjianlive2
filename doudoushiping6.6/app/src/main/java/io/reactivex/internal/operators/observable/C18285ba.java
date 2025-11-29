package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.internal.disposables.EmptyDisposable;

/* renamed from: io.reactivex.internal.operators.observable.ba */
/* loaded from: classes3.dex */
public final class C18285ba extends AbstractC18590z<Object> {

    /* renamed from: a */
    public static final AbstractC18590z<Object> f58163a = new C18285ba();

    private C18285ba() {
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        agVar.onSubscribe(EmptyDisposable.NEVER);
    }
}
