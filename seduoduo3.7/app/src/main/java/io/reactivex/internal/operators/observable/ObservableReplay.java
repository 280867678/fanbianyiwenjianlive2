package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableReplay<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ResettableConnectable {

    /* renamed from: a */
    public static final BufferSupplier f38677a = new UnBoundedFactory();

    /* renamed from: b */
    public final ObservableSource<T> f38678b;

    /* renamed from: c */
    public final AtomicReference<ReplayObserver<T>> f38679c;

    /* renamed from: d */
    public final BufferSupplier<T> f38680d;

    /* renamed from: e */
    public final ObservableSource<T> f38681e;

    /* loaded from: classes2.dex */
    static abstract class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {

        /* renamed from: a */
        public Node f38682a;

        /* renamed from: b */
        public int f38683b;

        public BoundedReplayBuffer() {
            Node node = new Node(null);
            this.f38682a = node;
            set(node);
        }

        /* renamed from: a */
        public Object mo4969a(Object obj) {
            return obj;
        }

        /* renamed from: a */
        public final void m4980a(Node node) {
            this.f38682a.set(node);
            this.f38682a = node;
            this.f38683b++;
        }

        /* renamed from: b */
        public final void m4979b(Node node) {
            set(node);
        }

        /* renamed from: c */
        public Object mo4967c(Object obj) {
            return obj;
        }

        /* renamed from: c */
        public final void m4978c() {
            this.f38683b--;
            m4979b(get().get());
        }

        /* renamed from: d */
        public final void m4977d() {
            Node node = get();
            if (node.f38691a != null) {
                Node node2 = new Node(null);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* renamed from: e */
        public final void mo4961e() {
            m4980a(new Node(mo4969a(NotificationLite.m4654c())));
            mo4966g();
        }

        /* renamed from: f */
        public abstract void mo4965f();

        /* renamed from: g */
        public void mo4966g() {
            m4977d();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* renamed from: b */
        public final void mo4962b(T t) {
            NotificationLite.m4651e(t);
            m4980a(new Node(mo4969a(t)));
            mo4965f();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* renamed from: a */
        public final void mo4963a(Throwable th) {
            m4980a(new Node(mo4969a(NotificationLite.m4659a(th))));
            mo4966g();
        }

        /* renamed from: b */
        public Node mo4968b() {
            return get();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* renamed from: a */
        public final void mo4964a(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() == 0) {
                int i = 1;
                do {
                    Node node = (Node) innerDisposable.m4975b();
                    if (node == null) {
                        node = mo4968b();
                        innerDisposable.f38687c = node;
                    }
                    while (!innerDisposable.mo123d()) {
                        Node node2 = node.get();
                        if (node2 == null) {
                            innerDisposable.f38687c = node;
                            i = innerDisposable.addAndGet(-i);
                        } else if (NotificationLite.m4661a(mo4967c(node2.f38691a), innerDisposable.f38686b)) {
                            innerDisposable.f38687c = null;
                            return;
                        } else {
                            node = node2;
                        }
                    }
                    innerDisposable.f38687c = null;
                    return;
                } while (i != 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface BufferSupplier<T> {
        ReplayBuffer<T> call();
    }

    /* loaded from: classes2.dex */
    static final class DisposeConsumer<R> implements Consumer<Disposable> {

        /* renamed from: a */
        public final ObserverResourceWrapper<R> f38684a;

        public DisposeConsumer(ObserverResourceWrapper<R> observerResourceWrapper) {
            this.f38684a = observerResourceWrapper;
        }

        /* renamed from: a */
        public void accept(Disposable disposable) {
            this.f38684a.m4877b(disposable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class InnerDisposable<T> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final ReplayObserver<T> f38685a;

        /* renamed from: b */
        public final Observer<? super T> f38686b;

        /* renamed from: c */
        public Object f38687c;

        /* renamed from: d */
        public volatile boolean f38688d;

        public InnerDisposable(ReplayObserver<T> replayObserver, Observer<? super T> observer) {
            this.f38685a = replayObserver;
            this.f38686b = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38688d) {
                this.f38688d = true;
                this.f38685a.m4972b(this);
                this.f38687c = null;
            }
        }

        /* renamed from: b */
        public <U> U m4975b() {
            return (U) this.f38687c;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38688d;
        }
    }

    /* loaded from: classes2.dex */
    static final class MulticastReplay<R, U> extends Observable<R> {

        /* renamed from: a */
        public final Callable<? extends ConnectableObservable<U>> f38689a;

        /* renamed from: b */
        public final Function<? super Observable<U>, ? extends ObservableSource<R>> f38690b;

        @Override // io.reactivex.Observable
        /* renamed from: b */
        public void mo120b(Observer<? super R> observer) {
            try {
                ConnectableObservable<U> call = this.f38689a.call();
                ObjectHelper.m5573a(call, "The connectableFactory returned a null ConnectableObservable");
                ConnectableObservable<U> connectableObservable = call;
                ObservableSource<R> apply = this.f38690b.apply(connectableObservable);
                ObjectHelper.m5573a(apply, "The selector returned a null ObservableSource");
                ObservableSource<R> observableSource = apply;
                ObserverResourceWrapper observerResourceWrapper = new ObserverResourceWrapper(observer);
                observableSource.mo4970a(observerResourceWrapper);
                connectableObservable.mo4623b(new DisposeConsumer(observerResourceWrapper));
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptyDisposable.m5606a(th, observer);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Node extends AtomicReference<Node> {

        /* renamed from: a */
        public final Object f38691a;

        public Node(Object obj) {
            this.f38691a = obj;
        }
    }

    /* loaded from: classes2.dex */
    static final class Replay<T> extends ConnectableObservable<T> {

        /* renamed from: a */
        public final ConnectableObservable<T> f38692a;

        /* renamed from: b */
        public final Observable<T> f38693b;

        @Override // io.reactivex.observables.ConnectableObservable
        /* renamed from: b */
        public void mo4623b(Consumer<? super Disposable> consumer) {
            this.f38692a.mo4623b(consumer);
        }

        @Override // io.reactivex.Observable
        /* renamed from: b */
        public void mo120b(Observer<? super T> observer) {
            this.f38693b.mo4970a(observer);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface ReplayBuffer<T> {
        /* renamed from: a */
        void mo4964a(InnerDisposable<T> innerDisposable);

        /* renamed from: a */
        void mo4963a(Throwable th);

        /* renamed from: b */
        void mo4962b(T t);

        /* renamed from: e */
        void mo4961e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ReplayBufferSupplier<T> implements BufferSupplier<T> {

        /* renamed from: a */
        public final int f38694a;

        public ReplayBufferSupplier(int i) {
            this.f38694a = i;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public ReplayBuffer<T> call() {
            return new SizeBoundReplayBuffer(this.f38694a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ReplaySource<T> implements ObservableSource<T> {

        /* renamed from: a */
        public final AtomicReference<ReplayObserver<T>> f38701a;

        /* renamed from: b */
        public final BufferSupplier<T> f38702b;

        public ReplaySource(AtomicReference<ReplayObserver<T>> atomicReference, BufferSupplier<T> bufferSupplier) {
            this.f38701a = atomicReference;
            this.f38702b = bufferSupplier;
        }

        @Override // io.reactivex.ObservableSource
        /* renamed from: a */
        public void mo4970a(Observer<? super T> observer) {
            ReplayObserver<T> replayObserver;
            while (true) {
                replayObserver = this.f38701a.get();
                if (replayObserver != null) {
                    break;
                }
                ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.f38702b.call());
                if (this.f38701a.compareAndSet(null, replayObserver2)) {
                    replayObserver = replayObserver2;
                    break;
                }
            }
            InnerDisposable<T> innerDisposable = new InnerDisposable<>(replayObserver, observer);
            observer.mo119a((Disposable) innerDisposable);
            replayObserver.m4974a((InnerDisposable) innerDisposable);
            if (innerDisposable.mo123d()) {
                replayObserver.m4972b(innerDisposable);
            } else {
                replayObserver.f38697c.mo4964a(innerDisposable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ScheduledReplaySupplier<T> implements BufferSupplier<T> {

        /* renamed from: a */
        public final int f38703a;

        /* renamed from: b */
        public final long f38704b;

        /* renamed from: c */
        public final TimeUnit f38705c;

        /* renamed from: d */
        public final Scheduler f38706d;

        public ScheduledReplaySupplier(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.f38703a = i;
            this.f38704b = j;
            this.f38705c = timeUnit;
            this.f38706d = scheduler;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public ReplayBuffer<T> call() {
            return new SizeAndTimeBoundReplayBuffer(this.f38703a, this.f38704b, this.f38705c, this.f38706d);
        }
    }

    /* loaded from: classes2.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {

        /* renamed from: c */
        public final Scheduler f38707c;

        /* renamed from: d */
        public final long f38708d;

        /* renamed from: e */
        public final TimeUnit f38709e;

        /* renamed from: f */
        public final int f38710f;

        public SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.f38707c = scheduler;
            this.f38710f = i;
            this.f38708d = j;
            this.f38709e = timeUnit;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* renamed from: a */
        public Object mo4969a(Object obj) {
            return new Timed(obj, this.f38707c.mo4527a(this.f38709e), this.f38709e);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* renamed from: b */
        public Node mo4968b() {
            Node node;
            long a = this.f38707c.mo4527a(this.f38709e) - this.f38708d;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                node2 = node3;
                node = node2;
                if (node2 != null) {
                    Timed timed = (Timed) node2.f38691a;
                    if (NotificationLite.m4653c(timed.m4520b()) || NotificationLite.m4652d(timed.m4520b()) || timed.m4521a() > a) {
                        break;
                    }
                    node3 = node2.get();
                } else {
                    break;
                }
            }
            return node;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* renamed from: c */
        public Object mo4967c(Object obj) {
            return ((Timed) obj).m4520b();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* renamed from: f */
        public void mo4965f() {
            Node node;
            long a = this.f38707c.mo4527a(this.f38709e) - this.f38708d;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                node2 = node3;
                node = node2;
                if (node2 != null) {
                    int i2 = this.f38683b;
                    if (i2 <= this.f38710f) {
                        if (((Timed) node2.f38691a).m4521a() > a) {
                            break;
                        }
                        i++;
                        this.f38683b--;
                        node3 = node2.get();
                    } else {
                        i++;
                        this.f38683b = i2 - 1;
                        node3 = node2.get();
                    }
                } else {
                    break;
                }
            }
            if (i != 0) {
                m4979b(node);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
            m4979b(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
            return;
         */
        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo4966g() {
            /*
                r10 = this;
                io.reactivex.Scheduler r0 = r10.f38707c
                java.util.concurrent.TimeUnit r1 = r10.f38709e
                long r0 = r0.mo4527a(r1)
                long r2 = r10.f38708d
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
                int r5 = r10.f38683b
                r6 = 1
                if (r5 <= r6) goto L3c
                java.lang.Object r5 = r2.f38691a
                io.reactivex.schedulers.Timed r5 = (io.reactivex.schedulers.Timed) r5
                long r7 = r5.m4521a()
                int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r5 > 0) goto L3c
                int r4 = r4 + 1
                int r3 = r10.f38683b
                int r3 = r3 - r6
                r10.f38683b = r3
                java.lang.Object r3 = r2.get()
                io.reactivex.internal.operators.observable.ObservableReplay$Node r3 = (io.reactivex.internal.operators.observable.ObservableReplay.Node) r3
                goto L18
            L3c:
                if (r4 == 0) goto L41
                r10.m4979b(r3)
            L41:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableReplay.SizeAndTimeBoundReplayBuffer.mo4966g():void");
        }
    }

    /* loaded from: classes2.dex */
    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {

        /* renamed from: c */
        public final int f38711c;

        public SizeBoundReplayBuffer(int i) {
            this.f38711c = i;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        /* renamed from: f */
        public void mo4965f() {
            if (this.f38683b > this.f38711c) {
                m4978c();
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class UnBoundedFactory implements BufferSupplier<Object> {
        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public ReplayBuffer<Object> call() {
            return new UnboundedReplayBuffer(16);
        }
    }

    public ObservableReplay(ObservableSource<T> observableSource, ObservableSource<T> observableSource2, AtomicReference<ReplayObserver<T>> atomicReference, BufferSupplier<T> bufferSupplier) {
        this.f38681e = observableSource;
        this.f38678b = observableSource2;
        this.f38679c = atomicReference;
        this.f38680d = bufferSupplier;
    }

    /* renamed from: a */
    public static <T> ConnectableObservable<T> m4986a(ObservableSource<T> observableSource, int i) {
        if (i == Integer.MAX_VALUE) {
            return m4981c((ObservableSource) observableSource);
        }
        return m4983a(observableSource, new ReplayBufferSupplier(i));
    }

    /* renamed from: c */
    public static <T> ConnectableObservable<T> m4981c(ObservableSource<? extends T> observableSource) {
        return m4983a(observableSource, f38677a);
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    /* renamed from: b */
    public void mo4982b(Disposable disposable) {
        this.f38679c.compareAndSet((ReplayObserver) disposable, null);
    }

    /* loaded from: classes2.dex */
    static final class ReplayObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

        /* renamed from: a */
        public static final InnerDisposable[] f38695a = new InnerDisposable[0];

        /* renamed from: b */
        public static final InnerDisposable[] f38696b = new InnerDisposable[0];

        /* renamed from: c */
        public final ReplayBuffer<T> f38697c;

        /* renamed from: d */
        public boolean f38698d;

        /* renamed from: e */
        public final AtomicReference<InnerDisposable[]> f38699e = new AtomicReference<>(f38695a);

        /* renamed from: f */
        public final AtomicBoolean f38700f = new AtomicBoolean();

        public ReplayObserver(ReplayBuffer<T> replayBuffer) {
            this.f38697c = replayBuffer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38699e.set(f38696b);
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        /* renamed from: b */
        public void m4972b(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f38699e.get();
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
                            innerDisposableArr2 = f38695a;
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
            } while (!this.f38699e.compareAndSet(innerDisposableArr, innerDisposableArr2));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38698d) {
                this.f38698d = true;
                this.f38697c.mo4961e();
                m4971e();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38699e.get() == f38696b;
        }

        /* renamed from: e */
        public void m4971e() {
            for (InnerDisposable<T> innerDisposable : this.f38699e.getAndSet(f38696b)) {
                this.f38697c.mo4964a(innerDisposable);
            }
        }

        /* renamed from: a */
        public boolean m4974a(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.f38699e.get();
                if (innerDisposableArr == f38696b) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!this.f38699e.compareAndSet(innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* renamed from: b */
        public void m4973b() {
            for (InnerDisposable<T> innerDisposable : this.f38699e.get()) {
                this.f38697c.mo4964a(innerDisposable);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable)) {
                m4973b();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38698d) {
                this.f38697c.mo4962b(t);
                m4973b();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (!this.f38698d) {
                this.f38698d = true;
                this.f38697c.mo4963a(th);
                m4971e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T> {

        /* renamed from: a */
        public volatile int f38712a;

        public UnboundedReplayBuffer(int i) {
            super(i);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* renamed from: a */
        public void mo4963a(Throwable th) {
            add(NotificationLite.m4659a(th));
            this.f38712a++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* renamed from: b */
        public void mo4962b(T t) {
            NotificationLite.m4651e(t);
            add(t);
            this.f38712a++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* renamed from: e */
        public void mo4961e() {
            add(NotificationLite.m4654c());
            this.f38712a++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        /* renamed from: a */
        public void mo4964a(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() == 0) {
                Observer<? super T> observer = innerDisposable.f38686b;
                int i = 1;
                while (!innerDisposable.mo123d()) {
                    int i2 = this.f38712a;
                    Integer num = (Integer) innerDisposable.m4975b();
                    int intValue = num != null ? num.intValue() : 0;
                    while (intValue < i2) {
                        if (!NotificationLite.m4661a(get(intValue), observer) && !innerDisposable.mo123d()) {
                            intValue++;
                        } else {
                            return;
                        }
                    }
                    innerDisposable.f38687c = Integer.valueOf(intValue);
                    i = innerDisposable.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f38681e.mo4970a(observer);
    }

    /* renamed from: a */
    public static <T> ConnectableObservable<T> m4985a(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return m4984a(observableSource, j, timeUnit, scheduler, Integer.MAX_VALUE);
    }

    @Override // io.reactivex.observables.ConnectableObservable
    /* renamed from: b */
    public void mo4623b(Consumer<? super Disposable> consumer) {
        ReplayObserver<T> replayObserver;
        while (true) {
            replayObserver = this.f38679c.get();
            if (replayObserver != null && !replayObserver.mo123d()) {
                break;
            }
            ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.f38680d.call());
            if (this.f38679c.compareAndSet(replayObserver, replayObserver2)) {
                replayObserver = replayObserver2;
                break;
            }
        }
        boolean z = !replayObserver.f38700f.get() && replayObserver.f38700f.compareAndSet(false, true);
        try {
            consumer.accept(replayObserver);
            if (z) {
                this.f38678b.mo4970a(replayObserver);
            }
        } catch (Throwable th) {
            if (z) {
                replayObserver.f38700f.compareAndSet(true, false);
            }
            Exceptions.m5628b(th);
            throw ExceptionHelper.m4673b(th);
        }
    }

    /* renamed from: a */
    public static <T> ConnectableObservable<T> m4984a(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return m4983a(observableSource, new ScheduledReplaySupplier(i, j, timeUnit, scheduler));
    }

    /* renamed from: a */
    public static <T> ConnectableObservable<T> m4983a(ObservableSource<T> observableSource, BufferSupplier<T> bufferSupplier) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.m4588a((ConnectableObservable) new ObservableReplay(new ReplaySource(atomicReference, bufferSupplier), observableSource, atomicReference, bufferSupplier));
    }
}
