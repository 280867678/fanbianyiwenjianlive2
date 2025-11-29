package com.google.gson.internal;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.gson.internal.j */
/* loaded from: classes.dex */
public final class Primitives {

    /* renamed from: a */
    private static final Map<Class<?>, Class<?>> f23548a;

    /* renamed from: b */
    private static final Map<Class<?>, Class<?>> f23549b;

    private Primitives() {
        throw new UnsupportedOperationException();
    }

    static {
        HashMap hashMap = new HashMap(16);
        HashMap hashMap2 = new HashMap(16);
        m13557a(hashMap, hashMap2, Boolean.TYPE, Boolean.class);
        m13557a(hashMap, hashMap2, Byte.TYPE, Byte.class);
        m13557a(hashMap, hashMap2, Character.TYPE, Character.class);
        m13557a(hashMap, hashMap2, Double.TYPE, Double.class);
        m13557a(hashMap, hashMap2, Float.TYPE, Float.class);
        m13557a(hashMap, hashMap2, Integer.TYPE, Integer.class);
        m13557a(hashMap, hashMap2, Long.TYPE, Long.class);
        m13557a(hashMap, hashMap2, Short.TYPE, Short.class);
        m13557a(hashMap, hashMap2, Void.TYPE, Void.class);
        f23548a = Collections.unmodifiableMap(hashMap);
        f23549b = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m13557a(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* renamed from: a */
    public static boolean m13558a(Type type) {
        return f23548a.containsKey(type);
    }

    /* renamed from: b */
    public static boolean m13555b(Type type) {
        return f23549b.containsKey(C$Gson$Preconditions.m13730a(type));
    }

    /* renamed from: a */
    public static <T> Class<T> m13559a(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f23548a.get(C$Gson$Preconditions.m13730a(cls));
        return cls2 == null ? cls : cls2;
    }

    /* renamed from: b */
    public static <T> Class<T> m13556b(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f23549b.get(C$Gson$Preconditions.m13730a(cls));
        return cls2 == null ? cls : cls2;
    }
}
