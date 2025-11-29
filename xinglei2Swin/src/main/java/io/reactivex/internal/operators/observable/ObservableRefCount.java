package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableRefCount<T> extends Observable<T> {
    RefConnection connection;
    final int n;
    final Scheduler scheduler;
    final ConnectableObservable<T> source;
    final long timeout;
    final TimeUnit unit;

    static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        final ObservableRefCount<?> parent;
        long subscriberCount;
        Disposable timer;

        RefConnection(ObservableRefCount<?> observableRefCount) {
            this.parent = observableRefCount;
        }

        public void run() {
            this.parent.timeout(this);
        }

        public void accept(Disposable disposable) throws Exception {
            DisposableHelper.replace(this, disposable);
        }
    }

    static final class RefCountObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final Observer<? super T> downstream;
        final ObservableRefCount<T> parent;
        Disposable upstream;

        RefCountObserver(Observer<? super T> observer, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.downstream = observer;
            this.parent = observableRefCount;
            this.connection = refConnection;
        }

        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.parent.terminated(this.connection);
                this.downstream.onError(th);
                return;
            }
            RxJavaPlugins.onError(th);
        }

        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.terminated(this.connection);
                this.downstream.onComplete();
            }
        }

        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.parent.cancel(this.connection);
            }
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableRefCount(ConnectableObservable<T> connectableObservable) {
        this(connectableObservable, 1, 0, TimeUnit.NANOSECONDS, Schedulers.trampoline());
    }

    public ObservableRefCount(ConnectableObservable<T> connectableObservable, int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.source = connectableObservable;
        this.n = i;
        this.timeout = j;
        this.unit = timeUnit;
        this.scheduler = scheduler;
    }

    protected void subscribeActual(Observer<? super T> observer) {
        Consumer consumer;
        synchronized (this) {
            consumer = this.connection;
            if (consumer == null) {
                consumer = new RefConnection(this);
                this.connection = consumer;
            }
            long j = consumer.subscriberCount;
            if (j == 0 && consumer.timer != null) {
                consumer.timer.dispose();
            }
            j++;
            consumer.subscriberCount = j;
            boolean z = true;
            if (consumer.connected || j != ((long) this.n)) {
                z = false;
            } else {
                consumer.connected = true;
            }
        }
        this.source.subscribe(new RefCountObserver(observer, this, consumer));
        if (z) {
            this.source.connect(consumer);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void cancel(io.reactivex.internal.operators.observable.ObservableRefCount.RefConnection r6) {
        /*
        r5 = this;
        monitor-enter(r5);
        r0 = r5.connection;	 Catch:{ all -> 0x0041 }
        if (r0 == 0) goto L_0x003f;
    L_0x0005:
        r0 = r5.connection;	 Catch:{ all -> 0x0041 }
        if (r0 == r6) goto L_0x000a;
    L_0x0009:
        goto L_0x003f;
    L_0x000a:
        r0 = r6.subscriberCount;	 Catch:{ all -> 0x0041 }
        r2 = 1;
        r0 = r0 - r2;
        r6.subscriberCount = r0;	 Catch:{ all -> 0x0041 }
        r2 = 0;
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 != 0) goto L_0x003d;
    L_0x0017:
        r0 = r6.connected;	 Catch:{ all -> 0x0041 }
        if (r0 != 0) goto L_0x001c;
    L_0x001b:
        goto L_0x003d;
    L_0x001c:
        r0 = r5.timeout;	 Catch:{ all -> 0x0041 }
        r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1));
        if (r4 != 0) goto L_0x0027;
    L_0x0022:
        r5.timeout(r6);	 Catch:{ all -> 0x0041 }
        monitor-exit(r5);	 Catch:{ all -> 0x0041 }
        return;
    L_0x0027:
        r0 = new io.reactivex.internal.disposables.SequentialDisposable;	 Catch:{ all -> 0x0041 }
        r0.<init>();	 Catch:{ all -> 0x0041 }
        r6.timer = r0;	 Catch:{ all -> 0x0041 }
        monitor-exit(r5);	 Catch:{ all -> 0x0041 }
        r1 = r5.scheduler;
        r2 = r5.timeout;
        r4 = r5.unit;
        r6 = r1.scheduleDirect(r6, r2, r4);
        r0.replace(r6);
        return;
    L_0x003d:
        monitor-exit(r5);	 Catch:{ all -> 0x0041 }
        return;
    L_0x003f:
        monitor-exit(r5);	 Catch:{ all -> 0x0041 }
        return;
    L_0x0041:
        r6 = move-exception;
        monitor-exit(r5);	 Catch:{ all -> 0x0041 }
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableRefCount.cancel(io.reactivex.internal.operators.observable.ObservableRefCount$RefConnection):void");
    }

    void terminated(RefConnection refConnection) {
        synchronized (this) {
            if (this.connection != null && this.connection == refConnection) {
                this.connection = null;
                if (refConnection.timer != null) {
                    refConnection.timer.dispose();
                }
            }
            long j = refConnection.subscriberCount - 1;
            refConnection.subscriberCount = j;
            if (j == 0) {
                if (this.source instanceof Disposable) {
                    ((Disposable) this.source).dispose();
                } else if (this.source instanceof ResettableConnectable) {
                    ((ResettableConnectable) this.source).resetIf((Disposable) refConnection.get());
                }
            }
        }
    }

    void timeout(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.subscriberCount == 0 && refConnection == this.connection) {
                this.connection = null;
                Disposable disposable = (Disposable) refConnection.get();
                DisposableHelper.dispose(refConnection);
                if ((this.source instanceof Disposable) != null) {
                    ((Disposable) this.source).dispose();
                } else if ((this.source instanceof ResettableConnectable) != null) {
                    ((ResettableConnectable) this.source).resetIf(disposable);
                }
            }
        }
    }
}
