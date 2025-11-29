package p114io.reactivex.internal.operators.flowable;

import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p114io.reactivex.FlowableSubscriber;
import p114io.reactivex.exceptions.Exceptions;
import p114io.reactivex.flowables.GroupedFlowable;
import p114io.reactivex.functions.Function;
import p114io.reactivex.internal.functions.ObjectHelper;
import p114io.reactivex.internal.queue.SpscLinkedArrayQueue;
import p114io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import p114io.reactivex.internal.subscriptions.SubscriptionHelper;
import p114io.reactivex.internal.util.BackpressureHelper;
import p114io.reactivex.plugins.RxJavaPlugins;

/* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupBy$GroupBySubscriber */
public final class FlowableGroupBy$GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<GroupedFlowable<K, V>> implements FlowableSubscriber<T> {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    boolean done;
    final Subscriber<? super GroupedFlowable<K, V>> downstream;
    Throwable error;
    final Queue<FlowableGroupBy$GroupedUnicast<K, V>> evictedGroups;
    volatile boolean finished;
    final AtomicInteger groupCount = new AtomicInteger(1);
    final Map<Object, FlowableGroupBy$GroupedUnicast<K, V>> groups;
    final Function<? super T, ? extends K> keySelector;
    boolean outputFused;
    final SpscLinkedArrayQueue<GroupedFlowable<K, V>> queue;
    final AtomicLong requested = new AtomicLong();
    Subscription upstream;
    final Function<? super T, ? extends V> valueSelector;

    public FlowableGroupBy$GroupBySubscriber(Subscriber<? super GroupedFlowable<K, V>> subscriber, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z, Map<Object, FlowableGroupBy$GroupedUnicast<K, V>> map, Queue<FlowableGroupBy$GroupedUnicast<K, V>> queue2) {
        this.downstream = subscriber;
        this.keySelector = function;
        this.valueSelector = function2;
        this.bufferSize = i;
        this.delayError = z;
        this.groups = map;
        this.evictedGroups = queue2;
        this.queue = new SpscLinkedArrayQueue<>(i);
    }

    @Override // p114io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.upstream, subscription)) {
            this.upstream = subscription;
            this.downstream.onSubscribe(this);
            subscription.request((long) this.bufferSize);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: io.reactivex.internal.operators.flowable.FlowableGroupBy$GroupedUnicast */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        Object obj;
        if (!this.done) {
            SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue = this.queue;
            try {
                Object apply = this.keySelector.apply(t);
                boolean z = false;
                if (apply != null) {
                    obj = apply;
                } else {
                    obj = NULL_KEY;
                }
                FlowableGroupBy$GroupedUnicast<K, V> flowableGroupBy$GroupedUnicast = this.groups.get(obj);
                if (flowableGroupBy$GroupedUnicast == null) {
                    if (!this.cancelled.get()) {
                        flowableGroupBy$GroupedUnicast = FlowableGroupBy$GroupedUnicast.createWith(apply, this.bufferSize, this, this.delayError);
                        this.groups.put(obj, flowableGroupBy$GroupedUnicast);
                        this.groupCount.getAndIncrement();
                        z = true;
                    } else {
                        return;
                    }
                }
                try {
                    Object apply2 = this.valueSelector.apply(t);
                    ObjectHelper.requireNonNull(apply2, "The valueSelector returned null");
                    flowableGroupBy$GroupedUnicast.onNext(apply2);
                    completeEvictions();
                    if (z) {
                        spscLinkedArrayQueue.offer(flowableGroupBy$GroupedUnicast);
                        drain();
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    this.upstream.cancel();
                    onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.done) {
            RxJavaPlugins.onError(th);
            return;
        }
        this.done = true;
        for (FlowableGroupBy$GroupedUnicast<K, V> flowableGroupBy$GroupedUnicast : this.groups.values()) {
            flowableGroupBy$GroupedUnicast.onError(th);
        }
        this.groups.clear();
        Queue<FlowableGroupBy$GroupedUnicast<K, V>> queue2 = this.evictedGroups;
        if (queue2 != null) {
            queue2.clear();
        }
        this.error = th;
        this.finished = true;
        drain();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (!this.done) {
            for (FlowableGroupBy$GroupedUnicast<K, V> flowableGroupBy$GroupedUnicast : this.groups.values()) {
                flowableGroupBy$GroupedUnicast.onComplete();
            }
            this.groups.clear();
            Queue<FlowableGroupBy$GroupedUnicast<K, V>> queue2 = this.evictedGroups;
            if (queue2 != null) {
                queue2.clear();
            }
            this.done = true;
            this.finished = true;
            drain();
        }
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
            completeEvictions();
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    private void completeEvictions() {
        if (this.evictedGroups != null) {
            int i = 0;
            while (true) {
                FlowableGroupBy$GroupedUnicast<K, V> poll = this.evictedGroups.poll();
                if (poll == null) {
                    break;
                }
                poll.onComplete();
                i++;
            }
            if (i != 0) {
                this.groupCount.addAndGet(-i);
            }
        }
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        this.groups.remove(k);
        if (this.groupCount.decrementAndGet() == 0) {
            this.upstream.cancel();
            if (!this.outputFused && getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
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
        SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue = this.queue;
        Subscriber<? super GroupedFlowable<K, V>> subscriber = this.downstream;
        int i = 1;
        while (!this.cancelled.get()) {
            boolean z = this.finished;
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
                } else {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            } else {
                spscLinkedArrayQueue.clear();
                subscriber.onError(th);
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void drainNormal() {
        int i;
        SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue = this.queue;
        Subscriber<? super GroupedFlowable<K, V>> subscriber = this.downstream;
        int i2 = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i == 0) {
                    break;
                }
                boolean z = this.finished;
                GroupedFlowable<K, V> poll = spscLinkedArrayQueue.poll();
                boolean z2 = poll == null;
                if (!checkTerminated(z, z2, subscriber, spscLinkedArrayQueue)) {
                    if (z2) {
                        break;
                    }
                    subscriber.onNext(poll);
                    j2++;
                } else {
                    return;
                }
            }
            if (i != 0 || !checkTerminated(this.finished, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    this.upstream.request(j2);
                }
                i2 = addAndGet(-i2);
            } else {
                return;
            }
        } while (i2 != 0);
    }

    /* access modifiers changed from: package-private */
    public boolean checkTerminated(boolean z, boolean z2, Subscriber<?> subscriber, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
        if (this.cancelled.get()) {
            spscLinkedArrayQueue.clear();
            return true;
        } else if (this.delayError) {
            if (!z || !z2) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                subscriber.onError(th);
            } else {
                subscriber.onComplete();
            }
            return true;
        } else if (!z) {
            return false;
        } else {
            Throwable th2 = this.error;
            if (th2 != null) {
                spscLinkedArrayQueue.clear();
                subscriber.onError(th2);
                return true;
            } else if (!z2) {
                return false;
            } else {
                subscriber.onComplete();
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
    public GroupedFlowable<K, V> poll() {
        return this.queue.poll();
    }

    @Override // p114io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        this.queue.clear();
    }

    @Override // p114io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }
}
