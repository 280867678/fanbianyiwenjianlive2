package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.maybe.o */
/* loaded from: classes.dex */
public final class CallableC18170o<T> extends AbstractC18571q<T> implements Callable<T> {

    /* renamed from: a */
    final Callable<? extends T> f57641a;

    public CallableC18170o(Callable<? extends T> callable) {
        this.f57641a = callable;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        AbstractC17789b a = C17790c.m17128a();
        tVar.onSubscribe(a);
        if (!a.isDisposed()) {
            try {
                Object obj = (T) this.f57641a.call();
                if (a.isDisposed()) {
                    return;
                }
                if (obj == null) {
                    tVar.onComplete();
                } else {
                    tVar.onSuccess(obj);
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
        return this.f57641a.call();
    }
}
