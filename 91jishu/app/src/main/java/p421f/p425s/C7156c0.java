package p421f.p425s;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p421f.C7135j;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.s.c0 */
/* loaded from: classes2.dex */
public class C7156c0 extends C7154b0 {
    /* renamed from: d */
    public static <K, V> Map<K, V> m2056d() {
        C7182w c7182w = C7182w.f29157a;
        Objects.requireNonNull(c7182w, "null cannot be cast to non-null type kotlin.collections.Map<K, V>");
        return c7182w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final <K, V> Map<K, V> m2055e(Map<K, ? extends V> map) {
        Map<K, V> m2056d;
        C7261l.m1863e(map, "$this$optimizeReadOnlyMap");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : C7154b0.m2058c(map);
        }
        m2056d = m2056d();
        return m2056d;
    }

    /* renamed from: f */
    public static final <K, V> void m2054f(Map<? super K, ? super V> map, Iterable<? extends C7135j<? extends K, ? extends V>> iterable) {
        C7261l.m1863e(map, "$this$putAll");
        C7261l.m1863e(iterable, "pairs");
        for (C7135j<? extends K, ? extends V> c7135j : iterable) {
            map.put((K) c7135j.m2080a(), (V) c7135j.m2079b());
        }
    }

    /* renamed from: g */
    public static <K, V> Map<K, V> m2053g(Iterable<? extends C7135j<? extends K, ? extends V>> iterable) {
        Map<K, V> m2056d;
        int m2060a;
        C7261l.m1863e(iterable, "$this$toMap");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                m2056d = m2056d();
                return m2056d;
            } else if (size == 1) {
                return C7154b0.m2059b(iterable instanceof List ? (C7135j<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
            } else {
                m2060a = C7154b0.m2060a(collection.size());
                return m2052h(iterable, new LinkedHashMap(m2060a));
            }
        }
        return m2055e(m2052h(iterable, new LinkedHashMap()));
    }

    /* renamed from: h */
    public static final <K, V, M extends Map<? super K, ? super V>> M m2052h(Iterable<? extends C7135j<? extends K, ? extends V>> iterable, M m) {
        C7261l.m1863e(iterable, "$this$toMap");
        C7261l.m1863e(m, "destination");
        m2054f(m, iterable);
        return m;
    }

    /* renamed from: i */
    public static <K, V> Map<K, V> m2051i(Map<? extends K, ? extends V> map) {
        Map<K, V> m2056d;
        Map<K, V> m2050j;
        C7261l.m1863e(map, "$this$toMap");
        int size = map.size();
        if (size == 0) {
            m2056d = m2056d();
            return m2056d;
        } else if (size == 1) {
            return C7154b0.m2058c(map);
        } else {
            m2050j = m2050j(map);
            return m2050j;
        }
    }

    /* renamed from: j */
    public static <K, V> Map<K, V> m2050j(Map<? extends K, ? extends V> map) {
        C7261l.m1863e(map, "$this$toMutableMap");
        return new LinkedHashMap(map);
    }
}
