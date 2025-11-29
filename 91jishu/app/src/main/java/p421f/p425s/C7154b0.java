package p421f.p425s;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Collections;
import java.util.Map;
import p421f.C7135j;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.s.b0 */
/* loaded from: classes2.dex */
public class C7154b0 extends C7148a0 {
    /* renamed from: a */
    public static int m2060a(int i) {
        return i < 0 ? i : i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : SubsamplingScaleImageView.TILE_SIZE_AUTO;
    }

    /* renamed from: b */
    public static final <K, V> Map<K, V> m2059b(C7135j<? extends K, ? extends V> c7135j) {
        C7261l.m1863e(c7135j, "pair");
        Map<K, V> singletonMap = Collections.singletonMap(c7135j.m2078c(), c7135j.m2077d());
        C7261l.m1864d(singletonMap, "java.util.Collections.si…(pair.first, pair.second)");
        return singletonMap;
    }

    /* renamed from: c */
    public static final <K, V> Map<K, V> m2058c(Map<? extends K, ? extends V> map) {
        C7261l.m1863e(map, "$this$toSingletonMap");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> singletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        C7261l.m1864d(singletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return singletonMap;
    }
}
