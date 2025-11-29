package p397d.p398a.p403p;

import p397d.p398a.p405r.p416h.C7393c;

/* renamed from: d.a.p.b */
/* loaded from: classes2.dex */
public final class C7279b {
    /* renamed from: a */
    public static RuntimeException m2544a(Throwable th) {
        throw C7393c.m2432c(th);
    }

    /* renamed from: b */
    public static void m2543b(Throwable th) {
        if (!(th instanceof VirtualMachineError)) {
            if (th instanceof ThreadDeath) {
                throw ((ThreadDeath) th);
            }
            if (th instanceof LinkageError) {
                throw ((LinkageError) th);
            }
            return;
        }
        throw ((VirtualMachineError) th);
    }
}
