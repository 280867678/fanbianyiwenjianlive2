package org.aspectj.lang.reflect;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.aspectj.p539a.p540a.p542b.C20245b;

/* renamed from: org.aspectj.lang.reflect.d */
/* loaded from: classes.dex */
public class C20335d {

    /* renamed from: a */
    private static Map<Class, WeakReference<AbstractC20334c>> f62679a = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: a */
    public static <T> AbstractC20334c<T> m6950a(Class<T> cls) {
        WeakReference<AbstractC20334c> weakReference = f62679a.get(cls);
        if (weakReference != null) {
            AbstractC20334c<T> cVar = weakReference.get();
            if (cVar != null) {
                return cVar;
            }
            C20245b bVar = new C20245b(cls);
            f62679a.put(cls, new WeakReference<>(bVar));
            return bVar;
        }
        C20245b bVar2 = new C20245b(cls);
        f62679a.put(cls, new WeakReference<>(bVar2));
        return bVar2;
    }
}
