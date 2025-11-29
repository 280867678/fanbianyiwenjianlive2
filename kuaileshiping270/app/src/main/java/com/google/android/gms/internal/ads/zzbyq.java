package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.ads.AdRequest;

/* loaded from: classes6.dex */
public final class zzbyq implements Runnable {
    public final /* synthetic */ AdRequest.ErrorCode zza;
    public final /* synthetic */ zzbyx zzb;

    public zzbyq(zzbyx zzbyxVar, AdRequest.ErrorCode errorCode) {
        this.zzb = zzbyxVar;
        this.zza = errorCode;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbxn zzbxnVar;
        try {
            zzbxnVar = this.zzb.zza;
            zzbxnVar.zzg(zzbyy.zza(this.zza));
        } catch (RemoteException e) {
            zzciz.zzl("#007 Could not call remote method.", e);
        }
    }
}
