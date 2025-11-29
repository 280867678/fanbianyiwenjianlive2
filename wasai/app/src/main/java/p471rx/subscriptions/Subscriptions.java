package p471rx.subscriptions;

import java.util.concurrent.Future;
import p471rx.Subscription;
import p471rx.functions.Action0;

/* renamed from: rx.subscriptions.Subscriptions */
/* loaded from: classes2.dex */
public final class Subscriptions {
    private static final Unsubscribed UNSUBSCRIBED = new Unsubscribed();

    private Subscriptions() {
        throw new IllegalStateException("No instances!");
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

    /* renamed from: rx.subscriptions.Subscriptions$FutureSubscription */
    /* loaded from: classes2.dex */
    static final class FutureSubscription implements Subscription {

        /* renamed from: f */
        final Future<?> f26462f;

        public FutureSubscription(Future<?> future) {
            this.f26462f = future;
        }

        @Override // p471rx.Subscription
        public void unsubscribe() {
            this.f26462f.cancel(true);
        }

        @Override // p471rx.Subscription
        public boolean isUnsubscribed() {
            return this.f26462f.isCancelled();
        }
    }

    public static CompositeSubscription from(Subscription... subscriptionArr) {
        return new CompositeSubscription(subscriptionArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.subscriptions.Subscriptions$Unsubscribed */
    /* loaded from: classes2.dex */
    public static final class Unsubscribed implements Subscription {
        @Override // p471rx.Subscription
        public boolean isUnsubscribed() {
            return true;
        }

        @Override // p471rx.Subscription
        public void unsubscribe() {
        }

        Unsubscribed() {
        }
    }
}
