package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;

/* loaded from: classes6.dex */
public final class zzcij {
    public final Object zza = new Object();
    public volatile int zzc = 1;
    public volatile long zzb = 0;

    public zzcij() {
    }

    public /* synthetic */ zzcij(zzcii zzciiVar) {
    }

    public final void zza() {
        long currentTimeMillis = zzt.zzA().currentTimeMillis();
        synchronized (this.zza) {
            if (this.zzc == 3) {
                if (this.zzb + ((Long) zzbgq.zzc().zzb(zzblj.zzes)).longValue() <= currentTimeMillis) {
                    this.zzc = 1;
                }
            }
        }
        long currentTimeMillis2 = zzt.zzA().currentTimeMillis();
        synchronized (this.zza) {
            if (this.zzc == 2) {
                this.zzc = 3;
                if (this.zzc == 3) {
                    this.zzb = currentTimeMillis2;
                }
            }
        }
    }
}
