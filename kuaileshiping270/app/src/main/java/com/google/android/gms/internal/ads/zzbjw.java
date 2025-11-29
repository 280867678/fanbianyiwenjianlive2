package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes6.dex */
public final class zzbjw implements Runnable {
    public final /* synthetic */ zzbjy zza;

    public zzbjw(zzbjy zzbjyVar) {
        this.zza = zzbjyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zzbjz.zzb(this.zza.zza) != null) {
            try {
                zzbjz.zzb(this.zza.zza).zze(1);
            } catch (RemoteException e) {
                zzciz.zzk("Could not notify onAdFailedToLoad event.", e);
            }
        }
    }
}
