package p063c.p118i.p187c.p190y;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: c.i.c.y.k */
/* loaded from: classes.dex */
public final class C2832k {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f12303a;

    /* renamed from: b */
    private static final Map<Class<?>, Class<?>> f12304b;

    static {
        HashMap hashMap = new HashMap(16);
        HashMap hashMap2 = new HashMap(16);
        m13686a(hashMap, hashMap2, Boolean.TYPE, Boolean.class);
        m13686a(hashMap, hashMap2, Byte.TYPE, Byte.class);
        m13686a(hashMap, hashMap2, Character.TYPE, Character.class);
        m13686a(hashMap, hashMap2, Double.TYPE, Double.class);
        m13686a(hashMap, hashMap2, Float.TYPE, Float.class);
        m13686a(hashMap, hashMap2, Integer.TYPE, Integer.class);
        m13686a(hashMap, hashMap2, Long.TYPE, Long.class);
        m13686a(hashMap, hashMap2, Short.TYPE, Short.class);
        m13686a(hashMap, hashMap2, Void.TYPE, Void.class);
        f12303a = Collections.unmodifiableMap(hashMap);
        f12304b = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m13686a(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* renamed from: b */
    public static boolean m13687b(Type type) {
        return f12303a.containsKey(type);
    }

    /* renamed from: c */
    public static <T> Class<T> m13688c(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f12303a.get(C2797a.m13605b(cls));
        return cls2 == null ? cls : cls2;
    }
}
