package io.reactivex.subjects;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class UnicastSubject<T> extends Subject<T> {

    /* renamed from: a */
    public final SpscLinkedArrayQueue<T> f40111a;

    /* renamed from: b */
    public final AtomicReference<Observer<? super T>> f40112b;

    /* renamed from: c */
    public final AtomicReference<Runnable> f40113c;

    /* renamed from: d */
    public final boolean f40114d;

    /* renamed from: e */
    public volatile boolean f40115e;

    /* renamed from: f */
    public volatile boolean f40116f;

    /* renamed from: g */
    public Throwable f40117g;

    /* renamed from: h */
    public final AtomicBoolean f40118h;

    /* renamed from: i */
    public final BasicIntQueueDisposable<T> f40119i;

    /* renamed from: j */
    public boolean f40120j;

    /* loaded from: classes2.dex */
    final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        public UnicastQueueDisposable() {
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastSubject.this.f40120j = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            UnicastSubject.this.f40111a.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return UnicastSubject.this.f40115e;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return UnicastSubject.this.f40111a.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            return UnicastSubject.this.f40111a.poll();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!UnicastSubject.this.f40115e) {
                UnicastSubject unicastSubject = UnicastSubject.this;
                unicastSubject.f40115e = true;
                unicastSubject.m4463m();
                UnicastSubject.this.f40112b.lazySet(null);
                if (UnicastSubject.this.f40119i.getAndIncrement() == 0) {
                    UnicastSubject.this.f40112b.lazySet(null);
                    UnicastSubject.this.f40111a.clear();
                }
            }
        }
    }

    public UnicastSubject(int i, boolean z) {
        ObjectHelper.m5576a(i, "capacityHint");
        this.f40111a = new SpscLinkedArrayQueue<>(i);
        this.f40113c = new AtomicReference<>();
        this.f40114d = z;
        this.f40112b = new AtomicReference<>();
        this.f40118h = new AtomicBoolean();
        this.f40119i = new UnicastQueueDisposable();
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: a */
    public static <T> UnicastSubject<T> m4470a(int i, Runnable runnable) {
        return new UnicastSubject<>(i, runnable, true);
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: b */
    public static <T> UnicastSubject<T> m4468b(int i) {
        return new UnicastSubject<>(i, true);
    }

    @CheckReturnValue
    @NonNull
    /* renamed from: l */
    public static <T> UnicastSubject<T> m4464l() {
        return new UnicastSubject<>(Observable.m5691b(), true);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!this.f40116f && !this.f40115e) {
            this.f40116f = true;
            m4463m();
            m4462n();
        }
    }

    /* renamed from: d */
    public void m4466d(Observer<? super T> observer) {
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f40111a;
        boolean z = !this.f40114d;
        boolean z2 = true;
        int i = 1;
        while (!this.f40115e) {
            boolean z3 = this.f40116f;
            Object obj = (T) this.f40111a.poll();
            boolean z4 = obj == null;
            if (z3) {
                if (z && z2) {
                    if (!m4469a(spscLinkedArrayQueue, observer)) {
                        z2 = false;
                    } else {
                        return;
                    }
                }
                if (z4) {
                    m4465e(observer);
                    return;
                }
            }
            if (z4) {
                i = this.f40119i.addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                observer.mo118a((Observer<? super T>) obj);
            }
        }
        this.f40112b.lazySet(null);
        spscLinkedArrayQueue.clear();
    }

    /* renamed from: e */
    public void m4465e(Observer<? super T> observer) {
        this.f40112b.lazySet(null);
        Throwable th = this.f40117g;
        if (th != null) {
            observer.mo117a(th);
        } else {
            observer.mo115c();
        }
    }

    /* renamed from: m */
    public void m4463m() {
        Runnable runnable = this.f40113c.get();
        if (runnable != null && this.f40113c.compareAndSet(runnable, null)) {
            runnable.run();
        }
    }

    /* renamed from: n */
    public void m4462n() {
        if (this.f40119i.getAndIncrement() == 0) {
            Observer<? super T> observer = this.f40112b.get();
            int i = 1;
            while (observer == null) {
                i = this.f40119i.addAndGet(-i);
                if (i != 0) {
                    observer = this.f40112b.get();
                } else {
                    return;
                }
            }
            if (this.f40120j) {
                m4467c((Observer) observer);
            } else {
                m4466d(observer);
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (this.f40116f || this.f40115e) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        if (this.f40118h.get() || !this.f40118h.compareAndSet(false, true)) {
            EmptyDisposable.m5606a(new IllegalStateException("Only a single observer allowed."), observer);
            return;
        }
        observer.mo119a((Disposable) this.f40119i);
        this.f40112b.lazySet(observer);
        if (this.f40115e) {
            this.f40112b.lazySet(null);
        } else {
            m4462n();
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f40116f && !this.f40115e) {
            this.f40111a.offer(t);
            m4462n();
        }
    }

    /* renamed from: c */
    public void m4467c(Observer<? super T> observer) {
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.f40111a;
        int i = 1;
        boolean z = !this.f40114d;
        while (!this.f40115e) {
            boolean z2 = this.f40116f;
            if (!z || !z2 || !m4469a(spscLinkedArrayQueue, observer)) {
                observer.mo118a((Observer<? super T>) null);
                if (z2) {
                    m4465e(observer);
                    return;
                }
                i = this.f40119i.addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                return;
            }
        }
        this.f40112b.lazySet(null);
        spscLinkedArrayQueue.clear();
    }

    public UnicastSubject(int i, Runnable runnable, boolean z) {
        ObjectHelper.m5576a(i, "capacityHint");
        this.f40111a = new SpscLinkedArrayQueue<>(i);
        ObjectHelper.m5573a(runnable, "onTerminate");
        this.f40113c = new AtomicReference<>(runnable);
        this.f40114d = z;
        this.f40112b = new AtomicReference<>();
        this.f40118h = new AtomicBoolean();
        this.f40119i = new UnicastQueueDisposable();
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40116f || this.f40115e) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f40117g = th;
        this.f40116f = true;
        m4463m();
        m4462n();
    }

    /* renamed from: a */
    public boolean m4469a(SimpleQueue<T> simpleQueue, Observer<? super T> observer) {
        Throwable th = this.f40117g;
        if (th == null) {
            return false;
        }
        this.f40112b.lazySet(null);
        simpleQueue.clear();
        observer.mo117a(th);
        return true;
    }
}
