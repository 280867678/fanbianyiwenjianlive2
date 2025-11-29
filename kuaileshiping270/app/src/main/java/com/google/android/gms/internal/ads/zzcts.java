package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzcts implements zzfdg {
    public final zzcui zza;
    public Context zzb;
    public String zzc;

    public /* synthetic */ zzcts(zzcui zzcuiVar, zzctr zzctrVar) {
        this.zza = zzcuiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdg
    public final /* synthetic */ zzfdg zza(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfdg
    public final /* synthetic */ zzfdg zzb(Context context) {
        if (context != null) {
            this.zzb = context;
            return this;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfdg
    public final zzfdh zzc() {
        zzgpz.zzc(this.zzb, Context.class);
        return new zzctu(this.zza, this.zzb, this.zzc, null);
    }
}
