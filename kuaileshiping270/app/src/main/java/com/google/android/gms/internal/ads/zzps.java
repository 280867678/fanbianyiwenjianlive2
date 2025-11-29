package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C1080C;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class zzps implements zzpy, zzpx {
    public final zzpz zza;
    public final long zzb;
    public zzqb zzc;
    public zzpy zzd;
    @Nullable
    public zzpx zze;
    public long zzf = C1080C.TIME_UNSET;
    public final zztk zzg;

    public zzps(zzpz zzpzVar, zztk zztkVar, long j, byte[] bArr) {
        this.zza = zzpzVar;
        this.zzg = zztkVar;
        this.zzb = j;
    }

    private final long zzv(long j) {
        long j2 = this.zzf;
        return j2 != C1080C.TIME_UNSET ? j2 : j;
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final long zza(long j, zzio zzioVar) {
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        return zzpyVar.zza(j, zzioVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final long zzb() {
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        return zzpyVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final long zzc() {
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        return zzpyVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final long zzd() {
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        return zzpyVar.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final long zze(long j) {
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        return zzpyVar.zze(j);
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final zzch zzf() {
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        return zzpyVar.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzro
    public final /* bridge */ /* synthetic */ void zzg(zzpy zzpyVar) {
        zzpx zzpxVar = this.zze;
        int i = zzfn.zza;
        zzpxVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final void zzh(long j, boolean z) {
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        zzpyVar.zzh(j, false);
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zzi(zzpy zzpyVar) {
        zzpx zzpxVar = this.zze;
        int i = zzfn.zza;
        zzpxVar.zzi(this);
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final void zzj() throws IOException {
        try {
            zzpy zzpyVar = this.zzd;
            if (zzpyVar != null) {
                zzpyVar.zzj();
                return;
            }
            zzqb zzqbVar = this.zzc;
            if (zzqbVar != null) {
                zzqbVar.zzv();
            }
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final void zzk(zzpx zzpxVar, long j) {
        this.zze = zzpxVar;
        zzpy zzpyVar = this.zzd;
        if (zzpyVar != null) {
            zzpyVar.zzk(this, zzv(this.zzb));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final void zzl(long j) {
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        zzpyVar.zzl(j);
    }

    public final long zzm() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final boolean zzn(long j) {
        zzpy zzpyVar = this.zzd;
        return zzpyVar != null && zzpyVar.zzn(j);
    }

    @Override // com.google.android.gms.internal.ads.zzpy, com.google.android.gms.internal.ads.zzrp
    public final boolean zzo() {
        zzpy zzpyVar = this.zzd;
        return zzpyVar != null && zzpyVar.zzo();
    }

    public final long zzp() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzpy
    public final long zzq(zzsb[] zzsbVarArr, boolean[] zArr, zzrn[] zzrnVarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.zzf;
        if (j3 == C1080C.TIME_UNSET || j != this.zzb) {
            j2 = j;
        } else {
            this.zzf = C1080C.TIME_UNSET;
            j2 = j3;
        }
        zzpy zzpyVar = this.zzd;
        int i = zzfn.zza;
        return zzpyVar.zzq(zzsbVarArr, zArr, zzrnVarArr, zArr2, j2);
    }

    public final void zzr(zzpz zzpzVar) {
        long zzv = zzv(this.zzb);
        zzqb zzqbVar = this.zzc;
        if (zzqbVar != null) {
            zzpy zzC = zzqbVar.zzC(zzpzVar, this.zzg, zzv);
            this.zzd = zzC;
            if (this.zze != null) {
                zzC.zzk(this, zzv);
                return;
            }
            return;
        }
        throw null;
    }

    public final void zzs(long j) {
        this.zzf = j;
    }

    public final void zzt() {
        zzpy zzpyVar = this.zzd;
        if (zzpyVar != null) {
            zzqb zzqbVar = this.zzc;
            if (zzqbVar != null) {
                zzqbVar.zzA(zzpyVar);
                return;
            }
            throw null;
        }
    }

    public final void zzu(zzqb zzqbVar) {
        zzdy.zzf(this.zzc == null);
        this.zzc = zzqbVar;
    }
}
