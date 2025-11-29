package p006b.p015b.p016a.p018b;

import java.util.HashMap;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0896b;

/* renamed from: b.b.a.b.a */
/* loaded from: classes.dex */
public class C0895a<K, V> extends C0896b<K, V> {

    /* renamed from: e */
    private HashMap<K, C0896b.C0899c<K, V>> f4847e = new HashMap<>();

    @Override // p006b.p015b.p016a.p018b.C0896b
    /* renamed from: c */
    protected C0896b.C0899c<K, V> mo5225c(K k) {
        return this.f4847e.get(k);
    }

    public boolean contains(K k) {
        return this.f4847e.containsKey(k);
    }

    @Override // p006b.p015b.p016a.p018b.C0896b
    /* renamed from: g */
    public V mo5227g(K k, V v) {
        C0896b.C0899c<K, V> mo5225c = mo5225c(k);
        if (mo5225c != null) {
            return mo5225c.f4853b;
        }
        this.f4847e.put(k, mo5235f(k, v));
        return null;
    }

    @Override // p006b.p015b.p016a.p018b.C0896b
    /* renamed from: h */
    public V mo5228h(K k) {
        V v = (V) super.mo5228h(k);
        this.f4847e.remove(k);
        return v;
    }

    /* renamed from: i */
    public Map.Entry<K, V> mo5229i(K k) {
        if (contains(k)) {
            return this.f4847e.get(k).f4855d;
        }
        return null;
    }
}
