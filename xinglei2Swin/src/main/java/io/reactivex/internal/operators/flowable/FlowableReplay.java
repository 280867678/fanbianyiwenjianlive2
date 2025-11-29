package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableReplay<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, ResettableConnectable {
    static final Callable DEFAULT_UNBOUNDED_FACTORY = new DefaultUnboundedFactory();
    final Callable<? extends ReplayBuffer<T>> bufferFactory;
    final AtomicReference<ReplaySubscriber<T>> current;
    final Publisher<T> onSubscribe;
    final Flowable<T> source;

    interface ReplayBuffer<T> {
        void complete();

        void error(Throwable th);

        void next(T t);

        void replay(InnerSubscription<T> innerSubscription);
    }

    static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        long index;
        int size;
        Node tail;

        Object enterTransform(Object obj) {
            return obj;
        }

        Object leaveTransform(Object obj) {
            return obj;
        }

        void truncate() {
        }

        BoundedReplayBuffer() {
            Node node = new Node(null, 0);
            this.tail = node;
            set(node);
        }

        final void addLast(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        final void removeFirst() {
            Node node = (Node) ((Node) get()).get();
            if (node != null) {
                this.size--;
                setFirst(node);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }

        final void removeSome(int i) {
            AtomicReference atomicReference = (Node) get();
            while (i > 0) {
                Node node = (Node) atomicReference.get();
                i--;
                this.size--;
            }
            setFirst(atomicReference);
        }

        final void setFirst(Node node) {
            set(node);
        }

        public final void next(T t) {
            t = enterTransform(NotificationLite.next(t));
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(t, j));
            truncate();
        }

        public final void error(Throwable th) {
            th = enterTransform(NotificationLite.error(th));
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(th, j));
            truncateFinal();
        }

        public final void complete() {
            Object enterTransform = enterTransform(NotificationLite.complete());
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(enterTransform, j));
            truncateFinal();
        }

        final void trimHead() {
            Node node = (Node) get();
            if (node.value != null) {
                AtomicReference node2 = new Node(null, 0);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void replay(io.reactivex.internal.operators.flowable.FlowableReplay.InnerSubscription<T> r14) {
            /*
            r13 = this;
            monitor-enter(r14);
            r0 = r14.emitting;	 Catch:{ all -> 0x009f }
            r1 = 1;
            if (r0 == 0) goto L_0x000a;
        L_0x0006:
            r14.missed = r1;	 Catch:{ all -> 0x009f }
            monitor-exit(r14);	 Catch:{ all -> 0x009f }
            return;
        L_0x000a:
            r14.emitting = r1;	 Catch:{ all -> 0x009f }
            monitor-exit(r14);	 Catch:{ all -> 0x009f }
        L_0x000d:
            r0 = r14.isDisposed();
            if (r0 == 0) goto L_0x0014;
        L_0x0013:
            return;
        L_0x0014:
            r2 = r14.get();
            r4 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
            r0 = 0;
            r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1));
            if (r6 != 0) goto L_0x0024;
        L_0x0022:
            r4 = 1;
            goto L_0x0025;
        L_0x0024:
            r4 = 0;
        L_0x0025:
            r5 = r14.index();
            r5 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r5;
            r6 = 0;
            if (r5 != 0) goto L_0x003c;
        L_0x002f:
            r5 = r13.getHead();
            r14.index = r5;
            r8 = r14.totalRequested;
            r9 = r5.index;
            io.reactivex.internal.util.BackpressureHelper.add(r8, r9);
        L_0x003c:
            r8 = r6;
        L_0x003d:
            r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1));
            if (r10 == 0) goto L_0x0083;
        L_0x0041:
            r10 = r5.get();
            r10 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r10;
            if (r10 == 0) goto L_0x0083;
        L_0x0049:
            r5 = r10.value;
            r5 = r13.leaveTransform(r5);
            r11 = 0;
            r12 = r14.child;	 Catch:{ all -> 0x0068 }
            r12 = io.reactivex.internal.util.NotificationLite.accept(r5, r12);	 Catch:{ all -> 0x0068 }
            if (r12 == 0) goto L_0x005b;
        L_0x0058:
            r14.index = r11;	 Catch:{ all -> 0x0068 }
            return;
        L_0x005b:
            r11 = 1;
            r8 = r8 + r11;
            r2 = r2 - r11;
            r5 = r14.isDisposed();
            if (r5 == 0) goto L_0x0066;
        L_0x0065:
            return;
        L_0x0066:
            r5 = r10;
            goto L_0x003d;
        L_0x0068:
            r0 = move-exception;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0);
            r14.index = r11;
            r14.dispose();
            r1 = io.reactivex.internal.util.NotificationLite.isError(r5);
            if (r1 != 0) goto L_0x0082;
        L_0x0077:
            r1 = io.reactivex.internal.util.NotificationLite.isComplete(r5);
            if (r1 != 0) goto L_0x0082;
        L_0x007d:
            r14 = r14.child;
            r14.onError(r0);
        L_0x0082:
            return;
        L_0x0083:
            r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1));
            if (r2 == 0) goto L_0x008e;
        L_0x0087:
            r14.index = r5;
            if (r4 != 0) goto L_0x008e;
        L_0x008b:
            r14.produced(r8);
        L_0x008e:
            monitor-enter(r14);
            r2 = r14.missed;	 Catch:{ all -> 0x009c }
            if (r2 != 0) goto L_0x0097;
        L_0x0093:
            r14.emitting = r0;	 Catch:{ all -> 0x009c }
            monitor-exit(r14);	 Catch:{ all -> 0x009c }
            return;
        L_0x0097:
            r14.missed = r0;	 Catch:{ all -> 0x009c }
            monitor-exit(r14);	 Catch:{ all -> 0x009c }
            goto L_0x000d;
        L_0x009c:
            r0 = move-exception;
            monitor-exit(r14);	 Catch:{ all -> 0x009c }
            throw r0;
        L_0x009f:
            r0 = move-exception;
            monitor-exit(r14);	 Catch:{ all -> 0x009f }
            goto L_0x00a3;
        L_0x00a2:
            throw r0;
        L_0x00a3:
            goto L_0x00a2;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer.replay(io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription):void");
        }

        void truncateFinal() {
            trimHead();
        }

        final void collect(Collection<? super T> collection) {
            AtomicReference head = getHead();
            while (true) {
                Node node = (Node) head.get();
                if (node != null) {
                    Object leaveTransform = leaveTransform(node.value);
                    if (!NotificationLite.isComplete(leaveTransform)) {
                        if (!NotificationLite.isError(leaveTransform)) {
                            collection.add(NotificationLite.getValue(leaveTransform));
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }

        boolean hasError() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.isError(leaveTransform(obj));
        }

        boolean hasCompleted() {
            Object obj = this.tail.value;
            return obj != null && NotificationLite.isComplete(leaveTransform(obj));
        }

        Node getHead() {
            return (Node) get();
        }
    }

    static final class ConnectableFlowableReplay<T> extends ConnectableFlowable<T> {
        private final ConnectableFlowable<T> cf;
        private final Flowable<T> flowable;

        ConnectableFlowableReplay(ConnectableFlowable<T> connectableFlowable, Flowable<T> flowable) {
            this.cf = connectableFlowable;
            this.flowable = flowable;
        }

        public void connect(Consumer<? super Disposable> consumer) {
            this.cf.connect(consumer);
        }

        protected void subscribeActual(Subscriber<? super T> subscriber) {
            this.flowable.subscribe(subscriber);
        }
    }

    static final class DefaultUnboundedFactory implements Callable<Object> {
        DefaultUnboundedFactory() {
        }

        public Object call() {
            return new UnboundedReplayBuffer(16);
        }
    }

    static final class InnerSubscription<T> extends AtomicLong implements Subscription, Disposable {
        static final long CANCELLED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        final Subscriber<? super T> child;
        boolean emitting;
        Object index;
        boolean missed;
        final ReplaySubscriber<T> parent;
        final AtomicLong totalRequested = new AtomicLong();

        InnerSubscription(ReplaySubscriber<T> replaySubscriber, Subscriber<? super T> subscriber) {
            this.parent = replaySubscriber;
            this.child = subscriber;
        }

        public void request(long j) {
            if (SubscriptionHelper.validate(j) && BackpressureHelper.addCancel(this, j) != Long.MIN_VALUE) {
                BackpressureHelper.add(this.totalRequested, j);
                this.parent.manageRequests();
                this.parent.buffer.replay(this);
            }
        }

        public long produced(long j) {
            return BackpressureHelper.producedCancel(this, j);
        }

        public boolean isDisposed() {
            return get() == Long.MIN_VALUE;
        }

        public void cancel() {
            dispose();
        }

        public void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                this.parent.manageRequests();
            }
        }

        <U> U index() {
            return this.index;
        }
    }

    static final class MulticastFlowable<R, U> extends Flowable<R> {
        private final Callable<? extends ConnectableFlowable<U>> connectableFactory;
        private final Function<? super Flowable<U>, ? extends Publisher<R>> selector;

        final class DisposableConsumer implements Consumer<Disposable> {
            private final SubscriberResourceWrapper<R> srw;

            DisposableConsumer(SubscriberResourceWrapper<R> subscriberResourceWrapper) {
                this.srw = subscriberResourceWrapper;
            }

            public void accept(Disposable disposable) {
                this.srw.setResource(disposable);
            }
        }

        MulticastFlowable(Callable<? extends ConnectableFlowable<U>> callable, Function<? super Flowable<U>, ? extends Publisher<R>> function) {
            this.connectableFactory = callable;
            this.selector = function;
        }

        protected void subscribeActual(Subscriber<? super R> subscriber) {
            try {
                ConnectableFlowable connectableFlowable = (ConnectableFlowable) ObjectHelper.requireNonNull(this.connectableFactory.call(), "The connectableFactory returned null");
                try {
                    Publisher publisher = (Publisher) ObjectHelper.requireNonNull(this.selector.apply(connectableFlowable), "The selector returned a null Publisher");
                    Object subscriberResourceWrapper = new SubscriberResourceWrapper(subscriber);
                    publisher.subscribe(subscriberResourceWrapper);
                    connectableFlowable.connect(new DisposableConsumer(subscriberResourceWrapper));
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    EmptySubscription.error(th, subscriber);
                }
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                EmptySubscription.error(th2, subscriber);
            }
        }
    }

    static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final long index;
        final Object value;

        Node(Object obj, long j) {
            this.value = obj;
            this.index = j;
        }
    }

    static final class ReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {
        private final int bufferSize;

        ReplayBufferTask(int i) {
            this.bufferSize = i;
        }

        public ReplayBuffer<T> call() {
            return new SizeBoundReplayBuffer(this.bufferSize);
        }
    }

    static final class ReplayPublisher<T> implements Publisher<T> {
        private final Callable<? extends ReplayBuffer<T>> bufferFactory;
        private final AtomicReference<ReplaySubscriber<T>> curr;

        ReplayPublisher(AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends ReplayBuffer<T>> callable) {
            this.curr = atomicReference;
            this.bufferFactory = callable;
        }

        public void subscribe(Subscriber<? super T> subscriber) {
            ReplaySubscriber replaySubscriber;
            ReplaySubscriber replaySubscriber2;
            while (true) {
                replaySubscriber = (ReplaySubscriber) this.curr.get();
                if (replaySubscriber != null) {
                    break;
                }
                try {
                    replaySubscriber2 = new ReplaySubscriber((ReplayBuffer) this.bufferFactory.call());
                    if (this.curr.compareAndSet(null, replaySubscriber2)) {
                        break;
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    EmptySubscription.error(th, subscriber);
                    return;
                }
            }
            replaySubscriber = replaySubscriber2;
            InnerSubscription innerSubscription = new InnerSubscription(replaySubscriber, subscriber);
            subscriber.onSubscribe(innerSubscription);
            replaySubscriber.add(innerSubscription);
            if (innerSubscription.isDisposed() != null) {
                replaySubscriber.remove(innerSubscription);
                return;
            }
            replaySubscriber.manageRequests();
            replaySubscriber.buffer.replay(innerSubscription);
        }
    }

    static final class ReplaySubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Disposable {
        static final InnerSubscription[] EMPTY = new InnerSubscription[0];
        static final InnerSubscription[] TERMINATED = new InnerSubscription[0];
        private static final long serialVersionUID = 7224554242710036740L;
        final ReplayBuffer<T> buffer;
        boolean done;
        final AtomicInteger management = new AtomicInteger();
        long maxChildRequested;
        long maxUpstreamRequested;
        final AtomicBoolean shouldConnect = new AtomicBoolean();
        final AtomicReference<InnerSubscription<T>[]> subscribers = new AtomicReference(EMPTY);

        ReplaySubscriber(ReplayBuffer<T> replayBuffer) {
            this.buffer = replayBuffer;
        }

        public boolean isDisposed() {
            return this.subscribers.get() == TERMINATED;
        }

        public void dispose() {
            this.subscribers.set(TERMINATED);
            SubscriptionHelper.cancel(this);
        }

        boolean add(InnerSubscription<T> innerSubscription) {
            if (innerSubscription != null) {
                InnerSubscription[] innerSubscriptionArr;
                Object obj;
                do {
                    innerSubscriptionArr = (InnerSubscription[]) this.subscribers.get();
                    if (innerSubscriptionArr == TERMINATED) {
                        return false;
                    }
                    int length = innerSubscriptionArr.length;
                    obj = new InnerSubscription[(length + 1)];
                    System.arraycopy(innerSubscriptionArr, 0, obj, 0, length);
                    obj[length] = innerSubscription;
                } while (!this.subscribers.compareAndSet(innerSubscriptionArr, obj));
                return true;
            }
            throw new NullPointerException();
        }

        void remove(InnerSubscription<T> innerSubscription) {
            InnerSubscription[] innerSubscriptionArr;
            Object obj;
            do {
                innerSubscriptionArr = (InnerSubscription[]) this.subscribers.get();
                int length = innerSubscriptionArr.length;
                if (length != 0) {
                    int i = -1;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (innerSubscriptionArr[i2].equals(innerSubscription)) {
                            i = i2;
                            break;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            obj = EMPTY;
                        } else {
                            Object obj2 = new InnerSubscription[(length - 1)];
                            System.arraycopy(innerSubscriptionArr, 0, obj2, 0, i);
                            System.arraycopy(innerSubscriptionArr, i + 1, obj2, i, (length - i) - 1);
                            obj = obj2;
                        }
                    } else {
                        return;
                    }
                }
                return;
            } while (!this.subscribers.compareAndSet(innerSubscriptionArr, obj));
        }

        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.setOnce(this, subscription) != null) {
                manageRequests();
                for (InnerSubscription replay : (InnerSubscription[]) this.subscribers.get()) {
                    this.buffer.replay(replay);
                }
            }
        }

        public void onNext(T t) {
            if (!this.done) {
                this.buffer.next(t);
                for (InnerSubscription replay : (InnerSubscription[]) this.subscribers.get()) {
                    this.buffer.replay(replay);
                }
            }
        }

        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.onError(th);
                return;
            }
            this.done = true;
            this.buffer.error(th);
            for (InnerSubscription replay : (InnerSubscription[]) this.subscribers.getAndSet(TERMINATED)) {
                this.buffer.replay(replay);
            }
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.buffer.complete();
                for (InnerSubscription replay : (InnerSubscription[]) this.subscribers.getAndSet(TERMINATED)) {
                    this.buffer.replay(replay);
                }
            }
        }

        void manageRequests() {
            if (this.management.getAndIncrement() == 0) {
                int i = 1;
                while (!isDisposed()) {
                    InnerSubscription[] innerSubscriptionArr = (InnerSubscription[]) this.subscribers.get();
                    long j = this.maxChildRequested;
                    long j2 = j;
                    for (InnerSubscription innerSubscription : innerSubscriptionArr) {
                        j2 = Math.max(j2, innerSubscription.totalRequested.get());
                    }
                    long j3 = this.maxUpstreamRequested;
                    Subscription subscription = (Subscription) get();
                    j = j2 - j;
                    if (j != 0) {
                        this.maxChildRequested = j2;
                        if (subscription == null) {
                            j3 += j;
                            if (j3 < 0) {
                                j3 = Long.MAX_VALUE;
                            }
                            this.maxUpstreamRequested = j3;
                        } else if (j3 != 0) {
                            this.maxUpstreamRequested = 0;
                            subscription.request(j3 + j);
                        } else {
                            subscription.request(j);
                        }
                    } else if (!(j3 == 0 || subscription == null)) {
                        this.maxUpstreamRequested = 0;
                        subscription.request(j3);
                    }
                    i = this.management.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }
    }

    static final class ScheduledReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {
        private final int bufferSize;
        private final long maxAge;
        private final Scheduler scheduler;
        private final TimeUnit unit;

        ScheduledReplayBufferTask(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.bufferSize = i;
            this.maxAge = j;
            this.unit = timeUnit;
            this.scheduler = scheduler;
        }

        public ReplayBuffer<T> call() {
            return new SizeAndTimeBoundReplayBuffer(this.bufferSize, this.maxAge, this.unit, this.scheduler);
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        final int limit;
        final long maxAge;
        final Scheduler scheduler;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.scheduler = scheduler;
            this.limit = i;
            this.maxAge = j;
            this.unit = timeUnit;
        }

        Object enterTransform(Object obj) {
            return new Timed(obj, this.scheduler.now(this.unit), this.unit);
        }

        Object leaveTransform(Object obj) {
            return ((Timed) obj).value();
        }

        void truncate() {
            long now = this.scheduler.now(this.unit) - this.maxAge;
            AtomicReference atomicReference = (Node) get();
            AtomicReference atomicReference2 = (Node) atomicReference.get();
            int i = 0;
            while (true) {
                AtomicReference atomicReference3 = atomicReference2;
                atomicReference2 = atomicReference;
                atomicReference = atomicReference3;
                if (atomicReference == null) {
                    break;
                }
                int i2 = this.size;
                if (i2 <= this.limit) {
                    if (((Timed) atomicReference.value).time() > now) {
                        break;
                    }
                    i++;
                    this.size--;
                    atomicReference2 = (Node) atomicReference.get();
                } else {
                    i++;
                    this.size = i2 - 1;
                    atomicReference2 = (Node) atomicReference.get();
                }
            }
            if (i != 0) {
                setFirst(atomicReference2);
            }
        }

        void truncateFinal() {
            long now = this.scheduler.now(this.unit) - this.maxAge;
            AtomicReference atomicReference = (Node) get();
            AtomicReference atomicReference2 = (Node) atomicReference.get();
            int i = 0;
            while (true) {
                AtomicReference atomicReference3 = atomicReference2;
                atomicReference2 = atomicReference;
                atomicReference = atomicReference3;
                if (atomicReference != null && this.size > 1 && ((Timed) atomicReference.value).time() <= now) {
                    i++;
                    this.size--;
                    Node node = (Node) atomicReference.get();
                } else if (i != 0) {
                    setFirst(atomicReference2);
                }
            }
            if (i != 0) {
                setFirst(atomicReference2);
            }
        }

        Node getHead() {
            long now = this.scheduler.now(this.unit) - this.maxAge;
            AtomicReference atomicReference = (Node) get();
            AtomicReference atomicReference2 = (Node) atomicReference.get();
            while (true) {
                AtomicReference atomicReference3 = atomicReference2;
                atomicReference2 = atomicReference;
                atomicReference = atomicReference3;
                if (atomicReference != null) {
                    Timed timed = (Timed) atomicReference.value;
                    if (!NotificationLite.isComplete(timed.value())) {
                        if (!NotificationLite.isError(timed.value())) {
                            if (timed.time() > now) {
                                break;
                            }
                            Node node = (Node) atomicReference.get();
                        } else {
                            break;
                        }
                    }
                    break;
                }
                break;
            }
            return atomicReference2;
        }
    }

    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;

        SizeBoundReplayBuffer(int i) {
            this.limit = i;
        }

        void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }
    }

    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        UnboundedReplayBuffer(int i) {
            super(i);
        }

        public void next(T t) {
            add(NotificationLite.next(t));
            this.size++;
        }

        public void error(Throwable th) {
            add(NotificationLite.error(th));
            this.size++;
        }

        public void complete() {
            add(NotificationLite.complete());
            this.size++;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void replay(io.reactivex.internal.operators.flowable.FlowableReplay.InnerSubscription<T> r15) {
            /*
            r14 = this;
            monitor-enter(r15);
            r0 = r15.emitting;	 Catch:{ all -> 0x008b }
            r1 = 1;
            if (r0 == 0) goto L_0x000a;
        L_0x0006:
            r15.missed = r1;	 Catch:{ all -> 0x008b }
            monitor-exit(r15);	 Catch:{ all -> 0x008b }
            return;
        L_0x000a:
            r15.emitting = r1;	 Catch:{ all -> 0x008b }
            monitor-exit(r15);	 Catch:{ all -> 0x008b }
            r0 = r15.child;
        L_0x000f:
            r1 = r15.isDisposed();
            if (r1 == 0) goto L_0x0016;
        L_0x0015:
            return;
        L_0x0016:
            r1 = r14.size;
            r2 = r15.index();
            r2 = (java.lang.Integer) r2;
            r3 = 0;
            if (r2 == 0) goto L_0x0026;
        L_0x0021:
            r2 = r2.intValue();
            goto L_0x0027;
        L_0x0026:
            r2 = 0;
        L_0x0027:
            r4 = r15.get();
            r6 = 0;
            r8 = r4;
            r10 = r6;
        L_0x002f:
            r12 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1));
            if (r12 == 0) goto L_0x0065;
        L_0x0033:
            if (r2 >= r1) goto L_0x0065;
        L_0x0035:
            r12 = r14.get(r2);
            r12 = io.reactivex.internal.util.NotificationLite.accept(r12, r0);	 Catch:{ all -> 0x004e }
            if (r12 == 0) goto L_0x0040;
        L_0x003f:
            return;
        L_0x0040:
            r12 = r15.isDisposed();
            if (r12 == 0) goto L_0x0047;
        L_0x0046:
            return;
        L_0x0047:
            r2 = r2 + 1;
            r12 = 1;
            r8 = r8 - r12;
            r10 = r10 + r12;
            goto L_0x002f;
        L_0x004e:
            r1 = move-exception;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r1);
            r15.dispose();
            r15 = io.reactivex.internal.util.NotificationLite.isError(r12);
            if (r15 != 0) goto L_0x0064;
        L_0x005b:
            r15 = io.reactivex.internal.util.NotificationLite.isComplete(r12);
            if (r15 != 0) goto L_0x0064;
        L_0x0061:
            r0.onError(r1);
        L_0x0064:
            return;
        L_0x0065:
            r1 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1));
            if (r1 == 0) goto L_0x007b;
        L_0x0069:
            r1 = java.lang.Integer.valueOf(r2);
            r15.index = r1;
            r1 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
            r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1));
            if (r6 == 0) goto L_0x007b;
        L_0x0078:
            r15.produced(r10);
        L_0x007b:
            monitor-enter(r15);
            r1 = r15.missed;	 Catch:{ all -> 0x0088 }
            if (r1 != 0) goto L_0x0084;
        L_0x0080:
            r15.emitting = r3;	 Catch:{ all -> 0x0088 }
            monitor-exit(r15);	 Catch:{ all -> 0x0088 }
            return;
        L_0x0084:
            r15.missed = r3;	 Catch:{ all -> 0x0088 }
            monitor-exit(r15);	 Catch:{ all -> 0x0088 }
            goto L_0x000f;
        L_0x0088:
            r0 = move-exception;
            monitor-exit(r15);	 Catch:{ all -> 0x0088 }
            throw r0;
        L_0x008b:
            r0 = move-exception;
            monitor-exit(r15);	 Catch:{ all -> 0x008b }
            goto L_0x008f;
        L_0x008e:
            throw r0;
        L_0x008f:
            goto L_0x008e;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.UnboundedReplayBuffer.replay(io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription):void");
        }
    }

    public static <U, R> Flowable<R> multicastSelector(Callable<? extends ConnectableFlowable<U>> callable, Function<? super Flowable<U>, ? extends Publisher<R>> function) {
        return new MulticastFlowable(callable, function);
    }

    public static <T> ConnectableFlowable<T> observeOn(ConnectableFlowable<T> connectableFlowable, Scheduler scheduler) {
        return RxJavaPlugins.onAssembly(new ConnectableFlowableReplay(connectableFlowable, connectableFlowable.observeOn(scheduler)));
    }

    public static <T> ConnectableFlowable<T> createFrom(Flowable<? extends T> flowable) {
        return create((Flowable) flowable, DEFAULT_UNBOUNDED_FACTORY);
    }

    public static <T> ConnectableFlowable<T> create(Flowable<T> flowable, int i) {
        if (i == Integer.MAX_VALUE) {
            return createFrom(flowable);
        }
        return create((Flowable) flowable, new ReplayBufferTask(i));
    }

    public static <T> ConnectableFlowable<T> create(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return create(flowable, j, timeUnit, scheduler, Integer.MAX_VALUE);
    }

    public static <T> ConnectableFlowable<T> create(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return create((Flowable) flowable, new ScheduledReplayBufferTask(i, j, timeUnit, scheduler));
    }

    static <T> ConnectableFlowable<T> create(Flowable<T> flowable, Callable<? extends ReplayBuffer<T>> callable) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.onAssembly(new FlowableReplay(new ReplayPublisher(atomicReference, callable), flowable, atomicReference, callable));
    }

    private FlowableReplay(Publisher<T> publisher, Flowable<T> flowable, AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends ReplayBuffer<T>> callable) {
        this.onSubscribe = publisher;
        this.source = flowable;
        this.current = atomicReference;
        this.bufferFactory = callable;
    }

    public Publisher<T> source() {
        return this.source;
    }

    protected void subscribeActual(Subscriber<? super T> subscriber) {
        this.onSubscribe.subscribe(subscriber);
    }

    public void resetIf(Disposable disposable) {
        this.current.compareAndSet((ReplaySubscriber) disposable, null);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void connect(io.reactivex.functions.Consumer<? super io.reactivex.disposables.Disposable> r5) {
        /*
        r4 = this;
    L_0x0000:
        r0 = r4.current;
        r0 = r0.get();
        r0 = (io.reactivex.internal.operators.flowable.FlowableReplay.ReplaySubscriber) r0;
        if (r0 == 0) goto L_0x0010;
    L_0x000a:
        r1 = r0.isDisposed();
        if (r1 == 0) goto L_0x0027;
    L_0x0010:
        r1 = r4.bufferFactory;	 Catch:{ all -> 0x0057 }
        r1 = r1.call();	 Catch:{ all -> 0x0057 }
        r1 = (io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer) r1;	 Catch:{ all -> 0x0057 }
        r2 = new io.reactivex.internal.operators.flowable.FlowableReplay$ReplaySubscriber;
        r2.<init>(r1);
        r1 = r4.current;
        r0 = r1.compareAndSet(r0, r2);
        if (r0 != 0) goto L_0x0026;
    L_0x0025:
        goto L_0x0000;
    L_0x0026:
        r0 = r2;
    L_0x0027:
        r1 = r0.shouldConnect;
        r1 = r1.get();
        r2 = 1;
        r3 = 0;
        if (r1 != 0) goto L_0x003b;
    L_0x0031:
        r1 = r0.shouldConnect;
        r1 = r1.compareAndSet(r3, r2);
        if (r1 == 0) goto L_0x003b;
    L_0x0039:
        r1 = 1;
        goto L_0x003c;
    L_0x003b:
        r1 = 0;
    L_0x003c:
        r5.accept(r0);	 Catch:{ all -> 0x0047 }
        if (r1 == 0) goto L_0x0046;
    L_0x0041:
        r5 = r4.source;
        r5.subscribe(r0);
    L_0x0046:
        return;
    L_0x0047:
        r5 = move-exception;
        if (r1 == 0) goto L_0x004f;
    L_0x004a:
        r0 = r0.shouldConnect;
        r0.compareAndSet(r2, r3);
    L_0x004f:
        io.reactivex.exceptions.Exceptions.throwIfFatal(r5);
        r5 = io.reactivex.internal.util.ExceptionHelper.wrapOrThrow(r5);
        throw r5;
    L_0x0057:
        r5 = move-exception;
        io.reactivex.exceptions.Exceptions.throwIfFatal(r5);
        r5 = io.reactivex.internal.util.ExceptionHelper.wrapOrThrow(r5);
        goto L_0x0061;
    L_0x0060:
        throw r5;
    L_0x0061:
        goto L_0x0060;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.connect(io.reactivex.functions.Consumer):void");
    }
}
