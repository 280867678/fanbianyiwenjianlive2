package com.google.android.gms.internal.ads;

/* loaded from: classes6.dex */
public final class zzaua implements zzava {
    public final zzava[] zza;

    public zzaua(zzava[] zzavaVarArr) {
        this.zza = zzavaVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzava
    public final long zza() {
        long j = Long.MAX_VALUE;
        for (zzava zzavaVar : this.zza) {
            long zza = zzavaVar.zza();
            if (zza != Long.MIN_VALUE) {
                j = Math.min(j, zza);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzava
    public final boolean zzbr(long j) {
        zzava[] zzavaVarArr;
        boolean z;
        boolean z2 = false;
        do {
            long zza = zza();
            if (zza == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (zzava zzavaVar : this.zza) {
                if (zzavaVar.zza() == zza) {
                    z |= zzavaVar.zzbr(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }
}
