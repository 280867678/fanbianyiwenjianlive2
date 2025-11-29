package p426f.p430s;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Collections;
import java.util.Map;
import p426f.C7477j;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.s.b0 */
/* loaded from: classes2.dex */
public class C7496b0 extends C7490a0 {
    /* renamed from: a */
    public static int m2184a(int i) {
        return i < 0 ? i : i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : SubsamplingScaleImageView.TILE_SIZE_AUTO;
    }

    /* renamed from: b */
    public static final <K, V> Map<K, V> m2183b(C7477j<? extends K, ? extends V> c7477j) {
        C7603l.m1980e(c7477j, "pair");
        Map<K, V> singletonMap = Collections.singletonMap(c7477j.m2202c(), c7477j.m2201d());
        C7603l.m1981d(singletonMap, "java.util.Collections.si…(pair.first, pair.second)");
        return singletonMap;
    }

    /* renamed from: c */
    public static final <K, V> Map<K, V> m2182c(Map<? extends K, ? extends V> map) {
        C7603l.m1980e(map, "$this$toSingletonMap");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> singletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        C7603l.m1981d(singletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return singletonMap;
    }
}
