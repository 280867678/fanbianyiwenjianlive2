package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.observables.GroupedObservable;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableGroupBy<T, K, V> extends AbstractObservableWithUpstream<T, GroupedObservable<K, V>> {

    /* renamed from: b */
    public final Function<? super T, ? extends K> f38397b;

    /* renamed from: c */
    public final Function<? super T, ? extends V> f38398c;

    /* renamed from: d */
    public final int f38399d;

    /* renamed from: e */
    public final boolean f38400e;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super GroupedObservable<K, V>> observer) {
        this.f37911a.mo4970a(new GroupByObserver(observer, this.f38397b, this.f38398c, this.f38399d, this.f38400e));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class GroupedUnicast<K, T> extends GroupedObservable<K, T> {

        /* renamed from: b */
        public final State<T, K> f38410b;

        public GroupedUnicast(K k, State<T, K> state) {
            super(k);
            this.f38410b = state;
        }

        /* renamed from: a */
        public static <T, K> GroupedUnicast<K, T> m5044a(K k, int i, GroupByObserver<?, K, T> groupByObserver, boolean z) {
            return new GroupedUnicast<>(k, new State(i, groupByObserver, k, z));
        }

        @Override // io.reactivex.Observable
        /* renamed from: b */
        public void mo120b(Observer<? super T> observer) {
            this.f38410b.mo4970a((Observer) observer);
        }

        /* renamed from: c */
        public void m5042c() {
            this.f38410b.m5037c();
        }

        /* renamed from: a */
        public void m5045a(T t) {
            this.f38410b.m5041a((State<T, K>) t);
        }

        /* renamed from: a */
        public void m5043a(Throwable th) {
            this.f38410b.m5040a(th);
        }
    }

    /* loaded from: classes2.dex */
    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public static final Object f38401a = new Object();

        /* renamed from: b */
        public final Observer<? super GroupedObservable<K, V>> f38402b;

        /* renamed from: c */
        public final Function<? super T, ? extends K> f38403c;

        /* renamed from: d */
        public final Function<? super T, ? extends V> f38404d;

        /* renamed from: e */
        public final int f38405e;

        /* renamed from: f */
        public final boolean f38406f;

        /* renamed from: h */
        public Disposable f38408h;

        /* renamed from: i */
        public final AtomicBoolean f38409i = new AtomicBoolean();

        /* renamed from: g */
        public final Map<Object, GroupedUnicast<K, V>> f38407g = new ConcurrentHashMap();

        public GroupByObserver(Observer<? super GroupedObservable<K, V>> observer, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z) {
            this.f38402b = observer;
            this.f38403c = function;
            this.f38404d = function2;
            this.f38405e = i;
            this.f38406f = z;
            lazySet(1);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38408h, disposable)) {
                this.f38408h = disposable;
                this.f38402b.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5046b(K k) {
            if (k == null) {
                k = (K) f38401a;
            }
            this.f38407g.remove(k);
            if (decrementAndGet() == 0) {
                this.f38408h.mo124a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            ArrayList<GroupedUnicast> arrayList = new ArrayList(this.f38407g.values());
            this.f38407g.clear();
            for (GroupedUnicast groupedUnicast : arrayList) {
                groupedUnicast.m5042c();
            }
            this.f38402b.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38409i.get();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            try {
                K apply = this.f38403c.apply(t);
                Object obj = apply != null ? apply : f38401a;
                GroupedUnicast groupedUnicast = this.f38407g.get(obj);
                if (groupedUnicast == null) {
                    if (!this.f38409i.get()) {
                        groupedUnicast = GroupedUnicast.m5044a(apply, this.f38405e, this, this.f38406f);
                        this.f38407g.put(obj, groupedUnicast);
                        getAndIncrement();
                        this.f38402b.mo118a((Observer<? super GroupedObservable<K, V>>) groupedUnicast);
                    } else {
                        return;
                    }
                }
                try {
                    V apply2 = this.f38404d.apply(t);
                    ObjectHelper.m5573a(apply2, "The value supplied is null");
                    groupedUnicast.m5045a((GroupedUnicast) apply2);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38408h.mo124a();
                    mo117a(th);
                }
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f38408h.mo124a();
                mo117a(th2);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            ArrayList<GroupedUnicast> arrayList = new ArrayList(this.f38407g.values());
            this.f38407g.clear();
            for (GroupedUnicast groupedUnicast : arrayList) {
                groupedUnicast.m5043a(th);
            }
            this.f38402b.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f38409i.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.f38408h.mo124a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class State<T, K> extends AtomicInteger implements Disposable, ObservableSource<T> {

        /* renamed from: a */
        public final K f38411a;

        /* renamed from: b */
        public final SpscLinkedArrayQueue<T> f38412b;

        /* renamed from: c */
        public final GroupByObserver<?, K, T> f38413c;

        /* renamed from: d */
        public final boolean f38414d;

        /* renamed from: e */
        public volatile boolean f38415e;

        /* renamed from: f */
        public Throwable f38416f;

        /* renamed from: g */
        public final AtomicBoolean f38417g = new AtomicBoolean();

        /* renamed from: h */
        public final AtomicBoolean f38418h = new AtomicBoolean();

        /* renamed from: i */
        public final AtomicReference<Observer<? super T>> f38419i = new AtomicReference<>();

        public State(int i, GroupByObserver<?, K, T> groupByObserver, K k, boolean z) {
            this.f38412b = new SpscLinkedArrayQueue<>(i);
            this.f38413c = groupByObserver;
            this.f38411a = k;
            this.f38414d = z;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f38417g.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.f38419i.lazySet(null);
                this.f38413c.m5046b(this.f38411a);
            }
        }

        /* renamed from: b */
        public void m5038b() {
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f38412b;
                boolean z = this.f38414d;
                Observer<? super T> observer = this.f38419i.get();
                int i = 1;
                while (true) {
                    if (observer != null) {
                        while (true) {
                            boolean z2 = this.f38415e;
                            Object obj = (T) spscLinkedArrayQueue.poll();
                            boolean z3 = obj == null;
                            if (!m5039a(z2, z3, observer, z)) {
                                if (z3) {
                                    break;
                                }
                                observer.mo118a((Observer<? super T>) obj);
                            } else {
                                return;
                            }
                        }
                    }
                    i = addAndGet(-i);
                    if (i != 0) {
                        if (observer == null) {
                            observer = this.f38419i.get();
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public void m5037c() {
            this.f38415e = true;
            m5038b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38417g.get();
        }

        @Override // io.reactivex.ObservableSource
        /* renamed from: a */
        public void mo4970a(Observer<? super T> observer) {
            if (this.f38418h.compareAndSet(false, true)) {
                observer.mo119a((Disposable) this);
                this.f38419i.lazySet(observer);
                if (this.f38417g.get()) {
                    this.f38419i.lazySet(null);
                } else {
                    m5038b();
                }
            } else {
                EmptyDisposable.m5606a(new IllegalStateException("Only one Observer allowed!"), observer);
            }
        }

        /* renamed from: a */
        public void m5041a(T t) {
            this.f38412b.offer(t);
            m5038b();
        }

        /* renamed from: a */
        public void m5040a(Throwable th) {
            this.f38416f = th;
            this.f38415e = true;
            m5038b();
        }

        /* renamed from: a */
        public boolean m5039a(boolean z, boolean z2, Observer<? super T> observer, boolean z3) {
            if (this.f38417g.get()) {
                this.f38412b.clear();
                this.f38413c.m5046b(this.f38411a);
                this.f38419i.lazySet(null);
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = this.f38416f;
                    if (th != null) {
                        this.f38412b.clear();
                        this.f38419i.lazySet(null);
                        observer.mo117a(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        this.f38419i.lazySet(null);
                        observer.mo115c();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = this.f38416f;
                    this.f38419i.lazySet(null);
                    if (th2 != null) {
                        observer.mo117a(th2);
                    } else {
                        observer.mo115c();
                    }
                    return true;
                }
            }
        }
    }
}
