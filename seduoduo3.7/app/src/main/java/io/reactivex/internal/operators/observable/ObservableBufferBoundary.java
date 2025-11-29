package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final Callable<U> f37988b;

    /* renamed from: c */
    public final ObservableSource<? extends Open> f37989c;

    /* renamed from: d */
    public final Function<? super Open, ? extends ObservableSource<? extends Close>> f37990d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class BufferCloseObserver<T, C extends Collection<? super T>> extends AtomicReference<Disposable> implements Observer<Object>, Disposable {

        /* renamed from: a */
        public final BufferBoundaryObserver<T, C, ?, ?> f38004a;

        /* renamed from: b */
        public final long f38005b;

        public BufferCloseObserver(BufferBoundaryObserver<T, C, ?, ?> bufferBoundaryObserver, long j) {
            this.f38004a = bufferBoundaryObserver;
            this.f38005b = j;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper) {
                lazySet(disposableHelper);
                this.f38004a.m5126a(this, this.f38005b);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper) {
                lazySet(disposableHelper);
                disposable.mo124a();
                this.f38004a.m5126a(this, this.f38005b);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper) {
                lazySet(disposableHelper);
                this.f38004a.m5128a(this, th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(observer, this.f37989c, this.f37990d, this.f37988b);
        observer.mo119a((Disposable) bufferBoundaryObserver);
        this.f37911a.mo4970a(bufferBoundaryObserver);
    }

    /* loaded from: classes2.dex */
    static final class BufferBoundaryObserver<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super C> f37991a;

        /* renamed from: b */
        public final Callable<C> f37992b;

        /* renamed from: c */
        public final ObservableSource<? extends Open> f37993c;

        /* renamed from: d */
        public final Function<? super Open, ? extends ObservableSource<? extends Close>> f37994d;

        /* renamed from: h */
        public volatile boolean f37998h;

        /* renamed from: j */
        public volatile boolean f38000j;

        /* renamed from: k */
        public long f38001k;

        /* renamed from: i */
        public final SpscLinkedArrayQueue<C> f37999i = new SpscLinkedArrayQueue<>(Observable.m5691b());

        /* renamed from: e */
        public final CompositeDisposable f37995e = new CompositeDisposable();

        /* renamed from: f */
        public final AtomicReference<Disposable> f37996f = new AtomicReference<>();

        /* renamed from: l */
        public Map<Long, C> f38002l = new LinkedHashMap();

        /* renamed from: g */
        public final AtomicThrowable f37997g = new AtomicThrowable();

        /* loaded from: classes2.dex */
        static final class BufferOpenObserver<Open> extends AtomicReference<Disposable> implements Observer<Open>, Disposable {

            /* renamed from: a */
            public final BufferBoundaryObserver<?, ?, Open, ?> f38003a;

            public BufferOpenObserver(BufferBoundaryObserver<?, ?, Open, ?> bufferBoundaryObserver) {
                this.f38003a = bufferBoundaryObserver;
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                lazySet(DisposableHelper.DISPOSED);
                this.f38003a.m5127a((BufferOpenObserver) this);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: d */
            public boolean mo123d() {
                return get() == DisposableHelper.DISPOSED;
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo118a(Open open) {
                this.f38003a.m5124b(open);
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(Throwable th) {
                lazySet(DisposableHelper.DISPOSED);
                this.f38003a.m5128a(this, th);
            }

            @Override // io.reactivex.disposables.Disposable
            /* renamed from: a */
            public void mo124a() {
                DisposableHelper.m5617a((AtomicReference<Disposable>) this);
            }
        }

        public BufferBoundaryObserver(Observer<? super C> observer, ObservableSource<? extends Open> observableSource, Function<? super Open, ? extends ObservableSource<? extends Close>> function, Callable<C> callable) {
            this.f37991a = observer;
            this.f37992b = callable;
            this.f37993c = observableSource;
            this.f37994d = function;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5613c(this.f37996f, disposable)) {
                BufferOpenObserver bufferOpenObserver = new BufferOpenObserver(this);
                this.f37995e.mo5602b(bufferOpenObserver);
                this.f37993c.mo4970a(bufferOpenObserver);
            }
        }

        /* renamed from: b */
        public void m5124b(Open open) {
            try {
                C call = this.f37992b.call();
                ObjectHelper.m5573a(call, "The bufferSupplier returned a null Collection");
                C c = call;
                ObservableSource<? extends Close> apply = this.f37994d.apply(open);
                ObjectHelper.m5573a(apply, "The bufferClose returned a null ObservableSource");
                ObservableSource<? extends Close> observableSource = apply;
                long j = this.f38001k;
                this.f38001k = 1 + j;
                synchronized (this) {
                    Map<Long, C> map = this.f38002l;
                    if (map != null) {
                        map.put(Long.valueOf(j), c);
                        BufferCloseObserver bufferCloseObserver = new BufferCloseObserver(this, j);
                        this.f37995e.mo5602b(bufferCloseObserver);
                        observableSource.mo4970a(bufferCloseObserver);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                DisposableHelper.m5617a(this.f37996f);
                mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37995e.mo124a();
            synchronized (this) {
                Map<Long, C> map = this.f38002l;
                if (map != null) {
                    for (C c : map.values()) {
                        this.f37999i.offer(c);
                    }
                    this.f38002l = null;
                    this.f37998h = true;
                    m5125b();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f37996f.get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            synchronized (this) {
                Map<Long, C> map = this.f38002l;
                if (map != null) {
                    for (C c : map.values()) {
                        c.add(t);
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37997g.m4696a(th)) {
                this.f37995e.mo124a();
                synchronized (this) {
                    this.f38002l = null;
                }
                this.f37998h = true;
                m5125b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: b */
        public void m5125b() {
            if (getAndIncrement() == 0) {
                Observer<? super C> observer = this.f37991a;
                SpscLinkedArrayQueue<C> spscLinkedArrayQueue = this.f37999i;
                int i = 1;
                while (!this.f38000j) {
                    boolean z = this.f37998h;
                    if (!z || this.f37997g.get() == null) {
                        C poll = spscLinkedArrayQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            observer.mo115c();
                            return;
                        } else if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            observer.mo118a((Observer<? super C>) poll);
                        }
                    } else {
                        spscLinkedArrayQueue.clear();
                        observer.mo117a(this.f37997g.m4695b());
                        return;
                    }
                }
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (DisposableHelper.m5617a(this.f37996f)) {
                this.f38000j = true;
                this.f37995e.mo124a();
                synchronized (this) {
                    this.f38002l = null;
                }
                if (getAndIncrement() != 0) {
                    this.f37999i.clear();
                }
            }
        }

        /* renamed from: a */
        public void m5127a(BufferOpenObserver<Open> bufferOpenObserver) {
            this.f37995e.mo5601c(bufferOpenObserver);
            if (this.f37995e.m5643c() == 0) {
                DisposableHelper.m5617a(this.f37996f);
                this.f37998h = true;
                m5125b();
            }
        }

        /* renamed from: a */
        public void m5126a(BufferCloseObserver<T, C> bufferCloseObserver, long j) {
            boolean z;
            this.f37995e.mo5601c(bufferCloseObserver);
            if (this.f37995e.m5643c() == 0) {
                DisposableHelper.m5617a(this.f37996f);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                if (this.f38002l != null) {
                    this.f37999i.offer(this.f38002l.remove(Long.valueOf(j)));
                    if (z) {
                        this.f37998h = true;
                    }
                    m5125b();
                }
            }
        }

        /* renamed from: a */
        public void m5128a(Disposable disposable, Throwable th) {
            DisposableHelper.m5617a(this.f37996f);
            this.f37995e.mo5601c(disposable);
            mo117a(th);
        }
    }
}
