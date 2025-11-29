package tencent.p079bs;

import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p269hs.EmptySubscription;
import tencent.p485or.C4209e;
import tencent.p578rr.Flowable;
import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.bs.c */
/* loaded from: classes.dex */
public final class FlowableError<T> extends Flowable<T> {

    /* renamed from: b */
    public final Callable<? extends Throwable> f6196b;

    public FlowableError(Callable<? extends Throwable> callable) {
        this.f6196b = callable;
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super T> bVar) {
        Throwable th;
        try {
            Throwable call = this.f6196b.call();
            Objects.requireNonNull(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = call;
        } catch (Throwable th2) {
            th = th2;
            C4209e.m5271h(th);
        }
        bVar.mo16c(EmptySubscription.INSTANCE);
        bVar.mo18a(th);
    }
}
