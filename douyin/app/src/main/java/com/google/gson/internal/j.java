package com.google.gson.internal;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Primitives.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f7233a;

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f7234b;

    static {
        HashMap hashMap = new HashMap(16);
        HashMap hashMap2 = new HashMap(16);
        a(hashMap, hashMap2, Boolean.TYPE, Boolean.class);
        a(hashMap, hashMap2, Byte.TYPE, Byte.class);
        a(hashMap, hashMap2, Character.TYPE, Character.class);
        a(hashMap, hashMap2, Double.TYPE, Double.class);
        a(hashMap, hashMap2, Float.TYPE, Float.class);
        a(hashMap, hashMap2, Integer.TYPE, Integer.class);
        a(hashMap, hashMap2, Long.TYPE, Long.class);
        a(hashMap, hashMap2, Short.TYPE, Short.class);
        a(hashMap, hashMap2, Void.TYPE, Void.class);
        f7233a = Collections.unmodifiableMap(hashMap);
        f7234b = Collections.unmodifiableMap(hashMap2);
    }

    private j() {
        throw new UnsupportedOperationException();
    }

    private static void a(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    public static boolean b(Type type) {
        return f7234b.containsKey(a.a(type));
    }

    public static boolean a(Type type) {
        return f7233a.containsKey(type);
    }

    public static <T> Class<T> a(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f7234b.get(a.a(cls));
        return cls2 == null ? cls : cls2;
    }

    public static <T> Class<T> b(Class<T> cls) {
        Class<T> cls2 = (Class<T>) f7233a.get(a.a(cls));
        return cls2 == null ? cls : cls2;
    }
}
