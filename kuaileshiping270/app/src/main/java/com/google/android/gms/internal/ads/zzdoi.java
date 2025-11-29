package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzdoi implements zzday<zzdbc> {
    public final Map<String, zzeht<zzdbc>> zza;
    public final Map<String, zzeht<zzdpx>> zzb;
    public final Map<String, zzekh<zzdpx>> zzc;
    public final zzgqe<zzday<zzcyw>> zzd;
    public final zzdqn zze;

    public zzdoi(Map<String, zzeht<zzdbc>> map, Map<String, zzeht<zzdpx>> map2, Map<String, zzekh<zzdpx>> map3, zzgqe<zzday<zzcyw>> zzgqeVar, zzdqn zzdqnVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = zzgqeVar;
        this.zze = zzdqnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzday
    @Nullable
    public final zzeht<zzdbc> zza(int i, String str) {
        zzeht<zzcyw> zza;
        zzeht<zzdbc> zzehtVar = this.zza.get(str);
        if (zzehtVar != null) {
            return zzehtVar;
        }
        if (i != 1) {
            if (i != 4) {
                return null;
            }
            zzekh<zzdpx> zzekhVar = this.zzc.get(str);
            if (zzekhVar != null) {
                return new zzehu(zzekhVar, zzdbb.zza);
            }
            zzeht<zzdpx> zzehtVar2 = this.zzb.get(str);
            if (zzehtVar2 == null) {
                return null;
            }
            return zzdbc.zza(zzehtVar2);
        } else if (this.zze.zze() == null || (zza = this.zzd.zzb().zza(i, str)) == null) {
            return null;
        } else {
            return zzdbc.zza(zza);
        }
    }
}
