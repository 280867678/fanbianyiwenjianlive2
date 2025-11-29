package tencent.p703vs;

import tencent.p796ys.KClass;

/* renamed from: tencent.vs.n */
/* loaded from: classes.dex */
public class Reflection {

    /* renamed from: a */
    public static final ReflectionFactory f22777a;

    /* renamed from: b */
    public static final KClass[] f22778b;

    static {
        ReflectionFactory oVar = null;
        try {
            oVar = (ReflectionFactory) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (oVar == null) {
            oVar = new ReflectionFactory();
        }
        f22777a = oVar;
        f22778b = new KClass[0];
    }
}
