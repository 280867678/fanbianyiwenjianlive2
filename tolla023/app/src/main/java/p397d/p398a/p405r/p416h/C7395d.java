package p397d.p398a.p405r.p416h;

import java.util.concurrent.atomic.AtomicInteger;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.h.d */
/* loaded from: classes2.dex */
public final class C7395d {
    /* renamed from: a */
    public static void m2431a(AbstractC7256j<?> abstractC7256j, AtomicInteger atomicInteger, C7392b c7392b) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable m2435b = c7392b.m2435b();
            if (m2435b != null) {
                abstractC7256j.mo248a(m2435b);
            } else {
                abstractC7256j.onComplete();
            }
        }
    }

    /* renamed from: b */
    public static void m2430b(AbstractC7256j<?> abstractC7256j, Throwable th, AtomicInteger atomicInteger, C7392b c7392b) {
        if (!c7392b.m2436a(th)) {
            C7403a.m2403p(th);
        } else if (atomicInteger.getAndIncrement() != 0) {
        } else {
            abstractC7256j.mo248a(c7392b.m2435b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <T> void m2429c(AbstractC7256j<? super T> abstractC7256j, T t, AtomicInteger atomicInteger, C7392b c7392b) {
        if (atomicInteger.get() != 0 || !atomicInteger.compareAndSet(0, 1)) {
            return;
        }
        abstractC7256j.mo246c(t);
        if (atomicInteger.decrementAndGet() == 0) {
            return;
        }
        Throwable m2435b = c7392b.m2435b();
        if (m2435b != null) {
            abstractC7256j.mo248a(m2435b);
        } else {
            abstractC7256j.onComplete();
        }
    }
}
