package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.overlay.zzw;
import com.google.android.gms.common.util.VisibleForTesting;

@VisibleForTesting
/* loaded from: classes6.dex */
public final class zzdvb implements zzbes, zzbqt, zzo, zzbqv, zzw, zzdmd {
    public zzbes zza;
    public zzbqt zzb;
    public zzo zzc;
    public zzbqv zzd;
    public zzw zze;
    public zzdmd zzf;

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzi(zzbes zzbesVar, zzbqt zzbqtVar, zzo zzoVar, zzbqv zzbqvVar, zzw zzwVar, zzdmd zzdmdVar) {
        this.zza = zzbesVar;
        this.zzb = zzbqtVar;
        this.zzc = zzoVar;
        this.zzd = zzbqvVar;
        this.zze = zzwVar;
        this.zzf = zzdmdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbes
    public final synchronized void onAdClicked() {
        zzbes zzbesVar = this.zza;
        if (zzbesVar != null) {
            zzbesVar.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbqt
    public final synchronized void zza(String str, Bundle bundle) {
        zzbqt zzbqtVar = this.zzb;
        if (zzbqtVar != null) {
            zzbqtVar.zza(str, bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final synchronized void zzb() {
        zzo zzoVar = this.zzc;
        if (zzoVar != null) {
            zzoVar.zzb();
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final synchronized void zzbK() {
        zzo zzoVar = this.zzc;
        if (zzoVar != null) {
            zzoVar.zzbK();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbqv
    public final synchronized void zzbL(String str, @Nullable String str2) {
        zzbqv zzbqvVar = this.zzd;
        if (zzbqvVar != null) {
            zzbqvVar.zzbL(str, str2);
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final synchronized void zzbS() {
        zzo zzoVar = this.zzc;
        if (zzoVar != null) {
            zzoVar.zzbS();
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final synchronized void zzbz() {
        zzo zzoVar = this.zzc;
        if (zzoVar != null) {
            zzoVar.zzbz();
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final synchronized void zze() {
        zzo zzoVar = this.zzc;
        if (zzoVar != null) {
            zzoVar.zze();
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzo
    public final synchronized void zzf(int i) {
        zzo zzoVar = this.zzc;
        if (zzoVar != null) {
            zzoVar.zzf(i);
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzw
    public final synchronized void zzg() {
        zzw zzwVar = this.zze;
        if (zzwVar != null) {
            ((zzdvc) zzwVar).zza.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmd
    public final synchronized void zzq() {
        zzdmd zzdmdVar = this.zzf;
        if (zzdmdVar != null) {
            zzdmdVar.zzq();
        }
    }
}
