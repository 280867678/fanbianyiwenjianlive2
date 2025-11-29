package com.android.p331dx.rop.cst;

import com.android.p331dx.util.ToHuman;

/* renamed from: com.android.dx.rop.cst.Constant */
/* loaded from: classes.dex */
public abstract class Constant implements ToHuman, Comparable<Constant> {
    /* renamed from: a */
    public final int compareTo(Constant constant) {
        Class<?> cls = getClass();
        Class<?> cls2 = constant.getClass();
        if (cls != cls2) {
            return cls.getName().compareTo(cls2.getName());
        }
        return mo33765b(constant);
    }

    /* renamed from: a */
    public abstract boolean mo33768a();

    /* renamed from: b */
    public abstract int mo33765b(Constant constant);

    /* renamed from: h */
    public abstract String mo33763h();
}
