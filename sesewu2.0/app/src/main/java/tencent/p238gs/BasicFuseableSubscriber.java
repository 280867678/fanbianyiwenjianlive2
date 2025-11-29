package tencent.p238gs;

import tencent.p269hs.SubscriptionHelper;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.FlowableSubscriber;
import tencent.p795yr.QueueSubscription;
import tencent.p828zt.AbstractC7294b;
import tencent.p828zt.AbstractC7295c;

/* renamed from: tencent.gs.b */
/* loaded from: classes.dex */
public abstract class BasicFuseableSubscriber<T, R> implements FlowableSubscriber<T>, QueueSubscription<R> {

    /* renamed from: a */
    public final AbstractC7294b<? super R> f10018a;

    /* renamed from: b */
    public AbstractC7295c f10019b;

    /* renamed from: c */
    public QueueSubscription<T> f10020c;

    /* renamed from: d */
    public boolean f10021d;

    /* renamed from: e */
    public int f10022e;

    public BasicFuseableSubscriber(AbstractC7294b<? super R> bVar) {
        this.f10018a = bVar;
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: a */
    public void mo18a(Throwable th) {
        if (this.f10021d) {
            RxJavaPlugins.m7678m(th);
            return;
        }
        this.f10021d = true;
        this.f10018a.mo18a(th);
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: b */
    public void mo17b() {
        if (!this.f10021d) {
            this.f10021d = true;
            this.f10018a.mo17b();
        }
    }

    @Override // tencent.p578rr.FlowableSubscriber, tencent.p828zt.AbstractC7294b
    /* renamed from: c */
    public final void mo16c(AbstractC7295c cVar) {
        if (SubscriptionHelper.m8221h(this.f10019b, cVar)) {
            this.f10019b = cVar;
            if (cVar instanceof QueueSubscription) {
                this.f10020c = (QueueSubscription) cVar;
            }
            this.f10018a.mo16c(this);
        }
    }

    @Override // tencent.p828zt.AbstractC7295c
    public void cancel() {
        this.f10019b.cancel();
    }

    @Override // tencent.p795yr.SimpleQueue
    public void clear() {
        this.f10020c.clear();
    }

    @Override // tencent.p828zt.AbstractC7295c
    /* renamed from: f */
    public void mo14f(long j) {
        this.f10019b.mo14f(j);
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public final boolean mo32h(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return this.f10020c.isEmpty();
    }
}
