package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzacq implements zzacx {
    public final zzacw zza;
    public final long zzb;
    public final long zzc;
    public final zzadc zzd;
    public int zze;
    public long zzf;
    public long zzg;
    public long zzh;
    public long zzi;
    public long zzj;
    public long zzk;
    public long zzl;

    public zzacq(zzadc zzadcVar, long j, long j2, long j3, long j4, boolean z) {
        zzdy.zzd(j >= 0 && j2 > j);
        this.zzd = zzadcVar;
        this.zzb = j;
        this.zzc = j2;
        if (j3 == j2 - j || z) {
            this.zzf = j4;
            this.zze = 4;
        } else {
            this.zze = 0;
        }
        this.zza = new zzacw();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    @Override // com.google.android.gms.internal.ads.zzacx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zzd(com.google.android.gms.internal.ads.zzwq r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzacq.zzd(com.google.android.gms.internal.ads.zzwq):long");
    }

    @Override // com.google.android.gms.internal.ads.zzacx
    @Nullable
    public final /* bridge */ /* synthetic */ zzxp zze() {
        if (this.zzf != 0) {
            return new zzacp(this, null);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzacx
    public final void zzg(long j) {
        this.zzh = zzfn.zzo(j, 0L, this.zzf - 1);
        this.zze = 2;
        this.zzi = this.zzb;
        this.zzj = this.zzc;
        this.zzk = 0L;
        this.zzl = this.zzf;
    }
}
