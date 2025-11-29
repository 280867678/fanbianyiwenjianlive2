package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class QueueDrainHelper {
    public QueueDrainHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T, U> void m4630a(SimplePlainQueue<T> simplePlainQueue, Subscriber<? super U> subscriber, boolean z, Disposable disposable, QueueDrain<T, U> queueDrain) {
        int i = 1;
        while (true) {
            boolean done = queueDrain.done();
            T poll = simplePlainQueue.poll();
            boolean z2 = poll == null;
            if (m4626a(done, z2, subscriber, z, simplePlainQueue, queueDrain)) {
                if (disposable != null) {
                    disposable.mo124a();
                    return;
                }
                return;
            } else if (z2) {
                i = queueDrain.mo4639a(-i);
                if (i == 0) {
                    return;
                }
            } else {
                long e = queueDrain.mo4635e();
                if (e == 0) {
                    simplePlainQueue.clear();
                    if (disposable != null) {
                        disposable.mo124a();
                    }
                    subscriber.mo290a((Throwable) new MissingBackpressureException("Could not emit value due to lack of requests."));
                    return;
                } else if (queueDrain.mo4637a(subscriber, poll) && e != Long.MAX_VALUE) {
                    queueDrain.mo4638a(1L);
                }
            }
        }
    }

    /* renamed from: b */
    public static <T> boolean m4625b(long j, Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j2;
        do {
            j2 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j2, BackpressureHelper.m4694a(Long.MAX_VALUE & j2, j) | (j2 & Long.MIN_VALUE)));
        if (j2 != Long.MIN_VALUE) {
            return false;
        }
        m4633a(j | Long.MIN_VALUE, subscriber, queue, atomicLong, booleanSupplier);
        return true;
    }

    /* renamed from: a */
    public static <T, U> boolean m4626a(boolean z, boolean z2, Subscriber<?> subscriber, boolean z3, SimpleQueue<?> simpleQueue, QueueDrain<T, U> queueDrain) {
        if (queueDrain.mo4636b()) {
            simpleQueue.clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable error = queueDrain.error();
                if (error != null) {
                    simpleQueue.clear();
                    subscriber.mo290a(error);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    subscriber.mo288c();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable error2 = queueDrain.error();
                if (error2 != null) {
                    subscriber.mo290a(error2);
                } else {
                    subscriber.mo288c();
                }
                return true;
            }
        }
    }

    /* renamed from: a */
    public static <T, U> void m4631a(SimplePlainQueue<T> simplePlainQueue, Observer<? super U> observer, boolean z, Disposable disposable, ObservableQueueDrain<T, U> observableQueueDrain) {
        int i = 1;
        while (!m4627a(observableQueueDrain.done(), simplePlainQueue.isEmpty(), observer, z, simplePlainQueue, disposable, observableQueueDrain)) {
            while (true) {
                boolean done = observableQueueDrain.done();
                T poll = simplePlainQueue.poll();
                boolean z2 = poll == null;
                if (!m4627a(done, z2, observer, z, simplePlainQueue, disposable, observableQueueDrain)) {
                    if (z2) {
                        i = observableQueueDrain.mo4650a(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        observableQueueDrain.mo4649a(observer, poll);
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static <T, U> boolean m4627a(boolean z, boolean z2, Observer<?> observer, boolean z3, SimpleQueue<?> simpleQueue, Disposable disposable, ObservableQueueDrain<T, U> observableQueueDrain) {
        if (observableQueueDrain.mo4648b()) {
            simpleQueue.clear();
            disposable.mo124a();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable error = observableQueueDrain.error();
                if (error != null) {
                    simpleQueue.clear();
                    if (disposable != null) {
                        disposable.mo124a();
                    }
                    observer.mo117a(error);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    if (disposable != null) {
                        disposable.mo124a();
                    }
                    observer.mo115c();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                if (disposable != null) {
                    disposable.mo124a();
                }
                Throwable error2 = observableQueueDrain.error();
                if (error2 != null) {
                    observer.mo117a(error2);
                } else {
                    observer.mo115c();
                }
                return true;
            }
        }
    }

    /* renamed from: a */
    public static <T> SimpleQueue<T> m4634a(int i) {
        if (i < 0) {
            return new SpscLinkedArrayQueue(-i);
        }
        return new SpscArrayQueue(i);
    }

    /* renamed from: a */
    public static void m4628a(Subscription subscription, int i) {
        subscription.mo287c(i < 0 ? Long.MAX_VALUE : i);
    }

    /* renamed from: a */
    public static boolean m4632a(BooleanSupplier booleanSupplier) {
        try {
            return booleanSupplier.getAsBoolean();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            return true;
        }
    }

    /* renamed from: a */
    public static <T> boolean m4633a(long j, Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                if (m4632a(booleanSupplier)) {
                    return true;
                }
                Object obj = (T) queue.poll();
                if (obj == null) {
                    subscriber.mo288c();
                    return true;
                }
                subscriber.mo291a((Subscriber<? super T>) obj);
                j2++;
            } else if (m4632a(booleanSupplier)) {
                return true;
            } else {
                if (queue.isEmpty()) {
                    subscriber.mo288c();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    long addAndGet = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & addAndGet) == 0) {
                        return false;
                    }
                    j2 = addAndGet & Long.MIN_VALUE;
                    j = addAndGet;
                } else {
                    continue;
                }
            }
        }
    }

    /* renamed from: a */
    public static <T> void m4629a(Subscriber<? super T> subscriber, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j;
        long j2;
        if (queue.isEmpty()) {
            subscriber.mo288c();
        } else if (!m4633a(atomicLong.get(), subscriber, queue, atomicLong, booleanSupplier)) {
            do {
                j = atomicLong.get();
                if ((j & Long.MIN_VALUE) == 0) {
                    j2 = j | Long.MIN_VALUE;
                } else {
                    return;
                }
            } while (!atomicLong.compareAndSet(j, j2));
            if (j != 0) {
                m4633a(j2, subscriber, queue, atomicLong, booleanSupplier);
            }
        }
    }
}
