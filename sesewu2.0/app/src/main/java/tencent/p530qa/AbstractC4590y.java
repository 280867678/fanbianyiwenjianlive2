package tencent.p530qa;

import java.lang.reflect.Modifier;
import tencent.p583s1.outline;

/* compiled from: UnsafeAllocator.java */
/* renamed from: tencent.qa.y */
/* loaded from: classes.dex */
public abstract class AbstractC4590y {
    /* renamed from: a */
    public static void m4550a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            StringBuilder T = outline.m3646T("Interface can't be instantiated! Interface name: ");
            T.append(cls.getName());
            throw new UnsupportedOperationException(T.toString());
        } else if (Modifier.isAbstract(modifiers)) {
            StringBuilder T2 = outline.m3646T("Abstract class can't be instantiated! Class name: ");
            T2.append(cls.getName());
            throw new UnsupportedOperationException(T2.toString());
        }
    }

    /* renamed from: b */
    public abstract <T> T mo4549b(Class<T> cls);
}
