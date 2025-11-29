package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.exceptions.C17797a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.maybe.r */
/* loaded from: classes.dex */
public final class CallableC18174r<T> extends AbstractC18571q<T> implements Callable<T> {

    /* renamed from: a */
    final Runnable f57648a;

    public CallableC18174r(Runnable runnable) {
        this.f57648a = runnable;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        AbstractC17789b a = C17790c.m17128a();
        tVar.onSubscribe(a);
        if (!a.isDisposed()) {
            try {
                this.f57648a.run();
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
        this.f57648a.run();
        return null;
    }
}
