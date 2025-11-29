package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* loaded from: classes6.dex */
public final class zzfoi {
    public final /* synthetic */ zzfoj zza;
    public final byte[] zzb;
    public int zzc;
    public int zzd;

    public /* synthetic */ zzfoi(zzfoj zzfojVar, byte[] bArr, zzfoh zzfohVar) {
        this.zza = zzfojVar;
        this.zzb = bArr;
    }

    public final zzfoi zza(int i) {
        this.zzd = i;
        return this;
    }

    public final zzfoi zzb(int i) {
        this.zzc = i;
        return this;
    }

    public final synchronized void zzc() {
        try {
            zzfoj zzfojVar = this.zza;
            if (zzfojVar.zzb) {
                zzfojVar.zza.zzj(this.zzb);
                this.zza.zza.zzi(this.zzc);
                this.zza.zza.zzg(this.zzd);
                this.zza.zza.zzh(null);
                this.zza.zza.zzf();
            }
        } catch (RemoteException unused) {
        }
    }
}
