package com.flurry.sdk;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.flurry.sdk.cu */
/* loaded from: classes.dex */
public final class C1141cu<K, V> {

    /* renamed from: a */
    public final Map<K, List<V>> f2603a = new HashMap();

    /* renamed from: b */
    public int f2604b;

    /* renamed from: a */
    public final List<V> m19619a(K k, boolean z) {
        List<V> list = this.f2603a.get(k);
        if (z && list == null) {
            int i = this.f2604b;
            if (i > 0) {
                list = new ArrayList<>(i);
            } else {
                list = new ArrayList();
            }
            this.f2603a.put(k, list);
        }
        return list;
    }

    /* renamed from: a */
    public final void m19620a(K k, V v) {
        if (k != null) {
            m19619a((C1141cu<K, V>) k, true).add(v);
        }
    }

    /* renamed from: a */
    public final Collection<Map.Entry<K, V>> m19621a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, List<V>> entry : this.f2603a.entrySet()) {
            for (V v : entry.getValue()) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry(entry.getKey(), v));
            }
        }
        return arrayList;
    }
}
