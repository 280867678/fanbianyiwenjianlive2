package p397d.p398a.p405r.p416h;

import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.p403p.C7274a;

/* renamed from: d.a.r.h.c */
/* loaded from: classes2.dex */
public final class C7393c {

    /* renamed from: a */
    public static final Throwable f29765a = new C7394a();

    /* renamed from: d.a.r.h.c$a */
    /* loaded from: classes2.dex */
    static final class C7394a extends Throwable {
        C7394a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: a */
    public static <T> boolean m2434a(AtomicReference<Throwable> atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = atomicReference.get();
            if (th2 == f29765a) {
                return false;
            }
        } while (!atomicReference.compareAndSet(th2, th2 == null ? th : new C7274a(th2, th)));
        return true;
    }

    /* renamed from: b */
    public static <T> Throwable m2433b(AtomicReference<Throwable> atomicReference) {
        Throwable th = atomicReference.get();
        Throwable th2 = f29765a;
        return th != th2 ? atomicReference.getAndSet(th2) : th;
    }

    /* renamed from: c */
    public static RuntimeException m2432c(Throwable th) {
        if (!(th instanceof Error)) {
            return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
        }
        throw ((Error) th);
    }
}
