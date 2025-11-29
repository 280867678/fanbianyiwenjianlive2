package rxc.observers;

import java.util.concurrent.atomic.AtomicReference;
import rxc.CompletableSubscriber;
import rxc.Subscription;
import rxc.annotations.Experimental;
import rxc.internal.operators.CryptoBox;
import rxc.plugins.RxJavaHooks;

@Experimental
/* loaded from: classes6.dex */
public abstract class AsyncCompletableSubscriber implements CompletableSubscriber, Subscription {
    static final Unsubscribed UNSUBSCRIBED = new Unsubscribed();
    private final AtomicReference<Subscription> upstream = new AtomicReference<>();

    protected void onStart() {
    }

    @Override // rxc.CompletableSubscriber
    public final void onSubscribe(Subscription subscription) {
        if (!this.upstream.compareAndSet(null, subscription)) {
            subscription.unsubscribe();
            if (this.upstream.get() != UNSUBSCRIBED) {
                RxJavaHooks.onError(new IllegalStateException(CryptoBox.decrypt("B1666117B572757E0115B946617FEBD8B5E25E3CEDA56D51660C6853A4CD6FC6")));
                return;
            }
            return;
        }
        onStart();
    }

    @Override // rxc.Subscription
    public final boolean isUnsubscribed() {
        return this.upstream.get() == UNSUBSCRIBED;
    }

    protected final void clear() {
        this.upstream.set(UNSUBSCRIBED);
    }

    @Override // rxc.Subscription
    public final void unsubscribe() {
        Subscription andSet;
        Subscription subscription = this.upstream.get();
        Unsubscribed unsubscribed = UNSUBSCRIBED;
        if (subscription != unsubscribed && (andSet = this.upstream.getAndSet(unsubscribed)) != null && andSet != UNSUBSCRIBED) {
            andSet.unsubscribe();
        }
    }

    /* loaded from: classes6.dex */
    final class Unsubscribed implements Subscription {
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
