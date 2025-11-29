package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatMapMaybe<T, R> extends Flowable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final int prefetch;
    final Flowable<T> source;

    static final class ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        static final int STATE_ACTIVE = 1;
        static final int STATE_INACTIVE = 0;
        static final int STATE_RESULT_VALUE = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        final Subscriber<? super R> downstream;
        long emitted;
        final ErrorMode errorMode;
        final AtomicThrowable errors = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver(this);
        R item;
        final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        final int prefetch;
        final SimplePlainQueue<T> queue;
        final AtomicLong requested = new AtomicLong();
        volatile int state;
        Subscription upstream;

        static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeSubscriber<?, R> parent;

            ConcatMapMaybeObserver(ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber) {
                this.parent = concatMapMaybeSubscriber;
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

            public void onComplete() {
                this.parent.innerComplete();
            }

            void dispose() {
                DisposableHelper.dispose(this);
            }
        }

        ConcatMapMaybeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends MaybeSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.downstream = subscriber;
            this.mapper = function;
            this.prefetch = i;
            this.errorMode = errorMode;
            this.queue = new SpscArrayQueue(i);
        }

        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request((long) this.prefetch);
            }
        }

        public void onNext(T t) {
            if (this.queue.offer(t) == null) {
                this.upstream.cancel();
                onError(new MissingBackpressureException("queue full?!"));
                return;
            }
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

        public void request(long j) {
            BackpressureHelper.add(this.requested, j);
            drain();
        }

        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        void innerSuccess(R r) {
            this.item = r;
            this.state = 2;
            drain();
        }

        void innerComplete() {
            this.state = 0;
            drain();
        }

        void innerError(Throwable th) {
            if (this.errors.addThrowable(th)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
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
            r15 = this;
            r0 = r15.getAndIncrement();
            if (r0 == 0) goto L_0x0007;
        L_0x0006:
            return;
        L_0x0007:
            r0 = r15.downstream;
            r1 = r15.errorMode;
            r2 = r15.queue;
            r3 = r15.errors;
            r4 = r15.requested;
            r5 = r15.prefetch;
            r6 = r5 >> 1;
            r5 = r5 - r6;
            r6 = 1;
            r7 = 1;
        L_0x0018:
            r8 = r15.cancelled;
            r9 = 0;
            if (r8 == 0) goto L_0x0024;
        L_0x001d:
            r2.clear();
            r15.item = r9;
            goto L_0x00c0;
        L_0x0024:
            r8 = r15.state;
            r10 = r3.get();
            if (r10 == 0) goto L_0x0043;
        L_0x002c:
            r10 = io.reactivex.internal.util.ErrorMode.IMMEDIATE;
            if (r1 == r10) goto L_0x0036;
        L_0x0030:
            r10 = io.reactivex.internal.util.ErrorMode.BOUNDARY;
            if (r1 != r10) goto L_0x0043;
        L_0x0034:
            if (r8 != 0) goto L_0x0043;
        L_0x0036:
            r2.clear();
            r15.item = r9;
            r1 = r3.terminate();
            r0.onError(r1);
            return;
        L_0x0043:
            r10 = 0;
            if (r8 != 0) goto L_0x00a3;
        L_0x0046:
            r8 = r15.done;
            r9 = r2.poll();
            if (r9 != 0) goto L_0x0050;
        L_0x004e:
            r11 = 1;
            goto L_0x0051;
        L_0x0050:
            r11 = 0;
        L_0x0051:
            if (r8 == 0) goto L_0x0063;
        L_0x0053:
            if (r11 == 0) goto L_0x0063;
        L_0x0055:
            r1 = r3.terminate();
            if (r1 != 0) goto L_0x005f;
        L_0x005b:
            r0.onComplete();
            goto L_0x0062;
        L_0x005f:
            r0.onError(r1);
        L_0x0062:
            return;
        L_0x0063:
            if (r11 == 0) goto L_0x0066;
        L_0x0065:
            goto L_0x00c0;
        L_0x0066:
            r8 = r15.consumed;
            r8 = r8 + r6;
            if (r8 != r5) goto L_0x0074;
        L_0x006b:
            r15.consumed = r10;
            r8 = r15.upstream;
            r10 = (long) r5;
            r8.request(r10);
            goto L_0x0076;
        L_0x0074:
            r15.consumed = r8;
        L_0x0076:
            r8 = r15.mapper;	 Catch:{ all -> 0x008c }
            r8 = r8.apply(r9);	 Catch:{ all -> 0x008c }
            r9 = "The mapper returned a null MaybeSource";
            r8 = io.reactivex.internal.functions.ObjectHelper.requireNonNull(r8, r9);	 Catch:{ all -> 0x008c }
            r8 = (io.reactivex.MaybeSource) r8;	 Catch:{ all -> 0x008c }
            r15.state = r6;
            r9 = r15.inner;
            r8.subscribe(r9);
            goto L_0x00c0;
        L_0x008c:
            r1 = move-exception;
            io.reactivex.exceptions.Exceptions.throwIfFatal(r1);
            r4 = r15.upstream;
            r4.cancel();
            r2.clear();
            r3.addThrowable(r1);
            r1 = r3.terminate();
            r0.onError(r1);
            return;
        L_0x00a3:
            r11 = 2;
            if (r8 != r11) goto L_0x00c0;
        L_0x00a6:
            r11 = r15.emitted;
            r13 = r4.get();
            r8 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1));
            if (r8 == 0) goto L_0x00c0;
        L_0x00b0:
            r8 = r15.item;
            r15.item = r9;
            r0.onNext(r8);
            r8 = 1;
            r11 = r11 + r8;
            r15.emitted = r11;
            r15.state = r10;
            goto L_0x0018;
        L_0x00c0:
            r7 = -r7;
            r7 = r15.addAndGet(r7);
            if (r7 != 0) goto L_0x0018;
        L_0x00c7:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.FlowableConcatMapMaybe.ConcatMapMaybeSubscriber.drain():void");
        }
    }

    public FlowableConcatMapMaybe(Flowable<T> flowable, Function<? super T, ? extends MaybeSource<? extends R>> function, ErrorMode errorMode, int i) {
        this.source = flowable;
        this.mapper = function;
        this.errorMode = errorMode;
        this.prefetch = i;
    }

    protected void subscribeActual(Subscriber<? super R> subscriber) {
        this.source.subscribe(new ConcatMapMaybeSubscriber(subscriber, this.mapper, this.prefetch, this.errorMode));
    }
}
