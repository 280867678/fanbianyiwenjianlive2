package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzfb<K, V> implements Serializable, Map<K, V> {

    /* renamed from: a */
    public static final Map.Entry<?, ?>[] f20459a = new Map.Entry[0];

    /* renamed from: b */
    public transient zzff<Map.Entry<K, V>> f20460b;

    /* renamed from: c */
    public transient zzff<K> f20461c;

    /* renamed from: d */
    public transient zzex<V> f20462d;

    /* renamed from: b */
    public abstract zzff<Map.Entry<K, V>> mo23834b();

    /* renamed from: c */
    public abstract zzff<K> mo23833c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return ((zzex) values()).contains(obj);
    }

    /* renamed from: d */
    public abstract zzex<V> mo23832d();

    @Override // java.util.Map
    public /* synthetic */ Set entrySet() {
        zzff<Map.Entry<K, V>> zzffVar = this.f20460b;
        if (zzffVar != null) {
            return zzffVar;
        }
        zzff<Map.Entry<K, V>> b = mo23834b();
        this.f20460b = b;
        return b;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    public int hashCode() {
        return zzfq.m23828a((zzff) entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public /* synthetic */ Set keySet() {
        zzff<K> zzffVar = this.f20461c;
        if (zzffVar != null) {
            return zzffVar;
        }
        zzff<K> c = mo23833c();
        this.f20461c = c;
        return c;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        int size = size();
        if (size >= 0) {
            StringBuilder sb = new StringBuilder((int) Math.min(size << 3, (long) IjkMediaMeta.AV_CH_STEREO_RIGHT));
            sb.append('{');
            boolean z = true;
            for (Map.Entry<K, V> entry : entrySet()) {
                if (!z) {
                    sb.append(", ");
                }
                z = false;
                sb.append(entry.getKey());
                sb.append('=');
                sb.append(entry.getValue());
            }
            sb.append('}');
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("size".length() + 40);
        sb2.append("size");
        sb2.append(" cannot be negative but was: ");
        sb2.append(size);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // java.util.Map
    public /* synthetic */ Collection values() {
        zzex<V> zzexVar = this.f20462d;
        if (zzexVar != null) {
            return zzexVar;
        }
        zzex<V> d = mo23832d();
        this.f20462d = d;
        return d;
    }
}
