package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzm;
import com.google.android.gms.ads.internal.overlay.zzw;
import com.google.android.gms.ads.internal.zzj;
import com.google.android.gms.ads.internal.zzt;

/* loaded from: classes6.dex */
public final class zzeii implements zzdob {
    public final zzcjf zza;
    public final zzfxa<zzcyh> zzb;
    public final zzfdn zzc;
    public final zzcop zzd;
    public final zzfef zze;
    public final zzbrw zzf;
    public final boolean zzg;

    public zzeii(zzcjf zzcjfVar, zzfxa<zzcyh> zzfxaVar, zzfdn zzfdnVar, zzcop zzcopVar, zzfef zzfefVar, boolean z, zzbrw zzbrwVar) {
        this.zza = zzcjfVar;
        this.zzb = zzfxaVar;
        this.zzc = zzfdnVar;
        this.zzd = zzcopVar;
        this.zze = zzfefVar;
        this.zzg = z;
        this.zzf = zzbrwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdob
    public final void zza(boolean z, Context context, zzdfe zzdfeVar) {
        int i;
        zzcyh zzcyhVar = (zzcyh) zzfwq.zzq(this.zzb);
        this.zzd.zzap(true);
        zzj zzjVar = new zzj(this.zzg ? this.zzf.zze(true) : true, true, this.zzg ? this.zzf.zzd() : false, this.zzg ? this.zzf.zza() : 0.0f, -1, z, this.zzc.zzL, false);
        if (zzdfeVar != null) {
            zzdfeVar.zzf();
        }
        zzt.zzj();
        zzdnq zzg = zzcyhVar.zzg();
        zzcop zzcopVar = this.zzd;
        int i2 = this.zzc.zzN;
        if (i2 == -1) {
            zzbfo zzbfoVar = this.zze.zzj;
            if (zzbfoVar != null) {
                int i3 = zzbfoVar.zza;
                if (i3 == 1) {
                    i = 7;
                } else if (i3 == 2) {
                    i = 6;
                }
                zzcjf zzcjfVar = this.zza;
                zzfdn zzfdnVar = this.zzc;
                String str = zzfdnVar.zzC;
                zzfds zzfdsVar = zzfdnVar.zzt;
                zzm.zza(context, new AdOverlayInfoParcel((zzbes) null, zzg, (zzw) null, zzcopVar, i, zzcjfVar, str, zzjVar, zzfdsVar.zzb, zzfdsVar.zza, this.zze.zzf, zzdfeVar), true);
            }
            zzciz.zze("Error setting app open orientation; no targeting orientation available.");
            i2 = this.zzc.zzN;
        }
        i = i2;
        zzcjf zzcjfVar2 = this.zza;
        zzfdn zzfdnVar2 = this.zzc;
        String str2 = zzfdnVar2.zzC;
        zzfds zzfdsVar2 = zzfdnVar2.zzt;
        zzm.zza(context, new AdOverlayInfoParcel((zzbes) null, zzg, (zzw) null, zzcopVar, i, zzcjfVar2, str2, zzjVar, zzfdsVar2.zzb, zzfdsVar2.zza, this.zze.zzf, zzdfeVar), true);
    }
}
