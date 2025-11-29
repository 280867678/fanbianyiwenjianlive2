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
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableConcatMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final Function<? super T, ? extends ObservableSource<? extends U>> f38109b;

    /* renamed from: c */
    public final int f38110c;

    /* renamed from: d */
    public final ErrorMode f38111d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        if (!ObservableScalarXMap.m4945a(this.f37911a, observer, this.f38109b)) {
            ErrorMode errorMode = this.f38111d;
            if (errorMode == ErrorMode.IMMEDIATE) {
                this.f37911a.mo4970a(new SourceObserver(new SerializedObserver(observer), this.f38109b, this.f38110c));
            } else {
                this.f37911a.mo4970a(new ConcatMapDelayErrorObserver(observer, this.f38109b, this.f38110c, errorMode == ErrorMode.END));
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super R> f38112a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<? extends R>> f38113b;

        /* renamed from: c */
        public final int f38114c;

        /* renamed from: d */
        public final AtomicThrowable f38115d = new AtomicThrowable();

        /* renamed from: e */
        public final DelayErrorInnerObserver<R> f38116e;

        /* renamed from: f */
        public final boolean f38117f;

        /* renamed from: g */
        public SimpleQueue<T> f38118g;

        /* renamed from: h */
        public Disposable f38119h;

        /* renamed from: i */
        public volatile boolean f38120i;

        /* renamed from: j */
        public volatile boolean f38121j;

        /* renamed from: k */
        public volatile boolean f38122k;

        /* renamed from: l */
        public int f38123l;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class DelayErrorInnerObserver<R> extends AtomicReference<Disposable> implements Observer<R> {

            /* renamed from: a */
            public final Observer<? super R> f38124a;

            /* renamed from: b */
            public final ConcatMapDelayErrorObserver<?, R> f38125b;

            public DelayErrorInnerObserver(Observer<? super R> observer, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.f38124a = observer;
                this.f38125b = concatMapDelayErrorObserver;
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.f38125b;
                concatMapDelayErrorObserver.f38120i = false;
                concatMapDelayErrorObserver.m5101b();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo118a(R r) {
                this.f38124a.mo118a((Observer<? super R>) r);
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(Throwable th) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.f38125b;
                if (concatMapDelayErrorObserver.f38115d.m4696a(th)) {
                    if (!concatMapDelayErrorObserver.f38117f) {
                        concatMapDelayErrorObserver.f38119h.mo124a();
                    }
                    concatMapDelayErrorObserver.f38120i = false;
                    concatMapDelayErrorObserver.m5101b();
                    return;
                }
                RxJavaPlugins.m4582b(th);
            }

            /* renamed from: a */
            public void m5100a() {
                DisposableHelper.m5617a(this);
            }
        }

        public ConcatMapDelayErrorObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
            this.f38112a = observer;
            this.f38113b = function;
            this.f38114c = i;
            this.f38117f = z;
            this.f38116e = new DelayErrorInnerObserver<>(observer, this);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38119h, disposable)) {
                this.f38119h = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int a = queueDisposable.mo4461a(3);
                    if (a == 1) {
                        this.f38123l = a;
                        this.f38118g = queueDisposable;
                        this.f38121j = true;
                        this.f38112a.mo119a((Disposable) this);
                        m5101b();
                        return;
                    } else if (a == 2) {
                        this.f38123l = a;
                        this.f38118g = queueDisposable;
                        this.f38112a.mo119a((Disposable) this);
                        return;
                    }
                }
                this.f38118g = new SpscLinkedArrayQueue(this.f38114c);
                this.f38112a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5101b() {
            if (getAndIncrement() == 0) {
                Observer<? super R> observer = this.f38112a;
                SimpleQueue<T> simpleQueue = this.f38118g;
                AtomicThrowable atomicThrowable = this.f38115d;
                while (true) {
                    if (!this.f38120i) {
                        if (this.f38122k) {
                            simpleQueue.clear();
                            return;
                        } else if (this.f38117f || atomicThrowable.get() == null) {
                            boolean z = this.f38121j;
                            try {
                                T poll = simpleQueue.poll();
                                boolean z2 = poll == null;
                                if (z && z2) {
                                    this.f38122k = true;
                                    Throwable b = atomicThrowable.m4695b();
                                    if (b != null) {
                                        observer.mo117a(b);
                                        return;
                                    } else {
                                        observer.mo115c();
                                        return;
                                    }
                                } else if (!z2) {
                                    try {
                                        ObservableSource<? extends R> apply = this.f38113b.apply(poll);
                                        ObjectHelper.m5573a(apply, "The mapper returned a null ObservableSource");
                                        ObservableSource<? extends R> observableSource = apply;
                                        if (observableSource instanceof Callable) {
                                            try {
                                                Object obj = (Object) ((Callable) observableSource).call();
                                                if (obj != 0 && !this.f38122k) {
                                                    observer.mo118a((Observer<? super R>) obj);
                                                }
                                            } catch (Throwable th) {
                                                Exceptions.m5628b(th);
                                                atomicThrowable.m4696a(th);
                                            }
                                        } else {
                                            this.f38120i = true;
                                            observableSource.mo4970a(this.f38116e);
                                        }
                                    } catch (Throwable th2) {
                                        Exceptions.m5628b(th2);
                                        this.f38122k = true;
                                        this.f38119h.mo124a();
                                        simpleQueue.clear();
                                        atomicThrowable.m4696a(th2);
                                        observer.mo117a(atomicThrowable.m4695b());
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                Exceptions.m5628b(th3);
                                this.f38122k = true;
                                this.f38119h.mo124a();
                                atomicThrowable.m4696a(th3);
                                observer.mo117a(atomicThrowable.m4695b());
                                return;
                            }
                        } else {
                            simpleQueue.clear();
                            this.f38122k = true;
                            observer.mo117a(atomicThrowable.m4695b());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38121j = true;
            m5101b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38122k;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f38123l == 0) {
                this.f38118g.offer(t);
            }
            m5101b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38115d.m4696a(th)) {
                this.f38121j = true;
                m5101b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38122k = true;
            this.f38119h.mo124a();
            this.f38116e.m5100a();
        }
    }

    /* loaded from: classes2.dex */
    static final class SourceObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super U> f38126a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<? extends U>> f38127b;

        /* renamed from: c */
        public final InnerObserver<U> f38128c;

        /* renamed from: d */
        public final int f38129d;

        /* renamed from: e */
        public SimpleQueue<T> f38130e;

        /* renamed from: f */
        public Disposable f38131f;

        /* renamed from: g */
        public volatile boolean f38132g;

        /* renamed from: h */
        public volatile boolean f38133h;

        /* renamed from: i */
        public volatile boolean f38134i;

        /* renamed from: j */
        public int f38135j;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class InnerObserver<U> extends AtomicReference<Disposable> implements Observer<U> {

            /* renamed from: a */
            public final Observer<? super U> f38136a;

            /* renamed from: b */
            public final SourceObserver<?, ?> f38137b;

            public InnerObserver(Observer<? super U> observer, SourceObserver<?, ?> sourceObserver) {
                this.f38136a = observer;
                this.f38137b = sourceObserver;
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                this.f38137b.m5098e();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo118a(U u) {
                this.f38136a.mo118a((Observer<? super U>) u);
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(Throwable th) {
                this.f38137b.mo124a();
                this.f38136a.mo117a(th);
            }

            /* renamed from: a */
            public void m5097a() {
                DisposableHelper.m5617a(this);
            }
        }

        public SourceObserver(Observer<? super U> observer, Function<? super T, ? extends ObservableSource<? extends U>> function, int i) {
            this.f38126a = observer;
            this.f38127b = function;
            this.f38129d = i;
            this.f38128c = new InnerObserver<>(observer, this);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38131f, disposable)) {
                this.f38131f = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int a = queueDisposable.mo4461a(3);
                    if (a == 1) {
                        this.f38135j = a;
                        this.f38130e = queueDisposable;
                        this.f38134i = true;
                        this.f38126a.mo119a((Disposable) this);
                        m5099b();
                        return;
                    } else if (a == 2) {
                        this.f38135j = a;
                        this.f38130e = queueDisposable;
                        this.f38126a.mo119a((Disposable) this);
                        return;
                    }
                }
                this.f38130e = new SpscLinkedArrayQueue(this.f38129d);
                this.f38126a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m5099b() {
            if (getAndIncrement() == 0) {
                while (!this.f38133h) {
                    if (!this.f38132g) {
                        boolean z = this.f38134i;
                        try {
                            T poll = this.f38130e.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                this.f38133h = true;
                                this.f38126a.mo115c();
                                return;
                            } else if (!z2) {
                                try {
                                    ObservableSource<? extends U> apply = this.f38127b.apply(poll);
                                    ObjectHelper.m5573a(apply, "The mapper returned a null ObservableSource");
                                    ObservableSource<? extends U> observableSource = apply;
                                    this.f38132g = true;
                                    observableSource.mo4970a(this.f38128c);
                                } catch (Throwable th) {
                                    Exceptions.m5628b(th);
                                    mo124a();
                                    this.f38130e.clear();
                                    this.f38126a.mo117a(th);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            Exceptions.m5628b(th2);
                            mo124a();
                            this.f38130e.clear();
                            this.f38126a.mo117a(th2);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.f38130e.clear();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f38134i) {
                this.f38134i = true;
                m5099b();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38133h;
        }

        /* renamed from: e */
        public void m5098e() {
            this.f38132g = false;
            m5099b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f38134i) {
                if (this.f38135j == 0) {
                    this.f38130e.offer(t);
                }
                m5099b();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f38134i) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f38134i = true;
            mo124a();
            this.f38126a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38133h = true;
            this.f38128c.m5097a();
            this.f38131f.mo124a();
            if (getAndIncrement() == 0) {
                this.f38130e.clear();
            }
        }
    }
}
