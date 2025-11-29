package com.google.android.exoplayer2.util;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.ma */
/* loaded from: classes6.dex */
public final class C1634ma<K, V> {
    public final Map<K, List<V>> OooO00o = new HashMap();
    public int OooO0O0;

    public final Collection<Map.Entry<K, V>> OooO00o() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<K, List<V>> entry : this.OooO00o.entrySet()) {
            for (V v : entry.getValue()) {
                arrayList.add(new AbstractMap.SimpleImmutableEntry(entry.getKey(), v));
            }
        }
        return arrayList;
    }

    public final List<V> OooO0O0(K k, boolean z) {
        ArrayList arrayList;
        List<V> list = this.OooO00o.get(k);
        if (!z || list != null) {
            return list;
        }
        if (this.OooO0O0 > 0) {
            arrayList = new ArrayList(this.OooO0O0);
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = arrayList;
        this.OooO00o.put(k, arrayList2);
        return arrayList2;
    }

    public final void OooO0OO(K k, V v) {
        if (k != null) {
            OooO0O0(k, true).add(v);
        }
    }
}
