package android.arch.p005a.p007b;

import android.arch.p005a.p007b.SafeIterableMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: android.arch.a.b.a */
/* loaded from: classes.dex */
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {

    /* renamed from: a */
    private HashMap<K, SafeIterableMap.C0005c<K, V>> f12a = new HashMap<>();

    @Override // android.arch.p005a.p007b.SafeIterableMap
    /* renamed from: a */
    protected SafeIterableMap.C0005c<K, V> mo26275a(K k) {
        return this.f12a.get(k);
    }

    @Override // android.arch.p005a.p007b.SafeIterableMap
    /* renamed from: a */
    public V mo26274a(K k, V v) {
        SafeIterableMap.C0005c<K, V> a = mo26275a((FastSafeIterableMap<K, V>) k);
        if (a != null) {
            return a.f18b;
        }
        this.f12a.put(k, m26271b(k, v));
        return null;
    }

    @Override // android.arch.p005a.p007b.SafeIterableMap
    /* renamed from: b */
    public V mo26272b(K k) {
        V v = (V) super.mo26272b(k);
        this.f12a.remove(k);
        return v;
    }

    /* renamed from: c */
    public boolean m26279c(K k) {
        return this.f12a.containsKey(k);
    }

    /* renamed from: d */
    public Map.Entry<K, V> m26278d(K k) {
        if (m26279c(k)) {
            return this.f12a.get(k).f20d;
        }
        return null;
    }
}
