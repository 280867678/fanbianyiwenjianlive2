package p114io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import p114io.reactivex.internal.queue.SpscLinkedArrayQueue;
import p114io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import p114io.reactivex.internal.subscriptions.EmptySubscription;
import p114io.reactivex.internal.subscriptions.SubscriptionHelper;
import p114io.reactivex.internal.util.BackpressureHelper;

/* access modifiers changed from: package-private */
/* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupBy$State */
public final class FlowableGroupBy$State<T, K> extends BasicIntQueueSubscription<T> implements Publisher<T> {
    private static final long serialVersionUID = -3852313036005250360L;
    final AtomicReference<Subscriber<? super T>> actual = new AtomicReference<>();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    final AtomicBoolean once = new AtomicBoolean();
    boolean outputFused;
    final FlowableGroupBy$GroupBySubscriber<?, K, T> parent;
    int produced;
    final SpscLinkedArrayQueue<T> queue;
    final AtomicLong requested = new AtomicLong();

    FlowableGroupBy$State(int i, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, K k, boolean z) {
        this.queue = new SpscLinkedArrayQueue<>(i);
        this.parent = flowableGroupBy$GroupBySubscriber;
        this.key = k;
        this.delayError = z;
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            BackpressureHelper.add(this.requested, j);
            drain();
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
            drain();
        }
    }

    @Override // org.reactivestreams.Publisher
    public void subscribe(Subscriber<? super T> subscriber) {
        if (this.once.compareAndSet(false, true)) {
            subscriber.onSubscribe(this);
            this.actual.lazySet(subscriber);
            drain();
            return;
        }
        EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), subscriber);
    }

    public void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    /* access modifiers changed from: package-private */
    public void drain() {
        if (getAndIncrement() == 0) {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void drainFused() {
        Throwable th;
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.queue;
        Subscriber<? super T> subscriber = this.actual.get();
        int i = 1;
        while (true) {
            if (subscriber != null) {
                if (!this.cancelled.get()) {
                    boolean z = this.done;
                    if (!z || this.delayError || (th = this.error) == null) {
                        subscriber.onNext(null);
                        if (z) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                subscriber.onError(th2);
                                return;
                            } else {
                                subscriber.onComplete();
                                return;
                            }
                        }
                    } else {
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            i = addAndGet(-i);
            if (i != 0) {
                if (subscriber == null) {
                    subscriber = this.actual.get();
                }
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void drainNormal() {
        int i;
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.queue;
        boolean z = this.delayError;
        Subscriber<? super T> subscriber = this.actual.get();
        int i2 = 1;
        while (true) {
            if (subscriber != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z2 = this.done;
                    T poll = spscLinkedArrayQueue.poll();
                    boolean z3 = poll == null;
                    if (!checkTerminated(z2, z3, subscriber, z, j2)) {
                        if (z3) {
                            j2 = j2;
                            break;
                        } else {
                            subscriber.onNext(poll);
                            j2++;
                        }
                    } else {
                        return;
                    }
                }
                if (i == 0) {
                    if (!checkTerminated(this.done, spscLinkedArrayQueue.isEmpty(), subscriber, z, j2)) {
                        j2 = j2;
                    } else {
                        return;
                    }
                }
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    this.parent.upstream.request(j2);
                }
            }
            i2 = addAndGet(-i2);
            if (i2 != 0) {
                if (subscriber == null) {
                    subscriber = this.actual.get();
                }
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean checkTerminated(boolean z, boolean z2, Subscriber<? super T> subscriber, boolean z3, long j) {
        if (this.cancelled.get()) {
            while (this.queue.poll() != null) {
                j++;
            }
            if (j != 0) {
                this.parent.upstream.request(j);
            }
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.clear();
                    subscriber.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    subscriber.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable th2 = this.error;
                if (th2 != null) {
                    subscriber.onError(th2);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
        }
    }

    @Override // p114io.reactivex.internal.fuseable.QueueFuseable
    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    @Override // p114io.reactivex.internal.fuseable.SimpleQueue
    public T poll() {
        T poll = this.queue.poll();
        if (poll != null) {
            this.produced++;
            return poll;
        }
        tryReplenish();
        return null;
    }

    @Override // p114io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        if (!this.queue.isEmpty()) {
            return false;
        }
        tryReplenish();
        return true;
    }

    /* access modifiers changed from: package-private */
    public void tryReplenish() {
        int i = this.produced;
        if (i != 0) {
            this.produced = 0;
            this.parent.upstream.request((long) i);
        }
    }

    @Override // p114io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.queue;
        while (spscLinkedArrayQueue.poll() != null) {
            this.produced++;
        }
        tryReplenish();
    }
}
