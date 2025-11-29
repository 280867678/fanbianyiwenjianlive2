package p063c.p064a.p065a.p066a.p067a;

import java.util.TreeMap;

/* renamed from: c.a.a.a.a.a */
/* loaded from: classes.dex */
public class C1365a<K, V> extends TreeMap<K, V> {

    /* renamed from: a */
    private String f6427a;

    public C1365a(String str) {
        this.f6427a = str;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (!containsKey(k)) {
            return (V) super.put(k, v);
        }
        throw new RuntimeException(String.format(this.f6427a, k));
    }
}
