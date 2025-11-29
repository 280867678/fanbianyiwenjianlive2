package tencent.p079bs;

import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p269hs.EmptySubscription;
import tencent.p485or.C4209e;
import tencent.p578rr.Flowable;
import tencent.p828zt.AbstractC7293a;
import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.bs.b */
/* loaded from: classes.dex */
public final class FlowableDefer<T> extends Flowable<T> {

    /* renamed from: b */
    public final Callable<? extends AbstractC7293a<? extends T>> f6195b;

    public FlowableDefer(Callable<? extends AbstractC7293a<? extends T>> callable) {
        this.f6195b = callable;
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super T> bVar) {
        try {
            AbstractC7293a<? extends T> call = this.f6195b.call();
            Objects.requireNonNull(call, "The publisher supplied is null");
            call.mo19a(bVar);
        } catch (Throwable th) {
            C4209e.m5271h(th);
            bVar.mo16c(EmptySubscription.INSTANCE);
            bVar.mo18a(th);
        }
    }
}
