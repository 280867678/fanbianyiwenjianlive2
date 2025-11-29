package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.af */
/* loaded from: classes3.dex */
public final class CallableC17994af<T> extends AbstractC18536j<T> implements Callable<T> {

    /* renamed from: b */
    final Callable<? extends T> f57108b;

    public CallableC17994af(Callable<? extends T> callable) {
        this.f57108b = callable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(cVar);
        cVar.onSubscribe(deferredScalarSubscription);
        try {
            deferredScalarSubscription.complete(C17871a.m16931a((Object) this.f57108b.call(), "The callable returned a null value"));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            cVar.onError(th);
        }
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return (T) C17871a.m16931a((Object) this.f57108b.call(), "The callable returned a null value");
    }
}
