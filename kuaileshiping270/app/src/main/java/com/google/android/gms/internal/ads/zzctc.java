package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzctc implements zzeaa {
    public final Long zza;
    public final String zzb;
    public final zzcui zzc;
    public final zzctg zzd;
    public final zzctc zze = this;

    public /* synthetic */ zzctc(zzcui zzcuiVar, zzctg zzctgVar, Long l, String str, zzctb zzctbVar) {
        this.zzc = zzcuiVar;
        this.zzd = zzctgVar;
        this.zza = l;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzeaa
    public final zzeak zza() {
        Context context;
        zzead zzc;
        long longValue = this.zza.longValue();
        context = this.zzd.zza;
        zzc = zzeae.zzc(this.zzd.zzb);
        return zzeal.zza(longValue, context, zzc, this.zzc, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzeaa
    public final zzeao zzb() {
        Context context;
        zzead zzc;
        long longValue = this.zza.longValue();
        context = this.zzd.zza;
        zzc = zzeae.zzc(this.zzd.zzb);
        return zzeap.zza(longValue, context, zzc, this.zzc, this.zzb);
    }
}
