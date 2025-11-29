package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.completable.h */
/* loaded from: classes.dex */
public final class C17902h extends AbstractC17725a {

    /* renamed from: a */
    final Callable<? extends Throwable> f56640a;

    public C17902h(Callable<? extends Throwable> callable) {
        this.f56640a = callable;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        Throwable th;
        try {
            th = (Throwable) C17871a.m16931a(this.f56640a.call(), "The error returned is null");
        } catch (Throwable th2) {
            th = th2;
            C17797a.m17024b(th);
        }
        EmptyDisposable.error(th, dVar);
    }
}
