package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.internal.disposables.EmptyDisposable;

/* renamed from: io.reactivex.internal.operators.single.t */
/* loaded from: classes.dex */
public final class C18465t extends AbstractC17748ai<Object> {

    /* renamed from: a */
    public static final AbstractC17748ai<Object> f58774a = new C18465t();

    private C18465t() {
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Object> alVar) {
        alVar.onSubscribe(EmptyDisposable.NEVER);
    }
}
