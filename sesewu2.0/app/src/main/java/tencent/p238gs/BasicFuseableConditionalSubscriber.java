package tencent.p238gs;

import tencent.p269hs.SubscriptionHelper;
import tencent.p331js.RxJavaPlugins;
import tencent.p795yr.ConditionalSubscriber;
import tencent.p795yr.QueueSubscription;
import tencent.p828zt.AbstractC7295c;

/* renamed from: tencent.gs.a */
/* loaded from: classes.dex */
public abstract class BasicFuseableConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, QueueSubscription<R> {

    /* renamed from: a */
    public final ConditionalSubscriber<? super R> f10013a;

    /* renamed from: b */
    public AbstractC7295c f10014b;

    /* renamed from: c */
    public QueueSubscription<T> f10015c;

    /* renamed from: d */
    public boolean f10016d;

    /* renamed from: e */
    public int f10017e;

    public BasicFuseableConditionalSubscriber(ConditionalSubscriber<? super R> aVar) {
        this.f10013a = aVar;
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: a */
    public void mo18a(Throwable th) {
        if (this.f10016d) {
            RxJavaPlugins.m7678m(th);
            return;
        }
        this.f10016d = true;
        this.f10013a.mo18a(th);
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: b */
    public void mo17b() {
        if (!this.f10016d) {
            this.f10016d = true;
            this.f10013a.mo17b();
        }
    }

    @Override // tencent.p578rr.FlowableSubscriber, tencent.p828zt.AbstractC7294b
    /* renamed from: c */
    public final void mo16c(AbstractC7295c cVar) {
        if (SubscriptionHelper.m8221h(this.f10014b, cVar)) {
            this.f10014b = cVar;
            if (cVar instanceof QueueSubscription) {
                this.f10015c = (QueueSubscription) cVar;
            }
            this.f10013a.mo16c(this);
        }
    }

    @Override // tencent.p828zt.AbstractC7295c
    public void cancel() {
        this.f10014b.cancel();
    }

    @Override // tencent.p795yr.SimpleQueue
    public void clear() {
        this.f10015c.clear();
    }

    @Override // tencent.p828zt.AbstractC7295c
    /* renamed from: f */
    public void mo14f(long j) {
        this.f10014b.mo14f(j);
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public final boolean mo32h(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return this.f10015c.isEmpty();
    }
}
