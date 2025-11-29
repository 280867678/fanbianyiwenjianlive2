package com.google.gson.internal;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.gson.internal.j */
/* loaded from: classes2.dex */
public final class Primitives {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f25574a;

    /* renamed from: b */
    private static final Map<Class<?>, Class<?>> f25575b;

    private Primitives() {
        throw new UnsupportedOperationException();
    }

    static {
        HashMap hashMap = new HashMap(16);
        HashMap hashMap2 = new HashMap(16);
        m16142a(hashMap, hashMap2, Boolean.TYPE, Boolean.class);
        m16142a(hashMap, hashMap2, Byte.TYPE, Byte.class);
        m16142a(hashMap, hashMap2, Character.TYPE, Character.class);
        m16142a(hashMap, hashMap2, Double.TYPE, Double.class);
        m16142a(hashMap, hashMap2, Float.TYPE, Float.class);
        m16142a(hashMap, hashMap2, Integer.TYPE, Integer.class);
        m16142a(hashMap, hashMap2, Long.TYPE, Long.class);
        m16142a(hashMap, hashMap2, Short.TYPE, Short.class);
        m16142a(hashMap, hashMap2, Void.TYPE, Void.class);
        f25574a = Collections.unmodifiableMap(hashMap);
        f25575b = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m16142a(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* renamed from: a */
    public static boolean m16143a(Type type) {
        return f25574a.containsKey(type);
    }

    /* renamed from: b */
    public static boolean m16140b(Type type) {
        return f25575b.containsKey(C$Gson$Preconditions.m16315a(type));
    }

    /* renamed from: a */
    public static <T> Class<T> m16144a(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f25574a.get(C$Gson$Preconditions.m16315a(cls));
        return cls2 == null ? cls : cls2;
    }

    /* renamed from: b */
    public static <T> Class<T> m16141b(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f25575b.get(C$Gson$Preconditions.m16315a(cls));
        return cls2 == null ? cls : cls2;
    }
}
