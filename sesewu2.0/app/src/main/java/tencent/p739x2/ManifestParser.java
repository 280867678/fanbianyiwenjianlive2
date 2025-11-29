package tencent.p739x2;

import java.lang.reflect.InvocationTargetException;

@Deprecated
/* renamed from: tencent.x2.e */
/* loaded from: classes.dex */
public final class ManifestParser {
    /* renamed from: a */
    public static GlideModule m1628a(String str) {
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        try {
            try {
                Object newInstance = Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (newInstance instanceof GlideModule) {
                    return (GlideModule) newInstance;
                }
                throw new RuntimeException("Expected instanceof GlideModule, but found: " + newInstance);
            } catch (IllegalAccessException e) {
                m1627b(cls2, e);
                throw null;
            } catch (InstantiationException e2) {
                m1627b(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                m1627b(cls3, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                m1627b(cls4, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    /* renamed from: b */
    public static void m1627b(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }
}
