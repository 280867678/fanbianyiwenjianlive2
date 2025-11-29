package io1.reactivex.p484b0.p496h;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.p484b0.p487c.QueueSubscription;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.h.b */
/* loaded from: classes2.dex */
public abstract class BasicFuseableSubscriber<T, R> implements FlowableSubscriber<T>, QueueSubscription<R> {

    /* renamed from: b */
    public final Subscriber<? super R> f20756b;

    /* renamed from: c */
    public AbstractC6273c f20757c;

    /* renamed from: d */
    public QueueSubscription<T> f20758d;

    /* renamed from: e */
    public boolean f20759e;

    /* renamed from: f */
    public int f20760f;

    public BasicFuseableSubscriber(Subscriber<? super R> bVar) {
        this.f20756b = bVar;
    }

    /* renamed from: a */
    public void m637a() {
    }

    /* renamed from: a */
    public final void m635a(Throwable th) {
        Exceptions.m440b(th);
        this.f20757c.cancel();
        onError(th);
    }

    /* renamed from: b */
    public boolean m634b() {
        return true;
    }

    @Override // p522h.p534b.AbstractC6273c
    public void cancel() {
        this.f20757c.cancel();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public void clear() {
        this.f20758d.clear();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean isEmpty() {
        return this.f20758d.isEmpty();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p522h.p534b.Subscriber
    public void onComplete() {
        if (!this.f20759e) {
            this.f20759e = true;
            this.f20756b.onComplete();
        }
    }

    @Override // p522h.p534b.Subscriber
    public void onError(Throwable th) {
        if (this.f20759e) {
            RxJavaPlugins.m586b(th);
            return;
        }
        this.f20759e = true;
        this.f20756b.onError(th);
    }

    @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
    public final void onSubscribe(AbstractC6273c cVar) {
        if (SubscriptionHelper.validate(this.f20757c, cVar)) {
            this.f20757c = cVar;
            if (cVar instanceof QueueSubscription) {
                this.f20758d = (QueueSubscription) cVar;
            }
            if (m634b()) {
                this.f20756b.onSubscribe(this);
                m637a();
            }
        }
    }

    @Override // p522h.p534b.AbstractC6273c
    public void request(long j) {
        this.f20757c.request(j);
    }

    /* renamed from: a */
    public final int m636a(int i) {
        QueueSubscription<T> hVar = this.f20758d;
        if (hVar == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = hVar.requestFusion(i);
        if (requestFusion != 0) {
            this.f20760f = requestFusion;
        }
        return requestFusion;
    }
}
