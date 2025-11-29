package p392d.p393a.p398p;

import p392d.p393a.p400r.p411h.C7051c;

/* renamed from: d.a.p.b */
/* loaded from: classes2.dex */
public final class C6937b {
    /* renamed from: a */
    public static RuntimeException m2415a(Throwable th) {
        throw C7051c.m2303c(th);
    }

    /* renamed from: b */
    public static void m2414b(Throwable th) {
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
