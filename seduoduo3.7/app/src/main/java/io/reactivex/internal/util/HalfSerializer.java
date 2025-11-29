package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class HalfSerializer {
    public HalfSerializer() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> void m4669a(Subscriber<? super T> subscriber, T t, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            subscriber.mo291a((Subscriber<? super T>) t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable b = atomicThrowable.m4695b();
                if (b != null) {
                    subscriber.mo290a(b);
                } else {
                    subscriber.mo288c();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m4668a(Subscriber<?> subscriber, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.m4696a(th)) {
            RxJavaPlugins.m4582b(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            subscriber.mo290a(atomicThrowable.m4695b());
        }
    }

    /* renamed from: a */
    public static void m4667a(Subscriber<?> subscriber, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable b = atomicThrowable.m4695b();
            if (b != null) {
                subscriber.mo290a(b);
            } else {
                subscriber.mo288c();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> void m4672a(Observer<? super T> observer, T t, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            observer.mo118a((Observer<? super T>) t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable b = atomicThrowable.m4695b();
                if (b != null) {
                    observer.mo117a(b);
                } else {
                    observer.mo115c();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m4671a(Observer<?> observer, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.m4696a(th)) {
            RxJavaPlugins.m4582b(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            observer.mo117a(atomicThrowable.m4695b());
        }
    }

    /* renamed from: a */
    public static void m4670a(Observer<?> observer, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable b = atomicThrowable.m4695b();
            if (b != null) {
                observer.mo117a(b);
            } else {
                observer.mo115c();
            }
        }
    }
}
