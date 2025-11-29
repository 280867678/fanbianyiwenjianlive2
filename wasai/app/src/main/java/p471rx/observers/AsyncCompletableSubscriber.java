package p471rx.observers;

import java.util.concurrent.atomic.AtomicReference;
import p471rx.CompletableSubscriber;
import p471rx.Subscription;
import p471rx.plugins.RxJavaHooks;

/* renamed from: rx.observers.AsyncCompletableSubscriber */
/* loaded from: classes2.dex */
public abstract class AsyncCompletableSubscriber implements CompletableSubscriber, Subscription {
    static final Unsubscribed UNSUBSCRIBED = new Unsubscribed();
    private final AtomicReference<Subscription> upstream = new AtomicReference<>();

    protected void onStart() {
    }

    @Override // p471rx.CompletableSubscriber
    public final void onSubscribe(Subscription subscription) {
        if (!this.upstream.compareAndSet(null, subscription)) {
            subscription.unsubscribe();
            if (this.upstream.get() != UNSUBSCRIBED) {
                RxJavaHooks.onError(new IllegalStateException("Subscription already set!"));
                return;
            }
            return;
        }
        onStart();
    }

    @Override // p471rx.Subscription
    public final boolean isUnsubscribed() {
        return this.upstream.get() == UNSUBSCRIBED;
    }

    protected final void clear() {
        this.upstream.set(UNSUBSCRIBED);
    }

    @Override // p471rx.Subscription
    public final void unsubscribe() {
        Subscription andSet;
        Subscription subscription = this.upstream.get();
        Unsubscribed unsubscribed = UNSUBSCRIBED;
        if (subscription != unsubscribed && (andSet = this.upstream.getAndSet(unsubscribed)) != null && andSet != UNSUBSCRIBED) {
            andSet.unsubscribe();
        }
    }

    /* renamed from: rx.observers.AsyncCompletableSubscriber$Unsubscribed */
    /* loaded from: classes2.dex */
    static final class Unsubscribed implements Subscription {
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
