package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public abstract class zzfsw<K, V> implements Map<K, V>, Serializable {
    @CheckForNull
    public transient zzftc<Map.Entry<K, V>> zza;
    @CheckForNull
    public transient zzftc<K> zzb;
    @CheckForNull
    public transient zzfsn<V> zzc;

    public static <K, V> zzfsw<K, V> zzc(Map<? extends K, ? extends V> map) {
        Set<Map.Entry<? extends K, ? extends V>> entrySet = map.entrySet();
        zzfsv zzfsvVar = new zzfsv(entrySet instanceof Collection ? entrySet.size() : 4);
        zzfsvVar.zzb(entrySet);
        return zzfsvVar.zzc();
    }

    public static <K, V> zzfsw<K, V> zzd() {
        return (zzfsw<K, V>) zzful.zza;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return entrySet().equals(((Map) obj).entrySet());
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract V get(@CheckForNull Object obj);

    @Override // java.util.Map
    @CheckForNull
    public final V getOrDefault(@CheckForNull Object obj, @CheckForNull V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzfuq.zza(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        zzftc<K> zzftcVar = this.zzb;
        if (zzftcVar != null) {
            return zzftcVar;
        }
        zzftc<K> zzf = zzf();
        this.zzb = zzf;
        return zzf;
    }

    @Override // java.util.Map
    @CheckForNull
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
    @CheckForNull
    @Deprecated
    public final V remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        zzfrr.zza(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, (long) IjkMediaMeta.AV_CH_STEREO_RIGHT));
        sb.append('{');
        boolean z = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public abstract zzfsn<V> zza();

    /* renamed from: zzb */
    public final zzfsn<V> values() {
        zzfsn<V> zzfsnVar = this.zzc;
        if (zzfsnVar != null) {
            return zzfsnVar;
        }
        zzfsn<V> zza = zza();
        this.zzc = zza;
        return zza;
    }

    public abstract zzftc<Map.Entry<K, V>> zze();

    public abstract zzftc<K> zzf();

    /* renamed from: zzg */
    public final zzftc<Map.Entry<K, V>> entrySet() {
        zzftc<Map.Entry<K, V>> zzftcVar = this.zza;
        if (zzftcVar != null) {
            return zzftcVar;
        }
        zzftc<Map.Entry<K, V>> zze = zze();
        this.zza = zze;
        return zze;
    }
}
