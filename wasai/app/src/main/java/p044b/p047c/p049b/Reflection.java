package p044b.p047c.p049b;

import p044b.p051e.KClass;

/* renamed from: b.c.b.g */
/* loaded from: classes.dex */
public class Reflection {

    /* renamed from: a */
    private static final ReflectionFactory f4369a;

    /* renamed from: b */
    private static final KClass[] f4370b;

    static {
        ReflectionFactory hVar = null;
        try {
            hVar = (ReflectionFactory) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException unused) {
        } catch (ClassNotFoundException unused2) {
        } catch (IllegalAccessException unused3) {
        } catch (InstantiationException unused4) {
        }
        if (hVar == null) {
            hVar = new ReflectionFactory();
        }
        f4369a = hVar;
        f4370b = new KClass[0];
    }

    /* renamed from: a */
    public static String m21616a(Lambda eVar) {
        return f4369a.m21615a(eVar);
    }
}
