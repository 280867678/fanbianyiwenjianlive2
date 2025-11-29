package p509g.p514i.p516b;

import kotlin.jvm.internal.Lambda;

/* renamed from: g.i.b.e */
/* loaded from: classes2.dex */
public class Reflection {

    /* renamed from: a */
    public static final ReflectionFactory f20876a;

    static {
        ReflectionFactory fVar = null;
        try {
            fVar = (ReflectionFactory) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (fVar == null) {
            fVar = new ReflectionFactory();
        }
        f20876a = fVar;
    }

    /* renamed from: a */
    public static String m372a(Lambda lambda) {
        return f20876a.m370a(lambda);
    }
}
