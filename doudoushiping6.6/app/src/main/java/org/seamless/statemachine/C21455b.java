package org.seamless.statemachine;

import java.lang.reflect.Proxy;
import java.util.Arrays;

/* renamed from: org.seamless.statemachine.b */
/* loaded from: classes.dex */
public class C21455b {
    /* renamed from: a */
    public static <T extends AbstractC21454a> T m1444a(Class<T> cls, Class cls2) {
        return (T) m1443a(cls, cls2, null, null);
    }

    /* renamed from: a */
    public static <T extends AbstractC21454a> T m1443a(Class<T> cls, Class cls2, Class[] clsArr, Object[] objArr) {
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C21456c(Arrays.asList(((AbstractC21457d) cls.getAnnotation(AbstractC21457d.class)).m1439a()), cls2, clsArr, objArr));
    }
}
