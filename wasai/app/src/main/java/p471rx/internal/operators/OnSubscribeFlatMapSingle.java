package p471rx.internal.operators;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p471rx.Observable;
import p471rx.Producer;
import p471rx.Single;
import p471rx.SingleSubscriber;
import p471rx.Subscriber;
import p471rx.Subscription;
import p471rx.exceptions.Exceptions;
import p471rx.functions.Func1;
import p471rx.internal.util.ExceptionsUtils;
import p471rx.internal.util.atomic.MpscLinkedAtomicQueue;
import p471rx.internal.util.unsafe.MpscLinkedQueue;
import p471rx.internal.util.unsafe.UnsafeAccess;
import p471rx.plugins.RxJavaHooks;
import p471rx.subscriptions.CompositeSubscription;

/* renamed from: rx.internal.operators.OnSubscribeFlatMapSingle */
/* loaded from: classes2.dex */
public final class OnSubscribeFlatMapSingle<T, R> implements Observable.OnSubscribe<R> {
    final boolean delayErrors;
    final Func1<? super T, ? extends Single<? extends R>> mapper;
    final int maxConcurrency;
    final Observable<T> source;

    @Override // p471rx.functions.Action1
    public /* bridge */ /* synthetic */ void call(Object obj) {
        call((Subscriber) ((Subscriber) obj));
    }

