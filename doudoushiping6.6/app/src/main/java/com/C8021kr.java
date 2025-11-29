package com;

import java.lang.reflect.InvocationTargetException;

/* compiled from: ۖۖۖۢۖۖۖۢۢۢۢۢۖۢۖۢۖۢۖۖۢۢۖۢۢۖۢۖۢۖ */
@Deprecated
/* renamed from: com.kr */
/* loaded from: classes6.dex */
public final class C8021kr {
    /* renamed from: a */
    public static AbstractC7651iQ m43605a(String str) {
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        try {
            try {
                Object newInstance = Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (newInstance instanceof AbstractC7651iQ) {
                    return (AbstractC7651iQ) newInstance;
                }
                throw new RuntimeException("Expected instanceof GlideModule, but found: " + newInstance);
            } catch (IllegalAccessException e) {
                m43606a(cls2, e);
                throw null;
            } catch (InstantiationException e2) {
                m43606a(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                m43606a(cls3, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                m43606a(cls4, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    /* renamed from: a */
    public static void m43606a(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }
}
