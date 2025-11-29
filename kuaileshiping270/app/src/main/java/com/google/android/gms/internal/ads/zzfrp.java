package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzfrp<K, V> implements zzfts<K, V> {
    @CheckForNull
    public transient Set<K> zza;
    @CheckForNull
    public transient Collection<V> zzb;
    @CheckForNull
    public transient Map<K, Collection<V>> zzc;

    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfts)) {
            return false;
        }
        return zzs().equals(((zzfts) obj).zzs());
    }

    public final int hashCode() {
        return zzs().hashCode();
    }

    public final String toString() {
        return zzs().toString();
    }

    public abstract Collection<V> zzf();

    public Iterator<V> zzg() {
        throw null;
    }

    public abstract Map<K, Collection<V>> zzj();

    public abstract Set<K> zzl();

    @Override // com.google.android.gms.internal.ads.zzfts
    public boolean zzq(K k, V v) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfts
    public Collection<V> zzr() {
        Collection<V> collection = this.zzb;
        if (collection != null) {
            return collection;
        }
        Collection<V> zzf = zzf();
        this.zzb = zzf;
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzfts
    public Map<K, Collection<V>> zzs() {
        Map<K, Collection<V>> map = this.zzc;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> zzj = zzj();
        this.zzc = zzj;
        return zzj;
    }

    public final Set<K> zzt() {
        Set<K> set = this.zza;
        if (set != null) {
            return set;
        }
        Set<K> zzl = zzl();
        this.zza = zzl;
        return zzl;
    }

    public boolean zzu(@CheckForNull Object obj) {
        for (Collection<V> collection : zzs().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
