package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.single.b */
/* loaded from: classes.dex */
public final class C18433b<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final Callable<? extends AbstractC17761ao<? extends T>> f58705a;

    public C18433b(Callable<? extends AbstractC17761ao<? extends T>> callable) {
        this.f58705a = callable;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        try {
            ((AbstractC17761ao) C17871a.m16931a(this.f58705a.call(), "The singleSupplier returned a null SingleSource")).mo17163a(alVar);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, alVar);
        }
    }
}
