package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.p472a.AbstractCallableC17829m;

/* renamed from: io.reactivex.internal.operators.observable.af */
/* loaded from: classes3.dex */
public final class C18248af extends AbstractC18590z<Object> implements AbstractCallableC17829m<Object> {

    /* renamed from: a */
    public static final AbstractC18590z<Object> f58089a = new C18248af();

    @Override // io.reactivex.internal.p472a.AbstractCallableC17829m, java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    private C18248af() {
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Object> agVar) {
        EmptyDisposable.complete(agVar);
    }
}
