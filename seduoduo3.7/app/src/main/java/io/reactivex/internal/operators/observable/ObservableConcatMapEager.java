package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.observers.InnerQueuedObserverSupport;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableConcatMapEager<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* renamed from: b */
    public final Function<? super T, ? extends ObservableSource<? extends R>> f38138b;

    /* renamed from: c */
    public final ErrorMode f38139c;

    /* renamed from: d */
    public final int f38140d;

    /* renamed from: e */
    public final int f38141e;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        this.f37911a.mo4970a(new ConcatMapEagerMainObserver(observer, this.f38138b, this.f38140d, this.f38141e, this.f38139c));
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable, InnerQueuedObserverSupport<R> {

        /* renamed from: a */
        public final Observer<? super R> f38142a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<? extends R>> f38143b;

        /* renamed from: c */
        public final int f38144c;

        /* renamed from: d */
        public final int f38145d;

        /* renamed from: e */
        public final ErrorMode f38146e;

        /* renamed from: f */
        public final AtomicThrowable f38147f = new AtomicThrowable();

        /* renamed from: g */
        public final ArrayDeque<InnerQueuedObserver<R>> f38148g = new ArrayDeque<>();

        /* renamed from: h */
        public SimpleQueue<T> f38149h;

        /* renamed from: i */
        public Disposable f38150i;

        /* renamed from: j */
        public volatile boolean f38151j;

        /* renamed from: k */
        public int f38152k;

        /* renamed from: l */
        public volatile boolean f38153l;

        /* renamed from: m */
        public InnerQueuedObserver<R> f38154m;

        /* renamed from: n */
        public int f38155n;

        public ConcatMapEagerMainObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, int i2, ErrorMode errorMode) {
            this.f38142a = observer;
            this.f38143b = function;
            this.f38144c = i;
            this.f38145d = i2;
            this.f38146e = errorMode;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38150i, disposable)) {
                this.f38150i = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int a = queueDisposable.mo4461a(3);
                    if (a == 1) {
                        this.f38152k = a;
                        this.f38149h = queueDisposable;
                        this.f38151j = true;
                        this.f38142a.mo119a((Disposable) this);
                        mo5093b();
                        return;
                    } else if (a == 2) {
                        this.f38152k = a;
                        this.f38149h = queueDisposable;
                        this.f38142a.mo119a((Disposable) this);
                        return;
                    }
                }
                this.f38149h = new SpscLinkedArrayQueue(this.f38145d);
                this.f38142a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        /* renamed from: b */
        public void mo5093b() {
            R poll;
            boolean z;
            if (getAndIncrement() == 0) {
                SimpleQueue<T> simpleQueue = this.f38149h;
                ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.f38148g;
                Observer<? super R> observer = this.f38142a;
                ErrorMode errorMode = this.f38146e;
                int i = 1;
                while (true) {
                    int i2 = this.f38155n;
                    while (i2 != this.f38144c) {
                        if (this.f38153l) {
                            simpleQueue.clear();
                            m5092e();
                            return;
                        } else if (errorMode != ErrorMode.IMMEDIATE || this.f38147f.get() == null) {
                            try {
                                T poll2 = simpleQueue.poll();
                                if (poll2 == null) {
                                    break;
                                }
                                ObservableSource<? extends R> apply = this.f38143b.apply(poll2);
                                ObjectHelper.m5573a(apply, "The mapper returned a null ObservableSource");
                                ObservableSource<? extends R> observableSource = apply;
                                InnerQueuedObserver<R> innerQueuedObserver = new InnerQueuedObserver<>(this, this.f38145d);
                                arrayDeque.offer(innerQueuedObserver);
                                observableSource.mo4970a(innerQueuedObserver);
                                i2++;
                            } catch (Throwable th) {
                                Exceptions.m5628b(th);
                                this.f38150i.mo124a();
                                simpleQueue.clear();
                                m5092e();
                                this.f38147f.m4696a(th);
                                observer.mo117a(this.f38147f.m4695b());
                                return;
                            }
                        } else {
                            simpleQueue.clear();
                            m5092e();
                            observer.mo117a(this.f38147f.m4695b());
                            return;
                        }
                    }
                    this.f38155n = i2;
                    if (this.f38153l) {
                        simpleQueue.clear();
                        m5092e();
                        return;
                    } else if (errorMode != ErrorMode.IMMEDIATE || this.f38147f.get() == null) {
                        InnerQueuedObserver<R> innerQueuedObserver2 = this.f38154m;
                        if (innerQueuedObserver2 == null) {
                            if (errorMode != ErrorMode.BOUNDARY || this.f38147f.get() == null) {
                                boolean z2 = this.f38151j;
                                InnerQueuedObserver<R> poll3 = arrayDeque.poll();
                                boolean z3 = poll3 == null;
                                if (!z2 || !z3) {
                                    if (!z3) {
                                        this.f38154m = poll3;
                                    }
                                    innerQueuedObserver2 = poll3;
                                } else if (this.f38147f.get() != null) {
                                    simpleQueue.clear();
                                    m5092e();
                                    observer.mo117a(this.f38147f.m4695b());
                                    return;
                                } else {
                                    observer.mo115c();
                                    return;
                                }
                            } else {
                                simpleQueue.clear();
                                m5092e();
                                observer.mo117a(this.f38147f.m4695b());
                                return;
                            }
                        }
                        if (innerQueuedObserver2 != null) {
                            SimpleQueue<R> e = innerQueuedObserver2.m5559e();
                            while (!this.f38153l) {
                                boolean b = innerQueuedObserver2.m5560b();
                                if (errorMode != ErrorMode.IMMEDIATE || this.f38147f.get() == null) {
                                    try {
                                        poll = e.poll();
                                        z = poll == null;
                                    } catch (Throwable th2) {
                                        Exceptions.m5628b(th2);
                                        this.f38147f.m4696a(th2);
                                        this.f38154m = null;
                                        this.f38155n--;
                                    }
                                    if (b && z) {
                                        this.f38154m = null;
                                        this.f38155n--;
                                    } else if (!z) {
                                        observer.mo118a((Observer<? super R>) poll);
                                    }
                                } else {
                                    simpleQueue.clear();
                                    m5092e();
                                    observer.mo117a(this.f38147f.m4695b());
                                    return;
                                }
                            }
                            simpleQueue.clear();
                            m5092e();
                            return;
                        }
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        simpleQueue.clear();
                        m5092e();
                        observer.mo117a(this.f38147f.m4695b());
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38151j = true;
            mo5093b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38153l;
        }

        /* renamed from: e */
        public void m5092e() {
            InnerQueuedObserver<R> innerQueuedObserver = this.f38154m;
            if (innerQueuedObserver != null) {
                innerQueuedObserver.mo124a();
            }
            while (true) {
                InnerQueuedObserver<R> poll = this.f38148g.poll();
                if (poll != null) {
                    poll.mo124a();
                } else {
                    return;
                }
            }
        }

        /* renamed from: f */
        public void m5091f() {
            if (getAndIncrement() == 0) {
                do {
                    this.f38149h.clear();
                    m5092e();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f38152k == 0) {
                this.f38149h.offer(t);
            }
            mo5093b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38147f.m4696a(th)) {
                this.f38151j = true;
                mo5093b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38153l) {
                this.f38153l = true;
                this.f38150i.mo124a();
                m5091f();
            }
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        /* renamed from: a */
        public void mo5095a(InnerQueuedObserver<R> innerQueuedObserver, R r) {
            innerQueuedObserver.m5559e().offer(r);
            mo5093b();
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        /* renamed from: a */
        public void mo5094a(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) {
            if (this.f38147f.m4696a(th)) {
                if (this.f38146e == ErrorMode.IMMEDIATE) {
                    this.f38150i.mo124a();
                }
                innerQueuedObserver.m5558f();
                mo5093b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        /* renamed from: a */
        public void mo5096a(InnerQueuedObserver<R> innerQueuedObserver) {
            innerQueuedObserver.m5558f();
            mo5093b();
        }
    }
}
