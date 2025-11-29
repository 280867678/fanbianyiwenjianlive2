package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.EmptyComponent;
import io.reactivex.p467b.AbstractC17765b;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableGroupBy<T, K, V> extends AbstractC17985a<T, AbstractC17765b<K, V>> {

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends K> f56820c;

    /* renamed from: d */
    final AbstractC17774h<? super T, ? extends V> f56821d;

    /* renamed from: e */
    final int f56822e;

    /* renamed from: f */
    final boolean f56823f;

    /* renamed from: g */
    final AbstractC17774h<? super AbstractC17773g<Object>, ? extends Map<K, Object>> f56824g;

    public FlowableGroupBy(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, int i, boolean z, AbstractC17774h<? super AbstractC17773g<Object>, ? extends Map<K, Object>> hVar3) {
        super(jVar);
        this.f56820c = hVar;
        this.f56821d = hVar2;
        this.f56822e = i;
        this.f56823f = z;
        this.f56824g = hVar3;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super AbstractC17765b<K, V>> cVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> apply;
        try {
            if (this.f56824g == null) {
                concurrentLinkedQueue = null;
                apply = new ConcurrentHashMap<>();
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                apply = this.f56824g.apply(new C17943a(concurrentLinkedQueue));
            }
            this.f57088b.m16385a((AbstractC18541o) new GroupBySubscriber(cVar, this.f56820c, this.f56821d, this.f56822e, this.f56823f, apply, concurrentLinkedQueue));
        } catch (Exception e) {
            C17797a.m17024b(e);
            cVar.onSubscribe(EmptyComponent.INSTANCE);
            cVar.onError(e);
        }
    }

    /* loaded from: classes.dex */
    public static final class GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<AbstractC17765b<K, V>> implements AbstractC18541o<T> {
        static final Object NULL_KEY = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        final AbstractC20360c<? super AbstractC17765b<K, V>> actual;
        final int bufferSize;
        final boolean delayError;
        boolean done;
        Throwable error;
        final Queue<C17944b<K, V>> evictedGroups;
        volatile boolean finished;
        final Map<Object, C17944b<K, V>> groups;
        final AbstractC17774h<? super T, ? extends K> keySelector;
        boolean outputFused;
        final C18470a<AbstractC17765b<K, V>> queue;

        /* renamed from: s */
        AbstractC20361d f56825s;
        final AbstractC17774h<? super T, ? extends V> valueSelector;
        final AtomicBoolean cancelled = new AtomicBoolean();
        final AtomicLong requested = new AtomicLong();
        final AtomicInteger groupCount = new AtomicInteger(1);

        public GroupBySubscriber(AbstractC20360c<? super AbstractC17765b<K, V>> cVar, AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, int i, boolean z, Map<Object, C17944b<K, V>> map, Queue<C17944b<K, V>> queue) {
            this.actual = cVar;
            this.keySelector = hVar;
            this.valueSelector = hVar2;
            this.bufferSize = i;
            this.delayError = z;
            this.groups = map;
            this.evictedGroups = queue;
            this.queue = new C18470a<>(i);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56825s, dVar)) {
                this.f56825s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(this.bufferSize);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                C18470a<AbstractC17765b<K, V>> aVar = this.queue;
                try {
                    K apply = this.keySelector.apply(t);
                    boolean z = false;
                    Object obj = apply != null ? apply : NULL_KEY;
                    C17944b<K, V> bVar = this.groups.get(obj);
                    if (bVar == null) {
                        if (!this.cancelled.get()) {
                            bVar = C17944b.m16893a(apply, this.bufferSize, this, this.delayError);
                            this.groups.put(obj, bVar);
                            this.groupCount.getAndIncrement();
                            z = true;
                        } else {
                            return;
                        }
                    }
                    try {
                        bVar.m16891m((C17944b) C17871a.m16931a(this.valueSelector.apply(t), "The valueSelector returned null"));
                        m16896a();
                        if (z) {
                            aVar.offer(bVar);
                            drain();
                        }
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.f56825s.cancel();
                        onError(th);
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    this.f56825s.cancel();
                    onError(th2);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            for (C17944b<K, V> bVar : this.groups.values()) {
                bVar.m16892b(th);
            }
            this.groups.clear();
            Queue<C17944b<K, V>> queue = this.evictedGroups;
            if (queue != null) {
                queue.clear();
            }
            this.error = th;
            this.finished = true;
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                for (C17944b<K, V> bVar : this.groups.values()) {
                    bVar.m16894U();
                }
                this.groups.clear();
                Queue<C17944b<K, V>> queue = this.evictedGroups;
                if (queue != null) {
                    queue.clear();
                }
                this.done = true;
                this.finished = true;
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                m16896a();
                if (this.groupCount.decrementAndGet() == 0) {
                    this.f56825s.cancel();
                }
            }
        }

        /* renamed from: a */
        private void m16896a() {
            if (this.evictedGroups != null) {
                int i = 0;
                while (true) {
                    C17944b<K, V> poll = this.evictedGroups.poll();
                    if (poll == null) {
                        break;
                    }
                    poll.m16894U();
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
                this.f56825s.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        void drain() {
            if (getAndIncrement() == 0) {
                if (this.outputFused) {
                    drainFused();
                } else {
                    drainNormal();
                }
            }
        }

        void drainFused() {
            Throwable th;
            C18470a<AbstractC17765b<K, V>> aVar = this.queue;
            AbstractC20360c<? super AbstractC17765b<K, V>> cVar = this.actual;
            int i = 1;
            while (!this.cancelled.get()) {
                boolean z = this.finished;
                if (!z || this.delayError || (th = this.error) == null) {
                    cVar.onNext(null);
                    if (z) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            cVar.onError(th2);
                            return;
                        } else {
                            cVar.onComplete();
                            return;
                        }
                    } else {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    }
                } else {
                    aVar.clear();
                    cVar.onError(th);
                    return;
                }
            }
            aVar.clear();
        }

        void drainNormal() {
            C18470a<AbstractC17765b<K, V>> aVar = this.queue;
            AbstractC20360c<? super AbstractC17765b<K, V>> cVar = this.actual;
            int i = 1;
            do {
                long j = this.requested.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.finished;
                    AbstractC17765b<K, V> poll = aVar.poll();
                    boolean z2 = poll == null;
                    if (!checkTerminated(z, z2, cVar, aVar)) {
                        if (z2) {
                            break;
                        }
                        cVar.onNext(poll);
                        j2++;
                    } else {
                        return;
                    }
                }
                if (j2 != j || !checkTerminated(this.finished, aVar.isEmpty(), cVar, aVar)) {
                    if (j2 != 0) {
                        if (j != Long.MAX_VALUE) {
                            this.requested.addAndGet(-j2);
                        }
                        this.f56825s.request(j2);
                    }
                    i = addAndGet(-i);
                } else {
                    return;
                }
            } while (i != 0);
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC20360c<?> cVar, C18470a<?> aVar) {
            if (this.cancelled.get()) {
                aVar.clear();
                return true;
            } else if (this.delayError) {
                if (!z || !z2) {
                    return false;
                }
                Throwable th = this.error;
                if (th != null) {
                    cVar.onError(th);
                } else {
                    cVar.onComplete();
                }
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th2 = this.error;
                if (th2 != null) {
                    aVar.clear();
                    cVar.onError(th2);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    cVar.onComplete();
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public AbstractC17765b<K, V> poll() {
            return this.queue.poll();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupBy$a */
    /* loaded from: classes.dex */
    static final class C17943a<K, V> implements AbstractC17773g<C17944b<K, V>> {

        /* renamed from: a */
        final Queue<C17944b<K, V>> f56826a;

        C17943a(Queue<C17944b<K, V>> queue) {
            this.f56826a = queue;
        }

        /* renamed from: a */
        public void accept(C17944b<K, V> bVar) {
            this.f56826a.offer(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupBy$b */
    /* loaded from: classes.dex */
    public static final class C17944b<K, T> extends AbstractC17765b<K, T> {

        /* renamed from: c */
        final State<T, K> f56827c;

        /* renamed from: a */
        public static <T, K> C17944b<K, T> m16893a(K k, int i, GroupBySubscriber<?, K, T> groupBySubscriber, boolean z) {
            return new C17944b<>(k, new State(i, groupBySubscriber, k, z));
        }

        protected C17944b(K k, State<T, K> state) {
            super(k);
            this.f56827c = state;
        }

        @Override // io.reactivex.AbstractC18536j
        /* renamed from: d */
        protected void mo15812d(AbstractC20360c<? super T> cVar) {
            this.f56827c.subscribe(cVar);
        }

        /* renamed from: m */
        public void m16891m(T t) {
            this.f56827c.onNext(t);
        }

        /* renamed from: b */
        public void m16892b(Throwable th) {
            this.f56827c.onError(th);
        }

        /* renamed from: U */
        public void m16894U() {
            this.f56827c.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class State<T, K> extends BasicIntQueueSubscription<T> implements AbstractC20359b<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        boolean outputFused;
        final GroupBySubscriber<?, K, T> parent;
        int produced;
        final C18470a<T> queue;
        final AtomicLong requested = new AtomicLong();
        final AtomicBoolean cancelled = new AtomicBoolean();
        final AtomicReference<AbstractC20360c<? super T>> actual = new AtomicReference<>();
        final AtomicBoolean once = new AtomicBoolean();

        State(int i, GroupBySubscriber<?, K, T> groupBySubscriber, K k, boolean z) {
            this.queue = new C18470a<>(i);
            this.parent = groupBySubscriber;
            this.key = k;
            this.delayError = z;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (this.cancelled.compareAndSet(false, true)) {
                this.parent.cancel(this.key);
            }
        }

        @Override // org.p551b.AbstractC20359b
        public void subscribe(AbstractC20360c<? super T> cVar) {
            if (this.once.compareAndSet(false, true)) {
                cVar.onSubscribe(this);
                this.actual.lazySet(cVar);
                drain();
                return;
            }
            EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), cVar);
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

        void drain() {
            if (getAndIncrement() == 0) {
                if (this.outputFused) {
                    drainFused();
                } else {
                    drainNormal();
                }
            }
        }

        void drainFused() {
            Throwable th;
            C18470a<T> aVar = this.queue;
            AbstractC20360c<? super T> cVar = this.actual.get();
            int i = 1;
            while (true) {
                if (cVar != null) {
                    if (this.cancelled.get()) {
                        aVar.clear();
                        return;
                    }
                    boolean z = this.done;
                    if (!z || this.delayError || (th = this.error) == null) {
                        cVar.onNext(null);
                        if (z) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                cVar.onError(th2);
                                return;
                            } else {
                                cVar.onComplete();
                                return;
                            }
                        }
                    } else {
                        aVar.clear();
                        cVar.onError(th);
                        return;
                    }
                }
                i = addAndGet(-i);
                if (i != 0) {
                    if (cVar == null) {
                        cVar = this.actual.get();
                    }
                } else {
                    return;
                }
            }
        }

        void drainNormal() {
            C18470a<T> aVar = this.queue;
            boolean z = this.delayError;
            AbstractC20360c<? super T> cVar = this.actual.get();
            int i = 1;
            while (true) {
                if (cVar != null) {
                    long j = this.requested.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z2 = this.done;
                        Object obj = (T) aVar.poll();
                        boolean z3 = obj == null;
                        if (!checkTerminated(z2, z3, cVar, z)) {
                            if (z3) {
                                break;
                            }
                            cVar.onNext(obj);
                            j2++;
                        } else {
                            return;
                        }
                    }
                    if (j2 == j && checkTerminated(this.done, aVar.isEmpty(), cVar, z)) {
                        return;
                    }
                    if (j2 != 0) {
                        if (j != Long.MAX_VALUE) {
                            this.requested.addAndGet(-j2);
                        }
                        this.parent.f56825s.request(j2);
                    }
                }
                i = addAndGet(-i);
                if (i != 0) {
                    if (cVar == null) {
                        cVar = this.actual.get();
                    }
                } else {
                    return;
                }
            }
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC20360c<? super T> cVar, boolean z3) {
            if (this.cancelled.get()) {
                this.queue.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = this.error;
                    if (th != null) {
                        this.queue.clear();
                        cVar.onError(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        cVar.onComplete();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        cVar.onError(th2);
                    } else {
                        cVar.onComplete();
                    }
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() {
            T poll = this.queue.poll();
            if (poll != null) {
                this.produced++;
                return poll;
            }
            int i = this.produced;
            if (i == 0) {
                return null;
            }
            this.produced = 0;
            this.parent.f56825s.request(i);
            return null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.queue.clear();
        }
    }
}
