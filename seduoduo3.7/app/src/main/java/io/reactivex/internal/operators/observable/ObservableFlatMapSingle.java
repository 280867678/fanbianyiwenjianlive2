package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableFlatMapSingle<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends SingleSource<? extends R>> f38351b;

    /* renamed from: c */
    public final boolean f38352c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        this.f37911a.mo4970a(new FlatMapSingleObserver(observer, this.f38351b, this.f38352c));
    }

    /* loaded from: classes2.dex */
    static final class FlatMapSingleObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f38353a;

        /* renamed from: b */
        public final boolean f38354b;

        /* renamed from: f */
        public final Function<? super T, ? extends SingleSource<? extends R>> f38358f;

        /* renamed from: h */
        public Disposable f38360h;

        /* renamed from: i */
        public volatile boolean f38361i;

        /* renamed from: c */
        public final CompositeDisposable f38355c = new CompositeDisposable();

        /* renamed from: e */
        public final AtomicThrowable f38357e = new AtomicThrowable();

        /* renamed from: d */
        public final AtomicInteger f38356d = new AtomicInteger(1);

        /* renamed from: g */
        public final AtomicReference<SpscLinkedArrayQueue<R>> f38359g = new AtomicReference<>();

        /* loaded from: classes2.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements SingleObserver<R>, Disposable {
            public InnerObserver() {
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(R r) {
                FlatMapSingleObserver.this.m5057a((FlatMapSingleObserver<T, InnerObserver>.InnerObserver) this, (InnerObserver) r);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return DisposableHelper.m5619a(get());
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                FlatMapSingleObserver.this.m5056a(this, th);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public FlatMapSingleObserver(Observer<? super R> observer, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
            this.f38353a = observer;
            this.f38358f = function;
            this.f38354b = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38360h, disposable)) {
                this.f38360h = disposable;
                this.f38353a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5055b() {
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue = this.f38359g.get();
            if (spscLinkedArrayQueue != null) {
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38356d.decrementAndGet();
            m5054e();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38361i;
        }

        /* renamed from: e */
        public void m5054e() {
            if (getAndIncrement() == 0) {
                m5053f();
            }
        }

        /* renamed from: f */
        public void m5053f() {
            Observer<? super R> observer = this.f38353a;
            AtomicInteger atomicInteger = this.f38356d;
            AtomicReference<SpscLinkedArrayQueue<R>> atomicReference = this.f38359g;
            int i = 1;
            while (!this.f38361i) {
                if (this.f38354b || this.f38357e.get() == null) {
                    boolean z = false;
                    boolean z2 = atomicInteger.get() == 0;
                    SpscLinkedArrayQueue<R> spscLinkedArrayQueue = atomicReference.get();
                    R poll = spscLinkedArrayQueue != null ? spscLinkedArrayQueue.poll() : (Object) null;
                    if (poll == null) {
                        z = true;
                    }
                    if (z2 && z) {
                        Throwable b = this.f38357e.m4695b();
                        if (b != null) {
                            observer.mo117a(b);
                            return;
                        } else {
                            observer.mo115c();
                            return;
                        }
                    } else if (z) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        observer.mo118a((Observer<? super R>) poll);
                    }
                } else {
                    Throwable b2 = this.f38357e.m4695b();
                    m5055b();
                    observer.mo117a(b2);
                    return;
                }
            }
            m5055b();
        }

        /* renamed from: g */
        public SpscLinkedArrayQueue<R> m5052g() {
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue<R> spscLinkedArrayQueue2 = this.f38359g.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue<>(Observable.m5691b());
            } while (!this.f38359g.compareAndSet(null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            try {
                SingleSource<? extends R> apply = this.f38358f.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null SingleSource");
                SingleSource<? extends R> singleSource = apply;
                this.f38356d.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (!this.f38361i && this.f38355c.mo5602b(innerObserver)) {
                    singleSource.mo5655a(innerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38360h.mo124a();
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38356d.decrementAndGet();
            if (this.f38357e.m4696a(th)) {
                if (!this.f38354b) {
                    this.f38355c.mo124a();
                }
                m5054e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38361i = true;
            this.f38360h.mo124a();
            this.f38355c.mo124a();
        }

        /* renamed from: a */
        public void m5057a(FlatMapSingleObserver<T, R>.InnerObserver innerObserver, R r) {
            this.f38355c.mo5601c(innerObserver);
            if (get() == 0) {
                boolean z = true;
                if (compareAndSet(0, 1)) {
                    this.f38353a.mo118a((Observer<? super R>) r);
                    if (this.f38356d.decrementAndGet() != 0) {
                        z = false;
                    }
                    SpscLinkedArrayQueue<R> spscLinkedArrayQueue = this.f38359g.get();
                    if (!z || (spscLinkedArrayQueue != null && !spscLinkedArrayQueue.isEmpty())) {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        m5053f();
                    }
                    Throwable b = this.f38357e.m4695b();
                    if (b != null) {
                        this.f38353a.mo117a(b);
                        return;
                    } else {
                        this.f38353a.mo115c();
                        return;
                    }
                }
            }
            SpscLinkedArrayQueue<R> g = m5052g();
            synchronized (g) {
                g.offer(r);
            }
            this.f38356d.decrementAndGet();
            if (getAndIncrement() != 0) {
                return;
            }
            m5053f();
        }

        /* renamed from: a */
        public void m5056a(FlatMapSingleObserver<T, R>.InnerObserver innerObserver, Throwable th) {
            this.f38355c.mo5601c(innerObserver);
            if (this.f38357e.m4696a(th)) {
                if (!this.f38354b) {
                    this.f38360h.mo124a();
                    this.f38355c.mo124a();
                }
                this.f38356d.decrementAndGet();
                m5054e();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
