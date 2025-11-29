package io.reactivex.subjects;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ReplaySubject<T> extends AbstractC18578c<T> {

    /* renamed from: c */
    static final ReplayDisposable[] f59145c = new ReplayDisposable[0];

    /* renamed from: d */
    static final ReplayDisposable[] f59146d = new ReplayDisposable[0];

    /* renamed from: f */
    private static final Object[] f59147f = new Object[0];

    /* renamed from: a */
    final AbstractC18574a<T> f59148a;

    /* renamed from: b */
    final AtomicReference<ReplayDisposable<T>[]> f59149b = new AtomicReference<>(f59145c);

    /* renamed from: e */
    boolean f59150e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.subjects.ReplaySubject$a */
    /* loaded from: classes.dex */
    public interface AbstractC18574a<T> {
        void add(T t);

        void addFinal(Object obj);

        boolean compareAndSet(Object obj, Object obj2);

        Object get();

        @AbstractC17759f
        T getValue();

        T[] getValues(T[] tArr);

        void replay(ReplayDisposable<T> replayDisposable);

        int size();

        void trimHead();
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> ReplaySubject<T> m15619a() {
        return new ReplaySubject<>(new UnboundedReplayBuffer(16));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: i */
    public static <T> ReplaySubject<T> m15614i(int i) {
        return new ReplaySubject<>(new UnboundedReplayBuffer(i));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: j */
    public static <T> ReplaySubject<T> m15613j(int i) {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(i));
    }

    /* renamed from: T */
    static <T> ReplaySubject<T> m15626T() {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(Integer.MAX_VALUE));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: s */
    public static <T> ReplaySubject<T> m15611s(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return new ReplaySubject<>(new SizeAndTimeBoundReplayBuffer(Integer.MAX_VALUE, j, timeUnit, ahVar));
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public static <T> ReplaySubject<T> m15617b(long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
        return new ReplaySubject<>(new SizeAndTimeBoundReplayBuffer(i, j, timeUnit, ahVar));
    }

    ReplaySubject(AbstractC18574a<T> aVar) {
        this.f59148a = aVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(agVar, this);
        agVar.onSubscribe(replayDisposable);
        if (replayDisposable.cancelled) {
            return;
        }
        if (!m15618a((ReplayDisposable) replayDisposable) || !replayDisposable.cancelled) {
            this.f59148a.replay(replayDisposable);
        } else {
            m15616b((ReplayDisposable) replayDisposable);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (this.f59150e) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f59150e) {
            AbstractC18574a<T> aVar = this.f59148a;
            aVar.add(t);
            for (ReplayDisposable<T> replayDisposable : this.f59149b.get()) {
                aVar.replay(replayDisposable);
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59150e) {
            C17793a.m17090a(th);
            return;
        }
        this.f59150e = true;
        Object error = NotificationLite.error(th);
        AbstractC18574a<T> aVar = this.f59148a;
        aVar.addFinal(error);
        for (ReplayDisposable<T> replayDisposable : m15612m(error)) {
            aVar.replay(replayDisposable);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!this.f59150e) {
            this.f59150e = true;
            Object complete = NotificationLite.complete();
            AbstractC18574a<T> aVar = this.f59148a;
            aVar.addFinal(complete);
            for (ReplayDisposable<T> replayDisposable : m15612m(complete)) {
                aVar.replay(replayDisposable);
            }
        }
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: b */
    public boolean mo15571b() {
        return this.f59149b.get().length != 0;
    }

    /* renamed from: U */
    int m15625U() {
        return this.f59149b.get().length;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    @AbstractC17759f
    /* renamed from: S */
    public Throwable mo15573S() {
        Object obj = this.f59148a.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @AbstractC17759f
    /* renamed from: V */
    public T m15624V() {
        return this.f59148a.getValue();
    }

    @AbstractC17757d
    /* renamed from: W */
    public void m15623W() {
        this.f59148a.trimHead();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: X */
    public Object[] m15622X() {
        Object[] c = m15615c(f59147f);
        return c == f59147f ? new Object[0] : c;
    }

    /* renamed from: c */
    public T[] m15615c(T[] tArr) {
        return this.f59148a.getValues(tArr);
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: R */
    public boolean mo15574R() {
        return NotificationLite.isComplete(this.f59148a.get());
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: c */
    public boolean mo15570c() {
        return NotificationLite.isError(this.f59148a.get());
    }

    /* renamed from: Y */
    public boolean m15621Y() {
        return this.f59148a.size() != 0;
    }

    /* renamed from: Z */
    int m15620Z() {
        return this.f59148a.size();
    }

    /* renamed from: a */
    boolean m15618a(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable<T>[] replayDisposableArr2;
        do {
            replayDisposableArr = this.f59149b.get();
            if (replayDisposableArr == f59146d) {
                return false;
            }
            int length = replayDisposableArr.length;
            replayDisposableArr2 = new ReplayDisposable[length + 1];
            System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
            replayDisposableArr2[length] = replayDisposable;
        } while (!this.f59149b.compareAndSet(replayDisposableArr, replayDisposableArr2));
        return true;
    }

    /* renamed from: b */
    void m15616b(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable<T>[] replayDisposableArr2;
        do {
            replayDisposableArr = this.f59149b.get();
            if (replayDisposableArr != f59146d && replayDisposableArr != f59145c) {
                int length = replayDisposableArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (replayDisposableArr[i2] == replayDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        replayDisposableArr2 = f59145c;
                    } else {
                        ReplayDisposable<T>[] replayDisposableArr3 = new ReplayDisposable[length - 1];
                        System.arraycopy(replayDisposableArr, 0, replayDisposableArr3, 0, i);
                        System.arraycopy(replayDisposableArr, i + 1, replayDisposableArr3, i, (length - i) - 1);
                        replayDisposableArr2 = replayDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f59149b.compareAndSet(replayDisposableArr, replayDisposableArr2));
    }

    /* renamed from: m */
    ReplayDisposable<T>[] m15612m(Object obj) {
        if (this.f59148a.compareAndSet(null, obj)) {
            return this.f59149b.getAndSet(f59146d);
        }
        return f59146d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ReplayDisposable<T> extends AtomicInteger implements AbstractC17789b {
        private static final long serialVersionUID = 466549804534799122L;
        final AbstractC17742ag<? super T> actual;
        volatile boolean cancelled;
        Object index;
        final ReplaySubject<T> state;

        ReplayDisposable(AbstractC17742ag<? super T> agVar, ReplaySubject<T> replaySubject) {
            this.actual = agVar;
            this.state = replaySubject;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.m15616b((ReplayDisposable) this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }
    }

    /* loaded from: classes.dex */
    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements AbstractC18574a<T> {
        private static final long serialVersionUID = -733876083048047795L;
        final List<Object> buffer;
        volatile boolean done;
        volatile int size;

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void trimHead() {
        }

        UnboundedReplayBuffer(int i) {
            this.buffer = new ArrayList(C17871a.m16936a(i, "capacityHint"));
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void add(T t) {
            this.buffer.add(t);
            this.size++;
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void addFinal(Object obj) {
            this.buffer.add(obj);
            trimHead();
            this.size++;
            this.done = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        @AbstractC17759f
        public T getValue() {
            int i = this.size;
            if (i == 0) {
                return null;
            }
            List<Object> list = this.buffer;
            T t = (T) list.get(i - 1);
            if (!NotificationLite.isComplete(t) && !NotificationLite.isError(t)) {
                return t;
            }
            if (i == 1) {
                return null;
            }
            return (T) list.get(i - 2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public T[] getValues(T[] tArr) {
            int i = this.size;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<Object> list = this.buffer;
            Object obj = list.get(i - 1);
            if ((NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) && i - 1 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            if (tArr.length < i) {
                tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
            }
            for (int i2 = 0; i2 < i; i2++) {
                tArr[i2] = list.get(i2);
            }
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void replay(ReplayDisposable<T> replayDisposable) {
            int i;
            if (replayDisposable.getAndIncrement() == 0) {
                List<Object> list = this.buffer;
                AbstractC17742ag<? super T> agVar = replayDisposable.actual;
                Integer num = (Integer) replayDisposable.index;
                int i2 = 0;
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    replayDisposable.index = 0;
                }
                int i3 = 1;
                while (!replayDisposable.cancelled) {
                    int i4 = this.size;
                    while (i4 != i2) {
                        if (replayDisposable.cancelled) {
                            replayDisposable.index = null;
                            return;
                        }
                        Object obj = list.get(i2);
                        if (this.done && (i = i2 + 1) == i4 && i == (i4 = this.size)) {
                            if (NotificationLite.isComplete(obj)) {
                                agVar.onComplete();
                            } else {
                                agVar.onError(NotificationLite.getError(obj));
                            }
                            replayDisposable.index = null;
                            replayDisposable.cancelled = true;
                            return;
                        }
                        agVar.onNext(obj);
                        i2++;
                    }
                    if (i2 == this.size) {
                        replayDisposable.index = Integer.valueOf(i2);
                        i3 = replayDisposable.addAndGet(-i3);
                        if (i3 == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.index = null;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public int size() {
            int i = this.size;
            if (i == 0) {
                return 0;
            }
            int i2 = i - 1;
            Object obj = this.buffer.get(i2);
            return (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? i2 : i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Node<T> extends AtomicReference<Node<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final T value;

        Node(T t) {
            this.value = t;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        private static final long serialVersionUID = 6404226426336033100L;
        final long time;
        final T value;

        TimedNode(T t, long j) {
            this.value = t;
            this.time = j;
        }
    }

    /* loaded from: classes.dex */
    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements AbstractC18574a<T> {
        private static final long serialVersionUID = 1107649250281456395L;
        volatile boolean done;
        volatile Node<Object> head;
        final int maxSize;
        int size;
        Node<Object> tail;

        SizeBoundReplayBuffer(int i) {
            this.maxSize = C17871a.m16936a(i, "maxSize");
            Node<Object> node = new Node<>(null);
            this.tail = node;
            this.head = node;
        }

        void trim() {
            int i = this.size;
            if (i > this.maxSize) {
                this.size = i - 1;
                this.head = this.head.get();
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void add(T t) {
            Node<Object> node = new Node<>(t);
            Node<Object> node2 = this.tail;
            this.tail = node;
            this.size++;
            node2.set(node);
            trim();
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void addFinal(Object obj) {
            Node<Object> node = new Node<>(obj);
            Node<Object> node2 = this.tail;
            this.tail = node;
            this.size++;
            node2.lazySet(node);
            trimHead();
            this.done = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void trimHead() {
            Node<Object> node = this.head;
            if (node.value != null) {
                Node<Object> node2 = new Node<>(null);
                node2.lazySet(node.get());
                this.head = node2;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        @AbstractC17759f
        public T getValue() {
            Node<Object> node = this.head;
            Node<Object> node2 = null;
            while (true) {
                Node<T> node3 = node.get();
                if (node3 == null) {
                    break;
                }
                node2 = node;
                node = node3;
            }
            T t = (T) node.value;
            if (t == null) {
                return null;
            }
            return (NotificationLite.isComplete(t) || NotificationLite.isError(t)) ? (T) node2.value : t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public T[] getValues(T[] tArr) {
            Node<T> node = this.head;
            int size = size();
            if (size != 0) {
                if (tArr.length < size) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
                }
                for (int i = 0; i != size; i++) {
                    node = node.get();
                    tArr[i] = node.value;
                }
                if (tArr.length > size) {
                    tArr[size] = null;
                }
            } else if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void replay(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                AbstractC17742ag<? super T> agVar = replayDisposable.actual;
                Node<T> node = (Node) replayDisposable.index;
                if (node == null) {
                    node = this.head;
                }
                int i = 1;
                while (!replayDisposable.cancelled) {
                    Node<T> node2 = node.get();
                    if (node2 != null) {
                        Object obj = (T) node2.value;
                        if (!this.done || node2.get() != null) {
                            agVar.onNext(obj);
                            node = node2;
                        } else {
                            if (NotificationLite.isComplete(obj)) {
                                agVar.onComplete();
                            } else {
                                agVar.onError(NotificationLite.getError(obj));
                            }
                            replayDisposable.index = null;
                            replayDisposable.cancelled = true;
                            return;
                        }
                    } else if (node.get() != null) {
                        continue;
                    } else {
                        replayDisposable.index = node;
                        i = replayDisposable.addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.index = null;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public int size() {
            Node<Object> node = this.head;
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                Node<T> node2 = node.get();
                if (node2 == null) {
                    Object obj = node.value;
                    return (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? i - 1 : i;
                }
                i++;
                node = node2;
            }
            return i;
        }
    }

    /* loaded from: classes.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements AbstractC18574a<T> {
        private static final long serialVersionUID = -8056260896137901749L;
        volatile boolean done;
        volatile TimedNode<Object> head;
        final long maxAge;
        final int maxSize;
        final AbstractC17743ah scheduler;
        int size;
        TimedNode<Object> tail;
        final TimeUnit unit;

        SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.maxSize = C17871a.m16936a(i, "maxSize");
            this.maxAge = C17871a.m16934a(j, "maxAge");
            this.unit = (TimeUnit) C17871a.m16931a(timeUnit, "unit is null");
            this.scheduler = (AbstractC17743ah) C17871a.m16931a(ahVar, "scheduler is null");
            TimedNode<Object> timedNode = new TimedNode<>(null, 0L);
            this.tail = timedNode;
            this.head = timedNode;
        }

        void trim() {
            int i = this.size;
            if (i > this.maxSize) {
                this.size = i - 1;
                this.head = this.head.get();
            }
            long a = this.scheduler.mo17008a(this.unit) - this.maxAge;
            TimedNode<Object> timedNode = this.head;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.head = timedNode;
                    return;
                } else if (timedNode2.time > a) {
                    this.head = timedNode;
                    return;
                } else {
                    timedNode = timedNode2;
                }
            }
        }

        void trimFinal() {
            long a = this.scheduler.mo17008a(this.unit) - this.maxAge;
            TimedNode<Object> timedNode = this.head;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2.get() == null) {
                    if (timedNode.value != null) {
                        TimedNode<Object> timedNode3 = new TimedNode<>(null, 0L);
                        timedNode3.lazySet(timedNode.get());
                        this.head = timedNode3;
                        return;
                    }
                    this.head = timedNode;
                    return;
                } else if (timedNode2.time <= a) {
                    timedNode = timedNode2;
                } else if (timedNode.value != null) {
                    TimedNode<Object> timedNode4 = new TimedNode<>(null, 0L);
                    timedNode4.lazySet(timedNode.get());
                    this.head = timedNode4;
                    return;
                } else {
                    this.head = timedNode;
                    return;
                }
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void add(T t) {
            TimedNode<Object> timedNode = new TimedNode<>(t, this.scheduler.mo17008a(this.unit));
            TimedNode<Object> timedNode2 = this.tail;
            this.tail = timedNode;
            this.size++;
            timedNode2.set(timedNode);
            trim();
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void addFinal(Object obj) {
            TimedNode<Object> timedNode = new TimedNode<>(obj, Long.MAX_VALUE);
            TimedNode<Object> timedNode2 = this.tail;
            this.tail = timedNode;
            this.size++;
            timedNode2.lazySet(timedNode);
            trimFinal();
            this.done = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void trimHead() {
            TimedNode<Object> timedNode = this.head;
            if (timedNode.value != null) {
                TimedNode<Object> timedNode2 = new TimedNode<>(null, 0L);
                timedNode2.lazySet(timedNode.get());
                this.head = timedNode2;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        @AbstractC17759f
        public T getValue() {
            T t;
            TimedNode<Object> timedNode = this.head;
            TimedNode<Object> timedNode2 = null;
            while (true) {
                TimedNode<T> timedNode3 = timedNode.get();
                if (timedNode3 == null) {
                    break;
                }
                timedNode2 = timedNode;
                timedNode = timedNode3;
            }
            if (timedNode.time >= this.scheduler.mo17008a(this.unit) - this.maxAge && (t = (T) timedNode.value) != null) {
                return (NotificationLite.isComplete(t) || NotificationLite.isError(t)) ? (T) timedNode2.value : t;
            }
            return null;
        }

        TimedNode<Object> getHead() {
            TimedNode<Object> timedNode;
            TimedNode<Object> timedNode2 = this.head;
            long a = this.scheduler.mo17008a(this.unit) - this.maxAge;
            TimedNode<T> timedNode3 = timedNode2.get();
            while (true) {
                timedNode2 = timedNode3;
                timedNode = timedNode2;
                if (timedNode2 == null || timedNode2.time > a) {
                    break;
                }
                timedNode3 = timedNode2.get();
            }
            return timedNode;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public T[] getValues(T[] tArr) {
            TimedNode<T> head = getHead();
            int size = size(head);
            if (size != 0) {
                if (tArr.length < size) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
                }
                for (int i = 0; i != size; i++) {
                    head = head.get();
                    tArr[i] = head.value;
                }
                if (tArr.length > size) {
                    tArr[size] = null;
                }
            } else if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public void replay(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                AbstractC17742ag<? super T> agVar = replayDisposable.actual;
                TimedNode<T> timedNode = (TimedNode) replayDisposable.index;
                if (timedNode == null) {
                    timedNode = getHead();
                }
                int i = 1;
                while (true) {
                    timedNode = timedNode;
                    if (replayDisposable.cancelled) {
                        replayDisposable.index = null;
                        return;
                    }
                    while (!replayDisposable.cancelled) {
                        TimedNode<T> timedNode2 = timedNode.get();
                        if (timedNode2 != null) {
                            Object obj = (T) timedNode2.value;
                            if (!this.done || timedNode2.get() != null) {
                                agVar.onNext(obj);
                                timedNode = timedNode2;
                            } else {
                                if (NotificationLite.isComplete(obj)) {
                                    agVar.onComplete();
                                } else {
                                    agVar.onError(NotificationLite.getError(obj));
                                }
                                replayDisposable.index = null;
                                replayDisposable.cancelled = true;
                                return;
                            }
                        } else if (timedNode.get() == null) {
                            replayDisposable.index = timedNode;
                            i = replayDisposable.addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        }
                    }
                    replayDisposable.index = null;
                    return;
                }
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.AbstractC18574a
        public int size() {
            return size(getHead());
        }

        int size(TimedNode<Object> timedNode) {
            int i = 0;
            while (i != Integer.MAX_VALUE) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    Object obj = timedNode.value;
                    return (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) ? i - 1 : i;
                }
                i++;
                timedNode = timedNode2;
            }
            return i;
        }
    }
}
