package p063c.p118i.p187c.p190y;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: c.i.c.y.k */
/* loaded from: classes.dex */
public final class C2850k {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f12309a;

    /* renamed from: b */
    private static final Map<Class<?>, Class<?>> f12310b;

    static {
        HashMap hashMap = new HashMap(16);
        HashMap hashMap2 = new HashMap(16);
        m15917a(hashMap, hashMap2, Boolean.TYPE, Boolean.class);
        m15917a(hashMap, hashMap2, Byte.TYPE, Byte.class);
        m15917a(hashMap, hashMap2, Character.TYPE, Character.class);
        m15917a(hashMap, hashMap2, Double.TYPE, Double.class);
        m15917a(hashMap, hashMap2, Float.TYPE, Float.class);
        m15917a(hashMap, hashMap2, Integer.TYPE, Integer.class);
        m15917a(hashMap, hashMap2, Long.TYPE, Long.class);
        m15917a(hashMap, hashMap2, Short.TYPE, Short.class);
        m15917a(hashMap, hashMap2, Void.TYPE, Void.class);
        f12309a = Collections.unmodifiableMap(hashMap);
        f12310b = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m15917a(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* renamed from: b */
    public static boolean m15916b(Type type) {
        return f12309a.containsKey(type);
    }

    /* renamed from: c */
    public static <T> Class<T> m15915c(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f12309a.get(C2815a.m15981b(cls));
        return cls2 == null ? cls : cls2;
    }
}
