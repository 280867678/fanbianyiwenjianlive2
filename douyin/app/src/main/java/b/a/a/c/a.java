package b.a.a.c;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import b.a.a.c.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FastSafeIterableMap.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class a<K, V> extends b<K, V> {
    private HashMap<K, b.c<K, V>> s0 = new HashMap<>();

    @Override // b.a.a.c.b
    protected b.c<K, V> a(K k) {
        return this.s0.get(k);
    }

    @Override // b.a.a.c.b
    public V b(@NonNull K k, @NonNull V v) {
        b.c<K, V> a2 = a(k);
        if (a2 != null) {
            return a2.p0;
        }
        this.s0.put(k, a(k, v));
        return null;
    }

    public boolean contains(K k) {
        return this.s0.containsKey(k);
    }

    @Override // b.a.a.c.b
    public V remove(@NonNull K k) {
        V v = (V) super.remove(k);
        this.s0.remove(k);
        return v;
    }

    public Map.Entry<K, V> b(K k) {
        if (contains(k)) {
            return this.s0.get(k).r0;
        }
        return null;
    }
}
