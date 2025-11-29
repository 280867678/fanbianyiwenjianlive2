package com.blankj.utilcode.util;

import android.util.Pair;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: MapUtils.java */
/* loaded from: classes.dex */
public class h0 {

    /* compiled from: MapUtils.java */
    /* loaded from: classes.dex */
    static class a implements b<K1, V1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f3588a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f3589b;

        a(c cVar, Map map) {
            this.f3588a = cVar;
            this.f3589b = map;
        }

        @Override // com.blankj.utilcode.util.h0.b
        public void a(K1 k1, V1 v1) {
            Pair a2 = this.f3588a.a(k1, v1);
            this.f3589b.put(a2.first, a2.second);
        }
    }

    /* compiled from: MapUtils.java */
    /* loaded from: classes.dex */
    public interface b<K, V> {
        void a(K k, V v);
    }

    /* compiled from: MapUtils.java */
    /* loaded from: classes.dex */
    public interface c<K1, V1, K2, V2> {
        Pair<K2, V2> a(K1 k1, V1 v1);
    }

    private h0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    public static <K, V> HashMap<K, V> a(Pair<K, V>... pairArr) {
        HashMap<K, V> hashMap = (HashMap<K, V>) new HashMap();
        if (!(pairArr == null || pairArr.length == 0)) {
            for (Pair<K, V> pair : pairArr) {
                if (pair != null) {
                    hashMap.put(pair.first, pair.second);
                }
            }
        }
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    public static <K, V> Hashtable<K, V> b(Pair<K, V>... pairArr) {
        Hashtable<K, V> hashtable = (Hashtable<K, V>) new Hashtable();
        if (!(pairArr == null || pairArr.length == 0)) {
            for (Pair<K, V> pair : pairArr) {
                if (pair != null) {
                    hashtable.put(pair.first, pair.second);
                }
            }
        }
        return hashtable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    public static <K, V> LinkedHashMap<K, V> c(Pair<K, V>... pairArr) {
        LinkedHashMap<K, V> linkedHashMap = (LinkedHashMap<K, V>) new LinkedHashMap();
        if (!(pairArr == null || pairArr.length == 0)) {
            for (Pair<K, V> pair : pairArr) {
                if (pair != null) {
                    linkedHashMap.put(pair.first, pair.second);
                }
            }
        }
        return linkedHashMap;
    }

    @SafeVarargs
    public static <K, V> Map<K, V> d(Pair<K, V>... pairArr) {
        return Collections.unmodifiableMap(a(pairArr));
    }

    public static String d(Map map) {
        return map == null ? "null" : map.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    public static <K, V> TreeMap<K, V> a(Comparator<K> comparator, Pair<K, V>... pairArr) {
        if (comparator != null) {
            TreeMap<K, V> treeMap = (TreeMap<K, V>) new TreeMap(comparator);
            if (!(pairArr == null || pairArr.length == 0)) {
                for (Pair<K, V> pair : pairArr) {
                    if (pair != null) {
                        treeMap.put(pair.first, pair.second);
                    }
                }
            }
            return treeMap;
        }
        throw new IllegalArgumentException("comparator must not be null");
    }

    public static boolean b(Map map) {
        return !a(map);
    }

    public static int c(Map map) {
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public static boolean a(Map map) {
        return map == null || map.size() == 0;
    }

    public static <K, V> void a(Map<K, V> map, b<K, V> bVar) {
        if (!(map == null || bVar == null)) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                bVar.a(entry.getKey(), entry.getValue());
            }
        }
    }

    public static <K1, V1, K2, V2> Map<K2, V2> a(Map<K1, V1> map, c<K1, V1, K2, V2> cVar) {
        if (!(map == null || cVar == null)) {
            try {
                Map<K2, V2> map2 = (Map) map.getClass().newInstance();
                a(map, new a(cVar, map2));
                return map2;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }
}
