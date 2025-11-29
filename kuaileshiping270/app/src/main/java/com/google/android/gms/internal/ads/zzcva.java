package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzcva implements zzgpr<zzcje> {
    public final zzgqe<zzbwu> zza;
    public final zzgqe<String> zzb;

    public zzcva(zzgqe<zzbwu> zzgqeVar, zzgqe<String> zzgqeVar2) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* synthetic */ Object zzb() {
        zzbww zzbwwVar = new zzbww();
        String zzb = this.zzb.zzb();
        return zzbmy.zza.zze().booleanValue() ? new zzbwv(zzbwwVar, zzb) : new zzcje(zzb);
    }
}
