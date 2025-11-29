package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzftq<K, V> extends AbstractMap<K, V> {
    @CheckForNull
    public transient Set<Map.Entry<K, V>> zza;
    @CheckForNull
    public transient Set<K> zzb;
    @CheckForNull
    public transient Collection<V> zzc;

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.zza;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> zzb = zzb();
        this.zza = zzb;
        return zzb;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.zzb;
        if (set != null) {
            return set;
        }
        Set<K> zze = zze();
        this.zzb = zze;
        return zze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.zzc;
        if (collection != null) {
            return collection;
        }
        zzftp zzftpVar = new zzftp(this);
        this.zzc = zzftpVar;
        return zzftpVar;
    }

    public abstract Set<Map.Entry<K, V>> zzb();

    public Set<K> zze() {
        return new zzfto(this);
    }
}
