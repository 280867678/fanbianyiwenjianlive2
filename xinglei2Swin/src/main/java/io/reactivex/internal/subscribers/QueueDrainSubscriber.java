package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import org.reactivestreams.Subscriber;

public abstract class QueueDrainSubscriber<T, U, V> extends QueueDrainSubscriberPad4 implements FlowableSubscriber<T>, QueueDrain<U, V> {
    protected volatile boolean cancelled;
    protected volatile boolean done;
    protected final Subscriber<? super V> downstream;
    protected Throwable error;
    protected final SimplePlainQueue<U> queue;

    public boolean accept(Subscriber<? super V> subscriber, U u) {
        return false;
    }

    public QueueDrainSubscriber(Subscriber<? super V> subscriber, SimplePlainQueue<U> simplePlainQueue) {
        this.downstream = subscriber;
        this.queue = simplePlainQueue;
    }

    public final boolean cancelled() {
        return this.cancelled;
    }

    public final boolean done() {
        return this.done;
    }

    public final boolean enter() {
        return this.wip.getAndIncrement() == 0;
    }

    public final boolean fastEnter() {
        return this.wip.get() == 0 && this.wip.compareAndSet(0, 1);
    }

    protected final void fastPathEmitMax(U u, boolean z, Disposable disposable) {
        Subscriber subscriber = this.downstream;
        Object obj = this.queue;
        if (fastEnter()) {
            long j = this.requested.get();
            if (j != 0) {
                if (!(accept(subscriber, u) == null || j == Long.MAX_VALUE)) {
                    produced(1);
                }
                if (leave(-1) == null) {
                    return;
                }
            }
            disposable.dispose();
            subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
            return;
        }
        obj.offer(u);
        if (enter() == null) {
            return;
        }
        QueueDrainHelper.drainMaxLoop(obj, subscriber, z, disposable, this);
    }

    protected final void fastPathOrderedEmitMax(U u, boolean z, Disposable disposable) {
        Subscriber subscriber = this.downstream;
        Object obj = this.queue;
        if (fastEnter()) {
            long j = this.requested.get();
            if (j == 0) {
                this.cancelled = true;
                disposable.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else if (obj.isEmpty()) {
                if (!(accept(subscriber, u) == null || j == Long.MAX_VALUE)) {
                    produced(1);
                }
                if (leave(-1) == null) {
                    return;
                }
            } else {
                obj.offer(u);
            }
        } else {
            obj.offer(u);
            if (enter() == null) {
                return;
            }
        }
        QueueDrainHelper.drainMaxLoop(obj, subscriber, z, disposable, this);
    }

    public final Throwable error() {
        return this.error;
    }

    public final int leave(int i) {
        return this.wip.addAndGet(i);
    }

    public final long requested() {
        return this.requested.get();
    }

    public final long produced(long j) {
        return this.requested.addAndGet(-j);
    }

    public final void requested(long j) {
        if (SubscriptionHelper.validate(j)) {
            BackpressureHelper.add(this.requested, j);
        }
    }
}
