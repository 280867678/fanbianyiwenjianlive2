package p471rx.subjects;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p471rx.Observable;
import p471rx.Observer;
import p471rx.Producer;
import p471rx.Subscriber;
import p471rx.Subscription;
import p471rx.exceptions.Exceptions;
import p471rx.functions.Action0;
import p471rx.internal.operators.BackpressureUtils;
import p471rx.internal.operators.NotificationLite;
import p471rx.internal.util.atomic.SpscLinkedAtomicQueue;
import p471rx.internal.util.atomic.SpscUnboundedAtomicArrayQueue;
import p471rx.internal.util.unsafe.SpscLinkedQueue;
import p471rx.internal.util.unsafe.SpscUnboundedArrayQueue;
import p471rx.internal.util.unsafe.UnsafeAccess;

/* renamed from: rx.subjects.UnicastSubject */
/* loaded from: classes2.dex */
public final class UnicastSubject<T> extends Subject<T, T> {
    final State<T> state;

    public static <T> UnicastSubject<T> create() {
        return create(16);
    }

    public static <T> UnicastSubject<T> create(int i) {
        return new UnicastSubject<>(new State(i, false, null));
    }

    public static <T> UnicastSubject<T> create(boolean z) {
        return new UnicastSubject<>(new State(16, z, null));
    }

    public static <T> UnicastSubject<T> create(int i, Action0 action0) {
        return new UnicastSubject<>(new State(i, false, action0));
    }

    public static <T> UnicastSubject<T> create(int i, Action0 action0, boolean z) {
        return new UnicastSubject<>(new State(i, z, action0));
    }

    private UnicastSubject(State<T> state) {
        super(state);
        this.state = state;
    }

    @Override // p471rx.Observer
    public void onNext(T t) {
        this.state.onNext(t);
    }

    @Override // p471rx.Observer
    public void onError(Throwable th) {
        this.state.onError(th);
    }

    @Override // p471rx.Observer
    public void onCompleted() {
        this.state.onCompleted();
    }

    @Override // p471rx.subjects.Subject
    public boolean hasObservers() {
        return this.state.subscriber.get() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: rx.subjects.UnicastSubject$State */
    /* loaded from: classes2.dex */
    public static final class State<T> extends AtomicLong implements Observable.OnSubscribe<T>, Observer<T>, Producer, Subscription {
        private static final long serialVersionUID = -9044104859202255786L;
        volatile boolean caughtUp;
        final boolean delayError;
        volatile boolean done;
        boolean emitting;
        Throwable error;
        boolean missed;
        final Queue<Object> queue;
        final AtomicReference<Subscriber<? super T>> subscriber = new AtomicReference<>();
        final AtomicReference<Action0> terminateOnce;

        @Override // p471rx.functions.Action1
        public /* bridge */ /* synthetic */ void call(Object obj) {
            call((Subscriber) ((Subscriber) obj));
        }

        public State(int i, boolean z, Action0 action0) {
            Queue<Object> queue;
            this.terminateOnce = action0 != null ? new AtomicReference<>(action0) : null;
            this.delayError = z;
            if (i > 1) {
                queue = UnsafeAccess.isUnsafeAvailable() ? new SpscUnboundedArrayQueue<>(i) : new SpscUnboundedAtomicArrayQueue<>(i);
            } else {
                queue = UnsafeAccess.isUnsafeAvailable() ? new SpscLinkedQueue<>() : new SpscLinkedAtomicQueue<>();
            }
            this.queue = queue;
        }

        @Override // p471rx.Observer
        public void onNext(T t) {
            if (!this.done) {
                if (!this.caughtUp) {
                    boolean z = false;
                    synchronized (this) {
                        if (!this.caughtUp) {
                            this.queue.offer(NotificationLite.next(t));
                            z = true;
                        }
                    }
                    if (z) {
                        replay();
                        return;
                    }
                }
                Subscriber<? super T> subscriber = this.subscriber.get();
                try {
                    subscriber.onNext(t);
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber, t);
                }
            }
        }

        @Override // p471rx.Observer
        public void onError(Throwable th) {
            if (!this.done) {
                doTerminate();
                this.error = th;
                boolean z = true;
                this.done = true;
                if (!this.caughtUp) {
                    synchronized (this) {
                        if (this.caughtUp) {
                            z = false;
                        }
                    }
                    if (z) {
                        replay();
                        return;
                    }
                }
                this.subscriber.get().onError(th);
            }
        }

        @Override // p471rx.Observer
        public void onCompleted() {
            if (!this.done) {
                doTerminate();
                boolean z = true;
                this.done = true;
                if (!this.caughtUp) {
                    synchronized (this) {
                        if (this.caughtUp) {
                            z = false;
                        }
                    }
                    if (z) {
                        replay();
                        return;
                    }
                }
                this.subscriber.get().onCompleted();
            }
        }

        @Override // p471rx.Producer
        public void request(long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i < 0) {
                throw new IllegalArgumentException("n >= 0 required");
            } else if (i > 0) {
                BackpressureUtils.getAndAddRequest(this, j);
                replay();
            } else if (this.done) {
                replay();
            }
        }

