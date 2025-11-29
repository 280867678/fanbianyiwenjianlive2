package com.google.common.primitives;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class Primitives {

    /* renamed from: a */
    public static final Map<Class<?>, Class<?>> f26282a;

    /* renamed from: b */
    public static final Map<Class<?>, Class<?>> f26283b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(16);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(16);
        m17101a(linkedHashMap, linkedHashMap2, Boolean.TYPE, Boolean.class);
        m17101a(linkedHashMap, linkedHashMap2, Byte.TYPE, Byte.class);
        m17101a(linkedHashMap, linkedHashMap2, Character.TYPE, Character.class);
        m17101a(linkedHashMap, linkedHashMap2, Double.TYPE, Double.class);
        m17101a(linkedHashMap, linkedHashMap2, Float.TYPE, Float.class);
        m17101a(linkedHashMap, linkedHashMap2, Integer.TYPE, Integer.class);
        m17101a(linkedHashMap, linkedHashMap2, Long.TYPE, Long.class);
        m17101a(linkedHashMap, linkedHashMap2, Short.TYPE, Short.class);
        m17101a(linkedHashMap, linkedHashMap2, Void.TYPE, Void.class);
        f26282a = Collections.unmodifiableMap(linkedHashMap);
        f26283b = Collections.unmodifiableMap(linkedHashMap2);
    }

    /* renamed from: a */
    public static void m17101a(Map<Class<?>, Class<?>> map, Map<Class<?>, Class<?>> map2, Class<?> cls, Class<?> cls2) {
        map.put(cls, cls2);
        map2.put(cls2, cls);
    }

    /* renamed from: a */
    public static <T> Class<T> m17102a(Class<T> cls) {
        Preconditions.m19035a(cls);
        Class<T> cls2 = (Class<T>) f26282a.get(cls);
        return cls2 == null ? cls : cls2;
    }
}
