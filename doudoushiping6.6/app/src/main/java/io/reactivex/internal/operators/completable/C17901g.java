package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.internal.disposables.EmptyDisposable;

/* renamed from: io.reactivex.internal.operators.completable.g */
/* loaded from: classes.dex */
public final class C17901g extends AbstractC17725a {

    /* renamed from: a */
    final Throwable f56639a;

    public C17901g(Throwable th) {
        this.f56639a = th;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        EmptyDisposable.error(this.f56639a, dVar);
    }
}
