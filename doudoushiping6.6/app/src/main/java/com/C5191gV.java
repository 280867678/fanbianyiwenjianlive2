package com;

import arm.f9;
import arm.j7;
import arm.z8;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: ۖۢۢۖۢۖۢۢۢۢۖۖۖۖۖۖۖۖۢۢۖۢۢۖۢۖۖۖۖۖ */
/* renamed from: com.gV */
/* loaded from: classes6.dex */
public final class C5191gV extends WeakReference<z8<?>> {

    /* renamed from: a */
    public final AbstractC4545dz f15439a;

    /* renamed from: b */
    public final boolean f15440b;

    /* renamed from: c */
    public f9<?> f15441c;

    /* JADX WARN: Multi-variable type inference failed */
    public C5191gV(j7 j7Var, z8<?> z8Var, ReferenceQueue<? super z8<?>> referenceQueue, boolean z) {
        super(z8Var, referenceQueue);
        f9 f9Var;
        C11458rl.m33503a(j7Var, "Argument must not be null");
        this.f15439a = j7Var;
        if (!z8Var.f49482a || !z) {
            f9Var = null;
        } else {
            f9 f9Var2 = z8Var.f49484c;
            C11458rl.m33503a(f9Var2, "Argument must not be null");
            f9Var = f9Var2;
        }
        this.f15441c = f9Var;
        this.f15440b = z8Var.f49482a;
    }
}
