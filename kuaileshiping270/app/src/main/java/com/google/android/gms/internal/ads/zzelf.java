package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes6.dex */
public final class zzelf implements zzfwm {
    public final /* synthetic */ long zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzfdn zzc;
    public final /* synthetic */ zzfdq zzd;
    public final /* synthetic */ zzfjp zze;
    public final /* synthetic */ zzfdz zzf;
    public final /* synthetic */ zzelg zzg;

    public zzelf(zzelg zzelgVar, long j, String str, zzfdn zzfdnVar, zzfdq zzfdqVar, zzfjp zzfjpVar, zzfdz zzfdzVar) {
        this.zzg = zzelgVar;
        this.zza = j;
        this.zzb = str;
        this.zzc = zzfdnVar;
        this.zzd = zzfdqVar;
        this.zze = zzfjpVar;
        this.zzf = zzfdzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfwm
    public final void zza(Throwable th) {
        Clock clock;
        int i;
        boolean z;
        zzehy zzehyVar;
        zzbew zzbewVar;
        zzfjs zzfjsVar;
        zzelh zzelhVar;
        clock = this.zzg.zza;
        long elapsedRealtime = clock.elapsedRealtime() - this.zza;
        if (th instanceof TimeoutException) {
            i = 2;
        } else if (th instanceof zzekv) {
            i = 3;
        } else if (th instanceof CancellationException) {
            i = 4;
        } else if (th instanceof zzfek) {
            i = 5;
        } else {
            i = (!(th instanceof zzecd) || zzfey.zza(th).zza != 3) ? 6 : 1;
        }
        zzelg.zzg(this.zzg, this.zzb, i, elapsedRealtime, this.zzc.zzad);
        z = this.zzg.zze;
        if (z) {
            zzelhVar = this.zzg.zzb;
            zzelhVar.zza(this.zzd, this.zzc, i, th instanceof zzehx ? (zzehx) th : null, elapsedRealtime);
        }
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzgg)).booleanValue()) {
            zzfjsVar = this.zzg.zzc;
            zzfjp zzfjpVar = this.zze;
            zzfdz zzfdzVar = this.zzf;
            zzfdn zzfdnVar = this.zzc;
            zzfjsVar.zzc(zzfjpVar.zza(zzfdzVar, zzfdnVar, zzfdnVar.zzo));
        }
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzge)).booleanValue()) {
            zzbew zza = zzfey.zza(th);
            int i2 = zza.zza;
            if ((i2 == 3 || i2 == 0) && (zzbewVar = zza.zzd) != null && !zzbewVar.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                zza = zzfey.zza(new zzehx(13, zza.zzd));
            }
            zzehyVar = this.zzg.zzf;
            zzehyVar.zzd(this.zzc, elapsedRealtime, zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfwm
    public final void zzb(Object obj) {
        Clock clock;
        boolean z;
        zzehy zzehyVar;
        zzelh zzelhVar;
        clock = this.zzg.zza;
        long elapsedRealtime = clock.elapsedRealtime() - this.zza;
        zzelg.zzg(this.zzg, this.zzb, 0, elapsedRealtime, this.zzc.zzad);
        z = this.zzg.zze;
        if (z) {
            zzelhVar = this.zzg.zzb;
            zzelhVar.zza(this.zzd, this.zzc, 0, null, elapsedRealtime);
        }
        if (((Boolean) zzbgq.zzc().zzb(zzblj.zzge)).booleanValue()) {
            zzehyVar = this.zzg.zzf;
            zzehyVar.zzd(this.zzc, elapsedRealtime, null);
        }
    }
}
