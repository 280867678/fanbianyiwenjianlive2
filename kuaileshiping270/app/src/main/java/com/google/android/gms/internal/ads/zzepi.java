package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzepi {
    public final zzepn<zzdav> zza;
    public final String zzb;
    @Nullable
    @GuardedBy("this")
    public zzbiw zzc;

    public zzepi(zzepn<zzdav> zzepnVar, String str) {
        this.zza = zzepnVar;
        this.zzb = str;
    }

    public final synchronized String zza() {
        String str;
        str = null;
        try {
            zzbiw zzbiwVar = this.zzc;
            if (zzbiwVar != null) {
                str = zzbiwVar.zze();
            }
        } catch (RemoteException e) {
            zzciz.zzl("#007 Could not call remote method.", e);
            return null;
        }
        return str;
    }

    public final synchronized String zzb() {
        String str;
        str = null;
        try {
            zzbiw zzbiwVar = this.zzc;
            if (zzbiwVar != null) {
                str = zzbiwVar.zze();
            }
        } catch (RemoteException e) {
            zzciz.zzl("#007 Could not call remote method.", e);
            return null;
        }
        return str;
    }

    public final synchronized void zzd(zzbfd zzbfdVar, int i) throws RemoteException {
        this.zzc = null;
        this.zza.zzb(zzbfdVar, this.zzb, new zzepo(i), new zzeph(this));
    }

    public final synchronized boolean zze() throws RemoteException {
        return this.zza.zza();
    }
}
