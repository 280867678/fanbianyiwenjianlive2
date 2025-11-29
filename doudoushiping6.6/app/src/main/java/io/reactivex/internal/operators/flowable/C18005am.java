package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.internal.p472a.AbstractCallableC17829m;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.am */
/* loaded from: classes3.dex */
public final class C18005am<T> extends AbstractC18536j<T> implements AbstractCallableC17829m<T> {

    /* renamed from: b */
    private final T f57123b;

    public C18005am(T t) {
        this.f57123b = t;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        cVar.onSubscribe(new ScalarSubscription(cVar, this.f57123b));
    }

    @Override // io.reactivex.internal.p472a.AbstractCallableC17829m, java.util.concurrent.Callable
    public T call() {
        return this.f57123b;
    }
}
