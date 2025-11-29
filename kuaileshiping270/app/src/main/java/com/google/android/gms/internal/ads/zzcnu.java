package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class zzcnu implements zzdi {
    public final zzdi zza;
    public final long zzb;
    public final zzdi zzc;
    public long zzd;
    public Uri zze;

    public zzcnu(zzdi zzdiVar, int i, zzdi zzdiVar2) {
        this.zza = zzdiVar;
        this.zzb = i;
        this.zzc = zzdiVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzdi, com.google.android.gms.internal.ads.zzdv
    public final Map<String, List<String>> zza() {
        return zzfsw.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final void zzb(zzdx zzdxVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdg
    public final int zzg(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        long j = this.zzd;
        long j2 = this.zzb;
        if (j < j2) {
            int zzg = this.zza.zzg(bArr, i, (int) Math.min(i2, j2 - j));
            long j3 = this.zzd + zzg;
            this.zzd = j3;
            i3 = zzg;
            j = j3;
        } else {
            i3 = 0;
        }
        if (j < this.zzb) {
            return i3;
        }
        int zzg2 = this.zzc.zzg(bArr, i + i3, i2 - i3);
        this.zzd += zzg2;
        return i3 + zzg2;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final long zzh(zzdm zzdmVar) throws IOException {
        zzdm zzdmVar2;
        this.zze = zzdmVar.zza;
        long j = zzdmVar.zzf;
        long j2 = this.zzb;
        zzdm zzdmVar3 = null;
        if (j >= j2) {
            zzdmVar2 = null;
        } else {
            long j3 = zzdmVar.zzg;
            zzdmVar2 = new zzdm(zzdmVar.zza, null, j, j, j3 != -1 ? Math.min(j3, j2 - j) : j2 - j, null, 0);
        }
        long j4 = zzdmVar.zzg;
        if (j4 == -1 || zzdmVar.zzf + j4 > this.zzb) {
            long max = Math.max(this.zzb, zzdmVar.zzf);
            long j5 = zzdmVar.zzg;
            zzdmVar3 = new zzdm(zzdmVar.zza, null, max, max, j5 != -1 ? Math.min(j5, (zzdmVar.zzf + j5) - this.zzb) : -1L, null, 0);
        }
        long j6 = 0;
        long zzh = zzdmVar2 != null ? this.zza.zzh(zzdmVar2) : 0L;
        if (zzdmVar3 != null) {
            j6 = this.zzc.zzh(zzdmVar3);
        }
        this.zzd = zzdmVar.zzf;
        if (zzh == -1 || j6 == -1) {
            return -1L;
        }
        return zzh + j6;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final Uri zzi() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzdi
    public final void zzj() throws IOException {
        this.zza.zzj();
        this.zzc.zzj();
    }
}
