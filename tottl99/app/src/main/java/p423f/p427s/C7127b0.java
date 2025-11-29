package p423f.p427s;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Collections;
import java.util.Map;
import p423f.C7108j;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.s.b0 */
/* loaded from: classes2.dex */
public class C7127b0 extends C7121a0 {
    /* renamed from: a */
    public static int m30406a(int i) {
        return i < 0 ? i : i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : SubsamplingScaleImageView.TILE_SIZE_AUTO;
    }

    /* renamed from: b */
    public static final <K, V> Map<K, V> m30407b(C7108j<? extends K, ? extends V> c7108j) {
        C7234l.m30617e(c7108j, "pair");
        Map<K, V> singletonMap = Collections.singletonMap(c7108j.mo24823c(), c7108j.mo24824d());
        C7234l.m30616d(singletonMap, "java.util.Collections.si…(pair.first, pair.second)");
        return singletonMap;
    }

    /* renamed from: c */
    public static final <K, V> Map<K, V> m30408c(Map<? extends K, ? extends V> map) {
        C7234l.m30617e(map, "$this$toSingletonMap");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> singletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        C7234l.m30616d(singletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return singletonMap;
    }
}
