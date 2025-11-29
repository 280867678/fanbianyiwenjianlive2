package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.p472a.AbstractCallableC17829m;

/* renamed from: io.reactivex.internal.operators.maybe.h */
/* loaded from: classes.dex */
public final class C18160h extends AbstractC18571q<Object> implements AbstractCallableC17829m<Object> {

    /* renamed from: a */
    public static final C18160h f57620a = new C18160h();

    @Override // io.reactivex.internal.p472a.AbstractCallableC17829m, java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super Object> tVar) {
        EmptyDisposable.complete(tVar);
    }
}
