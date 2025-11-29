package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzcte implements zzeah {
    public final zzcui zza;
    public Context zzb;
    public zzbso zzc;

    public /* synthetic */ zzcte(zzcui zzcuiVar, zzctd zzctdVar) {
        this.zza = zzcuiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeah
    public final /* synthetic */ zzeah zza(zzbso zzbsoVar) {
        if (zzbsoVar != null) {
            this.zzc = zzbsoVar;
            return this;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzeah
    public final /* synthetic */ zzeah zzb(Context context) {
        if (context != null) {
            this.zzb = context;
            return this;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzeah
    public final zzeai zzc() {
        zzgpz.zzc(this.zzb, Context.class);
        zzgpz.zzc(this.zzc, zzbso.class);
        return new zzctg(this.zza, this.zzb, this.zzc, null);
    }
}
