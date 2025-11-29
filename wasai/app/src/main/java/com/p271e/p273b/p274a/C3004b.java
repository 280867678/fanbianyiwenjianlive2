package com.p271e.p273b.p274a;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Internal.java */
/* renamed from: com.e.b.a.b */
/* loaded from: classes.dex */
public final class C3004b {
    /* renamed from: a */
    public static int m10036a(Object obj, Object obj2, Object obj3) {
        int i = 1;
        int i2 = (obj != null ? 1 : 0) + (obj2 != null ? 1 : 0);
        if (obj3 == null) {
            i = 0;
        }
        return i2 + i;
    }

    /* renamed from: a */
    public static <T> List<T> m10038a() {
        return new MutableOnWriteList(Collections.emptyList());
    }

    /* renamed from: b */
    public static <K, V> Map<K, V> m10033b() {
        return new LinkedHashMap();
    }

    /* renamed from: a */
    public static <T> List<T> m10035a(String str, List<T> list) {
        if (list != null) {
            if (list instanceof MutableOnWriteList) {
                list = ((MutableOnWriteList) list).f14818a;
            }
            if (list == Collections.emptyList() || (list instanceof ImmutableList)) {
                return list;
            }
            ImmutableList aVar = new ImmutableList(list);
            if (!aVar.contains(null)) {
                return aVar;
            }
            throw new IllegalArgumentException(str + ".contains(null)");
        }
        throw new NullPointerException(str + " == null");
    }

    /* renamed from: a */
    public static <K, V> Map<K, V> m10034a(String str, Map<K, V> map) {
        if (map == null) {
            throw new NullPointerException(str + " == null");
        } else if (map.isEmpty()) {
            return Collections.emptyMap();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            if (linkedHashMap.containsKey(null)) {
                throw new IllegalArgumentException(str + ".containsKey(null)");
            } else if (!linkedHashMap.containsValue(null)) {
                return Collections.unmodifiableMap(linkedHashMap);
            } else {
                throw new IllegalArgumentException(str + ".containsValue(null)");
            }
        }
    }

    /* renamed from: a */
    public static boolean m10037a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
