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

public final class ObservableFlatMap<T, U> extends AbstractObservableWithUpstream<T, U> {
    final int bufferSize;
    final boolean delayErrors;
    final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
    final int maxConcurrency;

    static final class InnerObserver<T, U> extends AtomicReference<Disposable> implements Observer<U> {
        private static final long serialVersionUID = -4606175640614850599L;
        volatile boolean done;
        int fusionMode;
        final long id;
        final MergeObserver<T, U> parent;
        volatile SimpleQueue<U> queue;

        InnerObserver(MergeObserver<T, U> mergeObserver, long j) {
            this.id = j;
            this.parent = mergeObserver;
        }

        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable) && (disposable instanceof QueueDisposable)) {
                QueueDisposable queueDisposable = (QueueDisposable) disposable;
                int requestFusion = queueDisposable.requestFusion(7);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = queueDisposable;
                    this.done = true;
                    this.parent.drain();
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = queueDisposable;
                }
            }
        }

        public void onNext(U u) {
            if (this.fusionMode == 0) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        public void onError(Throwable th) {
            if (this.parent.errors.addThrowable(th)) {
                th = this.parent;
                if (!th.delayErrors) {
                    th.disposeAll();
                }
                this.done = true;
                this.parent.drain();
                return;
            }
            RxJavaPlugins.onError(th);
        }

        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }
    }

    static final class MergeObserver<T, U> extends AtomicInteger implements Disposable, Observer<T> {
        static final InnerObserver<?, ?>[] CANCELLED = new InnerObserver[0];
        static final InnerObserver<?, ?>[] EMPTY = new InnerObserver[0];
        private static final long serialVersionUID = -2117620485640801370L;
        final int bufferSize;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Observer<? super U> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        long lastId;
        int lastIndex;
        final Function<? super T, ? extends ObservableSource<? extends U>> mapper;
        final int maxConcurrency;
        final AtomicReference<InnerObserver<?, ?>[]> observers;
        volatile SimplePlainQueue<U> queue;
        Queue<ObservableSource<? extends U>> sources;
        long uniqueId;
        Disposable upstream;
        int wip;

        MergeObserver(Observer<? super U> observer, Function<? super T, ? extends ObservableSource<? extends U>> function, boolean z, int i, int i2) {
            this.downstream = observer;
            this.mapper = function;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            if (i != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i);
            }
            this.observers = new AtomicReference(EMPTY);
        }

        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        public void onNext(T t) {
            if (!this.done) {
                try {
                    ObservableSource observableSource = (ObservableSource) ObjectHelper.requireNonNull(this.mapper.apply(t), "The mapper returned a null ObservableSource");
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        synchronized (this) {
                            if (this.wip == this.maxConcurrency) {
                                this.sources.offer(observableSource);
                                return;
                            }
                            this.wip++;
                        }
                    }
                    subscribeInner(observableSource);
                } catch (T t2) {
                    Exceptions.throwIfFatal(t2);
                    this.upstream.dispose();
                    onError(t2);
                }
            }
        }

        void subscribeInner(ObservableSource<? extends U> observableSource) {
            while (observableSource instanceof Callable) {
                if (tryEmitScalar((Callable) observableSource) != null && this.maxConcurrency != Integer.MAX_VALUE) {
                    ObservableSource<? extends U> observableSource2;
                    observableSource = null;
                    synchronized (this) {
                        observableSource2 = (ObservableSource) this.sources.poll();
                        if (observableSource2 == null) {
                            this.wip--;
                            observableSource = true;
                        }
                    }
                    if (observableSource != null) {
                        drain();
                        return;
                    }
                    observableSource = observableSource2;
                } else {
                    return;
                }
            }
            long j = this.uniqueId;
            this.uniqueId = 1 + j;
            Observer innerObserver = new InnerObserver(this, j);
            if (addInner(innerObserver)) {
                observableSource.subscribe(innerObserver);
            }
        }

        boolean addInner(InnerObserver<T, U> innerObserver) {
            InnerObserver[] innerObserverArr;
            Object obj;
            do {
                innerObserverArr = (InnerObserver[]) this.observers.get();
                if (innerObserverArr == CANCELLED) {
                    innerObserver.dispose();
                    return false;
                }
                int length = innerObserverArr.length;
                obj = new InnerObserver[(length + 1)];
                System.arraycopy(innerObserverArr, 0, obj, 0, length);
                obj[length] = innerObserver;
            } while (!this.observers.compareAndSet(innerObserverArr, obj));
            return true;
        }

        void removeInner(InnerObserver<T, U> innerObserver) {
            InnerObserver[] innerObserverArr;
            Object obj;
            do {
                innerObserverArr = (InnerObserver[]) this.observers.get();
                int length = innerObserverArr.length;
                if (length != 0) {
                    int i = -1;
                    for (int i2 = 0; i2 < length; i2++) {
                        if (innerObserverArr[i2] == innerObserver) {
                            i = i2;
                            break;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            obj = EMPTY;
                        } else {
                            Object obj2 = new InnerObserver[(length - 1)];
                            System.arraycopy(innerObserverArr, 0, obj2, 0, i);
                            System.arraycopy(innerObserverArr, i + 1, obj2, i, (length - i) - 1);
                            obj = obj2;
                        }
                    } else {
                        return;
                    }
                }
                return;
            } while (!this.observers.compareAndSet(innerObserverArr, obj));
        }

        boolean tryEmitScalar(Callable<? extends U> callable) {
            try {
                callable = callable.call();
                if (callable == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.downstream.onNext(callable);
                    if (decrementAndGet() == null) {
                        return true;
                    }
                }
                SimpleQueue simpleQueue = this.queue;
                if (simpleQueue == null) {
                    int i = this.maxConcurrency;
                    if (i == Integer.MAX_VALUE) {
                        simpleQueue = new SpscLinkedArrayQueue(this.bufferSize);
                    } else {
                        simpleQueue = new SpscArrayQueue(i);
                    }
                    this.queue = simpleQueue;
                }
                if (simpleQueue.offer(callable) == null) {
                    onError(new IllegalStateException("Scalar queue full?!"));
                    return true;
                } else if (getAndIncrement() != null) {
                    return false;
                }
                drainLoop();
                return true;
            } catch (Callable<? extends U> callable2) {
                Exceptions.throwIfFatal(callable2);
                this.errors.addThrowable(callable2);
                drain();
                return true;
            }
        }

        void tryEmit(U u, InnerObserver<T, U> innerObserver) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.downstream.onNext(u);
                if (decrementAndGet() == null) {
                    return;
                }
            }
            SimpleQueue simpleQueue = innerObserver.queue;
            if (simpleQueue == null) {
                simpleQueue = new SpscLinkedArrayQueue(this.bufferSize);
                innerObserver.queue = simpleQueue;
            }
            simpleQueue.offer(u);
            if (getAndIncrement() != null) {
                return;
            }
            drainLoop();
        }

        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.onError(th);
                return;
            }
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
            } else {
                RxJavaPlugins.onError(th);
            }
        }

        public void onComplete() {
            if (!this.done) {
                this.done = true;
                drain();
            }
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (disposeAll()) {
                    Throwable terminate = this.errors.terminate();
                    if (terminate != null && terminate != ExceptionHelper.TERMINATED) {
                        RxJavaPlugins.onError(terminate);
                    }
                }
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        void drainLoop() {
            Observer observer = this.downstream;
            int i = 1;
            while (!checkTerminate()) {
                Object poll;
                int size;
                SimplePlainQueue simplePlainQueue = this.queue;
                if (simplePlainQueue != null) {
                    while (!checkTerminate()) {
                        poll = simplePlainQueue.poll();
                        if (poll != null) {
                            observer.onNext(poll);
                        }
                    }
                    return;
                }
                boolean z = this.done;
                SimpleQueue simpleQueue = this.queue;
                InnerObserver[] innerObserverArr = (InnerObserver[]) this.observers.get();
                int length = innerObserverArr.length;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        size = this.sources.size();
                    }
                } else {
                    size = 0;
                }
                if (z && ((simpleQueue == null || simpleQueue.isEmpty()) && length == 0 && r7 == 0)) {
                    Throwable terminate = this.errors.terminate();
                    if (terminate != ExceptionHelper.TERMINATED) {
                        if (terminate == null) {
                            observer.onComplete();
                        } else {
                            observer.onError(terminate);
                        }
                    }
                    return;
                }
                if (length != 0) {
                    long j = this.lastId;
                    size = this.lastIndex;
                    if (length <= size || innerObserverArr[size].id != j) {
                        if (length <= size) {
                            size = 0;
                        }
                        int i2 = size;
                        for (size = 0; size < length; size++) {
                            if (innerObserverArr[i2].id == j) {
                                break;
                            }
                            i2++;
                            if (i2 == length) {
                                i2 = 0;
                            }
                        }
                        this.lastIndex = i2;
                        this.lastId = innerObserverArr[i2].id;
                        size = i2;
                    }
                    int i3 = 0;
                    poll = null;
                    while (i3 < length) {
                        if (!checkTerminate()) {
                            InnerObserver innerObserver = innerObserverArr[size];
                            SimpleQueue simpleQueue2 = innerObserver.queue;
                            if (simpleQueue2 != null) {
                                while (true) {
                                    try {
                                        Object poll2 = simpleQueue2.poll();
                                        if (poll2 == null) {
                                            break;
                                        }
                                        observer.onNext(poll2);
                                        if (checkTerminate()) {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.throwIfFatal(th);
                                        innerObserver.dispose();
                                        this.errors.addThrowable(th);
                                        if (!checkTerminate()) {
                                            removeInner(innerObserver);
                                            size++;
                                            if (size == length) {
                                                size = 0;
                                            }
                                            poll = 1;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                            }
                            boolean z2 = innerObserver.done;
                            SimpleQueue simpleQueue3 = innerObserver.queue;
                            if (z2 && (simpleQueue3 == null || simpleQueue3.isEmpty())) {
                                removeInner(innerObserver);
                                if (!checkTerminate()) {
                                    poll = 1;
                                } else {
                                    return;
                                }
                            }
                            size++;
                            if (size == length) {
                                size = 0;
                            }
                            i3++;
                        } else {
                            return;
                        }
                    }
                    this.lastIndex = size;
                    this.lastId = innerObserverArr[size].id;
                } else {
                    poll = null;
                }
                if (poll == null) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        ObservableSource observableSource = (ObservableSource) this.sources.poll();
                        if (observableSource == null) {
                            this.wip--;
                        } else {
                            subscribeInner(observableSource);
                        }
                    }
                } else {
                    continue;
                }
            }
        }

        boolean checkTerminate() {
            if (this.cancelled) {
                return true;
            }
            Throwable th = (Throwable) this.errors.get();
            if (this.delayErrors || th == null) {
                return false;
            }
            disposeAll();
            th = this.errors.terminate();
            if (th != ExceptionHelper.TERMINATED) {
                this.downstream.onError(th);
            }
            return true;
        }

        boolean disposeAll() {
            this.upstream.dispose();
            Object obj = (InnerObserver[]) this.observers.get();
            Object obj2 = CANCELLED;
            int i = 0;
            if (obj != obj2) {
                InnerObserver[] innerObserverArr = (InnerObserver[]) this.observers.getAndSet(obj2);
                if (innerObserverArr != CANCELLED) {
                    int length = innerObserverArr.length;
                    while (i < length) {
                        innerObserverArr[i].dispose();
                        i++;
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public ObservableFlatMap(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends U>> function, boolean z, int i, int i2) {
        super(observableSource);
        this.mapper = function;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
    }

    public void subscribeActual(Observer<? super U> observer) {
        if (!ObservableScalarXMap.tryScalarXMapSubscribe(this.source, observer, this.mapper)) {
            this.source.subscribe(new MergeObserver(observer, this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
        }
    }
}
