package rxc.internal.operators;

import rxc.Subscriber;
import rxc.plugins.RxJavaHooks;

/* loaded from: classes6.dex */
public abstract class DeferredScalarSubscriberSafe<T, R> extends DeferredScalarSubscriber<T, R> {
    protected boolean done;

    public DeferredScalarSubscriberSafe(Subscriber<? super R> subscriber) {
        super(subscriber);
    }

    @Override // rxc.internal.operators.DeferredScalarSubscriber, rxc.Observer
    public void onError(Throwable th) {
        if (!this.done) {
            this.done = true;
            super.onError(th);
            return;
        }
        RxJavaHooks.onError(th);
    }

    @Override // rxc.internal.operators.DeferredScalarSubscriber, rxc.Observer
    public void onCompleted() {
        if (!this.done) {
            this.done = true;
            super.onCompleted();
        }
    }
}
