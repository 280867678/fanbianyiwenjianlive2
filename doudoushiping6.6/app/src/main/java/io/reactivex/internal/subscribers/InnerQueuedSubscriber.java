package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18533n;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<T>, AbstractC20361d {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final AbstractC18512g<T> parent;
    final int prefetch;
    long produced;
    volatile AbstractC17831o<T> queue;

    public InnerQueuedSubscriber(AbstractC18512g<T> gVar, int i) {
        this.parent = gVar;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.setOnce(this, dVar)) {
            if (dVar instanceof AbstractC17828l) {
                AbstractC17828l lVar = (AbstractC17828l) dVar;
                int requestFusion = lVar.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = lVar;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = lVar;
                    C18533n.m16523a(dVar, this.prefetch);
                    return;
                }
            }
            this.queue = C18533n.m16529a(this.prefetch);
            C18533n.m16523a(dVar, this.prefetch);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t);
        } else {
            this.parent.drain();
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        if (this.fusionMode != 1) {
            long j2 = this.produced + j;
            if (j2 >= this.limit) {
                this.produced = 0L;
                get().request(j2);
                return;
            }
            this.produced = j2;
        }
    }

    public void requestOne() {
        if (this.fusionMode != 1) {
            long j = this.produced + 1;
            if (j == this.limit) {
                this.produced = 0L;
                get().request(j);
                return;
            }
            this.produced = j;
        }
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    public void setDone() {
        this.done = true;
    }

    public AbstractC17831o<T> queue() {
        return this.queue;
    }
}
