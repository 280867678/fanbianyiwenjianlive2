package p063c.p120j.p189c.p192y;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: c.j.c.y.k */
/* loaded from: classes.dex */
public final class C2874k {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f12337a;

    /* renamed from: b */
    private static final Map<Class<?>, Class<?>> f12338b;

    static {
        HashMap hashMap = new HashMap(16);
        HashMap hashMap2 = new HashMap(16);
        m16924a(hashMap, hashMap2, Boolean.TYPE, Boolean.class);
        m16924a(hashMap, hashMap2, Byte.TYPE, Byte.class);
        m16924a(hashMap, hashMap2, Character.TYPE, Character.class);
        m16924a(hashMap, hashMap2, Double.TYPE, Double.class);
        m16924a(hashMap, hashMap2, Float.TYPE, Float.class);
        m16924a(hashMap, hashMap2, Integer.TYPE, Integer.class);
        m16924a(hashMap, hashMap2, Long.TYPE, Long.class);
        m16924a(hashMap, hashMap2, Short.TYPE, Short.class);
        m16924a(hashMap, hashMap2, Void.TYPE, Void.class);
        f12337a = Collections.unmodifiableMap(hashMap);
        f12338b = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m16924a(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* renamed from: b */
    public static boolean m16923b(Type type) {
        return f12337a.containsKey(type);
    }

    /* renamed from: c */
    public static <T> Class<T> m16922c(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f12337a.get(C2839a.m16988b(cls));
        return cls2 == null ? cls : cls2;
    }
}
