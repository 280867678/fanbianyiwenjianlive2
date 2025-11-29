package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {
    final Callable<? extends ObservableSource<B>> boundarySupplier;
    final Callable<U> bufferSupplier;

    static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {
        boolean once;
        final BufferBoundarySupplierObserver<T, U, B> parent;

        BufferBoundaryObserver(BufferBoundarySupplierObserver<T, U, B> bufferBoundarySupplierObserver) {
            this.parent = bufferBoundarySupplierObserver;
        }

        public void onNext(B b) {
            if (this.once == null) {
                this.once = true;
                dispose();
                this.parent.next();
            }
        }

        public void onError(Throwable th) {
            if (this.once) {
                RxJavaPlugins.onError(th);
                return;
            }
            this.once = true;
            this.parent.onError(th);
        }

        public void onComplete() {
            if (!this.once) {
                this.once = true;
                this.parent.next();
            }
        }
    }

    static final class BufferBoundarySupplierObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {
        final Callable<? extends ObservableSource<B>> boundarySupplier;
        U buffer;
        final Callable<U> bufferSupplier;
        final AtomicReference<Disposable> other = new AtomicReference();
        Disposable upstream;

        BufferBoundarySupplierObserver(Observer<? super U> observer, Callable<U> callable, Callable<? extends ObservableSource<B>> callable2) {
            super(observer, new MpscLinkedQueue());
            this.bufferSupplier = callable;
            this.boundarySupplier = callable2;
        }

        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                Observer observer = this.downstream;
                try {
                    this.buffer = (Collection) ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null");
                    try {
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.requireNonNull(this.boundarySupplier.call(), "The boundary ObservableSource supplied is null");
                        disposable = new BufferBoundaryObserver(this);
                        this.other.set(disposable);
                        observer.onSubscribe(this);
                        if (!this.cancelled) {
                            observableSource.subscribe(disposable);
                        }
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        this.cancelled = true;
                        disposable.dispose();
                        EmptyDisposable.error(th, observer);
                    }
                } catch (Throwable th2) {
                    Exceptions.throwIfFatal(th2);
                    this.cancelled = true;
                    disposable.dispose();
                    EmptyDisposable.error(th2, observer);
                }
            }
        }

        public void onNext(T t) {
            synchronized (this) {
                Collection collection = this.buffer;
                if (collection == null) {
                    return;
                }
                collection.add(t);
            }
        }

        public void onError(Throwable th) {
            dispose();
            this.downstream.onError(th);
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onComplete() {
            /*
            r3 = this;
            monitor-enter(r3);
            r0 = r3.buffer;	 Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x0007;
        L_0x0005:
            monitor-exit(r3);	 Catch:{ all -> 0x0022 }
            return;
        L_0x0007:
            r1 = 0;
            r3.buffer = r1;	 Catch:{ all -> 0x0022 }
            monitor-exit(r3);	 Catch:{ all -> 0x0022 }
            r1 = r3.queue;
            r1.offer(r0);
            r0 = 1;
            r3.done = r0;
            r0 = r3.enter();
            if (r0 == 0) goto L_0x0021;
        L_0x0019:
            r0 = r3.queue;
            r1 = r3.downstream;
            r2 = 0;
            io.reactivex.internal.util.QueueDrainHelper.drainLoop(r0, r1, r2, r3, r3);
        L_0x0021:
            return;
        L_0x0022:
            r0 = move-exception;
            monitor-exit(r3);	 Catch:{ all -> 0x0022 }
            throw r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableBufferBoundarySupplier.BufferBoundarySupplierObserver.onComplete():void");
        }

        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                disposeOther();
                if (enter()) {
                    this.queue.clear();
                }
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        void disposeOther() {
            DisposableHelper.dispose(this.other);
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        void next() {
            /*
            r4 = this;
            r0 = r4.bufferSupplier;	 Catch:{ all -> 0x0051 }
            r0 = r0.call();	 Catch:{ all -> 0x0051 }
            r1 = "The buffer supplied is null";
            r0 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r0, r1);	 Catch:{ all -> 0x0051 }
            r0 = (java.util.Collection) r0;	 Catch:{ all -> 0x0051 }
            r1 = r4.boundarySupplier;	 Catch:{ all -> 0x003f }
            r1 = r1.call();	 Catch:{ all -> 0x003f }
            r2 = "The boundary ObservableSource supplied is null";
            r1 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r1, r2);	 Catch:{ all -> 0x003f }
            r1 = (io.reactivex.ObservableSource) r1;	 Catch:{ all -> 0x003f }
            r2 = new io.reactivex.internal.operators.observable.ObservableBufferBoundarySupplier$BufferBoundaryObserver;
            r2.<init>(r4);
            r3 = r4.other;
            r3 = io.reactivex.internal.disposables.DisposableHelper.replace(r3, r2);
            if (r3 == 0) goto L_0x003e;
        L_0x0029:
            monitor-enter(r4);
            r3 = r4.buffer;	 Catch:{ all -> 0x003b }
            if (r3 != 0) goto L_0x0030;
        L_0x002e:
            monitor-exit(r4);	 Catch:{ all -> 0x003b }
            return;
        L_0x0030:
            r4.buffer = r0;	 Catch:{ all -> 0x003b }
            monitor-exit(r4);	 Catch:{ all -> 0x003b }
            r1.subscribe(r2);
            r0 = 0;
            r4.fastPathEmit(r3, r0, r4);
            goto L_0x003e;
        L_0x003b:
            r0 = move-exception;
            monitor-exit(r4);	 Catch:{ all -> 0x003b }
            throw r0;
        L_0x003e:
            return;
        L_0x003f:
            r0 = move-exception;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0);
            r1 = 1;
            r4.cancelled = r1;
            r1 = r4.upstream;
            r1.dispose();
            r1 = r4.downstream;
            r1.onError(r0);
            return;
        L_0x0051:
            r0 = move-exception;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r0);
            r4.dispose();
            r1 = r4.downstream;
            r1.onError(r0);
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableBufferBoundarySupplier.BufferBoundarySupplierObserver.next():void");
        }

        public void accept(Observer<? super U> observer, U u) {
            this.downstream.onNext(u);
        }
    }

    public ObservableBufferBoundarySupplier(ObservableSource<T> observableSource, Callable<? extends ObservableSource<B>> callable, Callable<U> callable2) {
        super(observableSource);
        this.boundarySupplier = callable;
        this.bufferSupplier = callable2;
    }

    protected void subscribeActual(Observer<? super U> observer) {
        this.source.subscribe(new BufferBoundarySupplierObserver(new SerializedObserver(observer), this.bufferSupplier, this.boundarySupplier));
    }
}
