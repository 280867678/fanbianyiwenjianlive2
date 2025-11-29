package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p468c.AbstractC17767a;

/* renamed from: io.reactivex.internal.operators.completable.i */
/* loaded from: classes.dex */
public final class C17903i extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17767a f56641a;

    public C17903i(AbstractC17767a aVar) {
        this.f56641a = aVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        AbstractC17789b a = C17790c.m17128a();
        dVar.onSubscribe(a);
        try {
            this.f56641a.run();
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
