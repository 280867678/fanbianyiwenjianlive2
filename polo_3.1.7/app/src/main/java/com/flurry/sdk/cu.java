package com.flurry.sdk;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class cu<K, V> {

    /* renamed from: a  reason: collision with root package name */
    public final Map<K, List<V>> f1821a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public int f1822b;

    public final List<V> a(K k, boolean z) {
        List<V> list = this.f1821a.get(k);
        if (z && list == null) {
            int i2 = this.f1822b;
            if (i2 > 0) {
                list = new ArrayList<>(i2);
            } else {
                list = new ArrayList();
            }
            this.f1821a.put(k, list);
        }
        return list;
    }

    public final void a(K k, V v) {
        if (k != null) {
            a((cu<K, V>) k, true).add(v);
        }
    }

    public final Collection<Map.Entry<K, V>> a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, List<V>> entry : this.f1821a.entrySet()) {
            for (V v : entry.getValue()) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry(entry.getKey(), v));
            }
        }
        return arrayList;
    }
}
