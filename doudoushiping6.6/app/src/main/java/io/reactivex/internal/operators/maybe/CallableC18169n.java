package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.maybe.n */
/* loaded from: classes.dex */
public final class CallableC18169n<T> extends AbstractC18571q<T> implements Callable<T> {

    /* renamed from: a */
    final AbstractC17767a f57640a;

    public CallableC18169n(AbstractC17767a aVar) {
        this.f57640a = aVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        AbstractC17789b a = C17790c.m17128a();
        tVar.onSubscribe(a);
        if (!a.isDisposed()) {
            try {
                this.f57640a.run();
                if (!a.isDisposed()) {
                    tVar.onComplete();
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                if (!a.isDisposed()) {
                    tVar.onError(th);
                } else {
                    C17793a.m17090a(th);
                }
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        this.f57640a.run();
        return null;
    }
}
