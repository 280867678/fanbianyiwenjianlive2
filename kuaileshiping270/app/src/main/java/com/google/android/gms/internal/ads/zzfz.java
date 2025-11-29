package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzfz {
    public final String zza;
    public final zzab zzb;
    public final zzab zzc;
    public final int zzd;
    public final int zze;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzfz(java.lang.String r3, com.google.android.gms.internal.ads.zzab r4, com.google.android.gms.internal.ads.zzab r5, int r6, int r7) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 0
            r1 = 1
            if (r6 == 0) goto La
            if (r7 != 0) goto Lb
            r7 = 0
        La:
            r0 = 1
        Lb:
            com.google.android.gms.internal.ads.zzdy.zzd(r0)
            com.google.android.gms.internal.ads.zzdy.zzc(r3)
            r2.zza = r3
            r3 = 0
            if (r4 == 0) goto L22
            r2.zzb = r4
            if (r5 == 0) goto L21
            r2.zzc = r5
            r2.zzd = r6
            r2.zze = r7
            return
        L21:
            throw r3
        L22:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfz.<init>(java.lang.String, com.google.android.gms.internal.ads.zzab, com.google.android.gms.internal.ads.zzab, int, int):void");
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzfz.class == obj.getClass()) {
            zzfz zzfzVar = (zzfz) obj;
            if (this.zzd == zzfzVar.zzd && this.zze == zzfzVar.zze && this.zza.equals(zzfzVar.zza) && this.zzb.equals(zzfzVar.zzb) && this.zzc.equals(zzfzVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.zzd + 527) * 31) + this.zze) * 31) + this.zza.hashCode()) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }
}
