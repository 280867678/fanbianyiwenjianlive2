package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes6.dex */
public final class zzdxf implements zzgpr<zzbay> {
    public final zzgqe<Context> zza;
    public final zzgqe<String> zzb;
    public final zzgqe<zzcjf> zzc;
    public final zzgqe<zzbbg> zzd;
    public final zzgqe<String> zze;

    public zzdxf(zzgqe<Context> zzgqeVar, zzgqe<String> zzgqeVar2, zzgqe<zzcjf> zzgqeVar3, zzgqe<zzbbg> zzgqeVar4, zzgqe<String> zzgqeVar5) {
        this.zza = zzgqeVar;
        this.zzb = zzgqeVar2;
        this.zzc = zzgqeVar3;
        this.zzd = zzgqeVar4;
        this.zze = zzgqeVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzgqe
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context zza = ((zzcqr) this.zza).zza();
        final String zza2 = ((zzecv) this.zzb).zzb();
        zzcjf zza3 = ((zzcrb) this.zzc).zza();
        final zzbbg zzb = this.zzd.zzb();
        final String zzb2 = this.zze.zzb();
        zzbay zzbayVar = new zzbay(new zzbbc(zza));
        zzbdv zza4 = zzbdw.zza();
        zza4.zza(zza3.zzb);
        zza4.zzc(zza3.zzc);
        zza4.zzb(true != zza3.zzd ? 2 : 0);
        final zzbdw zzah = zza4.zzah();
        zzbayVar.zzb(new zzbax() { // from class: com.google.android.gms.internal.ads.zzdxe
            @Override // com.google.android.gms.internal.ads.zzbax
            public final void zza(zzbcl zzbclVar) {
                zzbbg zzbbgVar = zzbbg.this;
                String str = zza2;
                zzbdw zzbdwVar = zzah;
                String str2 = zzb2;
                zzbbh zzau = zzbclVar.zza().zzau();
                zzau.zza(zzbbgVar);
                zzbclVar.zze(zzau);
                zzbcd zzau2 = zzbclVar.zzb().zzau();
                zzau2.zza(str);
                zzau2.zzb(zzbdwVar);
                zzbclVar.zzg(zzau2);
                zzbclVar.zzh(str2);
            }
        });
        return zzbayVar;
    }
}
