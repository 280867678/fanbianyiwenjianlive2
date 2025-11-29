package io.reactivex.internal.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class BlockingSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<T>, AbstractC20361d {
    public static final Object TERMINATED = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    final Queue<Object> queue;

    public BlockingSubscriber(Queue<Object> queue) {
        this.queue = queue;
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.setOnce(this, dVar)) {
            this.queue.offer(NotificationLite.subscription(this));
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        this.queue.offer(NotificationLite.next(t));
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        this.queue.offer(NotificationLite.error(th));
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        get().request(j);
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        if (SubscriptionHelper.cancel(this)) {
            this.queue.offer(TERMINATED);
        }
    }

    public boolean isCancelled() {
        return get() == SubscriptionHelper.CANCELLED;
    }
}
