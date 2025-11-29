package p393d.p394a.p399p;

import p393d.p394a.p401r.p412h.C7024c;

/* renamed from: d.a.p.b */
/* loaded from: classes2.dex */
public final class C6910b {
    /* renamed from: a */
    public static RuntimeException m29954a(Throwable th) {
        throw C7024c.m30150c(th);
    }

    /* renamed from: b */
    public static void m29955b(Throwable th) {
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
