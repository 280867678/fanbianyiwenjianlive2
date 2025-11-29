package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes6.dex */
public final class zzeed implements zzeef {
    public final Map<String, zzgqe<zzeef>> zza;
    public final zzfxb zzb;
    public final zzdhk zzc;

    public zzeed(Map<String, zzgqe<zzeef>> map, zzfxb zzfxbVar, zzdhk zzdhkVar) {
        this.zza = map;
        this.zzb = zzfxbVar;
        this.zzc = zzdhkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeef
    public final zzfxa<zzfdz> zzb(final zzcdq zzcdqVar) {
        this.zzc.zzd(zzcdqVar);
        zzfxa<zzfdz> zzh = zzfwq.zzh(new zzecd(3));
        for (String str : ((String) zzbgq.zzc().zzb(zzblj.zzfY)).split(",")) {
            final zzgqe<zzeef> zzgqeVar = this.zza.get(str.trim());
            if (zzgqeVar != null) {
                zzh = zzfwq.zzg(zzh, zzecd.class, new zzfvx() { // from class: com.google.android.gms.internal.ads.zzeeb
                    @Override // com.google.android.gms.internal.ads.zzfvx
                    public final zzfxa zza(Object obj) {
                        zzgqe zzgqeVar2 = zzgqe.this;
                        zzecd zzecdVar = (zzecd) obj;
                        return ((zzeef) zzgqeVar2.zzb()).zzb(zzcdqVar);
                    }
                }, this.zzb);
            }
        }
        zzfwq.zzr(zzh, new zzeec(this), zzcjm.zzf);
        return zzh;
    }
}
