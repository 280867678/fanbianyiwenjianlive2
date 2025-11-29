package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ReplaySubject<T> extends Subject<T> {

    /* renamed from: a */
    public static final ReplayDisposable[] f40071a = new ReplayDisposable[0];

    /* renamed from: b */
    public static final ReplayDisposable[] f40072b = new ReplayDisposable[0];

    /* renamed from: c */
    public static final Object[] f40073c = new Object[0];

    /* renamed from: d */
    public final ReplayBuffer<T> f40074d;

    /* renamed from: e */
    public final AtomicReference<ReplayDisposable<T>[]> f40075e;

    /* renamed from: f */
    public boolean f40076f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Node<T> extends AtomicReference<Node<T>> {

        /* renamed from: a */
        public final T f40077a;

        public Node(T t) {
            this.f40077a = t;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface ReplayBuffer<T> {
        /* renamed from: a */
        void mo4481a(ReplayDisposable<T> replayDisposable);

        /* renamed from: a */
        void mo4480a(Object obj);

        void add(T t);

        boolean compareAndSet(Object obj, Object obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ReplayDisposable<T> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final Observer<? super T> f40078a;

        /* renamed from: b */
        public final ReplaySubject<T> f40079b;

        /* renamed from: c */
        public Object f40080c;

        /* renamed from: d */
        public volatile boolean f40081d;

        public ReplayDisposable(Observer<? super T> observer, ReplaySubject<T> replaySubject) {
            this.f40078a = observer;
            this.f40079b = replaySubject;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f40081d) {
                this.f40081d = true;
                this.f40079b.m4488b((ReplayDisposable) this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f40081d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {

        /* renamed from: a */
        public final T f40095a;

        /* renamed from: b */
        public final long f40096b;

        public TimedNode(T t, long j) {
            this.f40095a = t;
            this.f40096b = j;
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (this.f40076f) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(observer, this);
        observer.mo119a((Disposable) replayDisposable);
        if (replayDisposable.f40081d) {
            return;
        }
        if (!m4489a((ReplayDisposable) replayDisposable) || !replayDisposable.f40081d) {
            this.f40074d.mo4481a((ReplayDisposable) replayDisposable);
        } else {
            m4488b((ReplayDisposable) replayDisposable);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!this.f40076f) {
            this.f40076f = true;
            Object c = NotificationLite.m4654c();
            ReplayBuffer<T> replayBuffer = this.f40074d;
            replayBuffer.mo4480a(c);
            for (ReplayDisposable<T> replayDisposable : m4487d(c)) {
                replayBuffer.mo4481a((ReplayDisposable) replayDisposable);
            }
        }
    }

    /* renamed from: d */
    public ReplayDisposable<T>[] m4487d(Object obj) {
        if (this.f40074d.compareAndSet(null, obj)) {
            return this.f40075e.getAndSet(f40072b);
        }
        return f40072b;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f40076f) {
            ReplayBuffer<T> replayBuffer = this.f40074d;
            replayBuffer.add(t);
            for (ReplayDisposable<T> replayDisposable : this.f40075e.get()) {
                replayBuffer.mo4481a((ReplayDisposable) replayDisposable);
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {

        /* renamed from: a */
        public final List<Object> f40097a;

        /* renamed from: b */
        public volatile boolean f40098b;

        /* renamed from: c */
        public volatile int f40099c;

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* renamed from: a */
        public void mo4480a(Object obj) {
            this.f40097a.add(obj);
            m4479b();
            this.f40099c++;
            this.f40098b = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(T t) {
            this.f40097a.add(t);
            this.f40099c++;
        }

        /* renamed from: b */
        public void m4479b() {
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* renamed from: a */
        public void mo4481a(ReplayDisposable<T> replayDisposable) {
            int i;
            if (replayDisposable.getAndIncrement() == 0) {
                List<Object> list = this.f40097a;
                Observer<? super T> observer = replayDisposable.f40078a;
                Integer num = (Integer) replayDisposable.f40080c;
                int i2 = 0;
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    replayDisposable.f40080c = 0;
                }
                int i3 = 1;
                while (!replayDisposable.f40081d) {
                    int i4 = this.f40099c;
                    while (i4 != i2) {
                        if (replayDisposable.f40081d) {
                            replayDisposable.f40080c = null;
                            return;
                        }
                        Object obj = list.get(i2);
                        if (this.f40098b && (i = i2 + 1) == i4 && i == (i4 = this.f40099c)) {
                            if (NotificationLite.m4653c(obj)) {
                                observer.mo115c();
                            } else {
                                observer.mo117a(NotificationLite.m4662a(obj));
                            }
                            replayDisposable.f40080c = null;
                            replayDisposable.f40081d = true;
                            return;
                        }
                        observer.mo118a((Observer<? super T>) obj);
                        i2++;
                    }
                    if (i2 == this.f40099c) {
                        replayDisposable.f40080c = Integer.valueOf(i2);
                        i3 = replayDisposable.addAndGet(-i3);
                        if (i3 == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.f40080c = null;
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {

        /* renamed from: a */
        public final int f40082a;

        /* renamed from: b */
        public final long f40083b;

        /* renamed from: c */
        public final TimeUnit f40084c;

        /* renamed from: d */
        public final Scheduler f40085d;

        /* renamed from: e */
        public int f40086e;

        /* renamed from: f */
        public volatile TimedNode<Object> f40087f;

        /* renamed from: g */
        public TimedNode<Object> f40088g;

        /* renamed from: h */
        public volatile boolean f40089h;

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* renamed from: a */
        public void mo4480a(Object obj) {
            TimedNode<Object> timedNode = new TimedNode<>(obj, Long.MAX_VALUE);
            TimedNode<Object> timedNode2 = this.f40088g;
            this.f40088g = timedNode;
            this.f40086e++;
            timedNode2.lazySet(timedNode);
            m4484d();
            this.f40089h = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(T t) {
            TimedNode<Object> timedNode = new TimedNode<>(t, this.f40085d.mo4527a(this.f40084c));
            TimedNode<Object> timedNode2 = this.f40088g;
            this.f40088g = timedNode;
            this.f40086e++;
            timedNode2.set(timedNode);
            m4485c();
        }

        /* renamed from: b */
        public TimedNode<Object> m4486b() {
            TimedNode<Object> timedNode;
            TimedNode<Object> timedNode2 = this.f40087f;
            long a = this.f40085d.mo4527a(this.f40084c) - this.f40083b;
            TimedNode<T> timedNode3 = timedNode2.get();
            while (true) {
                timedNode2 = timedNode3;
                timedNode = timedNode2;
                if (timedNode2 == null || timedNode2.f40096b > a) {
                    break;
                }
                timedNode3 = timedNode2.get();
            }
            return timedNode;
        }

        /* renamed from: c */
        public void m4485c() {
            int i = this.f40086e;
            if (i > this.f40082a) {
                this.f40086e = i - 1;
                this.f40087f = this.f40087f.get();
            }
            long a = this.f40085d.mo4527a(this.f40084c) - this.f40083b;
            TimedNode<Object> timedNode = this.f40087f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    this.f40087f = timedNode;
                    return;
                } else if (timedNode2.f40096b > a) {
                    this.f40087f = timedNode;
                    return;
                } else {
                    timedNode = timedNode2;
                }
            }
        }

        /* renamed from: d */
        public void m4484d() {
            long a = this.f40085d.mo4527a(this.f40084c) - this.f40083b;
            TimedNode<Object> timedNode = this.f40087f;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2.get() == null) {
                    if (timedNode.f40095a != null) {
                        TimedNode<Object> timedNode3 = new TimedNode<>(null, 0L);
                        timedNode3.lazySet(timedNode.get());
                        this.f40087f = timedNode3;
                        return;
                    }
                    this.f40087f = timedNode;
                    return;
                } else if (timedNode2.f40096b <= a) {
                    timedNode = timedNode2;
                } else if (timedNode.f40095a != null) {
                    TimedNode<Object> timedNode4 = new TimedNode<>(null, 0L);
                    timedNode4.lazySet(timedNode.get());
                    this.f40087f = timedNode4;
                    return;
                } else {
                    this.f40087f = timedNode;
                    return;
                }
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* renamed from: a */
        public void mo4481a(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                Observer<? super T> observer = replayDisposable.f40078a;
                TimedNode<T> timedNode = (TimedNode) replayDisposable.f40080c;
                if (timedNode == null) {
                    timedNode = m4486b();
                }
                int i = 1;
                while (true) {
                    timedNode = timedNode;
                    if (replayDisposable.f40081d) {
                        replayDisposable.f40080c = null;
                        return;
                    }
                    while (!replayDisposable.f40081d) {
                        TimedNode<T> timedNode2 = timedNode.get();
                        if (timedNode2 != null) {
                            Object obj = (T) timedNode2.f40095a;
                            if (!this.f40089h || timedNode2.get() != null) {
                                observer.mo118a((Observer<? super T>) obj);
                                timedNode = timedNode2;
                            } else {
                                if (NotificationLite.m4653c(obj)) {
                                    observer.mo115c();
                                } else {
                                    observer.mo117a(NotificationLite.m4662a(obj));
                                }
                                replayDisposable.f40080c = null;
                                replayDisposable.f40081d = true;
                                return;
                            }
                        } else if (timedNode.get() == null) {
                            replayDisposable.f40080c = timedNode;
                            i = replayDisposable.addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        }
                    }
                    replayDisposable.f40080c = null;
                    return;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {

        /* renamed from: a */
        public final int f40090a;

        /* renamed from: b */
        public int f40091b;

        /* renamed from: c */
        public volatile Node<Object> f40092c;

        /* renamed from: d */
        public Node<Object> f40093d;

        /* renamed from: e */
        public volatile boolean f40094e;

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* renamed from: a */
        public void mo4480a(Object obj) {
            Node<Object> node = new Node<>(obj);
            Node<Object> node2 = this.f40093d;
            this.f40093d = node;
            this.f40091b++;
            node2.lazySet(node);
            m4482c();
            this.f40094e = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public void add(T t) {
            Node<Object> node = new Node<>(t);
            Node<Object> node2 = this.f40093d;
            this.f40093d = node;
            this.f40091b++;
            node2.set(node);
            m4483b();
        }

        /* renamed from: b */
        public void m4483b() {
            int i = this.f40091b;
            if (i > this.f40090a) {
                this.f40091b = i - 1;
                this.f40092c = this.f40092c.get();
            }
        }

        /* renamed from: c */
        public void m4482c() {
            Node<Object> node = this.f40092c;
            if (node.f40077a != null) {
                Node<Object> node2 = new Node<>(null);
                node2.lazySet(node.get());
                this.f40092c = node2;
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        /* renamed from: a */
        public void mo4481a(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() == 0) {
                Observer<? super T> observer = replayDisposable.f40078a;
                Node<T> node = (Node) replayDisposable.f40080c;
                if (node == null) {
                    node = this.f40092c;
                }
                int i = 1;
                while (!replayDisposable.f40081d) {
                    Node<T> node2 = node.get();
                    if (node2 != null) {
                        Object obj = (T) node2.f40077a;
                        if (!this.f40094e || node2.get() != null) {
                            observer.mo118a((Observer<? super T>) obj);
                            node = node2;
                        } else {
                            if (NotificationLite.m4653c(obj)) {
                                observer.mo115c();
                            } else {
                                observer.mo117a(NotificationLite.m4662a(obj));
                            }
                            replayDisposable.f40080c = null;
                            replayDisposable.f40081d = true;
                            return;
                        }
                    } else if (node.get() != null) {
                        continue;
                    } else {
                        replayDisposable.f40080c = node;
                        i = replayDisposable.addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.f40080c = null;
            }
        }
    }

    /* renamed from: b */
    public void m4488b(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable<T>[] replayDisposableArr2;
        do {
            replayDisposableArr = this.f40075e.get();
            if (replayDisposableArr != f40072b && replayDisposableArr != f40071a) {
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
                        replayDisposableArr2 = f40071a;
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
        } while (!this.f40075e.compareAndSet(replayDisposableArr, replayDisposableArr2));
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40076f) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f40076f = true;
        Object a = NotificationLite.m4659a(th);
        ReplayBuffer<T> replayBuffer = this.f40074d;
        replayBuffer.mo4480a(a);
        for (ReplayDisposable<T> replayDisposable : m4487d(a)) {
            replayBuffer.mo4481a((ReplayDisposable) replayDisposable);
        }
    }

    /* renamed from: a */
    public boolean m4489a(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable<T>[] replayDisposableArr2;
        do {
            replayDisposableArr = this.f40075e.get();
            if (replayDisposableArr == f40072b) {
                return false;
            }
            int length = replayDisposableArr.length;
            replayDisposableArr2 = new ReplayDisposable[length + 1];
            System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
            replayDisposableArr2[length] = replayDisposable;
        } while (!this.f40075e.compareAndSet(replayDisposableArr, replayDisposableArr2));
        return true;
    }
}