        public void call(Subscriber<? super T> subscriber) {
            if (this.subscriber.compareAndSet(null, subscriber)) {
                subscriber.add(this);
                subscriber.setProducer(this);
                return;
            }
            subscriber.onError(new IllegalStateException("Only a single subscriber is allowed"));
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
            if (r7 == false) goto L_0x008b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
            if (r0.isEmpty() == false) goto L_0x008b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
            r15.caughtUp = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x008b, code lost:
            r15.emitting = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void replay() {
            /*
                r15 = this;
                monitor-enter(r15)
                boolean r0 = r15.emitting     // Catch: all -> 0x0097
                r1 = 1
                if (r0 == 0) goto L_0x000a
                r15.missed = r1     // Catch: all -> 0x0097
                monitor-exit(r15)     // Catch: all -> 0x0097
                return
            L_0x000a:
                r15.emitting = r1     // Catch: all -> 0x0097
                monitor-exit(r15)     // Catch: all -> 0x0097
                java.util.Queue<java.lang.Object> r0 = r15.queue
                boolean r2 = r15.delayError
            L_0x0011:
                java.util.concurrent.atomic.AtomicReference<rx.Subscriber<? super T>> r3 = r15.subscriber
                java.lang.Object r3 = r3.get()
                rx.Subscriber r3 = (p471rx.Subscriber) r3
                r4 = 0
                if (r3 == 0) goto L_0x007b
                boolean r5 = r15.done
                boolean r6 = r0.isEmpty()
                boolean r5 = r15.checkTerminated(r5, r6, r2, r3)
                if (r5 == 0) goto L_0x0029
                return
            L_0x0029:
                long r5 = r15.get()
                r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r9 != 0) goto L_0x0038
                r7 = 1
                goto L_0x0039
            L_0x0038:
                r7 = 0
            L_0x0039:
                r8 = 0
                r10 = r8
            L_0x003c:
                int r12 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                if (r12 == 0) goto L_0x0070
                boolean r12 = r15.done
                java.lang.Object r13 = r0.poll()
                if (r13 != 0) goto L_0x004a
                r14 = 1
                goto L_0x004b
            L_0x004a:
                r14 = 0
            L_0x004b:
                boolean r12 = r15.checkTerminated(r12, r14, r2, r3)
                if (r12 == 0) goto L_0x0052
                return
            L_0x0052:
                if (r14 == 0) goto L_0x0055
                goto L_0x0070
            L_0x0055:
                java.lang.Object r12 = p471rx.internal.operators.NotificationLite.getValue(r13)
                r3.onNext(r12)     // Catch: Throwable -> 0x0061
                r12 = 1
                long r5 = r5 - r12
                long r10 = r10 + r12
                goto L_0x003c
            L_0x0061:
                r1 = move-exception
                r0.clear()
                p471rx.exceptions.Exceptions.throwIfFatal(r1)
                java.lang.Throwable r0 = p471rx.exceptions.OnErrorThrowable.addValueAsLastCause(r1, r12)
                r3.onError(r0)
                return
            L_0x0070:
                if (r7 != 0) goto L_0x007c
                int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r3 == 0) goto L_0x007c
                long r5 = -r10
                r15.addAndGet(r5)
                goto L_0x007c
            L_0x007b:
                r7 = 0
            L_0x007c:
                monitor-enter(r15)
                boolean r3 = r15.missed     // Catch: all -> 0x0094
                if (r3 != 0) goto L_0x008f
                if (r7 == 0) goto L_0x008b
                boolean r0 = r0.isEmpty()     // Catch: all -> 0x0094
                if (r0 == 0) goto L_0x008b
                r15.caughtUp = r1     // Catch: all -> 0x0094
            L_0x008b:
                r15.emitting = r4     // Catch: all -> 0x0094
                monitor-exit(r15)     // Catch: all -> 0x0094
                return
            L_0x008f:
                r15.missed = r4     // Catch: all -> 0x0094
                monitor-exit(r15)     // Catch: all -> 0x0094
                goto L_0x0011
            L_0x0094:
                r0 = move-exception
                monitor-exit(r15)     // Catch: all -> 0x0094
                throw r0
            L_0x0097:
                r0 = move-exception
                monitor-exit(r15)     // Catch: all -> 0x0097
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p471rx.subjects.UnicastSubject.State.replay():void");
        }

        @Override // p471rx.Subscription
        public void unsubscribe() {
            doTerminate();
            this.done = true;
            synchronized (this) {
                if (!this.emitting) {
                    this.emitting = true;
                    this.queue.clear();
                }
            }
        }

        @Override // p471rx.Subscription
        public boolean isUnsubscribed() {
            return this.done;
        }

        boolean checkTerminated(boolean z, boolean z2, boolean z3, Subscriber<? super T> subscriber) {
            if (subscriber.isUnsubscribed()) {
                this.queue.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.error;
                if (th != null && !z3) {
                    this.queue.clear();
                    subscriber.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    if (th != null) {
                        subscriber.onError(th);
                    } else {
                        subscriber.onCompleted();
                    }
                    return true;
                }
            }
        }

        void doTerminate() {
            Action0 action0;
            AtomicReference<Action0> atomicReference = this.terminateOnce;
            if (atomicReference != null && (action0 = atomicReference.get()) != null && atomicReference.compareAndSet(action0, null)) {
                action0.call();
            }
        }
    }
}
