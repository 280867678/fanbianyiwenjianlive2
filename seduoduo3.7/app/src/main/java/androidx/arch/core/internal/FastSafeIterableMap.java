package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import androidx.arch.core.internal.SafeIterableMap;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {

    /* renamed from: e */
    public HashMap<K, SafeIterableMap.Entry<K, V>> f1457e = new HashMap<>();

    @Override // androidx.arch.core.internal.SafeIterableMap
    /* renamed from: b */
    public SafeIterableMap.Entry<K, V> mo41556b(K k) {
        return this.f1457e.get(k);
    }

    /* renamed from: c */
    public Map.Entry<K, V> m41559c(K k) {
        if (contains(k)) {
            return this.f1457e.get(k).f1465d;
        }
        return null;
    }

    public boolean contains(K k) {
        return this.f1457e.containsKey(k);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public V remove(@NonNull K k) {
        V v = (V) super.remove(k);
        this.f1457e.remove(k);
        return v;
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    /* renamed from: b */
    public V mo41555b(@NonNull K k, @NonNull V v) {
        SafeIterableMap.Entry<K, V> b = mo41556b(k);
        if (b != null) {
            return b.f1463b;
        }
        this.f1457e.put(k, m41557a(k, v));
        return null;
    }
}
