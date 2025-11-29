package com.blankj.utilcode.util;

import android.util.Pair;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.blankj.utilcode.util.ag */
/* loaded from: classes.dex */
public class MapUtils {

    /* compiled from: MapUtils.java */
    /* renamed from: com.blankj.utilcode.util.ag$a */
    /* loaded from: classes.dex */
    public interface AbstractC1915a<K, V> {
        /* renamed from: a */
        void mo30745a(K k, V v);
    }

    /* compiled from: MapUtils.java */
    /* renamed from: com.blankj.utilcode.util.ag$b */
    /* loaded from: classes.dex */
    public interface AbstractC1916b<K1, V1, K2, V2> {
        /* renamed from: a */
        Pair<K2, V2> m30744a(K1 k1, V1 v1);
    }

    private MapUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @SafeVarargs
    /* renamed from: a */
    public static <K, V> Map<K, V> m30752a(Pair<K, V>... pairArr) {
        return Collections.unmodifiableMap(m30750b(pairArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    /* renamed from: b */
    public static <K, V> HashMap<K, V> m30750b(Pair<K, V>... pairArr) {
        HashMap<K, V> hashMap = (HashMap<K, V>) new HashMap();
        if (pairArr == null || pairArr.length == 0) {
            return hashMap;
        }
        for (Pair<K, V> pair : pairArr) {
            if (pair != null) {
                hashMap.put(pair.first, pair.second);
            }
        }
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    /* renamed from: c */
    public static <K, V> LinkedHashMap<K, V> m30748c(Pair<K, V>... pairArr) {
        LinkedHashMap<K, V> linkedHashMap = (LinkedHashMap<K, V>) new LinkedHashMap();
        if (pairArr == null || pairArr.length == 0) {
            return linkedHashMap;
        }
        for (Pair<K, V> pair : pairArr) {
            if (pair != null) {
                linkedHashMap.put(pair.first, pair.second);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    /* renamed from: a */
    public static <K, V> TreeMap<K, V> m30756a(Comparator<K> comparator, Pair<K, V>... pairArr) {
        if (comparator != null) {
            TreeMap<K, V> treeMap = (TreeMap<K, V>) new TreeMap(comparator);
            if (pairArr == null || pairArr.length == 0) {
                return treeMap;
            }
            for (Pair<K, V> pair : pairArr) {
                if (pair != null) {
                    treeMap.put(pair.first, pair.second);
                }
            }
            return treeMap;
        }
        throw new IllegalArgumentException("comparator must not be null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    /* renamed from: d */
    public static <K, V> Hashtable<K, V> m30746d(Pair<K, V>... pairArr) {
        Hashtable<K, V> hashtable = (Hashtable<K, V>) new Hashtable();
        if (pairArr == null || pairArr.length == 0) {
            return hashtable;
        }
        for (Pair<K, V> pair : pairArr) {
            if (pair != null) {
                hashtable.put(pair.first, pair.second);
            }
        }
        return hashtable;
    }

    /* renamed from: a */
    public static boolean m30755a(Map map) {
        return map == null || map.size() == 0;
    }

    /* renamed from: b */
    public static boolean m30751b(Map map) {
        return !m30755a(map);
    }

    /* renamed from: c */
    public static int m30749c(Map map) {
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: a */
    public static <K, V> void m30754a(Map<K, V> map, AbstractC1915a<K, V> aVar) {
        if (!(map == null || aVar == null)) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                aVar.mo30745a(entry.getKey(), entry.getValue());
            }
        }
    }

    /* renamed from: a */
    public static <K1, V1, K2, V2> Map<K2, V2> m30753a(Map<K1, V1> map, final AbstractC1916b<K1, V1, K2, V2> bVar) {
        if (map == null || bVar == null) {
            return null;
        }
        try {
            final Map<K2, V2> map2 = (Map) map.getClass().newInstance();
            m30754a(map, new AbstractC1915a<K1, V1>() { // from class: com.blankj.utilcode.util.ag.1
                @Override // com.blankj.utilcode.util.MapUtils.AbstractC1915a
                /* renamed from: a */
                public void mo30745a(K1 k1, V1 v1) {
                    Pair a = AbstractC1916b.this.m30744a(k1, v1);
                    map2.put(a.first, a.second);
                }
            });
            return map2;
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static String m30747d(Map map) {
        return map == null ? "null" : map.toString();
    }
}
