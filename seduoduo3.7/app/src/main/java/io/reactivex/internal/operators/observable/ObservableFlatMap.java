package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableFlatMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final Function<? super T, ? extends ObservableSource<? extends U>> f38294b;

    /* renamed from: c */
    public final boolean f38295c;

    /* renamed from: d */
    public final int f38296d;

    /* renamed from: e */
    public final int f38297e;

    public ObservableFlatMap(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends U>> function, boolean z, int i, int i2) {
        super(observableSource);
        this.f38294b = function;
        this.f38295c = z;
        this.f38296d = i;
        this.f38297e = i2;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        if (!ObservableScalarXMap.m4945a(this.f37911a, observer, this.f38294b)) {
            this.f37911a.mo4970a(new MergeObserver(observer, this.f38294b, this.f38295c, this.f38296d, this.f38297e));
        }
    }

    /* loaded from: classes2.dex */
    static final class MergeObserver<T, U> extends AtomicInteger implements Disposable, Observer<T> {

        /* renamed from: a */
        public static final InnerObserver<?, ?>[] f38303a = new InnerObserver[0];

        /* renamed from: b */
        public static final InnerObserver<?, ?>[] f38304b = new InnerObserver[0];

        /* renamed from: c */
        public final Observer<? super U> f38305c;

        /* renamed from: d */
        public final Function<? super T, ? extends ObservableSource<? extends U>> f38306d;

        /* renamed from: e */
        public final boolean f38307e;

        /* renamed from: f */
        public final int f38308f;

        /* renamed from: g */
        public final int f38309g;

        /* renamed from: h */
        public volatile SimplePlainQueue<U> f38310h;

        /* renamed from: i */
        public volatile boolean f38311i;

        /* renamed from: j */
        public final AtomicThrowable f38312j = new AtomicThrowable();

        /* renamed from: k */
        public volatile boolean f38313k;

        /* renamed from: l */
        public final AtomicReference<InnerObserver<?, ?>[]> f38314l;

        /* renamed from: m */
        public Disposable f38315m;

        /* renamed from: n */
        public long f38316n;

        /* renamed from: o */
        public long f38317o;

        /* renamed from: p */
        public int f38318p;

        /* renamed from: q */
        public Queue<ObservableSource<? extends U>> f38319q;

        /* renamed from: r */
        public int f38320r;

        public MergeObserver(Observer<? super U> observer, Function<? super T, ? extends ObservableSource<? extends U>> function, boolean z, int i, int i2) {
            this.f38305c = observer;
            this.f38306d = function;
            this.f38307e = z;
            this.f38308f = i;
            this.f38309g = i2;
            if (i != Integer.MAX_VALUE) {
                this.f38319q = new ArrayDeque(i);
            }
            this.f38314l = new AtomicReference<>(f38303a);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38315m, disposable)) {
                this.f38315m = disposable;
                this.f38305c.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5072b(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver<?, ?>[] innerObserverArr2;
            do {
                innerObserverArr = this.f38314l.get();
                int length = innerObserverArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (innerObserverArr[i2] == innerObserver) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            innerObserverArr2 = f38303a;
                        } else {
                            InnerObserver<?, ?>[] innerObserverArr3 = new InnerObserver[length - 1];
                            System.arraycopy(innerObserverArr, 0, innerObserverArr3, 0, i);
                            System.arraycopy(innerObserverArr, i + 1, innerObserverArr3, i, (length - i) - 1);
                            innerObserverArr2 = innerObserverArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f38314l.compareAndSet(innerObserverArr, innerObserverArr2));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38311i) {
                this.f38311i = true;
                m5070f();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38313k;
        }

        /* renamed from: e */
        public boolean m5071e() {
            InnerObserver<?, ?>[] andSet;
            this.f38315m.mo124a();
            InnerObserver<?, ?>[] innerObserverArr = this.f38314l.get();
            InnerObserver<?, ?>[] innerObserverArr2 = f38304b;
            if (innerObserverArr == innerObserverArr2 || (andSet = this.f38314l.getAndSet(innerObserverArr2)) == f38304b) {
                return false;
            }
            for (InnerObserver<?, ?> innerObserver : andSet) {
                innerObserver.m5078a();
            }
            return true;
        }

        /* renamed from: f */
        public void m5070f() {
            if (getAndIncrement() == 0) {
                m5069g();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:124:0x0004, code lost:
            continue;
         */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5069g() {
            /*
                Method dump skipped, instructions count: 302
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableFlatMap.MergeObserver.m5069g():void");
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38311i) {
                try {
                    ObservableSource<? extends U> apply = this.f38306d.apply(t);
                    ObjectHelper.m5573a(apply, "The mapper returned a null ObservableSource");
                    ObservableSource<? extends U> observableSource = apply;
                    if (this.f38308f != Integer.MAX_VALUE) {
                        synchronized (this) {
                            if (this.f38320r == this.f38308f) {
                                this.f38319q.offer(observableSource);
                                return;
                            }
                            this.f38320r++;
                        }
                    }
                    m5077a((ObservableSource) observableSource);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f38315m.mo124a();
                    mo117a(th);
                }
            }
        }

        /* renamed from: b */
        public boolean m5073b() {
            if (this.f38313k) {
                return true;
            }
            Throwable th = this.f38312j.get();
            if (this.f38307e || th == null) {
                return false;
            }
            m5071e();
            Throwable b = this.f38312j.m4695b();
            if (b != ExceptionHelper.f39818a) {
                this.f38305c.mo117a(b);
            }
            return true;
        }

        /* renamed from: a */
        public void m5077a(ObservableSource<? extends U> observableSource) {
            ObservableSource<? extends U> poll;
            while (observableSource instanceof Callable) {
                if (m5074a((Callable) ((Callable) observableSource)) && this.f38308f != Integer.MAX_VALUE) {
                    boolean z = false;
                    synchronized (this) {
                        poll = this.f38319q.poll();
                        if (poll == null) {
                            this.f38320r--;
                            z = true;
                        }
                    }
                    if (z) {
                        m5070f();
                        return;
                    }
                    observableSource = poll;
                } else {
                    return;
                }
            }
            long j = this.f38316n;
            this.f38316n = 1 + j;
            InnerObserver<T, U> innerObserver = new InnerObserver<>(this, j);
            if (m5076a((InnerObserver) innerObserver)) {
                observableSource.mo4970a(innerObserver);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public boolean m5076a(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = this.f38314l.get();
                if (innerObserverArr == f38304b) {
                    innerObserver.m5078a();
                    return false;
                }
                int length = innerObserverArr.length;
                innerObserverArr2 = new InnerObserver[length + 1];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
            } while (!this.f38314l.compareAndSet(innerObserverArr, innerObserverArr2));
            return true;
        }

        /* renamed from: a */
        public boolean m5074a(Callable<? extends U> callable) {
            try {
                U call = callable.call();
                if (call == null) {
                    return true;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    SimplePlainQueue<U> simplePlainQueue = this.f38310h;
                    if (simplePlainQueue == null) {
                        int i = this.f38308f;
                        if (i == Integer.MAX_VALUE) {
                            simplePlainQueue = new SpscLinkedArrayQueue<>(this.f38309g);
                        } else {
                            simplePlainQueue = new SpscArrayQueue(i);
                        }
                        this.f38310h = simplePlainQueue;
                    }
                    if (!simplePlainQueue.offer(call)) {
                        mo117a((Throwable) new IllegalStateException("Scalar queue full?!"));
                        return true;
                    } else if (getAndIncrement() != 0) {
                        return false;
                    }
                } else {
                    this.f38305c.mo118a((Observer<? super U>) call);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                }
                m5069g();
                return true;
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f38312j.m4696a(th);
                m5070f();
                return true;
            }
        }

        /* renamed from: a */
        public void m5075a(U u, InnerObserver<T, U> innerObserver) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                SimpleQueue simpleQueue = innerObserver.f38301d;
                if (simpleQueue == null) {
                    simpleQueue = new SpscLinkedArrayQueue(this.f38309g);
                    innerObserver.f38301d = simpleQueue;
                }
                simpleQueue.offer(u);
                if (getAndIncrement() != 0) {
                    return;
                }
            } else {
                this.f38305c.mo118a((Observer<? super U>) u);
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            m5069g();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38311i) {
                RxJavaPlugins.m4582b(th);
            } else if (this.f38312j.m4696a(th)) {
                this.f38311i = true;
                m5070f();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            Throwable b;
            if (!this.f38313k) {
                this.f38313k = true;
                if (m5071e() && (b = this.f38312j.m4695b()) != null && b != ExceptionHelper.f39818a) {
                    RxJavaPlugins.m4582b(b);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class InnerObserver<T, U> extends AtomicReference<Disposable> implements Observer<U> {

        /* renamed from: a */
        public final long f38298a;

        /* renamed from: b */
        public final MergeObserver<T, U> f38299b;

        /* renamed from: c */
        public volatile boolean f38300c;

        /* renamed from: d */
        public volatile SimpleQueue<U> f38301d;

        /* renamed from: e */
        public int f38302e;

        public InnerObserver(MergeObserver<T, U> mergeObserver, long j) {
            this.f38298a = j;
            this.f38299b = mergeObserver;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5613c(this, disposable) && (disposable instanceof QueueDisposable)) {
                QueueDisposable queueDisposable = (QueueDisposable) disposable;
                int a = queueDisposable.mo4461a(7);
                if (a == 1) {
                    this.f38302e = a;
                    this.f38301d = queueDisposable;
                    this.f38300c = true;
                    this.f38299b.m5070f();
                } else if (a == 2) {
                    this.f38302e = a;
                    this.f38301d = queueDisposable;
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38300c = true;
            this.f38299b.m5070f();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(U u) {
            if (this.f38302e == 0) {
                this.f38299b.m5075a(u, this);
            } else {
                this.f38299b.m5070f();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38299b.f38312j.m4696a(th)) {
                MergeObserver<T, U> mergeObserver = this.f38299b;
                if (!mergeObserver.f38307e) {
                    mergeObserver.m5071e();
                }
                this.f38300c = true;
                this.f38299b.m5070f();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5078a() {
            DisposableHelper.m5617a(this);
        }
    }
}
