package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.observable.C18292be;
import io.reactivex.p468c.AbstractC17769c;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.bf */
/* loaded from: classes3.dex */
public final class C18294bf<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58190a;

    /* renamed from: b */
    final Callable<R> f58191b;

    /* renamed from: c */
    final AbstractC17769c<R, ? super T, R> f58192c;

    public C18294bf(AbstractC17740ae<T> aeVar, Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        this.f58190a = aeVar;
        this.f58191b = callable;
        this.f58192c = cVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        try {
            this.f58190a.subscribe(new C18292be.C18293a(alVar, this.f58192c, C17871a.m16931a(this.f58191b.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, alVar);
        }
    }
}
