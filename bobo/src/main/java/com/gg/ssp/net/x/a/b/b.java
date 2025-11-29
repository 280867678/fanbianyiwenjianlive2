package com.gg.ssp.net.x.a.b;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DoubleKeyValueMap */
public class b<K1, K2, V> {
    private final ConcurrentHashMap<K1, ConcurrentHashMap<K2, V>> a = new ConcurrentHashMap<>();

    public void a(K1 k1, K2 k2, V v) {
        if (k1 != null && k2 != null && v != null) {
            if (this.a.containsKey(k1)) {
                ConcurrentHashMap<K2, V> concurrentHashMap = this.a.get(k1);
                if (concurrentHashMap != null) {
                    concurrentHashMap.put(k2, v);
                    return;
                }
                ConcurrentHashMap<K2, V> concurrentHashMap2 = new ConcurrentHashMap<>();
                concurrentHashMap2.put(k2, v);
                this.a.put(k1, concurrentHashMap2);
                return;
            }
            ConcurrentHashMap<K2, V> concurrentHashMap3 = new ConcurrentHashMap<>();
            concurrentHashMap3.put(k2, v);
            this.a.put(k1, concurrentHashMap3);
        }
    }

    public ConcurrentHashMap<K2, V> a(K1 k1) {
        return this.a.get(k1);
    }

    public void a(K1 k1, K2 k2) {
        ConcurrentHashMap<K2, V> concurrentHashMap = this.a.get(k1);
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(k2);
        }
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            this.a.remove(k1);
        }
    }
}
