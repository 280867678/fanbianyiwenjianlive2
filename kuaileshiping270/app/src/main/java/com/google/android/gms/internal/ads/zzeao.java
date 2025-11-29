package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes6.dex */
public final class zzeao implements zzdzy {
    public final long zza;
    public final String zzb;
    public final zzead zzc;
    public final zzfde zzd;

    public zzeao(long j, Context context, zzead zzeadVar, zzcqm zzcqmVar, String str) {
        this.zza = j;
        this.zzb = str;
        this.zzc = zzeadVar;
        zzfdg zzx = zzcqmVar.zzx();
        zzx.zzb(context);
        zzx.zza(str);
        this.zzd = zzx.zzc().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzdzy
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzdzy
    public final void zzb(zzbfd zzbfdVar) {
        try {
            this.zzd.zzf(zzbfdVar, new zzeam(this));
        } catch (RemoteException e) {
            zzciz.zzl("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdzy
    public final void zzc() {
        try {
            this.zzd.zzk(new zzean(this));
            this.zzd.zzm(ObjectWrapper.wrap(null));
        } catch (RemoteException e) {
            zzciz.zzl("#007 Could not call remote method.", e);
        }
    }
}
