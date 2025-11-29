package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.ag */
/* loaded from: classes3.dex */
public final class C17995ag<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final Future<? extends T> f57109b;

    /* renamed from: c */
    final long f57110c;

    /* renamed from: d */
    final TimeUnit f57111d;

    public C17995ag(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.f57109b = future;
        this.f57110c = j;
        this.f57111d = timeUnit;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(cVar);
        cVar.onSubscribe(deferredScalarSubscription);
        try {
            T t = this.f57111d != null ? this.f57109b.get(this.f57110c, this.f57111d) : this.f57109b.get();
            if (t == null) {
                cVar.onError(new NullPointerException("The future returned null"));
            } else {
                deferredScalarSubscription.complete(t);
            }
        } catch (Throwable th) {
            C17797a.m17024b(th);
            if (!deferredScalarSubscription.isCancelled()) {
                cVar.onError(th);
            }
        }
    }
}
