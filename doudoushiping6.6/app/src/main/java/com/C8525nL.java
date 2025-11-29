package com;

import arm.xa;
import java.util.List;

/* compiled from: ۢۖۖۢۖۢۖۖۖۖۢۖۖۢۖۢۢۢۢۖۢۖۖۖۢۢۖۖۢۖ */
/* renamed from: com.nL */
/* loaded from: classes6.dex */
public class C8525nL extends C8523nJ {
    public C8525nL(Class<?> cls, Class<?> cls2) {
        super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C8525nL(java.lang.Object r2) {
        /*
            r1 = this;
            java.lang.String r0 = "Failed to find any ModelLoaders registered for model class: "
            java.lang.StringBuilder r0 = com.C7565hQ.m44562a(r0)
            java.lang.Class r2 = r2.getClass()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8525nL.<init>(java.lang.Object):void");
    }

    public <M> C8525nL(M m, List<xa<M, ?>> list) {
        super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
    }
}
