package com.google.android.exoplayer2.util;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.au */
/* loaded from: classes5.dex */
public class C1225au extends C2123zt {
    public static final <K, V> Map<K, V> OooO(Iterable<? extends C1795qs<? extends K, ? extends V>> iterable) {
        C1907tw.OooO0o0(iterable, "$this$toMap");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return OooO0Oo();
            }
            if (size != 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(C2123zt.OooO00o(collection.size()));
                OooOO0(iterable, linkedHashMap);
                return linkedHashMap;
            }
            return C2123zt.OooO0O0(iterable instanceof List ? (C1795qs<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        OooOO0(iterable, linkedHashMap2);
        return OooO0o(linkedHashMap2);
    }

    public static final <K, V> Map<K, V> OooO0Oo() {
        C1940ut utVar = C1940ut.OooO0Oo;
        if (utVar != null) {
            return utVar;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<K, V>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> OooO0o(Map<K, ? extends V> map) {
        C1907tw.OooO0o0(map, "$this$optimizeReadOnlyMap");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : C2123zt.OooO0OO(map);
        }
        return OooO0Oo();
    }

    public static final <K, V> Map<K, V> OooO0o0(C1795qs<? extends K, ? extends V>... qsVarArr) {
        C1907tw.OooO0o0(qsVarArr, "pairs");
        if (qsVarArr.length <= 0) {
            return OooO0Oo();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C2123zt.OooO00o(qsVarArr.length));
        OooOO0o(qsVarArr, linkedHashMap);
        return linkedHashMap;
    }

    public static final <K, V> void OooO0oO(Map<? super K, ? super V> map, Iterable<? extends C1795qs<? extends K, ? extends V>> iterable) {
        C1907tw.OooO0o0(map, "$this$putAll");
        C1907tw.OooO0o0(iterable, "pairs");
        for (C1795qs<? extends K, ? extends V> qsVar : iterable) {
            map.put((K) qsVar.OooO00o(), (V) qsVar.OooO0O0());
        }
    }

    public static final <K, V> void OooO0oo(Map<? super K, ? super V> map, C1795qs<? extends K, ? extends V>[] qsVarArr) {
        C1907tw.OooO0o0(map, "$this$putAll");
        C1907tw.OooO0o0(qsVarArr, "pairs");
        for (C1795qs<? extends K, ? extends V> qsVar : qsVarArr) {
            map.put((K) qsVar.OooO00o(), (V) qsVar.OooO0O0());
        }
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M OooOO0(Iterable<? extends C1795qs<? extends K, ? extends V>> iterable, M m) {
        C1907tw.OooO0o0(iterable, "$this$toMap");
        C1907tw.OooO0o0(m, "destination");
        OooO0oO(m, iterable);
        return m;
    }

    public static final <K, V> Map<K, V> OooOO0O(Map<? extends K, ? extends V> map) {
        C1907tw.OooO0o0(map, "$this$toMap");
        int size = map.size();
        if (size == 0) {
            return OooO0Oo();
        }
        if (size != 1) {
            return OooOOO0(map);
        }
        return C2123zt.OooO0OO(map);
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M OooOO0o(C1795qs<? extends K, ? extends V>[] qsVarArr, M m) {
        C1907tw.OooO0o0(qsVarArr, "$this$toMap");
        C1907tw.OooO0o0(m, "destination");
        OooO0oo(m, qsVarArr);
        return m;
    }

    public static final <K, V> Map<K, V> OooOOO0(Map<? extends K, ? extends V> map) {
        C1907tw.OooO0o0(map, "$this$toMutableMap");
        return new LinkedHashMap(map);
    }
}
