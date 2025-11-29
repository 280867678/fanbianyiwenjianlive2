package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableConcatMapSingle<T, R> extends Observable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends SingleSource<? extends R>> mapper;
    final int prefetch;
    final Observable<T> source;

    static final class ConcatMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        static final int STATE_ACTIVE = 1;
        static final int STATE_INACTIVE = 0;
        static final int STATE_RESULT_VALUE = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        volatile boolean cancelled;
        volatile boolean done;
        final Observer<? super R> downstream;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapSingleObserver<R> inner = new ConcatMapSingleObserver(this);
        R item;
        final Function<? super T, ? extends SingleSource<? extends R>> mapper;
        final SimplePlainQueue<T> queue;
        volatile int state;
        Disposable upstream;

        static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapSingleMainObserver<?, R> parent;

            ConcatMapSingleObserver(ConcatMapSingleMainObserver<?, R> concatMapSingleMainObserver) {
                this.parent = concatMapSingleMainObserver;
            }

            public void onSubscribe(Disposable disposable) {
                DisposableHelper.replace(this, disposable);
            }

            public void onSuccess(R r) {
                this.parent.innerSuccess(r);
            }

            public void onError(Throwable th) {
                this.parent.innerError(th);
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }

        ConcatMapSingleMainObserver(Observer<? super R> observer, Function<? super T, ? extends SingleSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.downstream = observer;
            this.mapper = function;
            this.errorMode = errorMode;
            this.queue = new SpscLinkedArrayQueue(i);
        }

        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        public void onNext(T t) {
            this.queue.offer(t);
            drain();
        }

        public void onError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.inner.dispose();
                }
                this.done = true;
                drain();
                return;
            }
            RxJavaPlugins.onError(th);
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        void innerSuccess(R r) {
            this.item = r;
            this.state = 2;
            drain();
        }

        void innerError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.dispose();
                }
                this.state = null;
                drain();
                return;
            }
            RxJavaPlugins.onError(th);
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        void drain() {
            /*
            r10 = this;
            r0 = r10.getAndIncrement();
            if (r0 == 0) goto L_0x0007;
        L_0x0006:
            return;
        L_0x0007:
            r0 = r10.downstream;
            r1 = r10.errorMode;
            r2 = r10.queue;
            r3 = r10.errors;
            r4 = 1;
            r5 = 1;
        L_0x0011:
            r6 = r10.cancelled;
            r7 = 0;
            if (r6 == 0) goto L_0x001d;
        L_0x0016:
            r2.clear();
            r10.item = r7;
            goto L_0x0098;
        L_0x001d:
            r6 = r10.state;
            r8 = r3.get();
            if (r8 == 0) goto L_0x003c;
        L_0x0025:
            r8 = io.reactivex.internal.util.ErrorMode.IMMEDIATE;
            if (r1 == r8) goto L_0x002f;
        L_0x0029:
            r8 = io.reactivex.internal.util.ErrorMode.BOUNDARY;
            if (r1 != r8) goto L_0x003c;
        L_0x002d:
            if (r6 != 0) goto L_0x003c;
        L_0x002f:
            r2.clear();
            r10.item = r7;
            r1 = r3.terminate();
            r0.onError(r1);
            return;
        L_0x003c:
            r8 = 0;
            if (r6 != 0) goto L_0x008a;
        L_0x003f:
            r6 = r10.done;
            r7 = r2.poll();
            if (r7 != 0) goto L_0x0048;
        L_0x0047:
            r8 = 1;
        L_0x0048:
            if (r6 == 0) goto L_0x005a;
        L_0x004a:
            if (r8 == 0) goto L_0x005a;
        L_0x004c:
            r1 = r3.terminate();
            if (r1 != 0) goto L_0x0056;
        L_0x0052:
            r0.onComplete();
            goto L_0x0059;
        L_0x0056:
            r0.onError(r1);
        L_0x0059:
            return;
        L_0x005a:
            if (r8 == 0) goto L_0x005d;
        L_0x005c:
            goto L_0x0098;
        L_0x005d:
            r6 = r10.mapper;	 Catch:{ all -> 0x0073 }
            r6 = r6.apply(r7);	 Catch:{ all -> 0x0073 }
            r7 = "The mapper returned a null SingleSource";
            r6 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r6, r7);	 Catch:{ all -> 0x0073 }
            r6 = (io.reactivex.SingleSource) r6;	 Catch:{ all -> 0x0073 }
            r10.state = r4;
            r7 = r10.inner;
            r6.subscribe(r7);
            goto L_0x0098;
        L_0x0073:
            r1 = move-exception;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r1);
            r4 = r10.upstream;
            r4.dispose();
            r2.clear();
            r3.addThrowable(r1);
            r1 = r3.terminate();
            r0.onError(r1);
            return;
        L_0x008a:
            r9 = 2;
            if (r6 != r9) goto L_0x0098;
        L_0x008d:
            r6 = r10.item;
            r10.item = r7;
            r0.onNext(r6);
            r10.state = r8;
            goto L_0x0011;
        L_0x0098:
            r5 = -r5;
            r5 = r10.addAndGet(r5);
            if (r5 != 0) goto L_0x0011;
        L_0x009f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.ObservableConcatMapSingle.ConcatMapSingleMainObserver.drain():void");
        }
    }

    public ObservableConcatMapSingle(Observable<T> observable, Function<? super T, ? extends SingleSource<? extends R>> function, ErrorMode errorMode, int i) {
        this.source = observable;
        this.mapper = function;
        this.errorMode = errorMode;
        this.prefetch = i;
    }

    protected void subscribeActual(Observer<? super R> observer) {
        if (!ScalarXMapZHelper.tryAsSingle(this.source, this.mapper, observer)) {
            this.source.subscribe(new ConcatMapSingleMainObserver(observer, this.mapper, this.prefetch, this.errorMode));
        }
    }
}
