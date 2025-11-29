package com.google.android.exoplayer2.util;

import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.wx */
/* loaded from: classes5.dex */
public abstract class AbstractC2017wx<T> {
    public abstract Object OooO00o(T t, AbstractC1476hu<? super C2122zs> huVar);

    public abstract Object OooO0OO(Iterator<? extends T> it, AbstractC1476hu<? super C2122zs> huVar);

    public final Object OooO0Oo(AbstractC1944ux<? extends T> uxVar, AbstractC1476hu<? super C2122zs> huVar) {
        Object OooO0OO = OooO0OO(uxVar.iterator(), huVar);
        return OooO0OO == C1726ou.OooO0OO() ? OooO0OO : C2122zs.OooO00o;
    }
}
