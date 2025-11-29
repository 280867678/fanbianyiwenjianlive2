package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.completable.b */
/* loaded from: classes.dex */
public final class C17893b extends AbstractC17725a {

    /* renamed from: a */
    final Callable<? extends AbstractC17814g> f56624a;

    public C17893b(Callable<? extends AbstractC17814g> callable) {
        this.f56624a = callable;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        try {
            ((AbstractC17814g) C17871a.m16931a(this.f56624a.call(), "The completableSupplier returned a null CompletableSource")).mo16999a(dVar);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, dVar);
        }
    }
}
