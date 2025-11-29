package tencent.p550r;

import java.util.HashMap;
import tencent.p550r.SafeIterableMap;

/* renamed from: tencent.r.a */
/* loaded from: classes.dex */
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {

    /* renamed from: e */
    public HashMap<K, SafeIterableMap.C4720c<K, V>> f18433e = new HashMap<>();

    public boolean contains(K k) {
        return this.f18433e.containsKey(k);
    }

    @Override // tencent.p550r.SafeIterableMap
    /* renamed from: f */
    public SafeIterableMap.C4720c<K, V> mo4467f(K k) {
        return this.f18433e.get(k);
    }

    @Override // tencent.p550r.SafeIterableMap
    /* renamed from: i */
    public V mo4464i(K k, V v) {
        SafeIterableMap.C4720c<K, V> cVar = this.f18433e.get(k);
        if (cVar != null) {
            return cVar.f18439b;
        }
        this.f18433e.put(k, m4465h(k, v));
        return null;
    }

    @Override // tencent.p550r.SafeIterableMap
    /* renamed from: j */
    public V mo4463j(K k) {
        V v = (V) super.mo4463j(k);
        this.f18433e.remove(k);
        return v;
    }
}
