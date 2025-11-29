package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;

/* loaded from: classes6.dex */
public final class zzre extends zzpc implements zzqv {
    public final zzaz zza;
    public final zzau zzb;
    public final zzdh zzc;
    public final zznk zzd;
    public final int zze;
    public boolean zzf;
    public long zzg;
    public boolean zzh;
    public boolean zzi;
    @Nullable
    public zzdx zzj;
    public final zzrb zzk;
    public final zztq zzl;

    public /* synthetic */ zzre(zzaz zzazVar, zzdh zzdhVar, zzrb zzrbVar, zznk zznkVar, zztq zztqVar, int i, zzrd zzrdVar, byte[] bArr) {
        zzau zzauVar = zzazVar.zzd;
        if (zzauVar != null) {
            this.zzb = zzauVar;
            this.zza = zzazVar;
            this.zzc = zzdhVar;
            this.zzk = zzrbVar;
            this.zzd = zznkVar;
            this.zzl = zztqVar;
            this.zze = i;
            this.zzf = true;
            this.zzg = C1080C.TIME_UNSET;
            return;
        }
        throw null;
    }

    private final void zzu() {
        long j = this.zzg;
        boolean z = this.zzh;
        boolean z2 = this.zzi;
        zzaz zzazVar = this.zza;
        zzrr zzrrVar = new zzrr(C1080C.TIME_UNSET, C1080C.TIME_UNSET, C1080C.TIME_UNSET, j, j, 0L, 0L, z, false, false, null, zzazVar, z2 ? zzazVar.zzf : null);
        zzn(this.zzf ? new zzra(this, zzrrVar) : zzrrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqb
    public final void zzA(zzpy zzpyVar) {
        ((zzqz) zzpyVar).zzK();
    }

    @Override // com.google.android.gms.internal.ads.zzqb
    public final zzpy zzC(zzpz zzpzVar, zztk zztkVar, long j) {
        zzdi zza = this.zzc.zza();
        zzdx zzdxVar = this.zzj;
        if (zzdxVar != null) {
            zza.zzb(zzdxVar);
        }
        Uri uri = this.zzb.zza;
        zzpe zzpeVar = new zzpe(this.zzk.zza);
        zznk zznkVar = this.zzd;
        zzne zzb = zzb(zzpzVar);
        zztq zztqVar = this.zzl;
        zzqi zzd = zzd(zzpzVar);
        String str = this.zzb.zzf;
        return new zzqz(uri, zza, zzpeVar, zznkVar, zzb, zztqVar, zzd, this, zztkVar, null, this.zze, null);
    }

    @Override // com.google.android.gms.internal.ads.zzqv
    public final void zza(long j, boolean z, boolean z2) {
        if (j == C1080C.TIME_UNSET) {
            j = this.zzg;
        }
        if (this.zzf || this.zzg != j || this.zzh != z || this.zzi != z2) {
            this.zzg = j;
            this.zzh = z;
            this.zzi = z2;
            this.zzf = false;
            zzu();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpc
    public final void zzm(@Nullable zzdx zzdxVar) {
        this.zzj = zzdxVar;
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzpc
    public final void zzp() {
    }

    @Override // com.google.android.gms.internal.ads.zzqb
    public final void zzv() {
    }

    @Override // com.google.android.gms.internal.ads.zzqb
    public final zzaz zzy() {
        return this.zza;
    }
}
