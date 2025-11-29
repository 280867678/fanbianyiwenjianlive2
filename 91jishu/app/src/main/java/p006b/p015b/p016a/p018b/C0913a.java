package p006b.p015b.p016a.p018b;

import java.util.HashMap;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0914b;

/* renamed from: b.b.a.b.a */
/* loaded from: classes.dex */
public class C0913a<K, V> extends C0914b<K, V> {

    /* renamed from: e */
    private HashMap<K, C0914b.C0917c<K, V>> f4853e = new HashMap<>();

    @Override // p006b.p015b.p016a.p018b.C0914b
    /* renamed from: c */
    protected C0914b.C0917c<K, V> mo22604c(K k) {
        return this.f4853e.get(k);
    }

    public boolean contains(K k) {
        return this.f4853e.containsKey(k);
    }

    @Override // p006b.p015b.p016a.p018b.C0914b
    /* renamed from: g */
    public V mo22600g(K k, V v) {
        C0914b.C0917c<K, V> mo22604c = mo22604c(k);
        if (mo22604c != null) {
            return mo22604c.f4859b;
        }
        this.f4853e.put(k, m22601f(k, v));
        return null;
    }

    @Override // p006b.p015b.p016a.p018b.C0914b
    /* renamed from: h */
    public V mo22599h(K k) {
        V v = (V) super.mo22599h(k);
        this.f4853e.remove(k);
        return v;
    }

    /* renamed from: i */
    public Map.Entry<K, V> m22606i(K k) {
        if (contains(k)) {
            return this.f4853e.get(k).f4861d;
        }
        return null;
    }
}
