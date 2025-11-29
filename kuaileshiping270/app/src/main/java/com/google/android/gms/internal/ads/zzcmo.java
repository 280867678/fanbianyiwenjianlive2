package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzcmo implements zzavw {
    public final zzavw zza;
    public final long zzb;
    public final zzavw zzc;
    public long zzd;
    public Uri zze;

    public zzcmo(zzavw zzavwVar, int i, zzavw zzavwVar2) {
        this.zza = zzavwVar;
        this.zzb = i;
        this.zzc = zzavwVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final int zza(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        long j = this.zzd;
        long j2 = this.zzb;
        if (j < j2) {
            int zza = this.zza.zza(bArr, i, (int) Math.min(i2, j2 - j));
            long j3 = this.zzd + zza;
            this.zzd = j3;
            i3 = zza;
            j = j3;
        } else {
            i3 = 0;
        }
        if (j < this.zzb) {
            return i3;
        }
        int zza2 = this.zzc.zza(bArr, i + i3, i2 - i3);
        this.zzd += zza2;
        return i3 + zza2;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final long zzb(zzavy zzavyVar) throws IOException {
        zzavy zzavyVar2;
        this.zze = zzavyVar.zza;
        long j = zzavyVar.zzc;
        long j2 = this.zzb;
        zzavy zzavyVar3 = null;
        if (j >= j2) {
            zzavyVar2 = null;
        } else {
            long j3 = zzavyVar.zzd;
            zzavyVar2 = new zzavy(zzavyVar.zza, null, j, j, j3 != -1 ? Math.min(j3, j2 - j) : j2 - j, null, 0);
        }
        long j4 = zzavyVar.zzd;
        if (j4 == -1 || zzavyVar.zzc + j4 > this.zzb) {
            long max = Math.max(this.zzb, zzavyVar.zzc);
            long j5 = zzavyVar.zzd;
            zzavyVar3 = new zzavy(zzavyVar.zza, null, max, max, j5 != -1 ? Math.min(j5, (zzavyVar.zzc + j5) - this.zzb) : -1L, null, 0);
        }
        long j6 = 0;
        long zzb = zzavyVar2 != null ? this.zza.zzb(zzavyVar2) : 0L;
        if (zzavyVar3 != null) {
            j6 = this.zzc.zzb(zzavyVar3);
        }
        this.zzd = zzavyVar.zzc;
        if (j6 == -1) {
            return -1L;
        }
        return zzb + j6;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final Uri zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzavw
    public final void zzd() throws IOException {
        this.zza.zzd();
        this.zzc.zzd();
    }
}
