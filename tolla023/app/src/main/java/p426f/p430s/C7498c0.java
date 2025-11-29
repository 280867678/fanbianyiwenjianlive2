package p426f.p430s;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p426f.C7477j;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.s.c0 */
/* loaded from: classes2.dex */
public class C7498c0 extends C7496b0 {
    /* renamed from: d */
    public static <K, V> Map<K, V> m2180d() {
        C7524w c7524w = C7524w.f29915a;
        Objects.requireNonNull(c7524w, "null cannot be cast to non-null type kotlin.collections.Map<K, V>");
        return c7524w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final <K, V> Map<K, V> m2179e(Map<K, ? extends V> map) {
        Map<K, V> m2180d;
        C7603l.m1980e(map, "$this$optimizeReadOnlyMap");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : C7496b0.m2182c(map);
        }
        m2180d = m2180d();
        return m2180d;
    }

    /* renamed from: f */
    public static final <K, V> void m2178f(Map<? super K, ? super V> map, Iterable<? extends C7477j<? extends K, ? extends V>> iterable) {
        C7603l.m1980e(map, "$this$putAll");
        C7603l.m1980e(iterable, "pairs");
        for (C7477j<? extends K, ? extends V> c7477j : iterable) {
            map.put((K) c7477j.m2204a(), (V) c7477j.m2203b());
        }
    }

    /* renamed from: g */
    public static <K, V> Map<K, V> m2177g(Iterable<? extends C7477j<? extends K, ? extends V>> iterable) {
        Map<K, V> m2180d;
        int m2184a;
        C7603l.m1980e(iterable, "$this$toMap");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                m2180d = m2180d();
                return m2180d;
            } else if (size == 1) {
                return C7496b0.m2183b(iterable instanceof List ? (C7477j<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
            } else {
                m2184a = C7496b0.m2184a(collection.size());
                return m2176h(iterable, new LinkedHashMap(m2184a));
            }
        }
        return m2179e(m2176h(iterable, new LinkedHashMap()));
    }

    /* renamed from: h */
    public static final <K, V, M extends Map<? super K, ? super V>> M m2176h(Iterable<? extends C7477j<? extends K, ? extends V>> iterable, M m) {
        C7603l.m1980e(iterable, "$this$toMap");
        C7603l.m1980e(m, "destination");
        m2178f(m, iterable);
        return m;
    }

    /* renamed from: i */
    public static <K, V> Map<K, V> m2175i(Map<? extends K, ? extends V> map) {
        Map<K, V> m2180d;
        Map<K, V> m2174j;
        C7603l.m1980e(map, "$this$toMap");
        int size = map.size();
        if (size == 0) {
            m2180d = m2180d();
            return m2180d;
        } else if (size == 1) {
            return C7496b0.m2182c(map);
        } else {
            m2174j = m2174j(map);
            return m2174j;
        }
    }

    /* renamed from: j */
    public static <K, V> Map<K, V> m2174j(Map<? extends K, ? extends V> map) {
        C7603l.m1980e(map, "$this$toMutableMap");
        return new LinkedHashMap(map);
    }
}
