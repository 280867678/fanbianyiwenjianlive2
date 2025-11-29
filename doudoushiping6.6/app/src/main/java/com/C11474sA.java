package com;

import arm.eh;
import arm.gj;
import arm.og;

/* compiled from: ۖۖۖۖۖۖۢۖۖۖۖۢۖۢۢۢۖۢۖۖۖۖۖۢۖۖۢۢۢۖ */
/* renamed from: com.sA */
/* loaded from: classes6.dex */
public class C11474sA implements AbstractC2409ac {
    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        Class<? super T> cls = gjVar.f15153a;
        if (!Enum.class.isAssignableFrom(cls) || cls == Enum.class) {
            return null;
        }
        if (!cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        return new C11622sg(cls);
    }
}
