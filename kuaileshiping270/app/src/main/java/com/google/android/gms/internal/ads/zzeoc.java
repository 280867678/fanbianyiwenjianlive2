package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* loaded from: classes6.dex */
public final class zzeoc extends zzbhc {
    public final zzepi zza;

    public zzeoc(Context context, zzcqm zzcqmVar, zzfed zzfedVar, zzdqn zzdqnVar, zzbgx zzbgxVar) {
        zzepk zzepkVar = new zzepk(zzdqnVar, zzcqmVar.zzz());
        zzepkVar.zze(zzbgxVar);
        this.zza = new zzepi(new zzepu(zzcqmVar, context, zzepkVar, zzfedVar), zzfedVar.zzH());
    }

    @Override // com.google.android.gms.internal.ads.zzbhd
    public final synchronized String zze() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbhd
    public final synchronized String zzf() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbhd
    public final void zzg(zzbfd zzbfdVar) throws RemoteException {
        this.zza.zzd(zzbfdVar, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzbhd
    public final synchronized void zzh(zzbfd zzbfdVar, int i) throws RemoteException {
        this.zza.zzd(zzbfdVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzbhd
    public final synchronized boolean zzi() throws RemoteException {
        return this.zza.zze();
    }
}
