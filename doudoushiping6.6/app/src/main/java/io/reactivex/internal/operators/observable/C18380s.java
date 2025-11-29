package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.s */
/* loaded from: classes3.dex */
public final class C18380s<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final Callable<? extends AbstractC17740ae<? extends T>> f58473a;

    public C18380s(Callable<? extends AbstractC17740ae<? extends T>> callable) {
        this.f58473a = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        try {
            ((AbstractC17740ae) C17871a.m16931a(this.f58473a.call(), "null ObservableSource supplied")).subscribe(agVar);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
        }
    }
}
