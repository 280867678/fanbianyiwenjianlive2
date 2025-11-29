package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.internal.disposables.EmptyDisposable;

/* renamed from: io.reactivex.internal.operators.completable.t */
/* loaded from: classes.dex */
public final class C17919t extends AbstractC17725a {

    /* renamed from: a */
    public static final AbstractC17725a f56663a = new C17919t();

    private C17919t() {
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        dVar.onSubscribe(EmptyDisposable.NEVER);
    }
}
