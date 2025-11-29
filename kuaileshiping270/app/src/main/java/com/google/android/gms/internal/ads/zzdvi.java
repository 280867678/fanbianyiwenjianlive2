package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.VideoController;

/* loaded from: classes6.dex */
public final class zzdvi extends VideoController.VideoLifecycleCallbacks {
    public final zzdqc zza;

    public zzdvi(zzdqc zzdqcVar) {
        this.zza = zzdqcVar;
    }

    public static zzbjc zza(zzdqc zzdqcVar) {
        zzbiz zzj = zzdqcVar.zzj();
        if (zzj == null) {
            return null;
        }
        try {
            return zzj.zzi();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoEnd() {
        zzbjc zza = zza(this.zza);
        if (zza != null) {
            try {
                zza.zze();
            } catch (RemoteException e) {
                zzciz.zzk("Unable to call onVideoEnd()", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoPause() {
        zzbjc zza = zza(this.zza);
        if (zza != null) {
            try {
                zza.zzg();
            } catch (RemoteException e) {
                zzciz.zzk("Unable to call onVideoEnd()", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoStart() {
        zzbjc zza = zza(this.zza);
        if (zza != null) {
            try {
                zza.zzi();
            } catch (RemoteException e) {
                zzciz.zzk("Unable to call onVideoEnd()", e);
            }
        }
    }
}
