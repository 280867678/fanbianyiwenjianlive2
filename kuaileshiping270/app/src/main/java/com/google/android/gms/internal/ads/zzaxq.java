package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzaxq implements Runnable {
    public final /* synthetic */ int zza;
    public final /* synthetic */ long zzb;
    public final /* synthetic */ zzaxu zzc;

    public zzaxq(zzaxu zzaxuVar, int i, long j) {
        this.zzc = zzaxuVar;
        this.zza = i;
        this.zzb = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaxv zzaxvVar;
        zzaxvVar = this.zzc.zzb;
        zzaxvVar.zzl(this.zza, this.zzb);
    }
}
