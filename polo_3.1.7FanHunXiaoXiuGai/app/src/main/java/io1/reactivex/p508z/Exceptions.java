package io1.reactivex.p508z;

import io.reactivex.internal.util.ExceptionHelper;

/* renamed from: f.a.z.a */
/* loaded from: classes2.dex */
public final class Exceptions {
    /* renamed from: a */
    public static RuntimeException m441a(Throwable th) {
        throw ExceptionHelper.m102b(th);
    }

    /* renamed from: b */
    public static void m440b(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        } else if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
