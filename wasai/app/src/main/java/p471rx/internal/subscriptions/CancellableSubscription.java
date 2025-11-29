package p471rx.internal.subscriptions;

import java.util.concurrent.atomic.AtomicReference;
import p471rx.Subscription;
import p471rx.exceptions.Exceptions;
import p471rx.functions.Cancellable;
import p471rx.plugins.RxJavaHooks;

/* renamed from: rx.internal.subscriptions.CancellableSubscription */
/* loaded from: classes2.dex */
public final class CancellableSubscription extends AtomicReference<Cancellable> implements Subscription {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableSubscription(Cancellable cancellable) {
        super(cancellable);
    }

    @Override // p471rx.Subscription
    public boolean isUnsubscribed() {
        return get() == null;
    }

    @Override // p471rx.Subscription
    public void unsubscribe() {
        Cancellable andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e) {
                Exceptions.throwIfFatal(e);
                RxJavaHooks.onError(e);
            }
        }
    }
}
