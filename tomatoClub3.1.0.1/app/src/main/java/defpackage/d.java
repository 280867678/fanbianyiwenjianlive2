package defpackage;

import android.support.annotation.NonNull;
import android.support.annotation.RestrictTo;
import defpackage.e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FastSafeIterableMap.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: d  reason: default package */
/* loaded from: classes.dex */
public class d<K, V> extends e<K, V> {
    private HashMap<K, e.d<K, V>> e = new HashMap<>();

    @Override // defpackage.e
    protected e.d<K, V> a(K k) {
        return this.e.get(k);
    }

    @Override // defpackage.e
    public V b(@NonNull K k, @NonNull V v) {
        e.d<K, V> a = a((d<K, V>) k);
        if (a != null) {
            return a.b;
        }
        this.e.put(k, a(k, v));
        return null;
    }

    public boolean contains(K k) {
        return this.e.containsKey(k);
    }

    @Override // defpackage.e
    public V remove(@NonNull K k) {
        V v = (V) super.remove(k);
        this.e.remove(k);
        return v;
    }

    public Map.Entry<K, V> b(K k) {
        if (contains(k)) {
            return this.e.get(k).d;
        }
        return null;
    }
}
