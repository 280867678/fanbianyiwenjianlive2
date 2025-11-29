package tencent.p740x3;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: tencent.x3.h1 */
/* loaded from: classes.dex */
public final class C6432h1<K, V> {

    /* renamed from: a */
    public final Map<K, List<V>> f24265a = new HashMap();

    /* renamed from: a */
    public final Collection<Map.Entry<K, V>> m1596a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, List<V>> entry : this.f24265a.entrySet()) {
            for (V v : entry.getValue()) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry(entry.getKey(), v));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public final List<V> m1595b(K k, boolean z) {
        List<V> list = this.f24265a.get(k);
        if (!z || list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.f24265a.put(k, arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public final void m1594c(K k, V v) {
        if (k != null) {
            m1595b(k, true).add(v);
        }
    }
}
