package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.exceptions.C17797a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.internal.operators.maybe.q */
/* loaded from: classes.dex */
public final class C18173q<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final Future<? extends T> f57645a;

    /* renamed from: b */
    final long f57646b;

    /* renamed from: c */
    final TimeUnit f57647c;

    public C18173q(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.f57645a = future;
        this.f57646b = j;
        this.f57647c = timeUnit;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        Object obj;
        AbstractC17789b a = C17790c.m17128a();
        tVar.onSubscribe(a);
        if (!a.isDisposed()) {
            try {
                if (this.f57646b <= 0) {
                    obj = (T) this.f57645a.get();
                } else {
                    obj = (T) this.f57645a.get(this.f57646b, this.f57647c);
                }
                if (a.isDisposed()) {
                    return;
                }
                if (obj == null) {
                    tVar.onComplete();
                } else {
                    tVar.onSuccess(obj);
                }
            } catch (Throwable th) {
                th = th;
                if (th instanceof ExecutionException) {
                    th = th.getCause();
                }
                C17797a.m17024b(th);
                if (!a.isDisposed()) {
                    tVar.onError(th);
                }
            }
        }
    }
}
