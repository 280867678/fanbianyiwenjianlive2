package tencent.p238gs;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.CountDownLatch;
import tencent.p269hs.SubscriptionHelper;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.FlowableSubscriber;
import tencent.p828zt.AbstractC7295c;

/* JADX WARN: Incorrect class signature, class is equals to this class: <T:Ljava/lang/Object;>Ltencent/gs/c<TT;>; */
/* renamed from: tencent.gs.c */
/* loaded from: classes.dex */
public final class BlockingFirstSubscriber<T> extends CountDownLatch implements FlowableSubscriber {

    /* renamed from: a */
    public T f10023a;

    /* renamed from: b */
    public Throwable f10024b;

    /* renamed from: c */
    public AbstractC7295c f10025c;

    public BlockingFirstSubscriber() {
        super(1);
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: a */
    public void mo18a(Throwable th) {
        if (this.f10023a == null) {
            this.f10024b = th;
        } else {
            RxJavaPlugins.m7678m(th);
        }
        countDown();
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: b */
    public final void mo17b() {
        countDown();
    }

    @Override // tencent.p578rr.FlowableSubscriber, tencent.p828zt.AbstractC7294b
    /* renamed from: c */
    public final void mo16c(AbstractC7295c cVar) {
        if (SubscriptionHelper.m8221h(this.f10025c, cVar)) {
            this.f10025c = cVar;
            cVar.mo14f(RecyclerView.FOREVER_NS);
        }
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: d */
    public void mo15d(T t) {
        if (this.f10023a == null) {
            this.f10023a = t;
            this.f10025c.cancel();
            countDown();
        }
    }
}
