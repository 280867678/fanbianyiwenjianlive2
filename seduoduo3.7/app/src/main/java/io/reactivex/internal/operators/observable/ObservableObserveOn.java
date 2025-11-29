package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Scheduler f38572b;

    /* renamed from: c */
    public final boolean f38573c;

    /* renamed from: d */
    public final int f38574d;

    public ObservableObserveOn(ObservableSource<T> observableSource, Scheduler scheduler, boolean z, int i) {
        super(observableSource);
        this.f38572b = scheduler;
        this.f38573c = z;
        this.f38574d = i;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        Scheduler scheduler = this.f38572b;
        if (scheduler instanceof TrampolineScheduler) {
            this.f37911a.mo4970a(observer);
            return;
        }
        this.f37911a.mo4970a(new ObserveOnObserver(observer, scheduler.mo4526b(), this.f38573c, this.f38574d));
    }

    /* loaded from: classes2.dex */
    static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T>, Runnable {

        /* renamed from: a */
        public final Observer<? super T> f38575a;

        /* renamed from: b */
        public final Scheduler.Worker f38576b;

        /* renamed from: c */
        public final boolean f38577c;

        /* renamed from: d */
        public final int f38578d;

        /* renamed from: e */
        public SimpleQueue<T> f38579e;

        /* renamed from: f */
        public Disposable f38580f;

        /* renamed from: g */
        public Throwable f38581g;

        /* renamed from: h */
        public volatile boolean f38582h;

        /* renamed from: i */
        public volatile boolean f38583i;

        /* renamed from: j */
        public int f38584j;

        /* renamed from: k */
        public boolean f38585k;

        public ObserveOnObserver(Observer<? super T> observer, Scheduler.Worker worker, boolean z, int i) {
            this.f38575a = observer;
            this.f38576b = worker;
            this.f38577c = z;
            this.f38578d = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38580f, disposable)) {
                this.f38580f = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int a = queueDisposable.mo4461a(7);
                    if (a == 1) {
                        this.f38584j = a;
                        this.f38579e = queueDisposable;
                        this.f38582h = true;
                        this.f38575a.mo119a((Disposable) this);
                        m5000f();
                        return;
                    } else if (a == 2) {
                        this.f38584j = a;
                        this.f38579e = queueDisposable;
                        this.f38575a.mo119a((Disposable) this);
                        return;
                    }
                }
                this.f38579e = new SpscLinkedArrayQueue(this.f38578d);
                this.f38575a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5002b() {
            int i = 1;
            while (!this.f38583i) {
                boolean z = this.f38582h;
                Throwable th = this.f38581g;
                if (this.f38577c || !z || th == null) {
                    this.f38575a.mo118a((Observer<? super T>) null);
                    if (z) {
                        this.f38583i = true;
                        Throwable th2 = this.f38581g;
                        if (th2 != null) {
                            this.f38575a.mo117a(th2);
                        } else {
                            this.f38575a.mo115c();
                        }
                        this.f38576b.mo124a();
                        return;
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    this.f38583i = true;
                    this.f38575a.mo117a(th);
                    this.f38576b.mo124a();
                    return;
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38582h) {
                this.f38582h = true;
                m5000f();
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f38579e.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38583i;
        }

        /* renamed from: e */
        public void m5001e() {
            SimpleQueue<T> simpleQueue = this.f38579e;
            Observer<? super T> observer = this.f38575a;
            int i = 1;
            while (!m5003a(this.f38582h, simpleQueue.isEmpty(), observer)) {
                while (true) {
                    boolean z = this.f38582h;
                    try {
                        Object obj = (T) simpleQueue.poll();
                        boolean z2 = obj == null;
                        if (!m5003a(z, z2, observer)) {
                            if (z2) {
                                i = addAndGet(-i);
                                if (i == 0) {
                                    return;
                                }
                            } else {
                                observer.mo118a((Observer<? super T>) obj);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f38583i = true;
                        this.f38580f.mo124a();
                        simpleQueue.clear();
                        observer.mo117a(th);
                        this.f38576b.mo124a();
                        return;
                    }
                }
            }
        }

        /* renamed from: f */
        public void m5000f() {
            if (getAndIncrement() == 0) {
                this.f38576b.mo4525a(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f38579e.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            return this.f38579e.poll();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f38585k) {
                m5002b();
            } else {
                m5001e();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38582h) {
                if (this.f38584j != 2) {
                    this.f38579e.offer(t);
                }
                m5000f();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38582h) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38581g = th;
            this.f38582h = true;
            m5000f();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38583i) {
                this.f38583i = true;
                this.f38580f.mo124a();
                this.f38576b.mo124a();
                if (getAndIncrement() == 0) {
                    this.f38579e.clear();
                }
            }
        }

        /* renamed from: a */
        public boolean m5003a(boolean z, boolean z2, Observer<? super T> observer) {
            if (this.f38583i) {
                this.f38579e.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.f38581g;
                if (this.f38577c) {
                    if (!z2) {
                        return false;
                    }
                    this.f38583i = true;
                    if (th != null) {
                        observer.mo117a(th);
                    } else {
                        observer.mo115c();
                    }
                    this.f38576b.mo124a();
                    return true;
                } else if (th != null) {
                    this.f38583i = true;
                    this.f38579e.clear();
                    observer.mo117a(th);
                    this.f38576b.mo124a();
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.f38583i = true;
                    observer.mo115c();
                    this.f38576b.mo124a();
                    return true;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f38585k = true;
            return 2;
        }
    }
}
