package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.maybe.d */
/* loaded from: classes.dex */
public final class C18153d<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final Callable<? extends AbstractC18587w<? extends T>> f57609a;

    public C18153d(Callable<? extends AbstractC18587w<? extends T>> callable) {
        this.f57609a = callable;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        try {
            ((AbstractC18587w) C17871a.m16931a(this.f57609a.call(), "The maybeSupplier returned a null MaybeSource")).mo15538a(tVar);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, tVar);
        }
    }
}
