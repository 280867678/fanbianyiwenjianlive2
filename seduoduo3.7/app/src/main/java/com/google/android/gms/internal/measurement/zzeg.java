package com.google.android.gms.internal.measurement;

import java.util.Collection;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzeg<K, V> implements zzfj<K, V> {

    /* renamed from: a */
    public transient Map<K, Collection<V>> f20425a;

    /* renamed from: a */
    public boolean mo23842a(Object obj) {
        for (Collection<V> collection : mo23837b().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzfj
    /* renamed from: b */
    public Map<K, Collection<V>> mo23837b() {
        Map<K, Collection<V>> map = this.f20425a;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> c = mo23841c();
        this.f20425a = c;
        return c;
    }

    /* renamed from: c */
    public abstract Map<K, Collection<V>> mo23841c();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfj) {
            return mo23837b().equals(((zzfj) obj).mo23837b());
        }
        return false;
    }

    public int hashCode() {
        return mo23837b().hashCode();
    }

    public String toString() {
        return mo23837b().toString();
    }
}
