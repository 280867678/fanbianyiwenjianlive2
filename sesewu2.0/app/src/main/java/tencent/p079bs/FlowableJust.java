package tencent.p079bs;

import tencent.p269hs.ScalarSubscription;
import tencent.p578rr.Flowable;
import tencent.p795yr.ScalarCallable;
import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.bs.j */
/* loaded from: classes.dex */
public final class FlowableJust<T> extends Flowable<T> implements ScalarCallable<T> {

    /* renamed from: b */
    public final T f6210b;

    public FlowableJust(T t) {
        this.f6210b = t;
    }

    @Override // tencent.p795yr.ScalarCallable, java.util.concurrent.Callable
    public T call() {
        return this.f6210b;
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super T> bVar) {
        bVar.mo16c(new ScalarSubscription(bVar, this.f6210b));
    }
}
