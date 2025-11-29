package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p487c.QueueDisposable;
import io1.reactivex.p484b0.p487c.SimpleQueue;
import io1.reactivex.p484b0.p489e.p493d.AbstractObservableWithUpstream;
import io1.reactivex.p484b0.p494f.SpscLinkedArrayQueue;
import io1.reactivex.p499d0.SerializedObserver;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class ObservableConcatMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: c */
    public final Function<? super T, ? extends ObservableSource<? extends U>> f21169c;

    /* renamed from: d */
    public final int f21170d;

    /* renamed from: e */
    public final ErrorMode f21171e;

    /* loaded from: classes2.dex */
    public static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        public static final long serialVersionUID = -6951100001833242599L;
        public volatile boolean active;
        public final int bufferSize;
        public volatile boolean cancelled;
        public volatile boolean done;
        public final Observer<? super R> downstream;
        public final AtomicThrowable error = new AtomicThrowable();
        public final Function<? super T, ? extends ObservableSource<? extends R>> mapper;
        public final DelayErrorInnerObserver<R> observer;
        public SimpleQueue<T> queue;
        public int sourceMode;
        public final boolean tillTheEnd;
        public Disposable upstream;

        /* loaded from: classes2.dex */
        public static final class DelayErrorInnerObserver<R> extends AtomicReference<Disposable> implements Observer<R> {
            public static final long serialVersionUID = 2620149119579502636L;
            public final Observer<? super R> downstream;
            public final ConcatMapDelayErrorObserver<?, R> parent;

            public DelayErrorInnerObserver(Observer<? super R> rVar, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.downstream = rVar;
                this.parent = concatMapDelayErrorObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // p481f.p482a.Observer
            public void onComplete() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                if (concatMapDelayErrorObserver.error.addThrowable(th)) {
                    if (!concatMapDelayErrorObserver.tillTheEnd) {
                        concatMapDelayErrorObserver.upstream.dispose();
                    }
                    concatMapDelayErrorObserver.active = false;
                    concatMapDelayErrorObserver.drain();
                    return;
                }
                RxJavaPlugins.m586b(th);
            }

            @Override // p481f.p482a.Observer
            public void onNext(R r) {
                this.downstream.onNext(r);
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        public ConcatMapDelayErrorObserver(Observer<? super R> rVar, Function<? super T, ? extends ObservableSource<? extends R>> hVar, int i, boolean z) {
            this.downstream = rVar;
            this.mapper = hVar;
            this.bufferSize = i;
            this.tillTheEnd = z;
            this.observer = new DelayErrorInnerObserver<>(rVar, this);
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.observer.dispose();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                Observer<? super R> rVar = this.downstream;
                SimpleQueue<T> kVar = this.queue;
                AtomicThrowable atomicThrowable = this.error;
                while (true) {
                    if (!this.active) {
                        if (this.cancelled) {
                            kVar.clear();
                            return;
                        } else if (this.tillTheEnd || atomicThrowable.get() == null) {
                            boolean z = this.done;
                            try {
                                T poll = kVar.poll();
                                boolean z2 = poll == null;
                                if (z && z2) {
                                    this.cancelled = true;
                                    Throwable terminate = atomicThrowable.terminate();
                                    if (terminate != null) {
                                        rVar.onError(terminate);
                                        return;
                                    } else {
                                        rVar.onComplete();
                                        return;
                                    }
                                } else if (!z2) {
                                    try {
                                        Object apply = this.mapper.apply(poll);
                                        ObjectHelper.m694a(apply, "The mapper returned a null ObservableSource");
                                        ObservableSource pVar = (ObservableSource) apply;
                                        if (pVar instanceof Callable) {
                                            try {
                                                Object obj = (Object) ((Callable) pVar).call();
                                                if (obj != 0 && !this.cancelled) {
                                                    rVar.onNext(obj);
                                                }
                                            } catch (Throwable th) {
                                                Exceptions.m440b(th);
                                                atomicThrowable.addThrowable(th);
                                            }
                                        } else {
                                            this.active = true;
                                            pVar.mo118a(this.observer);
                                        }
                                    } catch (Throwable th2) {
                                        Exceptions.m440b(th2);
                                        this.cancelled = true;
                                        this.upstream.dispose();
                                        kVar.clear();
                                        atomicThrowable.addThrowable(th2);
                                        rVar.onError(atomicThrowable.terminate());
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                Exceptions.m440b(th3);
                                this.cancelled = true;
                                this.upstream.dispose();
                                atomicThrowable.addThrowable(th3);
                                rVar.onError(atomicThrowable.terminate());
                                return;
                            }
                        } else {
                            kVar.clear();
                            this.cancelled = true;
                            rVar.onError(atomicThrowable.terminate());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (this.error.addThrowable(th)) {
                this.done = true;
                drain();
                return;
            }
            RxJavaPlugins.m586b(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (this.sourceMode == 0) {
                this.queue.offer(t);
            }
            drain();
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof QueueDisposable) {
                    QueueDisposable fVar = (QueueDisposable) bVar;
                    int requestFusion = fVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = fVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = fVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class SourceObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable {
        public static final long serialVersionUID = 8828587559905699186L;
        public volatile boolean active;
        public final int bufferSize;
        public volatile boolean disposed;
        public volatile boolean done;
        public final Observer<? super U> downstream;
        public int fusionMode;
        public final InnerObserver<U> inner;
        public final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
        public SimpleQueue<T> queue;
        public Disposable upstream;

        /* loaded from: classes2.dex */
        public static final class InnerObserver<U> extends AtomicReference<Disposable> implements Observer<U> {
            public static final long serialVersionUID = -7449079488798789337L;
            public final Observer<? super U> downstream;
            public final SourceObserver<?, ?> parent;

            public InnerObserver(Observer<? super U> rVar, SourceObserver<?, ?> sourceObserver) {
                this.downstream = rVar;
                this.parent = sourceObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // p481f.p482a.Observer
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
                this.parent.dispose();
                this.downstream.onError(th);
            }

            @Override // p481f.p482a.Observer
            public void onNext(U u) {
                this.downstream.onNext(u);
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        public SourceObserver(Observer<? super U> rVar, Function<? super T, ? extends ObservableSource<? extends U>> hVar, int i) {
            this.downstream = rVar;
            this.mapper = hVar;
            this.bufferSize = i;
            this.inner = new InnerObserver<>(rVar, this);
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.disposed = true;
            this.inner.dispose();
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                while (!this.disposed) {
                    if (!this.active) {
                        boolean z = this.done;
                        try {
                            T poll = this.queue.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                this.disposed = true;
                                this.downstream.onComplete();
                                return;
                            } else if (!z2) {
                                try {
                                    Object apply = this.mapper.apply(poll);
                                    ObjectHelper.m694a(apply, "The mapper returned a null ObservableSource");
                                    ObservableSource pVar = (ObservableSource) apply;
                                    this.active = true;
                                    pVar.mo118a(this.inner);
                                } catch (Throwable th) {
                                    Exceptions.m440b(th);
                                    dispose();
                                    this.queue.clear();
                                    this.downstream.onError(th);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            Exceptions.m440b(th2);
                            dispose();
                            this.queue.clear();
                            this.downstream.onError(th2);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.queue.clear();
            }
        }

        public void innerComplete() {
            this.active = false;
            drain();
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                drain();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.m586b(th);
                return;
            }
            this.done = true;
            dispose();
            this.downstream.onError(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            if (!this.done) {
                if (this.fusionMode == 0) {
                    this.queue.offer(t);
                }
                drain();
            }
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof QueueDisposable) {
                    QueueDisposable fVar = (QueueDisposable) bVar;
                    int requestFusion = fVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.fusionMode = requestFusion;
                        this.queue = fVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.fusionMode = requestFusion;
                        this.queue = fVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new SpscLinkedArrayQueue(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableConcatMap(ObservableSource<T> pVar, Function<? super T, ? extends ObservableSource<? extends U>> hVar, int i, ErrorMode errorMode) {
        super(pVar);
        this.f21169c = hVar;
        this.f21171e = errorMode;
        this.f21170d = Math.max(8, i);
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super U> rVar) {
        if (!ObservableScalarXMap.m110a(this.f20595b, rVar, this.f21169c)) {
            ErrorMode errorMode = this.f21171e;
            if (errorMode == ErrorMode.IMMEDIATE) {
                this.f20595b.mo118a(new SourceObserver(new SerializedObserver(rVar), this.f21169c, this.f21170d));
            } else {
                this.f20595b.mo118a(new ConcatMapDelayErrorObserver(rVar, this.f21169c, this.f21170d, errorMode == ErrorMode.END));
            }
        }
    }
}
