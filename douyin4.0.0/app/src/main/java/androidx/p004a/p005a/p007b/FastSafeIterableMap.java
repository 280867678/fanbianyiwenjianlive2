package androidx.p004a.p005a.p007b;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p004a.p005a.p007b.SafeIterableMap;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.a.a.b.a */
/* loaded from: classes.dex */
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {

    /* renamed from: b */
    private HashMap<K, SafeIterableMap.C0046c<K, V>> f20b = new HashMap<>();

    @Override // androidx.p004a.p005a.p007b.SafeIterableMap
    /* renamed from: a */
    protected SafeIterableMap.C0046c<K, V> mo43865a(K k) {
        return this.f20b.get(k);
    }

    @Override // androidx.p004a.p005a.p007b.SafeIterableMap
    /* renamed from: a */
    public V mo43864a(@NonNull K k, @NonNull V v) {
        SafeIterableMap.C0046c<K, V> a = mo43865a(k);
        if (a != null) {
            return a.f26b;
        }
        this.f20b.put(k, m43861b(k, v));
        return null;
    }

    @Override // androidx.p004a.p005a.p007b.SafeIterableMap
    /* renamed from: b */
    public V mo43862b(@NonNull K k) {
        V v = (V) super.mo43862b(k);
        this.f20b.remove(k);
        return v;
    }

    /* renamed from: c */
    public boolean m43868c(K k) {
        return this.f20b.containsKey(k);
    }

    /* renamed from: d */
    public Map.Entry<K, V> m43867d(K k) {
        if (m43868c(k)) {
            return this.f20b.get(k).f28d;
        }
        return null;
    }
}
