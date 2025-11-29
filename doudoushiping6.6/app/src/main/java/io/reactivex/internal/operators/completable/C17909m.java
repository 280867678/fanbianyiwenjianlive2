package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.exceptions.C17797a;

/* renamed from: io.reactivex.internal.operators.completable.m */
/* loaded from: classes.dex */
public final class C17909m extends AbstractC17725a {

    /* renamed from: a */
    final Runnable f56648a;

    public C17909m(Runnable runnable) {
        this.f56648a = runnable;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        AbstractC17789b a = C17790c.m17128a();
        dVar.onSubscribe(a);
        try {
            this.f56648a.run();
            if (!a.isDisposed()) {
                dVar.onComplete();
            }
        } catch (Throwable th) {
            C17797a.m17024b(th);
            if (!a.isDisposed()) {
                dVar.onError(th);
            }
        }
    }
}
