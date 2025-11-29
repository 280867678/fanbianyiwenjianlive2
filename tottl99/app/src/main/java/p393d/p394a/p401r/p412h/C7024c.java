package p393d.p394a.p401r.p412h;

import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.p399p.C6905a;

/* renamed from: d.a.r.h.c */
/* loaded from: classes2.dex */
public final class C7024c {

    /* renamed from: a */
    public static final Throwable f26158a = new C7025a();

    /* renamed from: d.a.r.h.c$a */
    /* loaded from: classes2.dex */
    static final class C7025a extends Throwable {
        C7025a() {
            super("No further exceptions");
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* renamed from: a */
    public static <T> boolean m30148a(AtomicReference<Throwable> atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = atomicReference.get();
            if (th2 == f26158a) {
                return false;
            }
        } while (!atomicReference.compareAndSet(th2, th2 == null ? th : new C6905a(th2, th)));
        return true;
    }

    /* renamed from: b */
    public static <T> Throwable m30149b(AtomicReference<Throwable> atomicReference) {
        Throwable th = atomicReference.get();
        Throwable th2 = f26158a;
        return th != th2 ? atomicReference.getAndSet(th2) : th;
    }

    /* renamed from: c */
    public static RuntimeException m30150c(Throwable th) {
        if (!(th instanceof Error)) {
            return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
        }
        throw ((Error) th);
    }
}