    public OnSubscribeFlatMapSingle(Observable<T> observable, Func1<? super T, ? extends Single<? extends R>> func1, boolean z, int i) {
        if (func1 == null) {
            throw new NullPointerException("mapper is null");
        } else if (i > 0) {
            this.source = observable;
            this.mapper = func1;
            this.delayErrors = z;
            this.maxConcurrency = i;
        } else {
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i);
        }
    }

    public void call(Subscriber<? super R> subscriber) {
        FlatMapSingleSubscriber flatMapSingleSubscriber = new FlatMapSingleSubscriber(subscriber, this.mapper, this.delayErrors, this.maxConcurrency);
        subscriber.add(flatMapSingleSubscriber.set);
        subscriber.add(flatMapSingleSubscriber.requested);
        subscriber.setProducer(flatMapSingleSubscriber.requested);
        this.source.unsafeSubscribe(flatMapSingleSubscriber);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.internal.operators.OnSubscribeFlatMapSingle$FlatMapSingleSubscriber */
    /* loaded from: classes2.dex */
    public static final class FlatMapSingleSubscriber<T, R> extends Subscriber<T> {
        final Subscriber<? super R> actual;
        volatile boolean cancelled;
        final boolean delayErrors;
        volatile boolean done;
        final Func1<? super T, ? extends Single<? extends R>> mapper;
        final int maxConcurrency;
        final Queue<Object> queue;
        final AtomicInteger wip = new AtomicInteger();
        final AtomicReference<Throwable> errors = new AtomicReference<>();
        final FlatMapSingleSubscriber<T, R>.Requested requested = new Requested();
        final CompositeSubscription set = new CompositeSubscription();
        final AtomicInteger active = new AtomicInteger();

        FlatMapSingleSubscriber(Subscriber<? super R> subscriber, Func1<? super T, ? extends Single<? extends R>> func1, boolean z, int i) {
            this.actual = subscriber;
            this.mapper = func1;
            this.delayErrors = z;
            this.maxConcurrency = i;
            if (UnsafeAccess.isUnsafeAvailable()) {
                this.queue = new MpscLinkedQueue();
            } else {
                this.queue = new MpscLinkedAtomicQueue();
            }
            request(i != Integer.MAX_VALUE ? i : Long.MAX_VALUE);
        }

        @Override // p471rx.Observer
        public void onNext(T t) {
            try {
                Single single = (Single) this.mapper.call(t);
                if (single != null) {
                    InnerSubscriber innerSubscriber = new InnerSubscriber();
                    this.set.add(innerSubscriber);
                    this.active.incrementAndGet();
                    single.subscribe(innerSubscriber);
                    return;
                }
                throw new NullPointerException("The mapper returned a null Single");
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                unsubscribe();
                onError(th);
            }
        }

        @Override // p471rx.Observer
        public void onError(Throwable th) {
            if (this.delayErrors) {
                ExceptionsUtils.addThrowable(this.errors, th);
            } else {
                this.set.unsubscribe();
                if (!this.errors.compareAndSet(null, th)) {
                    RxJavaHooks.onError(th);
                    return;
                }
            }
            this.done = true;
            drain();
        }

        @Override // p471rx.Observer
        public void onCompleted() {
            this.done = true;
            drain();
        }

        void innerSuccess(FlatMapSingleSubscriber<T, R>.InnerSubscriber innerSubscriber, R r) {
            this.queue.offer(NotificationLite.next(r));
            this.set.remove(innerSubscriber);
            this.active.decrementAndGet();
            drain();
        }

        void innerError(FlatMapSingleSubscriber<T, R>.InnerSubscriber innerSubscriber, Throwable th) {
            if (this.delayErrors) {
                ExceptionsUtils.addThrowable(this.errors, th);
                this.set.remove(innerSubscriber);
                if (!this.done && this.maxConcurrency != Integer.MAX_VALUE) {
                    request(1L);
                }
            } else {
                this.set.unsubscribe();
                unsubscribe();
                if (!this.errors.compareAndSet(null, th)) {
                    RxJavaHooks.onError(th);
                    return;
                }
                this.done = true;
            }
            this.active.decrementAndGet();
            drain();
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
            if (r13 != 0) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
            if (r17.cancelled == false) goto L_0x008c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0088, code lost:
            r2.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
            if (r17.done == false) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
            if (r3 == false) goto L_0x00b6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
            if (r4.get() != 0) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x009c, code lost:
            if (r2.isEmpty() == false) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00a6, code lost:
            if (r17.errors.get() == null) goto L_0x00b2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00a8, code lost:
            r1.onError(p471rx.internal.util.ExceptionsUtils.terminate(r17.errors));
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
            r1.onCompleted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00b5, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00be, code lost:
            if (r17.errors.get() == null) goto L_0x00cd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00c0, code lost:
            r2.clear();
            r1.onError(p471rx.internal.util.ExceptionsUtils.terminate(r17.errors));
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00cc, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00d1, code lost:
            if (r4.get() != 0) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00d7, code lost:
            if (r2.isEmpty() == false) goto L_0x00dd;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00d9, code lost:
            r1.onCompleted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00dc, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00df, code lost:
            if (r11 == 0) goto L_0x00f4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00e1, code lost:
            r17.requested.produced(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00e8, code lost:
            if (r17.done != false) goto L_0x00f4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00ef, code lost:
            if (r17.maxConcurrency == Integer.MAX_VALUE) goto L_0x00f4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00f1, code lost:
            request(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00f4, code lost:
            r6 = r17.wip.addAndGet(-r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:?, code lost:
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void drain() {
            /*
                Method dump skipped, instructions count: 254
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p471rx.internal.operators.OnSubscribeFlatMapSingle.FlatMapSingleSubscriber.drain():void");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: rx.internal.operators.OnSubscribeFlatMapSingle$FlatMapSingleSubscriber$Requested */
        /* loaded from: classes2.dex */
        public final class Requested extends AtomicLong implements Producer, Subscription {
            private static final long serialVersionUID = -887187595446742742L;

            Requested() {
            }

            @Override // p471rx.Producer
            public void request(long j) {
                if (j > 0) {
                    BackpressureUtils.getAndAddRequest(this, j);
                    FlatMapSingleSubscriber.this.drain();
                }
            }

            void produced(long j) {
                BackpressureUtils.produced(this, j);
            }

            @Override // p471rx.Subscription
            public void unsubscribe() {
                FlatMapSingleSubscriber flatMapSingleSubscriber = FlatMapSingleSubscriber.this;
                flatMapSingleSubscriber.cancelled = true;
                flatMapSingleSubscriber.unsubscribe();
                if (FlatMapSingleSubscriber.this.wip.getAndIncrement() == 0) {
                    FlatMapSingleSubscriber.this.queue.clear();
                }
            }

            @Override // p471rx.Subscription
            public boolean isUnsubscribed() {
                return FlatMapSingleSubscriber.this.cancelled;
            }
        }

        /* renamed from: rx.internal.operators.OnSubscribeFlatMapSingle$FlatMapSingleSubscriber$InnerSubscriber */
        /* loaded from: classes2.dex */
        final class InnerSubscriber extends SingleSubscriber<R> {
            InnerSubscriber() {
            }

            @Override // p471rx.SingleSubscriber
            public void onSuccess(R r) {
                FlatMapSingleSubscriber.this.innerSuccess(this, r);
            }

            @Override // p471rx.SingleSubscriber
            public void onError(Throwable th) {
                FlatMapSingleSubscriber.this.innerError(this, th);
            }
        }
    }
}
