package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17824h;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p467b.AbstractC17764a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17813d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableReplay<T> extends AbstractC17764a<T> implements AbstractC17789b, AbstractC17824h<T> {

    /* renamed from: f */
    static final Callable f56943f = new CallableC17966b();

    /* renamed from: b */
    final AbstractC18536j<T> f56944b;

    /* renamed from: c */
    final AtomicReference<ReplaySubscriber<T>> f56945c;

    /* renamed from: d */
    final Callable<? extends AbstractC17969d<T>> f56946d;

    /* renamed from: e */
    final AbstractC20359b<T> f56947e;

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$d */
    /* loaded from: classes.dex */
    interface AbstractC17969d<T> {
        void complete();

        void error(Throwable th);

        void next(T t);

        void replay(InnerSubscription<T> innerSubscription);
    }

    /* renamed from: a */
    public static <U, R> AbstractC18536j<R> m16849a(Callable<? extends AbstractC17764a<U>> callable, AbstractC17774h<? super AbstractC18536j<U>, ? extends AbstractC20359b<R>> hVar) {
        return new C17967c(callable, hVar);
    }

    /* renamed from: a */
    public static <T> AbstractC17764a<T> m16855a(AbstractC17764a<T> aVar, AbstractC17743ah ahVar) {
        return C17793a.m17107a((AbstractC17764a) new C17965a(aVar, aVar.m16443a(ahVar)));
    }

    /* renamed from: a */
    public static <T> AbstractC17764a<T> m16854a(AbstractC18536j<? extends T> jVar) {
        return m16850a((AbstractC18536j) jVar, f56943f);
    }

    /* renamed from: a */
    public static <T> AbstractC17764a<T> m16853a(AbstractC18536j<T> jVar, int i) {
        if (i == Integer.MAX_VALUE) {
            return m16854a((AbstractC18536j) jVar);
        }
        return m16850a((AbstractC18536j) jVar, (Callable) new CallableC17970e(i));
    }

    /* renamed from: a */
    public static <T> AbstractC17764a<T> m16852a(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16851a(jVar, j, timeUnit, ahVar, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static <T> AbstractC17764a<T> m16851a(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
        return m16850a((AbstractC18536j) jVar, (Callable) new CallableC17972g(i, j, timeUnit, ahVar));
    }

    /* renamed from: a */
    static <T> AbstractC17764a<T> m16850a(AbstractC18536j<T> jVar, Callable<? extends AbstractC17969d<T>> callable) {
        AtomicReference atomicReference = new AtomicReference();
        return C17793a.m17107a((AbstractC17764a) new FlowableReplay(new C17971f(atomicReference, callable), jVar, atomicReference, callable));
    }

    private FlowableReplay(AbstractC20359b<T> bVar, AbstractC18536j<T> jVar, AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends AbstractC17969d<T>> callable) {
        this.f56947e = bVar;
        this.f56944b = jVar;
        this.f56945c = atomicReference;
        this.f56946d = callable;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17824h
    /* renamed from: K_ */
    public AbstractC20359b<T> mo16844K_() {
        return this.f56944b;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f56947e.subscribe(cVar);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        this.f56945c.lazySet(null);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        ReplaySubscriber<T> replaySubscriber = this.f56945c.get();
        return replaySubscriber == null || replaySubscriber.isDisposed();
    }

    @Override // io.reactivex.p467b.AbstractC17764a
    /* renamed from: l */
    public void mo16848l(AbstractC17773g<? super AbstractC17789b> gVar) {
        ReplaySubscriber<T> replaySubscriber;
        while (true) {
            replaySubscriber = this.f56945c.get();
            if (replaySubscriber != null && !replaySubscriber.isDisposed()) {
                break;
            }
            try {
                ReplaySubscriber<T> replaySubscriber2 = new ReplaySubscriber<>(this.f56946d.call());
                if (this.f56945c.compareAndSet(replaySubscriber, replaySubscriber2)) {
                    replaySubscriber = replaySubscriber2;
                    break;
                }
            } finally {
                C17797a.m17024b(th);
                RuntimeException a = ExceptionHelper.m16589a(th);
            }
        }
        boolean z = !replaySubscriber.shouldConnect.get() && replaySubscriber.shouldConnect.compareAndSet(false, true);
        try {
            gVar.accept(replaySubscriber);
            if (z) {
                this.f56944b.m16385a((AbstractC18541o) replaySubscriber);
            }
        } catch (Throwable th) {
            if (z) {
                replaySubscriber.shouldConnect.compareAndSet(true, false);
            }
            throw ExceptionHelper.m16589a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ReplaySubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC17789b, AbstractC18541o<T> {
        static final InnerSubscription[] EMPTY = new InnerSubscription[0];
        static final InnerSubscription[] TERMINATED = new InnerSubscription[0];
        private static final long serialVersionUID = 7224554242710036740L;
        final AbstractC17969d<T> buffer;
        boolean done;
        long maxChildRequested;
        long maxUpstreamRequested;
        final AtomicInteger management = new AtomicInteger();
        final AtomicReference<InnerSubscription<T>[]> subscribers = new AtomicReference<>(EMPTY);
        final AtomicBoolean shouldConnect = new AtomicBoolean();

        ReplaySubscriber(AbstractC17969d<T> dVar) {
            this.buffer = dVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.subscribers.get() == TERMINATED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.subscribers.set(TERMINATED);
            SubscriptionHelper.cancel(this);
        }

        boolean add(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription<T>[] innerSubscriptionArr2;
            if (innerSubscription != null) {
                do {
                    innerSubscriptionArr = this.subscribers.get();
                    if (innerSubscriptionArr == TERMINATED) {
                        return false;
                    }
                    int length = innerSubscriptionArr.length;
                    innerSubscriptionArr2 = new InnerSubscription[length + 1];
                    System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr2, 0, length);
                    innerSubscriptionArr2[length] = innerSubscription;
                } while (!this.subscribers.compareAndSet(innerSubscriptionArr, innerSubscriptionArr2));
                return true;
            }
            throw new NullPointerException();
        }

        void remove(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription<T>[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = this.subscribers.get();
                int length = innerSubscriptionArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (innerSubscriptionArr[i2].equals(innerSubscription)) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            innerSubscriptionArr2 = EMPTY;
                        } else {
                            InnerSubscription<T>[] innerSubscriptionArr3 = new InnerSubscription[length - 1];
                            System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr3, 0, i);
                            System.arraycopy(innerSubscriptionArr, i + 1, innerSubscriptionArr3, i, (length - i) - 1);
                            innerSubscriptionArr2 = innerSubscriptionArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.subscribers.compareAndSet(innerSubscriptionArr, innerSubscriptionArr2));
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.setOnce(this, dVar)) {
                manageRequests();
                for (InnerSubscription<T> innerSubscription : this.subscribers.get()) {
                    this.buffer.replay(innerSubscription);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                this.buffer.next(t);
                for (InnerSubscription<T> innerSubscription : this.subscribers.get()) {
                    this.buffer.replay(innerSubscription);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (!this.done) {
                this.done = true;
                this.buffer.error(th);
                for (InnerSubscription<T> innerSubscription : this.subscribers.getAndSet(TERMINATED)) {
                    this.buffer.replay(innerSubscription);
                }
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.buffer.complete();
                for (InnerSubscription<T> innerSubscription : this.subscribers.getAndSet(TERMINATED)) {
                    this.buffer.replay(innerSubscription);
                }
            }
        }

        void manageRequests() {
            if (this.management.getAndIncrement() == 0) {
                int i = 1;
                while (!isDisposed()) {
                    InnerSubscription<T>[] innerSubscriptionArr = this.subscribers.get();
                    long j = this.maxChildRequested;
                    long j2 = j;
                    for (InnerSubscription<T> innerSubscription : innerSubscriptionArr) {
                        j2 = Math.max(j2, innerSubscription.totalRequested.get());
                    }
                    long j3 = this.maxUpstreamRequested;
                    AbstractC20361d dVar = get();
                    long j4 = j2 - j;
                    if (j4 != 0) {
                        this.maxChildRequested = j2;
                        if (dVar == null) {
                            long j5 = j3 + j4;
                            if (j5 < 0) {
                                j5 = Long.MAX_VALUE;
                            }
                            this.maxUpstreamRequested = j5;
                        } else if (j3 != 0) {
                            this.maxUpstreamRequested = 0L;
                            dVar.request(j3 + j4);
                        } else {
                            dVar.request(j4);
                        }
                    } else if (!(j3 == 0 || dVar == null)) {
                        this.maxUpstreamRequested = 0L;
                        dVar.request(j3);
                    }
                    i = this.management.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class InnerSubscription<T> extends AtomicLong implements AbstractC17789b, AbstractC20361d {
        static final long CANCELLED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        final AbstractC20360c<? super T> child;
        boolean emitting;
        Object index;
        boolean missed;
        final ReplaySubscriber<T> parent;
        final AtomicLong totalRequested = new AtomicLong();

        InnerSubscription(ReplaySubscriber<T> replaySubscriber, AbstractC20360c<? super T> cVar) {
            this.parent = replaySubscriber;
            this.child = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j) && C18521b.m16575b(this, j) != Long.MIN_VALUE) {
                C18521b.m16577a(this.totalRequested, j);
                this.parent.manageRequests();
                this.parent.buffer.replay(this);
            }
        }

        public long produced(long j) {
            return C18521b.m16573d(this, j);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == Long.MIN_VALUE;
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                this.parent.manageRequests();
            }
        }

        <U> U index() {
            return (U) this.index;
        }
    }

    /* loaded from: classes.dex */
    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements AbstractC17969d<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        UnboundedReplayBuffer(int i) {
            super(i);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.AbstractC17969d
        public void next(T t) {
            add(NotificationLite.next(t));
            this.size++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.AbstractC17969d
        public void error(Throwable th) {
            add(NotificationLite.error(th));
            this.size++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.AbstractC17969d
        public void complete() {
            add(NotificationLite.complete());
            this.size++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.AbstractC17969d
        public void replay(InnerSubscription<T> innerSubscription) {
            synchronized (innerSubscription) {
                if (innerSubscription.emitting) {
                    innerSubscription.missed = true;
                    return;
                }
                innerSubscription.emitting = true;
                AbstractC20360c<? super T> cVar = innerSubscription.child;
                while (!innerSubscription.isDisposed()) {
                    int i = this.size;
                    Integer num = (Integer) innerSubscription.index();
                    int intValue = num != null ? num.intValue() : 0;
                    long j = innerSubscription.get();
                    long j2 = j;
                    long j3 = 0;
                    while (j2 != 0 && intValue < i) {
                        Object obj = get(intValue);
                        try {
                            if (!NotificationLite.accept(obj, cVar) && !innerSubscription.isDisposed()) {
                                intValue++;
                                j2--;
                                j3++;
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            innerSubscription.dispose();
                            if (!NotificationLite.isError(obj) && !NotificationLite.isComplete(obj)) {
                                cVar.onError(th);
                                return;
                            }
                            return;
                        }
                    }
                    if (j3 != 0) {
                        innerSubscription.index = Integer.valueOf(intValue);
                        if (j != Long.MAX_VALUE) {
                            innerSubscription.produced(j3);
                        }
                    }
                    synchronized (innerSubscription) {
                        if (!innerSubscription.missed) {
                            innerSubscription.emitting = false;
                            return;
                        }
                        innerSubscription.missed = false;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final long index;
        final Object value;

        Node(Object obj, long j) {
            this.value = obj;
            this.index = j;
        }
    }

    /* loaded from: classes.dex */
    static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements AbstractC17969d<T> {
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
            Node node = new Node(null, 0L);
            this.tail = node;
            set(node);
        }

        final void addLast(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        final void removeFirst() {
            Node node = get().get();
            if (node != null) {
                this.size--;
                setFirst(node);
                return;
            }
            throw new IllegalStateException("Empty list!");
        }

        final void removeSome(int i) {
            Node node = get();
            while (i > 0) {
                node = node.get();
                i--;
                this.size--;
            }
            setFirst(node);
        }

        final void setFirst(Node node) {
            set(node);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.AbstractC17969d
        public final void next(T t) {
            Object enterTransform = enterTransform(NotificationLite.next(t));
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(enterTransform, j));
            truncate();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.AbstractC17969d
        public final void error(Throwable th) {
            Object enterTransform = enterTransform(NotificationLite.error(th));
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(enterTransform, j));
            truncateFinal();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.AbstractC17969d
        public final void complete() {
            Object enterTransform = enterTransform(NotificationLite.complete());
            long j = this.index + 1;
            this.index = j;
            addLast(new Node(enterTransform, j));
            truncateFinal();
        }

        final void trimHead() {
            Node node = get();
            if (node.value != null) {
                Node node2 = new Node(null, 0L);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.AbstractC17969d
        public final void replay(InnerSubscription<T> innerSubscription) {
            Node node;
            synchronized (innerSubscription) {
                if (innerSubscription.emitting) {
                    innerSubscription.missed = true;
                    return;
                }
                innerSubscription.emitting = true;
                while (!innerSubscription.isDisposed()) {
                    long j = innerSubscription.get();
                    boolean z = j == Long.MAX_VALUE;
                    Node node2 = (Node) innerSubscription.index();
                    if (node2 == null) {
                        node2 = getHead();
                        innerSubscription.index = node2;
                        C18521b.m16577a(innerSubscription.totalRequested, node2.index);
                    }
                    long j2 = 0;
                    while (j != 0 && (node = node2.get()) != null) {
                        Object leaveTransform = leaveTransform(node.value);
                        try {
                            if (NotificationLite.accept(leaveTransform, innerSubscription.child)) {
                                innerSubscription.index = null;
                                return;
                            }
                            j2++;
                            j--;
                            if (!innerSubscription.isDisposed()) {
                                node2 = node;
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            innerSubscription.index = null;
                            innerSubscription.dispose();
                            if (!NotificationLite.isError(leaveTransform) && !NotificationLite.isComplete(leaveTransform)) {
                                innerSubscription.child.onError(th);
                                return;
                            }
                            return;
                        }
                    }
                    if (j2 != 0) {
                        innerSubscription.index = node2;
                        if (!z) {
                            innerSubscription.produced(j2);
                        }
                    }
                    synchronized (innerSubscription) {
                        if (!innerSubscription.missed) {
                            innerSubscription.emitting = false;
                            return;
                        }
                        innerSubscription.missed = false;
                    }
                }
            }
        }

        void truncateFinal() {
            trimHead();
        }

        final void collect(Collection<? super T> collection) {
            Node head = getHead();
            while (true) {
                head = head.get();
                if (head != null) {
                    Object leaveTransform = leaveTransform(head.value);
                    if (!NotificationLite.isComplete(leaveTransform) && !NotificationLite.isError(leaveTransform)) {
                        collection.add((Object) NotificationLite.getValue(leaveTransform));
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        boolean hasError() {
            return this.tail.value != null && NotificationLite.isError(leaveTransform(this.tail.value));
        }

        boolean hasCompleted() {
            return this.tail.value != null && NotificationLite.isComplete(leaveTransform(this.tail.value));
        }

        Node getHead() {
            return get();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;

        SizeBoundReplayBuffer(int i) {
            this.limit = i;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = 3457957419649567404L;
        final int limit;
        final long maxAge;
        final AbstractC17743ah scheduler;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.scheduler = ahVar;
            this.limit = i;
            this.maxAge = j;
            this.unit = timeUnit;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        Object enterTransform(Object obj) {
            return new C17813d(obj, this.scheduler.mo17008a(this.unit), this.unit);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        Object leaveTransform(Object obj) {
            return ((C17813d) obj).m17003a();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        void truncate() {
            Node node;
            long a = this.scheduler.mo17008a(this.unit) - this.maxAge;
            Node node2 = (Node) get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                node2 = node3;
                node = node2;
                if (node2 != null) {
                    if (this.size <= this.limit) {
                        if (((C17813d) node2.value).m17000c() > a) {
                            break;
                        }
                        i++;
                        this.size--;
                        node3 = node2.get();
                    } else {
                        i++;
                        this.size--;
                        node3 = node2.get();
                    }
                } else {
                    break;
                }
            }
            if (i != 0) {
                setFirst(node);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
            setFirst(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
            return;
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void truncateFinal() {
            /*
                r10 = this;
                io.reactivex.ah r0 = r10.scheduler
                java.util.concurrent.TimeUnit r1 = r10.unit
                long r0 = r0.mo17008a(r1)
                long r2 = r10.maxAge
                long r0 = r0 - r2
                java.lang.Object r2 = r10.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r2 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r2
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r3 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r3
                r4 = 0
            L18:
                r9 = r3
                r3 = r2
                r2 = r9
                if (r2 == 0) goto L3c
                int r5 = r10.size
                r6 = 1
                if (r5 <= r6) goto L3c
                java.lang.Object r5 = r2.value
                io.reactivex.f.d r5 = (io.reactivex.p471f.C17813d) r5
                long r7 = r5.m17000c()
                int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r5 > 0) goto L3c
                int r4 = r4 + 1
                int r3 = r10.size
                int r3 = r3 - r6
                r10.size = r3
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.flowable.FlowableReplay$Node r3 = (io.reactivex.internal.operators.flowable.FlowableReplay.Node) r3
                goto L18
            L3c:
                if (r4 == 0) goto L41
                r10.setFirst(r3)
            L41:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay.SizeAndTimeBoundReplayBuffer.truncateFinal():void");
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        Node getHead() {
            Node node;
            long a = this.scheduler.mo17008a(this.unit) - this.maxAge;
            Node node2 = (Node) get();
            Node node3 = node2.get();
            while (true) {
                node2 = node3;
                node = node2;
                if (node2 != null) {
                    C17813d dVar = (C17813d) node2.value;
                    if (NotificationLite.isComplete(dVar.m17003a()) || NotificationLite.isError(dVar.m17003a()) || dVar.m17000c() > a) {
                        break;
                    }
                    node3 = node2.get();
                } else {
                    break;
                }
            }
            return node;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$c */
    /* loaded from: classes.dex */
    public static final class C17967c<R, U> extends AbstractC18536j<R> {

        /* renamed from: b */
        private final Callable<? extends AbstractC17764a<U>> f56950b;

        /* renamed from: c */
        private final AbstractC17774h<? super AbstractC18536j<U>, ? extends AbstractC20359b<R>> f56951c;

        C17967c(Callable<? extends AbstractC17764a<U>> callable, AbstractC17774h<? super AbstractC18536j<U>, ? extends AbstractC20359b<R>> hVar) {
            this.f56950b = callable;
            this.f56951c = hVar;
        }

        @Override // io.reactivex.AbstractC18536j
        /* renamed from: d */
        protected void mo15812d(AbstractC20360c<? super R> cVar) {
            try {
                AbstractC17764a aVar = (AbstractC17764a) C17871a.m16931a(this.f56950b.call(), "The connectableFactory returned null");
                try {
                    AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.f56951c.apply(aVar), "The selector returned a null Publisher");
                    SubscriberResourceWrapper subscriberResourceWrapper = new SubscriberResourceWrapper(cVar);
                    bVar.subscribe(subscriberResourceWrapper);
                    aVar.mo16848l((AbstractC17773g<? super AbstractC17789b>) new C17968a(subscriberResourceWrapper));
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    EmptySubscription.error(th, cVar);
                }
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                EmptySubscription.error(th2, cVar);
            }
        }

        /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$c$a */
        /* loaded from: classes.dex */
        final class C17968a implements AbstractC17773g<AbstractC17789b> {

            /* renamed from: b */
            private final SubscriberResourceWrapper<R> f56953b;

            C17968a(SubscriberResourceWrapper<R> subscriberResourceWrapper) {
                this.f56953b = subscriberResourceWrapper;
            }

            /* renamed from: a */
            public void accept(AbstractC17789b bVar) {
                this.f56953b.setResource(bVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$a */
    /* loaded from: classes.dex */
    public static final class C17965a<T> extends AbstractC17764a<T> {

        /* renamed from: b */
        private final AbstractC17764a<T> f56948b;

        /* renamed from: c */
        private final AbstractC18536j<T> f56949c;

        C17965a(AbstractC17764a<T> aVar, AbstractC18536j<T> jVar) {
            this.f56948b = aVar;
            this.f56949c = jVar;
        }

        @Override // io.reactivex.p467b.AbstractC17764a
        /* renamed from: l */
        public void mo16848l(AbstractC17773g<? super AbstractC17789b> gVar) {
            this.f56948b.mo16848l(gVar);
        }

        @Override // io.reactivex.AbstractC18536j
        /* renamed from: d */
        protected void mo15812d(AbstractC20360c<? super T> cVar) {
            this.f56949c.subscribe(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$e */
    /* loaded from: classes.dex */
    public static final class CallableC17970e<T> implements Callable<AbstractC17969d<T>> {

        /* renamed from: a */
        private final int f56954a;

        CallableC17970e(int i) {
            this.f56954a = i;
        }

        /* renamed from: a */
        public AbstractC17969d<T> call() {
            return new SizeBoundReplayBuffer(this.f56954a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$g */
    /* loaded from: classes.dex */
    public static final class CallableC17972g<T> implements Callable<AbstractC17969d<T>> {

        /* renamed from: a */
        private final int f56957a;

        /* renamed from: b */
        private final long f56958b;

        /* renamed from: c */
        private final TimeUnit f56959c;

        /* renamed from: d */
        private final AbstractC17743ah f56960d;

        CallableC17972g(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f56957a = i;
            this.f56958b = j;
            this.f56959c = timeUnit;
            this.f56960d = ahVar;
        }

        /* renamed from: a */
        public AbstractC17969d<T> call() {
            return new SizeAndTimeBoundReplayBuffer(this.f56957a, this.f56958b, this.f56959c, this.f56960d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$f */
    /* loaded from: classes.dex */
    public static final class C17971f<T> implements AbstractC20359b<T> {

        /* renamed from: a */
        private final AtomicReference<ReplaySubscriber<T>> f56955a;

        /* renamed from: b */
        private final Callable<? extends AbstractC17969d<T>> f56956b;

        C17971f(AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends AbstractC17969d<T>> callable) {
            this.f56955a = atomicReference;
            this.f56956b = callable;
        }

        @Override // org.p551b.AbstractC20359b
        public void subscribe(AbstractC20360c<? super T> cVar) {
            ReplaySubscriber<T> replaySubscriber;
            while (true) {
                replaySubscriber = this.f56955a.get();
                if (replaySubscriber != null) {
                    break;
                }
                try {
                    ReplaySubscriber<T> replaySubscriber2 = new ReplaySubscriber<>(this.f56956b.call());
                    if (this.f56955a.compareAndSet(null, replaySubscriber2)) {
                        replaySubscriber = replaySubscriber2;
                        break;
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    EmptySubscription.error(th, cVar);
                    return;
                }
            }
            InnerSubscription<T> innerSubscription = new InnerSubscription<>(replaySubscriber, cVar);
            cVar.onSubscribe(innerSubscription);
            replaySubscriber.add(innerSubscription);
            if (innerSubscription.isDisposed()) {
                replaySubscriber.remove(innerSubscription);
                return;
            }
            replaySubscriber.manageRequests();
            replaySubscriber.buffer.replay(innerSubscription);
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableReplay$b */
    /* loaded from: classes.dex */
    static final class CallableC17966b implements Callable<Object> {
        CallableC17966b() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return new UnboundedReplayBuffer(16);
        }
    }
}
