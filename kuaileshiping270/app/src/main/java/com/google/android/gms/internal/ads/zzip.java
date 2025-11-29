package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

@Deprecated
/* loaded from: classes6.dex */
public final class zzip {
    public final Context zza;
    public zzsv zzc;
    public final zzqk zzd;
    public zzhs zze;
    public final zzte zzf;
    public final zzlb zzg;
    public boolean zzk;
    public final zzcoa zzl;
    public final Looper zzh = zzfn.zzA();
    public final zzg zzi = zzg.zza;
    public final zzio zzj = zzio.zze;
    public final zzgb zzm = new zzgb(0.97f, 1.03f, 1000, 1.0E-7f, zzk.zzc(20), zzk.zzc(500), 0.999f, null);
    public final zzdz zzb = zzdz.zza;

    @Deprecated
    public zzip(Context context, zzcoa zzcoaVar, byte[] bArr) {
        zzwl zzwlVar = new zzwl();
        zzsp zzspVar = new zzsp(context);
        zzpn zzpnVar = new zzpn(context, zzwlVar);
        zzgc zzgcVar = new zzgc();
        zztn zzg = zztn.zzg(context);
        zzlb zzlbVar = new zzlb(zzdz.zza);
        this.zza = context;
        this.zzl = zzcoaVar;
        this.zzc = zzspVar;
        this.zzd = zzpnVar;
        this.zze = zzgcVar;
        this.zzf = zzg;
        this.zzg = zzlbVar;
    }

    public static /* bridge */ /* synthetic */ Context zza(zzip zzipVar) {
        return zzipVar.zza;
    }

    public static /* bridge */ /* synthetic */ Looper zzb(zzip zzipVar) {
        return zzipVar.zzh;
    }

    public static /* bridge */ /* synthetic */ zzg zzc(zzip zzipVar) {
        return zzipVar.zzi;
    }

    public static /* bridge */ /* synthetic */ zzdz zzd(zzip zzipVar) {
        return zzipVar.zzb;
    }

    public static /* bridge */ /* synthetic */ zzhs zze(zzip zzipVar) {
        return zzipVar.zze;
    }

    public static /* bridge */ /* synthetic */ zzio zzf(zzip zzipVar) {
        return zzipVar.zzj;
    }

    public static /* bridge */ /* synthetic */ zzlb zzj(zzip zzipVar) {
        return zzipVar.zzg;
    }

    public static /* bridge */ /* synthetic */ zzqk zzk(zzip zzipVar) {
        return zzipVar.zzd;
    }

    public static /* bridge */ /* synthetic */ zzsv zzl(zzip zzipVar) {
        return zzipVar.zzc;
    }

    public static /* bridge */ /* synthetic */ zzte zzm(zzip zzipVar) {
        return zzipVar.zzf;
    }

    public static /* bridge */ /* synthetic */ zzgb zzn(zzip zzipVar) {
        return zzipVar.zzm;
    }

    public static /* bridge */ /* synthetic */ zzcoa zzo(zzip zzipVar) {
        return zzipVar.zzl;
    }

    @Deprecated
    public final zzip zzg(zzhs zzhsVar) {
        zzdy.zzf(!this.zzk);
        this.zze = zzhsVar;
        return this;
    }

    @Deprecated
    public final zzip zzh(zzsv zzsvVar) {
        zzdy.zzf(!this.zzk);
        this.zzc = zzsvVar;
        return this;
    }

    @Deprecated
    public final zziu zzi() {
        zzdy.zzf(!this.zzk);
        this.zzk = true;
        return new zziu(this);
    }
}
