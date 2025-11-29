package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.disposables.C17790c;

/* renamed from: io.reactivex.internal.operators.single.q */
/* loaded from: classes.dex */
public final class C18461q<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final T f58767a;

    public C18461q(T t) {
        this.f58767a = t;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        alVar.onSubscribe(C17790c.m17122b());
        alVar.onSuccess((T) this.f58767a);
    }
}
