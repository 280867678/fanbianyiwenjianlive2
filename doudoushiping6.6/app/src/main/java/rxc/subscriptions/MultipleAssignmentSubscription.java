package rxc.subscriptions;

import rxc.Subscription;
import rxc.internal.operators.CryptoBox;
import rxc.internal.subscriptions.SequentialSubscription;

/* loaded from: classes6.dex */
public final class MultipleAssignmentSubscription implements Subscription {
    final SequentialSubscription state = new SequentialSubscription();

    @Override // rxc.Subscription
    public boolean isUnsubscribed() {
        return this.state.isUnsubscribed();
    }

    @Override // rxc.Subscription
    public void unsubscribe() {
        this.state.unsubscribe();
    }

    public void set(Subscription subscription) {
        if (subscription != null) {
            this.state.replace(subscription);
            return;
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("B1666117B572757ECB2EC569738A4A16591E4125E14A48153C51917B643B3C1C"));
    }

    public Subscription get() {
        return this.state.current();
    }
}
