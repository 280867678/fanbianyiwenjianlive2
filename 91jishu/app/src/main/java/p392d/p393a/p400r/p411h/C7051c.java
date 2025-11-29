package p392d.p393a.p400r.p411h;

import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.p398p.C6932a;

/* renamed from: d.a.r.h.c */
/* loaded from: classes2.dex */
public final class C7051c {

    /* renamed from: a */
    public static final Throwable f29007a = new C7052a();

    /* renamed from: d.a.r.h.c$a */
    /* loaded from: classes2.dex */
    static final class C7052a extends Throwable {
        C7052a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: a */
    public static <T> boolean m2305a(AtomicReference<Throwable> atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = atomicReference.get();
            if (th2 == f29007a) {
                return false;
            }
        } while (!atomicReference.compareAndSet(th2, th2 == null ? th : new C6932a(th2, th)));
        return true;
    }

    /* renamed from: b */
    public static <T> Throwable m2304b(AtomicReference<Throwable> atomicReference) {
        Throwable th = atomicReference.get();
        Throwable th2 = f29007a;
        return th != th2 ? atomicReference.getAndSet(th2) : th;
    }

    /* renamed from: c */
    public static RuntimeException m2303c(Throwable th) {
        if (!(th instanceof Error)) {
            return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
        }
        throw ((Error) th);
    }
}
