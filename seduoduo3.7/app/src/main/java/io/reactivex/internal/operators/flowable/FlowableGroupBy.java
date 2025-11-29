package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.GroupedFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.EmptyComponent;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableGroupBy<T, K, V> extends AbstractFlowableWithUpstream<T, GroupedFlowable<K, V>> {

    /* renamed from: c */
    public final Function<? super T, ? extends K> f36430c;

    /* renamed from: d */
    public final Function<? super T, ? extends V> f36431d;

    /* renamed from: e */
    public final int f36432e;

    /* renamed from: f */
    public final boolean f36433f;

    /* renamed from: g */
    public final Function<? super Consumer<Object>, ? extends Map<K, Object>> f36434g;

    /* loaded from: classes2.dex */
    static final class EvictionAction<K, V> implements Consumer<GroupedUnicast<K, V>> {

        /* renamed from: a */
        public final Queue<GroupedUnicast<K, V>> f36435a;

        public EvictionAction(Queue<GroupedUnicast<K, V>> queue) {
            this.f36435a = queue;
        }

        /* renamed from: a */
        public void accept(GroupedUnicast<K, V> groupedUnicast) {
            this.f36435a.offer(groupedUnicast);
        }
    }

    /* loaded from: classes2.dex */
    public static final class GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<GroupedFlowable<K, V>> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public static final Object f36436a = new Object();

        /* renamed from: b */
        public final Subscriber<? super GroupedFlowable<K, V>> f36437b;

        /* renamed from: c */
        public final Function<? super T, ? extends K> f36438c;

        /* renamed from: d */
        public final Function<? super T, ? extends V> f36439d;

        /* renamed from: e */
        public final int f36440e;

        /* renamed from: f */
        public final boolean f36441f;

        /* renamed from: g */
        public final Map<Object, GroupedUnicast<K, V>> f36442g;

        /* renamed from: h */
        public final SpscLinkedArrayQueue<GroupedFlowable<K, V>> f36443h;

        /* renamed from: i */
        public final Queue<GroupedUnicast<K, V>> f36444i;

        /* renamed from: j */
        public Subscription f36445j;

        /* renamed from: k */
        public final AtomicBoolean f36446k = new AtomicBoolean();

        /* renamed from: l */
        public final AtomicLong f36447l = new AtomicLong();

        /* renamed from: m */
        public final AtomicInteger f36448m = new AtomicInteger(1);

        /* renamed from: n */
        public Throwable f36449n;

        /* renamed from: o */
        public volatile boolean f36450o;

        /* renamed from: p */
        public boolean f36451p;

        /* renamed from: q */
        public boolean f36452q;

        public GroupBySubscriber(Subscriber<? super GroupedFlowable<K, V>> subscriber, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z, Map<Object, GroupedUnicast<K, V>> map, Queue<GroupedUnicast<K, V>> queue) {
            this.f36437b = subscriber;
            this.f36438c = function;
            this.f36439d = function2;
            this.f36440e = i;
            this.f36441f = z;
            this.f36442g = map;
            this.f36444i = queue;
            this.f36443h = new SpscLinkedArrayQueue<>(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36445j, subscription)) {
                this.f36445j = subscription;
                this.f36437b.mo289a((Subscription) this);
                subscription.mo287c(this.f36440e);
            }
        }

        /* renamed from: b */
        public void m5424b() {
            if (getAndIncrement() == 0) {
                if (this.f36452q) {
                    m5421e();
                } else {
                    m5420f();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36451p) {
                for (GroupedUnicast<K, V> groupedUnicast : this.f36442g.values()) {
                    groupedUnicast.m5416c();
                }
                this.f36442g.clear();
                Queue<GroupedUnicast<K, V>> queue = this.f36444i;
                if (queue != null) {
                    queue.clear();
                }
                this.f36451p = true;
                this.f36450o = true;
                m5424b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f36446k.compareAndSet(false, true)) {
                m5423d();
                if (this.f36448m.decrementAndGet() == 0) {
                    this.f36445j.cancel();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f36443h.clear();
        }

        /* renamed from: d */
        public final void m5423d() {
            if (this.f36444i != null) {
                int i = 0;
                while (true) {
                    GroupedUnicast<K, V> poll = this.f36444i.poll();
                    if (poll == null) {
                        break;
                    }
                    poll.m5416c();
                    i++;
                }
                if (i != 0) {
                    this.f36448m.addAndGet(-i);
                }
            }
        }

        /* renamed from: e */
        public void m5421e() {
            Throwable th;
            SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue = this.f36443h;
            Subscriber<? super GroupedFlowable<K, V>> subscriber = this.f36437b;
            int i = 1;
            while (!this.f36446k.get()) {
                boolean z = this.f36450o;
                if (!z || this.f36441f || (th = this.f36449n) == null) {
                    subscriber.mo291a((Subscriber<? super GroupedFlowable<K, V>>) null);
                    if (z) {
                        Throwable th2 = this.f36449n;
                        if (th2 != null) {
                            subscriber.mo290a(th2);
                            return;
                        } else {
                            subscriber.mo288c();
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
                    subscriber.mo290a(th);
                    return;
                }
            }
            spscLinkedArrayQueue.clear();
        }

        /* renamed from: f */
        public void m5420f() {
            int i;
            SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue = this.f36443h;
            Subscriber<? super GroupedFlowable<K, V>> subscriber = this.f36437b;
            int i2 = 1;
            do {
                long j = this.f36447l.get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z = this.f36450o;
                    GroupedFlowable<K, V> poll = spscLinkedArrayQueue.poll();
                    boolean z2 = poll == null;
                    if (!m5425a(z, z2, subscriber, spscLinkedArrayQueue)) {
                        if (z2) {
                            break;
                        }
                        subscriber.mo291a((Subscriber<? super GroupedFlowable<K, V>>) poll);
                        j2++;
                    } else {
                        return;
                    }
                }
                if (i != 0 || !m5425a(this.f36450o, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                    if (j2 != 0) {
                        if (j != Long.MAX_VALUE) {
                            this.f36447l.addAndGet(-j2);
                        }
                        this.f36445j.mo287c(j2);
                    }
                    i2 = addAndGet(-i2);
                } else {
                    return;
                }
            } while (i2 != 0);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f36443h.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public GroupedFlowable<K, V> poll() {
            return this.f36443h.poll();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36451p) {
                SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue = this.f36443h;
                try {
                    K apply = this.f36438c.apply(t);
                    boolean z = false;
                    Object obj = apply != null ? apply : f36436a;
                    GroupedUnicast groupedUnicast = this.f36442g.get(obj);
                    if (groupedUnicast == null) {
                        if (!this.f36446k.get()) {
                            groupedUnicast = GroupedUnicast.m5418a(apply, this.f36440e, this, this.f36441f);
                            this.f36442g.put(obj, groupedUnicast);
                            this.f36448m.getAndIncrement();
                            z = true;
                        } else {
                            return;
                        }
                    }
                    try {
                        V apply2 = this.f36439d.apply(t);
                        ObjectHelper.m5573a(apply2, "The valueSelector returned null");
                        groupedUnicast.m5419a((GroupedUnicast) apply2);
                        m5423d();
                        if (z) {
                            spscLinkedArrayQueue.offer(groupedUnicast);
                            m5424b();
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f36445j.cancel();
                        mo290a(th);
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    this.f36445j.cancel();
                    mo290a(th2);
                }
            }
        }

        /* renamed from: d */
        public void m5422d(K k) {
            if (k == null) {
                k = (K) f36436a;
            }
            this.f36442g.remove(k);
            if (this.f36448m.decrementAndGet() == 0) {
                this.f36445j.cancel();
                if (getAndIncrement() == 0) {
                    this.f36443h.clear();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36447l, j);
                m5424b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36451p) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36451p = true;
            for (GroupedUnicast<K, V> groupedUnicast : this.f36442g.values()) {
                groupedUnicast.m5417a(th);
            }
            this.f36442g.clear();
            Queue<GroupedUnicast<K, V>> queue = this.f36444i;
            if (queue != null) {
                queue.clear();
            }
            this.f36449n = th;
            this.f36450o = true;
            m5424b();
        }

        /* renamed from: a */
        public boolean m5425a(boolean z, boolean z2, Subscriber<?> subscriber, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            if (this.f36446k.get()) {
                spscLinkedArrayQueue.clear();
                return true;
            } else if (this.f36441f) {
                if (!z || !z2) {
                    return false;
                }
                Throwable th = this.f36449n;
                if (th != null) {
                    subscriber.mo290a(th);
                } else {
                    subscriber.mo288c();
                }
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th2 = this.f36449n;
                if (th2 != null) {
                    spscLinkedArrayQueue.clear();
                    subscriber.mo290a(th2);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    subscriber.mo288c();
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f36452q = true;
            return 2;
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super GroupedFlowable<K, V>> subscriber) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> apply;
        try {
            if (this.f36434g == null) {
                concurrentLinkedQueue = null;
                apply = new ConcurrentHashMap<>();
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                apply = this.f36434g.apply(new EvictionAction(concurrentLinkedQueue));
            }
            this.f35855b.m5745a((FlowableSubscriber) new GroupBySubscriber(subscriber, this.f36430c, this.f36431d, this.f36432e, this.f36433f, apply, concurrentLinkedQueue));
        } catch (Exception e) {
            Exceptions.m5628b(e);
            subscriber.mo289a((Subscription) EmptyComponent.INSTANCE);
            subscriber.mo290a((Throwable) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class GroupedUnicast<K, T> extends GroupedFlowable<K, T> {

        /* renamed from: c */
        public final State<T, K> f36453c;

        public GroupedUnicast(K k, State<T, K> state) {
            super(k);
            this.f36453c = state;
        }

        /* renamed from: a */
        public static <T, K> GroupedUnicast<K, T> m5418a(K k, int i, GroupBySubscriber<?, K, T> groupBySubscriber, boolean z) {
            return new GroupedUnicast<>(k, new State(i, groupBySubscriber, k, z));
        }

        @Override // io.reactivex.Flowable
        /* renamed from: b */
        public void mo4536b(Subscriber<? super T> subscriber) {
            this.f36453c.mo292a((Subscriber) subscriber);
        }

        /* renamed from: c */
        public void m5416c() {
            this.f36453c.m5411c();
        }

        /* renamed from: a */
        public void m5419a(T t) {
            this.f36453c.m5415a((State<T, K>) t);
        }

        /* renamed from: a */
        public void m5417a(Throwable th) {
            this.f36453c.m5414a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class State<T, K> extends BasicIntQueueSubscription<T> implements Publisher<T> {

        /* renamed from: a */
        public final K f36454a;

        /* renamed from: b */
        public final SpscLinkedArrayQueue<T> f36455b;

        /* renamed from: c */
        public final GroupBySubscriber<?, K, T> f36456c;

        /* renamed from: d */
        public final boolean f36457d;

        /* renamed from: f */
        public volatile boolean f36459f;

        /* renamed from: g */
        public Throwable f36460g;

        /* renamed from: k */
        public boolean f36464k;

        /* renamed from: l */
        public int f36465l;

        /* renamed from: e */
        public final AtomicLong f36458e = new AtomicLong();

        /* renamed from: h */
        public final AtomicBoolean f36461h = new AtomicBoolean();

        /* renamed from: i */
        public final AtomicReference<Subscriber<? super T>> f36462i = new AtomicReference<>();

        /* renamed from: j */
        public final AtomicBoolean f36463j = new AtomicBoolean();

        public State(int i, GroupBySubscriber<?, K, T> groupBySubscriber, K k, boolean z) {
            this.f36455b = new SpscLinkedArrayQueue<>(i);
            this.f36456c = groupBySubscriber;
            this.f36454a = k;
            this.f36457d = z;
        }

        @Override // org.reactivestreams.Publisher
        /* renamed from: a */
        public void mo292a(Subscriber<? super T> subscriber) {
            if (this.f36463j.compareAndSet(false, true)) {
                subscriber.mo289a((Subscription) this);
                this.f36462i.lazySet(subscriber);
                m5412b();
                return;
            }
            EmptySubscription.m4718a(new IllegalStateException("Only one Subscriber allowed!"), subscriber);
        }

        /* renamed from: b */
        public void m5412b() {
            if (getAndIncrement() == 0) {
                if (this.f36464k) {
                    m5410d();
                } else {
                    m5409e();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36458e, j);
                m5412b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f36461h.compareAndSet(false, true)) {
                this.f36456c.m5422d(this.f36454a);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f36455b.clear();
        }

        /* renamed from: d */
        public void m5410d() {
            Throwable th;
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f36455b;
            Subscriber<? super T> subscriber = this.f36462i.get();
            int i = 1;
            while (true) {
                if (subscriber != null) {
                    if (this.f36461h.get()) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    boolean z = this.f36459f;
                    if (!z || this.f36457d || (th = this.f36460g) == null) {
                        subscriber.mo291a((Subscriber<? super T>) null);
                        if (z) {
                            Throwable th2 = this.f36460g;
                            if (th2 != null) {
                                subscriber.mo290a(th2);
                                return;
                            } else {
                                subscriber.mo288c();
                                return;
                            }
                        }
                    } else {
                        spscLinkedArrayQueue.clear();
                        subscriber.mo290a(th);
                        return;
                    }
                }
                i = addAndGet(-i);
                if (i != 0) {
                    if (subscriber == null) {
                        subscriber = this.f36462i.get();
                    }
                } else {
                    return;
                }
            }
        }

        /* renamed from: e */
        public void m5409e() {
            int i;
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f36455b;
            boolean z = this.f36457d;
            Subscriber<? super T> subscriber = this.f36462i.get();
            int i2 = 1;
            while (true) {
                if (subscriber != null) {
                    long j = this.f36458e.get();
                    long j2 = 0;
                    while (true) {
                        i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                        if (i == 0) {
                            break;
                        }
                        boolean z2 = this.f36459f;
                        Object obj = (T) spscLinkedArrayQueue.poll();
                        boolean z3 = obj == null;
                        if (!m5413a(z2, z3, subscriber, z)) {
                            if (z3) {
                                break;
                            }
                            subscriber.mo291a((Subscriber<? super T>) obj);
                            j2++;
                        } else {
                            return;
                        }
                    }
                    if (i == 0 && m5413a(this.f36459f, spscLinkedArrayQueue.isEmpty(), subscriber, z)) {
                        return;
                    }
                    if (j2 != 0) {
                        if (j != Long.MAX_VALUE) {
                            this.f36458e.addAndGet(-j2);
                        }
                        this.f36456c.f36445j.mo287c(j2);
                    }
                }
                i2 = addAndGet(-i2);
                if (i2 != 0) {
                    if (subscriber == null) {
                        subscriber = this.f36462i.get();
                    }
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f36455b.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() {
            T poll = this.f36455b.poll();
            if (poll != null) {
                this.f36465l++;
                return poll;
            }
            int i = this.f36465l;
            if (i == 0) {
                return null;
            }
            this.f36465l = 0;
            this.f36456c.f36445j.mo287c(i);
            return null;
        }

        /* renamed from: c */
        public void m5411c() {
            this.f36459f = true;
            m5412b();
        }

        /* renamed from: a */
        public void m5415a(T t) {
            this.f36455b.offer(t);
            m5412b();
        }

        /* renamed from: a */
        public void m5414a(Throwable th) {
            this.f36460g = th;
            this.f36459f = true;
            m5412b();
        }

        /* renamed from: a */
        public boolean m5413a(boolean z, boolean z2, Subscriber<? super T> subscriber, boolean z3) {
            if (this.f36461h.get()) {
                this.f36455b.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = this.f36460g;
                    if (th != null) {
                        this.f36455b.clear();
                        subscriber.mo290a(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        subscriber.mo288c();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = this.f36460g;
                    if (th2 != null) {
                        subscriber.mo290a(th2);
                    } else {
                        subscriber.mo288c();
                    }
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f36464k = true;
            return 2;
        }
    }
}
