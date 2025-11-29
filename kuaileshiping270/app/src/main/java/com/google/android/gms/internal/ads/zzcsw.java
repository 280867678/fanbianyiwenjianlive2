package com.google.android.gms.internal.ads;

import java.util.Set;

/* loaded from: classes6.dex */
public final class zzcsw implements zzdaf {
    public final zzdag zza;
    public final zzcui zzb;
    public final zzcso zzc;
    public final zzgqe<zzfdz> zze;
    public final zzgqe<zzfdn> zzf;
    public final zzgqe<Set<zzdlw<zzdfm>>> zzg;
    public final zzgqe<zzdfq> zzh;
    public final zzgqe<Set<zzdlw<zzdgf>>> zzi;
    public final zzgqe<zzdgd> zzj;
    public final zzgqe<String> zzk;
    public final zzgqe<zzfdq> zzl;
    public final zzgqe<zzdek> zzm;
    public final zzgqe<Set<zzdlw<zzdgj>>> zzo;
    public final zzgqe<zzdgh> zzp;
    public final zzgqe<zzdau> zzq;
    public final zzgqe<zzbpz> zzr;
    public final zzgqe<Runnable> zzs;
    public final zzgqe<zzdae> zzt;
    public final zzcsw zzd = this;
    public final zzgqe<zzdjb> zzn = zzgpq.zzc(zzdjd.zza());

    public /* synthetic */ zzcsw(zzcui zzcuiVar, zzcso zzcsoVar, zzdbk zzdbkVar, zzdag zzdagVar, zzcsv zzcsvVar) {
        zzgqe zzgqeVar;
        this.zzb = zzcuiVar;
        this.zzc = zzcsoVar;
        this.zza = zzdagVar;
        this.zze = new zzdbo(zzdbkVar);
        this.zzf = new zzdbl(zzdbkVar);
        zzgqb zza = zzgqc.zza(0, 2);
        zza.zza(zzcso.zzo(this.zzc));
        zza.zza(zzcso.zzx(this.zzc));
        zzgqc zzc = zza.zzc();
        this.zzg = zzc;
        this.zzh = zzgpq.zzc(new zzdfr(zzc));
        zzgqb zza2 = zzgqc.zza(4, 3);
        zza2.zzb(zzcso.zzv(this.zzc));
        zza2.zzb(zzcso.zzF(this.zzc));
        zza2.zzb(zzcso.zzH(this.zzc));
        zza2.zza(zzcso.zzp(this.zzc));
        zza2.zza(zzcso.zzM(this.zzc));
        zza2.zza(zzcso.zzy(this.zzc));
        zza2.zzb(zzcso.zzT(this.zzc));
        zzgqc zzc2 = zza2.zzc();
        this.zzi = zzc2;
        this.zzj = zzgpq.zzc(new zzdge(zzc2));
        this.zzk = new zzdbm(zzdbkVar);
        this.zzl = new zzdbn(zzdbkVar);
        this.zzm = new zzdel(this.zzf, this.zzk, zzcso.zzl(this.zzc), this.zzl);
        zzgqb zza3 = zzgqc.zza(1, 1);
        zza3.zza(zzcso.zzN(this.zzc));
        zza3.zzb(zzcso.zzz(this.zzc));
        zzgqc zzc3 = zza3.zzc();
        this.zzo = zzc3;
        this.zzp = new zzdgi(zzc3);
        this.zzq = new zzdcq(this.zze, this.zzf, this.zzh, this.zzj, zzcso.zzW(this.zzc), this.zzm, this.zzn, this.zzp);
        this.zzr = new zzdai(zzdagVar);
        zzdah zzdahVar = new zzdah(zzdagVar);
        this.zzs = zzdahVar;
        zzgqe<zzdau> zzgqeVar2 = this.zzq;
        zzgqe<zzbpz> zzgqeVar3 = this.zzr;
        zzgqeVar = this.zzb.zzp;
        this.zzt = zzgpq.zzc(new zzdaj(zzgqeVar2, zzgqeVar3, zzdahVar, zzgqeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final zzcyw zza() {
        zzdae zzb = this.zzt.zzb();
        zzgpz.zzb(zzb);
        return zzb;
    }
}
