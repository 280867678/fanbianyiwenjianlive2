package io.reactivex.internal.util;

import io.reactivex.AbstractC17742ag;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.util.g */
/* loaded from: classes.dex */
public final class C18526g {
    private C18526g() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> void m16559a(AbstractC20360c<? super T> cVar, T t, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            cVar.onNext(t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable terminate = atomicThrowable.terminate();
                if (terminate != null) {
                    cVar.onError(terminate);
                } else {
                    cVar.onComplete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m16558a(AbstractC20360c<?> cVar, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.addThrowable(th)) {
            C17793a.m17090a(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            cVar.onError(atomicThrowable.terminate());
        }
    }

    /* renamed from: a */
    public static void m16557a(AbstractC20360c<?> cVar, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable terminate = atomicThrowable.terminate();
            if (terminate != null) {
                cVar.onError(terminate);
            } else {
                cVar.onComplete();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T> void m16562a(AbstractC17742ag<? super T> agVar, T t, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            agVar.onNext(t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable terminate = atomicThrowable.terminate();
                if (terminate != null) {
                    agVar.onError(terminate);
                } else {
                    agVar.onComplete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m16561a(AbstractC17742ag<?> agVar, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.addThrowable(th)) {
            C17793a.m17090a(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            agVar.onError(atomicThrowable.terminate());
        }
    }

    /* renamed from: a */
    public static void m16560a(AbstractC17742ag<?> agVar, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable terminate = atomicThrowable.terminate();
            if (terminate != null) {
                agVar.onError(terminate);
            } else {
                agVar.onComplete();
            }
        }
    }
}
