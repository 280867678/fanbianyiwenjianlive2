package rxc.subscriptions;

import java.util.concurrent.Future;
import rxc.Subscription;
import rxc.functions.Action0;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public final class Subscriptions {
    private static final Unsubscribed UNSUBSCRIBED = new Unsubscribed();

    private Subscriptions() {
        throw new IllegalStateException(CryptoBox.decrypt("A3A73290A15D41E4D1A7D354B36D34CA"));
    }

    public static Subscription empty() {
        return BooleanSubscription.create();
    }

    public static Subscription unsubscribed() {
        return UNSUBSCRIBED;
    }

    public static Subscription create(Action0 action0) {
        return BooleanSubscription.create(action0);
    }

    public static Subscription from(Future<?> future) {
        return new FutureSubscription(future);
    }

    /* loaded from: classes6.dex */
    final class FutureSubscription implements Subscription {

        /* renamed from: f */
        final Future<?> f67654f;

        public FutureSubscription(Future<?> future) {
            this.f67654f = future;
        }

        @Override // rxc.Subscription
        public void unsubscribe() {
            this.f67654f.cancel(true);
        }

        @Override // rxc.Subscription
        public boolean isUnsubscribed() {
            return this.f67654f.isCancelled();
        }
    }

    public static CompositeSubscription from(Subscription... subscriptionArr) {
        return new CompositeSubscription(subscriptionArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class Unsubscribed implements Subscription {
        @Override // rxc.Subscription
        public boolean isUnsubscribed() {
            return true;
        }

        @Override // rxc.Subscription
        public void unsubscribe() {
        }

        Unsubscribed() {
        }
    }
}
