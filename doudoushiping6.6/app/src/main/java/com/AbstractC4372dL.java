package com;

import java.lang.reflect.Modifier;

/* compiled from: ۢۖۖۢۖۖۢۖۖۖۖۢۢۢۖۖۖۖۖۢۖۢۢۖۖۖۢۢۢۢ */
/* renamed from: com.dL */
/* loaded from: classes6.dex */
public abstract class AbstractC4372dL {
    /* renamed from: b */
    public static void m55985b(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            StringBuilder a = C7565hQ.m44562a("Interface can't be instantiated! Interface name: ");
            a.append(cls.getName());
            throw new UnsupportedOperationException(a.toString());
        } else if (Modifier.isAbstract(modifiers)) {
            StringBuilder a2 = C7565hQ.m44562a("Abstract class can't be instantiated! Class name: ");
            a2.append(cls.getName());
            throw new UnsupportedOperationException(a2.toString());
        }
    }

    /* renamed from: a */
    public abstract <T> T mo52492a(Class<T> cls);
}
