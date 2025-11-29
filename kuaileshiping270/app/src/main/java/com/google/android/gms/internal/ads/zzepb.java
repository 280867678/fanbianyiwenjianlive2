package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzepb implements zzbes, zzdmd {
    @GuardedBy("this")
    public zzbgu zza;

    @Override // com.google.android.gms.internal.ads.zzbes
    public final synchronized void onAdClicked() {
        zzbgu zzbguVar = this.zza;
        if (zzbguVar != null) {
            try {
                zzbguVar.zzb();
            } catch (RemoteException e) {
                zzciz.zzk("Remote Exception at onAdClicked.", e);
            }
        }
    }

    public final synchronized void zza(zzbgu zzbguVar) {
        this.zza = zzbguVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdmd
    public final synchronized void zzq() {
        zzbgu zzbguVar = this.zza;
        if (zzbguVar != null) {
            try {
                zzbguVar.zzb();
            } catch (RemoteException e) {
                zzciz.zzk("Remote Exception at onPhysicalClick.", e);
            }
        }
    }
}
