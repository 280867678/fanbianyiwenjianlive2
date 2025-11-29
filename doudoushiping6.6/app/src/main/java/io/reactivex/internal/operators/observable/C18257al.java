package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.internal.operators.observable.al */
/* loaded from: classes3.dex */
public final class C18257al<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final Future<? extends T> f58104a;

    /* renamed from: b */
    final long f58105b;

    /* renamed from: c */
    final TimeUnit f58106c;

    public C18257al(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.f58104a = future;
        this.f58105b = j;
        this.f58106c = timeUnit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(agVar);
        agVar.onSubscribe(deferredScalarDisposable);
        if (!deferredScalarDisposable.isDisposed()) {
            try {
                deferredScalarDisposable.complete(C17871a.m16931a((Object) (this.f58106c != null ? this.f58104a.get(this.f58105b, this.f58106c) : this.f58104a.get()), "Future returned null"));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                if (!deferredScalarDisposable.isDisposed()) {
                    agVar.onError(th);
                }
            }
        }
    }
}
