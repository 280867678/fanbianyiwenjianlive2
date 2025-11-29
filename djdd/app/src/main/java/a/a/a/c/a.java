package a.a.a.c;

import a.a.a.c.b;
import a.b.a.g0;
import a.b.a.o0;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FastSafeIterableMap.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* renamed from: e  reason: collision with root package name */
    private HashMap<K, b.d<K, V>> f96e = new HashMap<>();

    @Override // a.a.a.c.b
    protected b.d<K, V> a(K k2) {
        return this.f96e.get(k2);
    }

    @Override // a.a.a.c.b
    public V b(@g0 K k2, @g0 V v) {
        b.d<K, V> a2 = a((a<K, V>) k2);
        if (a2 != null) {
            return a2.f102b;
        }
        this.f96e.put(k2, a(k2, v));
        return null;
    }

    public boolean contains(K k2) {
        return this.f96e.containsKey(k2);
    }

    @Override // a.a.a.c.b
    public V remove(@g0 K k2) {
        V v = (V) super.remove(k2);
        this.f96e.remove(k2);
        return v;
    }

    public Map.Entry<K, V> b(K k2) {
        if (contains(k2)) {
            return this.f96e.get(k2).f104d;
        }
        return null;
    }
}
