package com.google.android.exoplayer2.util;

import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.google.android.exoplayer2.util.w7 */
/* loaded from: classes6.dex */
public abstract class AbstractC1992w7 {
    public abstract void load(Map<?, ?> map);

    public void put(String str, C2065y7 y7Var, Map<String, Map<String, C2065y7>> map) {
        Map<String, C2065y7> map2 = map.get("RegexRouter");
        if (map2 == null) {
            map2 = new ConcurrentHashMap<>();
            map.put("RegexRouter", map2);
        }
        map2.put(str, y7Var);
    }

    public void put(Class<?> cls, C2065y7 y7Var, Map<Class<?>, Set<C2065y7>> map) {
        Set<C2065y7> set = map.get(cls);
        if (set == null) {
            set = Collections.newSetFromMap(new ConcurrentHashMap());
            map.put(cls, set);
        }
        set.add(y7Var);
    }
}
