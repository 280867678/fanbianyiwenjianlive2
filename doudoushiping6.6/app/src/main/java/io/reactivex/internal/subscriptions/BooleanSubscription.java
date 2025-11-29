package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicBoolean;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class BooleanSubscription extends AtomicBoolean implements AbstractC20361d {
    private static final long serialVersionUID = -8127758972444290902L;

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        lazySet(true);
    }

    public boolean isCancelled() {
        return get();
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "BooleanSubscription(cancelled=" + get() + ")";
    }
}
