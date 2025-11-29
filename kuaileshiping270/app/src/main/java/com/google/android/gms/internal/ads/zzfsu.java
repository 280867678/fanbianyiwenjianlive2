package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public class zzfsu<K, V> extends zzfta<K, V> implements zzfth<K, V> {
    public zzfsu(zzfsw<K, zzfss<V>> zzfswVar, int i) {
        super(zzfswVar, i);
    }

    public final zzfss<V> zza(K k) {
        zzfss<V> zzfssVar = (zzfss) ((zzfta) this).zzb.get(k);
        return zzfssVar == null ? zzfss.zzo() : zzfssVar;
    }
}
