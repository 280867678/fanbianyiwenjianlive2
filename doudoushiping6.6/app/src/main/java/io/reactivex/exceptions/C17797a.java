package io.reactivex.exceptions;

import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.internal.util.ExceptionHelper;

/* renamed from: io.reactivex.exceptions.a */
/* loaded from: classes2.dex */
public final class C17797a {
    private C17797a() {
        throw new IllegalStateException("No instances!");
    }

    @AbstractC17758e
    /* renamed from: a */
    public static RuntimeException m17025a(@AbstractC17758e Throwable th) {
        throw ExceptionHelper.m16589a(th);
    }

    /* renamed from: b */
    public static void m17024b(@AbstractC17758e Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        } else if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
