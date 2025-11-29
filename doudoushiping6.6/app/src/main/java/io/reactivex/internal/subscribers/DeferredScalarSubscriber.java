package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements AbstractC18541o<T> {
    private static final long serialVersionUID = 2984505488220891551L;
    protected boolean hasValue;

    /* renamed from: s */
    protected AbstractC20361d f58907s;

    public DeferredScalarSubscriber(AbstractC20360c<? super R> cVar) {
        super(cVar);
    }

    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.validate(this.f58907s, dVar)) {
            this.f58907s = dVar;
            this.actual.onSubscribe(this);
            dVar.request(Long.MAX_VALUE);
        }
    }

    public void onError(Throwable th) {
        this.value = null;
        this.actual.onError(th);
    }

    public void onComplete() {
        if (this.hasValue) {
            complete(this.value);
        } else {
            this.actual.onComplete();
        }
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
    public void cancel() {
        super.cancel();
        this.f58907s.cancel();
    }
}
