package io1.reactivex.p484b0.p496h;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io1.reactivex.p484b0.p487c.ConditionalSubscriber;
import io1.reactivex.p484b0.p487c.QueueSubscription;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.AbstractC6273c;

/* renamed from: f.a.b0.h.a */
/* loaded from: classes2.dex */
public abstract class BasicFuseableConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, QueueSubscription<R> {

    /* renamed from: b */
    public final ConditionalSubscriber<? super R> f20751b;

    /* renamed from: c */
    public AbstractC6273c f20752c;

    /* renamed from: d */
    public QueueSubscription<T> f20753d;

    /* renamed from: e */
    public boolean f20754e;

    /* renamed from: f */
    public int f20755f;

    public BasicFuseableConditionalSubscriber(ConditionalSubscriber<? super R> aVar) {
        this.f20751b = aVar;
    }

    /* renamed from: a */
    public void m641a() {
    }

    /* renamed from: a */
    public final void m639a(Throwable th) {
        Exceptions.m440b(th);
        this.f20752c.cancel();
        onError(th);
    }

    /* renamed from: b */
    public boolean m638b() {
        return true;
    }

    @Override // p522h.p534b.AbstractC6273c
    public void cancel() {
        this.f20752c.cancel();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public void clear() {
        this.f20753d.clear();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean isEmpty() {
        return this.f20753d.isEmpty();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p522h.p534b.Subscriber
    public void onComplete() {
        if (!this.f20754e) {
            this.f20754e = true;
            this.f20751b.onComplete();
        }
    }

    @Override // p522h.p534b.Subscriber
    public void onError(Throwable th) {
        if (this.f20754e) {
            RxJavaPlugins.m586b(th);
            return;
        }
        this.f20754e = true;
        this.f20751b.onError(th);
    }

    @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
    public final void onSubscribe(AbstractC6273c cVar) {
        if (SubscriptionHelper.validate(this.f20752c, cVar)) {
            this.f20752c = cVar;
            if (cVar instanceof QueueSubscription) {
                this.f20753d = (QueueSubscription) cVar;
            }
            if (m638b()) {
                this.f20751b.onSubscribe(this);
                m641a();
            }
        }
    }

    @Override // p522h.p534b.AbstractC6273c
    public void request(long j) {
        this.f20752c.request(j);
    }

    /* renamed from: a */
    public final int m640a(int i) {
        QueueSubscription<T> hVar = this.f20753d;
        if (hVar == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = hVar.requestFusion(i);
        if (requestFusion != 0) {
            this.f20755f = requestFusion;
        }
        return requestFusion;
    }
}
