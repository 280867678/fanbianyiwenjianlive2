package p393d.p394a.p401r.p412h;

import java.util.concurrent.atomic.AtomicInteger;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.h.d */
/* loaded from: classes2.dex */
public final class C7026d {
    /* renamed from: a */
    public static void m30151a(AbstractC6887j<?> abstractC6887j, AtomicInteger atomicInteger, C7023b c7023b) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable mo24740b = c7023b.mo24740b();
            if (mo24740b != null) {
                abstractC6887j.mo10572a(mo24740b);
            } else {
                abstractC6887j.onComplete();
            }
        }
    }

    /* renamed from: b */
    public static void m30152b(AbstractC6887j<?> abstractC6887j, Throwable th, AtomicInteger atomicInteger, C7023b c7023b) {
        if (!c7023b.mo24739a(th)) {
            C7034a.m30179p(th);
        } else if (atomicInteger.getAndIncrement() != 0) {
        } else {
            abstractC6887j.mo10572a(c7023b.mo24740b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static <T> void m30153c(AbstractC6887j<? super T> abstractC6887j, T t, AtomicInteger atomicInteger, C7023b c7023b) {
        if (atomicInteger.get() != 0 || !atomicInteger.compareAndSet(0, 1)) {
            return;
        }
        abstractC6887j.mo10574c(t);
        if (atomicInteger.decrementAndGet() == 0) {
            return;
        }
        Throwable mo24740b = c7023b.mo24740b();
        if (mo24740b != null) {
            abstractC6887j.mo10572a(mo24740b);
        } else {
            abstractC6887j.onComplete();
        }
    }
}
