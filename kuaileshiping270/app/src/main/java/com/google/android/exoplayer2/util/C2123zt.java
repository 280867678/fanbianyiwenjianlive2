package com.google.android.exoplayer2.util;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.zt */
/* loaded from: classes5.dex */
public class C2123zt extends C2087yt {
    public static final int OooO00o(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final <K, V> Map<K, V> OooO0O0(C1795qs<? extends K, ? extends V> qsVar) {
        C1907tw.OooO0o0(qsVar, "pair");
        Map<K, V> singletonMap = Collections.singletonMap(qsVar.OooO0OO(), qsVar.OooO0Oo());
        C1907tw.OooO0Oo(singletonMap, "java.util.Collections.si…(pair.first, pair.second)");
        return singletonMap;
    }

    public static final <K, V> Map<K, V> OooO0OO(Map<? extends K, ? extends V> map) {
        C1907tw.OooO0o0(map, "$this$toSingletonMap");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> singletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        C1907tw.OooO0Oo(singletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return singletonMap;
    }
}
