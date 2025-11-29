package tencent.p079bs;

import java.util.concurrent.Callable;
import tencent.p143ds.SingleInternalHelper;
import tencent.p143ds.SingleToFlowable;
import tencent.p269hs.EmptySubscription;
import tencent.p269hs.ScalarSubscription;
import tencent.p485or.C4209e;
import tencent.p578rr.Flowable;
import tencent.p578rr.SingleSource;
import tencent.p702vr.AbstractC5961d;
import tencent.p828zt.AbstractC7293a;
import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.bs.g */
/* loaded from: classes.dex */
public final class FlowableFlatMapPublisher<T, U> extends Flowable<U> {

    /* renamed from: b */
    public final AbstractC7293a<T> f6203b;

    /* renamed from: c */
    public final int f6204c;

    public FlowableFlatMapPublisher(AbstractC7293a<T> aVar, AbstractC5961d<? super T, ? extends AbstractC7293a<? extends U>> dVar, boolean z, int i, int i2) {
        this.f6203b = aVar;
        this.f6204c = i2;
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super U> bVar) {
        boolean z;
        AbstractC7293a<T> aVar = this.f6203b;
        EmptySubscription dVar = EmptySubscription.INSTANCE;
        if (aVar instanceof Callable) {
            z = true;
            try {
                Object call = ((Callable) aVar).call();
                if (call == null) {
                    bVar.mo16c(dVar);
                    bVar.mo17b();
                } else {
                    try {
                        SingleToFlowable gVar = new SingleToFlowable((SingleSource) call);
                        if (gVar instanceof Callable) {
                            try {
                                Object call2 = ((Callable) gVar).call();
                                if (call2 == null) {
                                    bVar.mo16c(dVar);
                                    bVar.mo17b();
                                } else {
                                    bVar.mo16c(new ScalarSubscription(bVar, call2));
                                }
                            } catch (Throwable th) {
                                C4209e.m5271h(th);
                                bVar.mo16c(dVar);
                                bVar.mo18a(th);
                            }
                        } else {
                            gVar.mo19a(bVar);
                        }
                    } catch (Throwable th2) {
                        C4209e.m5271h(th2);
                        bVar.mo16c(dVar);
                        bVar.mo18a(th2);
                    }
                }
            } catch (Throwable th3) {
                C4209e.m5271h(th3);
                bVar.mo16c(dVar);
                bVar.mo18a(th3);
            }
        } else {
            z = false;
        }
        if (!z) {
            this.f6203b.mo19a(new C1154f(bVar, SingleInternalHelper.INSTANCE, true, Integer.MAX_VALUE, this.f6204c));
        }
    }
}
