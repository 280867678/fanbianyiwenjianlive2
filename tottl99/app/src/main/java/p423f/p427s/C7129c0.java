package p423f.p427s;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p423f.C7108j;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.s.c0 */
/* loaded from: classes2.dex */
public class C7129c0 extends C7127b0 {
    /* renamed from: d */
    public static <K, V> Map<K, V> m30410d() {
        C7155w c7155w = C7155w.f26308a;
        Objects.requireNonNull(c7155w, "null cannot be cast to non-null type kotlin.collections.Map<K, V>");
        return c7155w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final <K, V> Map<K, V> m30411e(Map<K, ? extends V> map) {
        Map<K, V> m30410d;
        C7234l.m30617e(map, "$this$optimizeReadOnlyMap");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : C7127b0.m30408c(map);
        }
        m30410d = m30410d();
        return m30410d;
    }

    /* renamed from: f */
    public static final <K, V> void m30412f(Map<? super K, ? super V> map, Iterable<? extends C7108j<? extends K, ? extends V>> iterable) {
        C7234l.m30617e(map, "$this$putAll");
        C7234l.m30617e(iterable, "pairs");
        for (C7108j<? extends K, ? extends V> c7108j : iterable) {
            map.put((K) c7108j.mo24821a(), (V) c7108j.mo24822b());
        }
    }

    /* renamed from: g */
    public static <K, V> Map<K, V> m30413g(Iterable<? extends C7108j<? extends K, ? extends V>> iterable) {
        Map<K, V> m30410d;
        int m30406a;
        C7234l.m30617e(iterable, "$this$toMap");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                m30410d = m30410d();
                return m30410d;
            } else if (size == 1) {
                return C7127b0.m30407b(iterable instanceof List ? (C7108j<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
            } else {
                m30406a = C7127b0.m30406a(collection.size());
                return m30414h(iterable, new LinkedHashMap(m30406a));
            }
        }
        return m30411e(m30414h(iterable, new LinkedHashMap()));
    }

    /* renamed from: h */
    public static final <K, V, M extends Map<? super K, ? super V>> M m30414h(Iterable<? extends C7108j<? extends K, ? extends V>> iterable, M m) {
        C7234l.m30617e(iterable, "$this$toMap");
        C7234l.m30617e(m, "destination");
        m30412f(m, iterable);
        return m;
    }

    /* renamed from: i */
    public static <K, V> Map<K, V> m30415i(Map<? extends K, ? extends V> map) {
        Map<K, V> m30410d;
        Map<K, V> m30416j;
        C7234l.m30617e(map, "$this$toMap");
        int size = map.size();
        if (size == 0) {
            m30410d = m30410d();
            return m30410d;
        } else if (size == 1) {
            return C7127b0.m30408c(map);
        } else {
            m30416j = m30416j(map);
            return m30416j;
        }
    }

    /* renamed from: j */
    public static <K, V> Map<K, V> m30416j(Map<? extends K, ? extends V> map) {
        C7234l.m30617e(map, "$this$toMutableMap");
        return new LinkedHashMap(map);
    }
}
