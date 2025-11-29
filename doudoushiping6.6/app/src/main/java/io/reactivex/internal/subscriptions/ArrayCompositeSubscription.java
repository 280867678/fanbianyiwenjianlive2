package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.AbstractC17789b;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<AbstractC20361d> implements AbstractC17789b {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeSubscription(int i) {
        super(i);
    }

    public boolean setResource(int i, AbstractC20361d dVar) {
        AbstractC20361d dVar2;
        do {
            dVar2 = get(i);
            if (dVar2 == SubscriptionHelper.CANCELLED) {
                if (dVar == null) {
                    return false;
                }
                dVar.cancel();
                return false;
            }
        } while (!compareAndSet(i, dVar2, dVar));
        if (dVar2 == null) {
            return true;
        }
        dVar2.cancel();
        return true;
    }

    public AbstractC20361d replaceResource(int i, AbstractC20361d dVar) {
        AbstractC20361d dVar2;
        do {
            dVar2 = get(i);
            if (dVar2 == SubscriptionHelper.CANCELLED) {
                if (dVar == null) {
                    return null;
                }
                dVar.cancel();
                return null;
            }
        } while (!compareAndSet(i, dVar2, dVar));
        return dVar2;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        AbstractC20361d andSet;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                if (!(get(i) == SubscriptionHelper.CANCELLED || (andSet = getAndSet(i, SubscriptionHelper.CANCELLED)) == SubscriptionHelper.CANCELLED || andSet == null)) {
                    andSet.cancel();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return get(0) == SubscriptionHelper.CANCELLED;
    }
}
