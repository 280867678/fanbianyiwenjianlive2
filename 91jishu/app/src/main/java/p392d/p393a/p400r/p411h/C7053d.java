package p392d.p393a.p400r.p411h;

import java.util.concurrent.atomic.AtomicInteger;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.h.d */
/* loaded from: classes2.dex */
public final class C7053d {
    /* renamed from: a */
    public static void m2302a(AbstractC6914j<?> abstractC6914j, AtomicInteger atomicInteger, C7050b c7050b) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable m2306b = c7050b.m2306b();
            if (m2306b != null) {
                abstractC6914j.mo216a(m2306b);
            } else {
                abstractC6914j.onComplete();
            }
        }
    }

    /* renamed from: b */
    public static void m2301b(AbstractC6914j<?> abstractC6914j, Throwable th, AtomicInteger atomicInteger, C7050b c7050b) {
        if (!c7050b.m2307a(th)) {
            C7061a.m2274p(th);
        } else if (atomicInteger.getAndIncrement() != 0) {
        } else {
            abstractC6914j.mo216a(c7050b.m2306b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <T> void m2300c(AbstractC6914j<? super T> abstractC6914j, T t, AtomicInteger atomicInteger, C7050b c7050b) {
        if (atomicInteger.get() != 0 || !atomicInteger.compareAndSet(0, 1)) {
            return;
        }
        abstractC6914j.mo214c(t);
        if (atomicInteger.decrementAndGet() == 0) {
            return;
        }
        Throwable m2306b = c7050b.m2306b();
        if (m2306b != null) {
            abstractC6914j.mo216a(m2306b);
        } else {
            abstractC6914j.onComplete();
        }
    }
}
