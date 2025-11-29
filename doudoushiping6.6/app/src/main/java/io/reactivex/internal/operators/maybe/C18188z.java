package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18586v;
import io.reactivex.AbstractC18587w;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;

/* renamed from: io.reactivex.internal.operators.maybe.z */
/* loaded from: classes.dex */
public final class C18188z<T, R> extends AbstractC18134a<T, R> {

    /* renamed from: b */
    final AbstractC18586v<? extends R, ? super T> f57665b;

    public C18188z(AbstractC18587w<T> wVar, AbstractC18586v<? extends R, ? super T> vVar) {
        super(wVar);
        this.f57665b = vVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        try {
            this.f57570a.mo15538a((AbstractC18584t) C17871a.m16931a(this.f57665b.m15539a(tVar), "The operator returned a null MaybeObserver"));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, tVar);
        }
    }
}
