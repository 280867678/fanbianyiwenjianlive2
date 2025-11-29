package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17823g;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p469d.AbstractC17786a;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17813d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableReplay<T> extends AbstractC17786a<T> implements AbstractC17789b, AbstractC17823g<T> {

    /* renamed from: e */
    static final AbstractC18214a f57903e = new C18222i();

    /* renamed from: a */
    final AbstractC17740ae<T> f57904a;

    /* renamed from: b */
    final AtomicReference<ReplayObserver<T>> f57905b;

    /* renamed from: c */
    final AbstractC18214a<T> f57906c;

    /* renamed from: d */
    final AbstractC17740ae<T> f57907d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$a */
    /* loaded from: classes.dex */
    public interface AbstractC18214a<T> {
        /* renamed from: a */
        AbstractC18218e<T> mo16727a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$e */
    /* loaded from: classes.dex */
    public interface AbstractC18218e<T> {
        void complete();

        void error(Throwable th);

        void next(T t);

        void replay(InnerDisposable<T> innerDisposable);
    }

    /* renamed from: a */
    public static <U, R> AbstractC18590z<R> m16732a(Callable<? extends AbstractC17786a<U>> callable, AbstractC17774h<? super AbstractC18590z<U>, ? extends AbstractC17740ae<R>> hVar) {
        return C17793a.m17093a(new C18216c(callable, hVar));
    }

    /* renamed from: a */
    public static <T> AbstractC17786a<T> m16733a(AbstractC17786a<T> aVar, AbstractC17743ah ahVar) {
        return C17793a.m17099a((AbstractC17786a) new C18217d(aVar, aVar.m15425a(ahVar)));
    }

    /* renamed from: w */
    public static <T> AbstractC17786a<T> m16730w(AbstractC17740ae<? extends T> aeVar) {
        return m16734a((AbstractC17740ae) aeVar, f57903e);
    }

    /* renamed from: h */
    public static <T> AbstractC17786a<T> m16731h(AbstractC17740ae<T> aeVar, int i) {
        if (i == Integer.MAX_VALUE) {
            return m16730w(aeVar);
        }
        return m16734a((AbstractC17740ae) aeVar, (AbstractC18214a) new C18219f(i));
    }

    /* renamed from: a */
    public static <T> AbstractC17786a<T> m16736a(AbstractC17740ae<T> aeVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return m16735a(aeVar, j, timeUnit, ahVar, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static <T> AbstractC17786a<T> m16735a(AbstractC17740ae<T> aeVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i) {
        return m16734a((AbstractC17740ae) aeVar, (AbstractC18214a) new C18221h(i, j, timeUnit, ahVar));
    }

    /* renamed from: a */
    static <T> AbstractC17786a<T> m16734a(AbstractC17740ae<T> aeVar, AbstractC18214a<T> aVar) {
        AtomicReference atomicReference = new AtomicReference();
        return C17793a.m17099a((AbstractC17786a) new ObservableReplay(new C18220g(atomicReference, aVar), aeVar, atomicReference, aVar));
    }

    private ObservableReplay(AbstractC17740ae<T> aeVar, AbstractC17740ae<T> aeVar2, AtomicReference<ReplayObserver<T>> atomicReference, AbstractC18214a<T> aVar) {
        this.f57907d = aeVar;
        this.f57904a = aeVar2;
        this.f57905b = atomicReference;
        this.f57906c = aVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17823g
    /* renamed from: a */
    public AbstractC17740ae<T> mo16723a() {
        return this.f57904a;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        this.f57905b.lazySet(null);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        ReplayObserver<T> replayObserver = this.f57905b.get();
        return replayObserver == null || replayObserver.isDisposed();
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f57907d.subscribe(agVar);
    }

    @Override // io.reactivex.p469d.AbstractC17786a
    /* renamed from: k */
    public void mo16728k(AbstractC17773g<? super AbstractC17789b> gVar) {
        ReplayObserver<T> replayObserver;
        while (true) {
            replayObserver = this.f57905b.get();
            if (replayObserver != null && !replayObserver.isDisposed()) {
                break;
            }
            ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.f57906c.mo16727a());
            if (this.f57905b.compareAndSet(replayObserver, replayObserver2)) {
                replayObserver = replayObserver2;
                break;
            }
        }
        boolean z = !replayObserver.shouldConnect.get() && replayObserver.shouldConnect.compareAndSet(false, true);
        try {
            gVar.accept(replayObserver);
            if (z) {
                this.f57904a.subscribe(replayObserver);
            }
        } catch (Throwable th) {
            if (z) {
                replayObserver.shouldConnect.compareAndSet(true, false);
            }
            C17797a.m17024b(th);
            throw ExceptionHelper.m16589a(th);
        }
    }

    /* loaded from: classes.dex */
    static final class ReplayObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b {
        static final InnerDisposable[] EMPTY = new InnerDisposable[0];
        static final InnerDisposable[] TERMINATED = new InnerDisposable[0];
        private static final long serialVersionUID = -533785617179540163L;
        final AbstractC18218e<T> buffer;
        boolean done;
        final AtomicReference<InnerDisposable[]> observers = new AtomicReference<>(EMPTY);
        final AtomicBoolean shouldConnect = new AtomicBoolean();

        ReplayObserver(AbstractC18218e<T> eVar) {
            this.buffer = eVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.observers.get() == TERMINATED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.observers.set(TERMINATED);
            DisposableHelper.dispose(this);
        }

        boolean add(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.observers.get();
                if (innerDisposableArr == TERMINATED) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!this.observers.compareAndSet(innerDisposableArr, innerDisposableArr2));
            return true;
        }

        void remove(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.observers.get();
                int length = innerDisposableArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (innerDisposableArr[i2].equals(innerDisposable)) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            innerDisposableArr2 = EMPTY;
                        } else {
                            InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                            System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i);
                            System.arraycopy(innerDisposableArr, i + 1, innerDisposableArr3, i, (length - i) - 1);
                            innerDisposableArr2 = innerDisposableArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.observers.compareAndSet(innerDisposableArr, innerDisposableArr2));
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                replay();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.done) {
                this.buffer.next(t);
                replay();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (!this.done) {
                this.done = true;
                this.buffer.error(th);
                replayFinal();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.buffer.complete();
                replayFinal();
            }
        }

        void replay() {
            for (InnerDisposable<T> innerDisposable : this.observers.get()) {
                this.buffer.replay(innerDisposable);
            }
        }

        void replayFinal() {
            for (InnerDisposable<T> innerDisposable : this.observers.getAndSet(TERMINATED)) {
                this.buffer.replay(innerDisposable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class InnerDisposable<T> extends AtomicInteger implements AbstractC17789b {
        private static final long serialVersionUID = 2728361546769921047L;
        volatile boolean cancelled;
        final AbstractC17742ag<? super T> child;
        Object index;
        final ReplayObserver<T> parent;

        InnerDisposable(ReplayObserver<T> replayObserver, AbstractC17742ag<? super T> agVar) {
            this.parent = replayObserver;
            this.child = agVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.parent.remove(this);
            }
        }

        <U> U index() {
            return (U) this.index;
        }
    }

    /* loaded from: classes.dex */
    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements AbstractC18218e<T> {
        private static final long serialVersionUID = 7063189396499112664L;
        volatile int size;

        UnboundedReplayBuffer(int i) {
            super(i);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18218e
        public void next(T t) {
            add(NotificationLite.next(t));
            this.size++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18218e
        public void error(Throwable th) {
            add(NotificationLite.error(th));
            this.size++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18218e
        public void complete() {
            add(NotificationLite.complete());
            this.size++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18218e
        public void replay(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() == 0) {
                AbstractC17742ag<? super T> agVar = innerDisposable.child;
                int i = 1;
                while (!innerDisposable.isDisposed()) {
                    int i2 = this.size;
                    Integer num = (Integer) innerDisposable.index();
                    int intValue = num != null ? num.intValue() : 0;
                    while (intValue < i2) {
                        if (!NotificationLite.accept(get(intValue), agVar) && !innerDisposable.isDisposed()) {
                            intValue++;
                        } else {
                            return;
                        }
                    }
                    innerDisposable.index = Integer.valueOf(intValue);
                    i = innerDisposable.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Node extends AtomicReference<Node> {
        private static final long serialVersionUID = 245354315435971818L;
        final Object value;

        Node(Object obj) {
            this.value = obj;
        }
    }

    /* loaded from: classes.dex */
    static abstract class BoundedReplayBuffer<T> extends AtomicReference<Node> implements AbstractC18218e<T> {
        private static final long serialVersionUID = 2346567790059478686L;
        int size;
        Node tail;

        Object enterTransform(Object obj) {
            return obj;
        }

        Object leaveTransform(Object obj) {
            return obj;
        }

        abstract void truncate();

        BoundedReplayBuffer() {
            Node node = new Node(null);
            this.tail = node;
            set(node);
        }

        final void addLast(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        final void removeFirst() {
            this.size--;
            setFirst(get().get());
        }

        final void trimHead() {
            Node node = get();
            if (node.value != null) {
                Node node2 = new Node(null);
                node2.lazySet(node.get());
                set(node2);
            }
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

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18218e
        public final void next(T t) {
            addLast(new Node(enterTransform(NotificationLite.next(t))));
            truncate();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18218e
        public final void error(Throwable th) {
            addLast(new Node(enterTransform(NotificationLite.error(th))));
            truncateFinal();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18218e
        public final void complete() {
            addLast(new Node(enterTransform(NotificationLite.complete())));
            truncateFinal();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18218e
        public final void replay(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() == 0) {
                int i = 1;
                do {
                    Node node = (Node) innerDisposable.index();
                    if (node == null) {
                        node = getHead();
                        innerDisposable.index = node;
                    }
                    while (!innerDisposable.isDisposed()) {
                        Node node2 = node.get();
                        if (node2 == null) {
                            innerDisposable.index = node;
                            i = innerDisposable.addAndGet(-i);
                        } else if (NotificationLite.accept(leaveTransform(node2.value), innerDisposable.child)) {
                            innerDisposable.index = null;
                            return;
                        } else {
                            node = node2;
                        }
                    }
                    return;
                } while (i != 0);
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

    /* loaded from: classes.dex */
    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        private static final long serialVersionUID = -5898283885385201806L;
        final int limit;

        SizeBoundReplayBuffer(int i) {
            this.limit = i;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }
    }

    /* loaded from: classes.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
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

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        Object enterTransform(Object obj) {
            return new C17813d(obj, this.scheduler.mo17008a(this.unit), this.unit);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        Object leaveTransform(Object obj) {
            return ((C17813d) obj).m17003a();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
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
        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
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
                io.reactivex.internal.operators.observable.ObservableReplay$Node r2 = (io.reactivex.internal.operators.observable.ObservableReplay.Node) r2
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.observable.ObservableReplay$Node r3 = (io.reactivex.internal.operators.observable.ObservableReplay.Node) r3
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
                io.reactivex.internal.operators.observable.ObservableReplay$Node r3 = (io.reactivex.internal.operators.observable.ObservableReplay.Node) r3
                goto L18
            L3c:
                if (r4 == 0) goto L41
                r10.setFirst(r3)
            L41:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableReplay.SizeAndTimeBoundReplayBuffer.truncateFinal():void");
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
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

    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$i */
    /* loaded from: classes.dex */
    static final class C18222i implements AbstractC18214a<Object> {
        C18222i() {
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18214a
        /* renamed from: a */
        public AbstractC18218e<Object> mo16727a() {
            return new UnboundedReplayBuffer(16);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$b */
    /* loaded from: classes.dex */
    static final class C18215b<R> implements AbstractC17773g<AbstractC17789b> {

        /* renamed from: a */
        private final ObserverResourceWrapper<R> f57908a;

        C18215b(ObserverResourceWrapper<R> observerResourceWrapper) {
            this.f57908a = observerResourceWrapper;
        }

        /* renamed from: a */
        public void accept(AbstractC17789b bVar) {
            this.f57908a.setResource(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$f */
    /* loaded from: classes.dex */
    public static final class C18219f<T> implements AbstractC18214a<T> {

        /* renamed from: a */
        private final int f57913a;

        C18219f(int i) {
            this.f57913a = i;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18214a
        /* renamed from: a */
        public AbstractC18218e<T> mo16727a() {
            return new SizeBoundReplayBuffer(this.f57913a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$h */
    /* loaded from: classes.dex */
    public static final class C18221h<T> implements AbstractC18214a<T> {

        /* renamed from: a */
        private final int f57916a;

        /* renamed from: b */
        private final long f57917b;

        /* renamed from: c */
        private final TimeUnit f57918c;

        /* renamed from: d */
        private final AbstractC17743ah f57919d;

        C18221h(int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f57916a = i;
            this.f57917b = j;
            this.f57918c = timeUnit;
            this.f57919d = ahVar;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.AbstractC18214a
        /* renamed from: a */
        public AbstractC18218e<T> mo16727a() {
            return new SizeAndTimeBoundReplayBuffer(this.f57916a, this.f57917b, this.f57918c, this.f57919d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$g */
    /* loaded from: classes.dex */
    public static final class C18220g<T> implements AbstractC17740ae<T> {

        /* renamed from: a */
        private final AtomicReference<ReplayObserver<T>> f57914a;

        /* renamed from: b */
        private final AbstractC18214a<T> f57915b;

        C18220g(AtomicReference<ReplayObserver<T>> atomicReference, AbstractC18214a<T> aVar) {
            this.f57914a = atomicReference;
            this.f57915b = aVar;
        }

        @Override // io.reactivex.AbstractC17740ae
        public void subscribe(AbstractC17742ag<? super T> agVar) {
            ReplayObserver<T> replayObserver;
            while (true) {
                replayObserver = this.f57914a.get();
                if (replayObserver != null) {
                    break;
                }
                ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.f57915b.mo16727a());
                if (this.f57914a.compareAndSet(null, replayObserver2)) {
                    replayObserver = replayObserver2;
                    break;
                }
            }
            InnerDisposable<T> innerDisposable = new InnerDisposable<>(replayObserver, agVar);
            agVar.onSubscribe(innerDisposable);
            replayObserver.add(innerDisposable);
            if (innerDisposable.isDisposed()) {
                replayObserver.remove(innerDisposable);
            } else {
                replayObserver.buffer.replay(innerDisposable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$c */
    /* loaded from: classes.dex */
    public static final class C18216c<R, U> extends AbstractC18590z<R> {

        /* renamed from: a */
        private final Callable<? extends AbstractC17786a<U>> f57909a;

        /* renamed from: b */
        private final AbstractC17774h<? super AbstractC18590z<U>, ? extends AbstractC17740ae<R>> f57910b;

        C18216c(Callable<? extends AbstractC17786a<U>> callable, AbstractC17774h<? super AbstractC18590z<U>, ? extends AbstractC17740ae<R>> hVar) {
            this.f57909a = callable;
            this.f57910b = hVar;
        }

        @Override // io.reactivex.AbstractC18590z
        /* renamed from: a */
        protected void mo409a(AbstractC17742ag<? super R> agVar) {
            try {
                AbstractC17786a aVar = (AbstractC17786a) C17871a.m16931a(this.f57909a.call(), "The connectableFactory returned a null ConnectableObservable");
                AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.f57910b.apply(aVar), "The selector returned a null ObservableSource");
                ObserverResourceWrapper observerResourceWrapper = new ObserverResourceWrapper(agVar);
                aeVar.subscribe(observerResourceWrapper);
                aVar.mo16728k((AbstractC17773g<? super AbstractC17789b>) new C18215b(observerResourceWrapper));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptyDisposable.error(th, agVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableReplay$d */
    /* loaded from: classes.dex */
    public static final class C18217d<T> extends AbstractC17786a<T> {

        /* renamed from: a */
        private final AbstractC17786a<T> f57911a;

        /* renamed from: b */
        private final AbstractC18590z<T> f57912b;

        C18217d(AbstractC17786a<T> aVar, AbstractC18590z<T> zVar) {
            this.f57911a = aVar;
            this.f57912b = zVar;
        }

        @Override // io.reactivex.p469d.AbstractC17786a
        /* renamed from: k */
        public void mo16728k(AbstractC17773g<? super AbstractC17789b> gVar) {
            this.f57911a.mo16728k(gVar);
        }

        @Override // io.reactivex.AbstractC18590z
        /* renamed from: a */
        protected void mo409a(AbstractC17742ag<? super T> agVar) {
            this.f57912b.subscribe(agVar);
        }
    }
}
