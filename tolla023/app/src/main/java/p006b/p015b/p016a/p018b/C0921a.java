package p006b.p015b.p016a.p018b;

import java.util.HashMap;
import java.util.Map;
import p006b.p015b.p016a.p018b.C0922b;

/* renamed from: b.b.a.b.a */
/* loaded from: classes.dex */
public class C0921a<K, V> extends C0922b<K, V> {

    /* renamed from: e */
    private HashMap<K, C0922b.C0925c<K, V>> f4838e = new HashMap<>();

    @Override // p006b.p015b.p016a.p018b.C0922b
    /* renamed from: c */
    protected C0922b.C0925c<K, V> mo23649c(K k) {
        return this.f4838e.get(k);
    }

    public boolean contains(K k) {
        return this.f4838e.containsKey(k);
    }

    @Override // p006b.p015b.p016a.p018b.C0922b
    /* renamed from: g */
    public V mo23645g(K k, V v) {
        C0922b.C0925c<K, V> mo23649c = mo23649c(k);
        if (mo23649c != null) {
            return mo23649c.f4844b;
        }
        this.f4838e.put(k, m23646f(k, v));
        return null;
    }

    @Override // p006b.p015b.p016a.p018b.C0922b
    /* renamed from: h */
    public V mo23644h(K k) {
        V v = (V) super.mo23644h(k);
        this.f4838e.remove(k);
        return v;
    }

    /* renamed from: i */
    public Map.Entry<K, V> m23651i(K k) {
        if (contains(k)) {
            return this.f4838e.get(k).f4846d;
        }
        return null;
    }
}
